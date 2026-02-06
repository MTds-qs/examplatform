package com.leoforest.auth.application.controller;

import cn.dev33.satoken.secure.SaSecureUtil;
import cn.dev33.satoken.stp.SaTokenInfo;
import cn.dev33.satoken.stp.StpUtil;
import com.alibaba.fastjson.JSON;
import com.google.common.base.Preconditions;
import com.google.gson.Gson;
import com.leoforest.auth.application.convert.AuthUserDTOConverter;
import com.leoforest.auth.application.dto.AuthUserDTO;
import com.leoforest.auth.common.entity.Result;
import com.leoforest.auth.common.enums.isDeletedFlagEnum;
import com.leoforest.auth.domain.constants.AuthConstant;
import com.leoforest.auth.domain.entity.AuthUserBO;
import com.leoforest.auth.domain.redis.RedisUtil;
import com.leoforest.auth.domain.service.AuthUserDomainService;
import com.leoforest.auth.infra.basic.entity.AuthPermission;
import com.leoforest.auth.infra.basic.entity.AuthRole;
import com.leoforest.auth.infra.basic.entity.AuthRolePermission;
import com.leoforest.auth.infra.basic.entity.AuthUserRole;
import com.leoforest.auth.infra.basic.service.AuthPermissionService;
import com.leoforest.auth.infra.basic.service.AuthRolePermissionService;
import com.leoforest.auth.infra.basic.service.AuthRoleService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@Slf4j
@RequestMapping("/user/")
public class UserController {


    String salt = "leoforest";
    @Resource
    private AuthUserDomainService authUserDomainService;
    @Resource
    private AuthRoleService authRoleService;
    @Resource
    private RedisUtil redisUtil;
    @Resource
    private AuthRolePermissionService authRolePermissionService;
    @Resource
    private AuthPermissionService authPermissionService;
    private String authPermissionPrefix = "auth.permission";
    private String authRolePrefix = "auth.role";

    /**
     * 用户注册
     *
     **/
    @RequestMapping("register")
    public Result<Boolean> register(@RequestBody AuthUserDTO authUserDTO) {

        try {
            // 日志
            if (log.isInfoEnabled()) {
                log.info("UserController.register.dto:{}", JSON.toJSONString(authUserDTO));
            }
            // check
            Preconditions.checkArgument(!StringUtils.isBlank(authUserDTO.getPassword()), "密码不能为空");
            Preconditions.checkArgument(!StringUtils.isBlank(authUserDTO.getUserName()), "用户名不能为空");
//            checkUserInfo(authUserDTO);

            // DTO转BO
            AuthUserBO authUserBO = AuthUserDTOConverter.INSTANCE.convertDTOToBO(authUserDTO);

            // 用户注册
            Boolean flag = authUserDomainService.register(authUserBO);
            if (!flag) {
                return Result.fail("注册用户失败");
            }

            return Result.ok(true);
        } catch (Exception e) {
            log.error("UserController.register.error:{}", e.getMessage(), e);
            return Result.fail("注册用户失败");
        }
    }

    /**
     * 修改用户信息
     *
     **/
    /**
     * 修改用户信息
     */
    @RequestMapping("update")
    public Result<Boolean> update(@RequestBody AuthUserDTO authUserDTO) {
        try {
            // 日志
            if (log.isInfoEnabled()) {
                log.info("UserController.update.dto:{}", JSON.toJSONString(authUserDTO));
            }
            // check
            checkUserInfo(authUserDTO);
            // DTO转BO
            AuthUserBO authUserBO = AuthUserDTOConverter.INSTANCE.convertDTOToBO(authUserDTO);
            // 返回
            return Result.ok(authUserDomainService.update(authUserBO));
        } catch (Exception e) {
            log.error("UserController.update.error:{}", e.getMessage(), e);
            return Result.fail("更新用户信息失败");
        }
    }


    /**
     * 获取用户信息
     */
    @RequestMapping("getUserInfo")
    public Result<AuthUserDTO> getUserInfo(@RequestBody AuthUserDTO authUserDTO) {
        try {
            if (log.isInfoEnabled()) {
                log.info("UserController.getUserInfo.dto:{}", JSON.toJSONString(authUserDTO));
            }
            Preconditions.checkArgument(!StringUtils.isBlank(authUserDTO.getUserName()), "用户名不能为空");
            AuthUserBO authUserBO = AuthUserDTOConverter.INSTANCE.convertDTOToBO(authUserDTO);
            AuthUserBO userInfo = authUserDomainService.getUserInfo(authUserBO);
            return Result.ok(AuthUserDTOConverter.INSTANCE.convertBOToDTO(userInfo));
        } catch (Exception e) {
            log.error("UserController.update.error:{}", e.getMessage(), e);
            return Result.fail("获取用户信息失败");
        }
    }

    /**
     * 批量获取用户信息
     */
    @RequestMapping("listByIds")
    public Result<List<AuthUserDTO>> listUserInfoByIds(@RequestBody List<String> userNameList) {
        try {
            if (log.isInfoEnabled()) {
                log.info("UserController.listUserInfoByIds.dto:{}", JSON.toJSONString(userNameList));
            }
            Preconditions.checkArgument(!CollectionUtils.isEmpty(userNameList), "id集合不能为空");
            List<AuthUserBO> userInfos = authUserDomainService.listUserInfoByIds(userNameList);
            return Result.ok(AuthUserDTOConverter.INSTANCE.convertBOListToDTOList(userInfos));
        } catch (Exception e) {
            log.error("UserController.listUserInfoByIds.error:{}", e.getMessage(), e);
            return Result.fail("批量获取用户信息失败");
        }
    }


    /**
     * 用户退出
     */
    @RequestMapping("logOut")
    public Result logOut(@RequestParam String userName) {
        try {
            log.info("UserController.logOut.username:{}", userName);
            Preconditions.checkArgument(!StringUtils.isBlank(userName), "用户名不能为空");
            StpUtil.logout(userName);
            return Result.ok();
        } catch (Exception e) {
            log.error("UserController.logOut.error:{}", e.getMessage(), e);
            return Result.fail("用户登出失败");
        }
    }


    /**
     * 删除用户
     *
     **/
    @RequestMapping("delete")
    public Result<Boolean> delete(@RequestBody AuthUserDTO authUserDTO) {
        try {
            // 日志
            if (log.isInfoEnabled()) {
                log.info("UserController.delete.dto:{}", JSON.toJSONString(authUserDTO));
            }
            // DTO转BO
            AuthUserBO authUserBO = AuthUserDTOConverter.INSTANCE.convertDTOToBO(authUserDTO);
            // 删除用户
            return Result.ok(authUserDomainService.delete(authUserBO));
        } catch (Exception e) {
            log.error("UserController.update.error:{}", e.getMessage(), e);
            return Result.fail("删除用户信息失败");
        }
    }

    /**
     * 用户启用/禁用
     */
    @RequestMapping("changeStatus")
    public Result<Boolean> changeStatus(@RequestBody AuthUserDTO authUserDTO) {
        try {
            // 日志
            if (log.isInfoEnabled()) {
                log.info("UserController.changeStatus.dto:{}", JSON.toJSONString(authUserDTO));
            }
            // check
            Preconditions.checkNotNull(authUserDTO.getStatus(), "用户状态不能为空");
            // DTO转BO
            AuthUserBO authUserBO = AuthUserDTOConverter.INSTANCE.convertDTOToBO(authUserDTO);
            // 更新
            return Result.ok(authUserDomainService.update(authUserBO));
        } catch (Exception e) {
            log.error("UserController.changeStatus.error:{}", e.getMessage(), e);
            return Result.fail("启用/禁用用户信息失败");
        }
    }


    /**
     * check用户信息
     *
     **/
    private void checkUserInfo(@RequestBody AuthUserDTO authUserDTO) {
        Preconditions.checkArgument(!StringUtils.isBlank(authUserDTO.getUserName()), "用户名不能为空");
    }


    // 测试登录  ---- http://localhost:8081/acc/doLogin?name=zhang&pwd=123456
//    @RequestMapping("doLogin")
//    public Result<SaTokenInfo> doLogin(@RequestParam("validCode") String validCode) {
//        try {
//            Preconditions.checkArgument(!StringUtils.isBlank(validCode), "验证码不能为空!");
//            return Result.ok(authUserDomainService.doLogin(validCode));
//        } catch (Exception e) {
//            log.error("UserController.doLogin.error:{}", e.getMessage(), e);
//            return Result.fail("用户登录失败");
//        }
//    }


    @RequestMapping("/doLogin")
    public Result<SaTokenInfo> doLogin(@RequestParam("username") String username, @RequestParam("password") String password) {
        try {
            Preconditions.checkArgument(!StringUtils.isBlank(username), "用户名不能为空!");
            Preconditions.checkArgument(!StringUtils.isBlank(password), "密码不能为空!");

            log.info("username:{}， password:{}", username, password);

            AuthUserBO authUserBO = new AuthUserBO();
            authUserBO.setUserName(username);
            authUserBO.setIsDeleted(isDeletedFlagEnum.UN_DELETE.getCode());

            AuthUserBO userInfo = authUserDomainService.getUserInfo(authUserBO);
            AuthUserDTO authUserDTO = AuthUserDTOConverter.INSTANCE.convertBOToDTO(userInfo);


            // check 检查数据库是否有用户数据 若没有则说明未注册
            Preconditions.checkArgument(!StringUtils.isBlank(authUserDTO.getUserName()), "用户未注册");
//            Preconditions.checkArgument(authUserDTO.getPassword().equals(password), "密码错误");
            Preconditions.checkArgument(authUserDTO.getPassword().equals(SaSecureUtil.md5BySalt(password, salt)), "密码错误");

            log.info("--------------登陆用户名：{}", authUserDTO.getUserName());

            String permissionKey = redisUtil.buildKey(authPermissionPrefix, username);

            AuthRole authRole = new AuthRole();
            authRole.setRoleKey(AuthConstant.NORMAL_USER);
            AuthRole roleResult = authRoleService.queryByCondition(authRole);
            Long roleId = roleResult.getId();
            Long userId = authUserDTO.getId();
            AuthUserRole authUserRole = new AuthUserRole();
            // 简历用户id和角色id的关联
            authUserRole.setRoleId(roleId);
            authUserRole.setUserId(userId);

            String roleKey = redisUtil.buildKey(authRolePrefix, authUserDTO.getUserName());
            LinkedList<AuthRole> roleList = new LinkedList<>();
            roleList.add(authRole);
            redisUtil.set(roleKey, new Gson().toJson(roleList));

            AuthRolePermission authRolePermission = new AuthRolePermission();
            authRolePermission.setRoleId(roleId);
            List<AuthRolePermission> rolePermissionList = authRolePermissionService.queryByCondition(authRolePermission);
            List<Long> permissionIdList = rolePermissionList.stream().map(AuthRolePermission::getPermissionId).collect(Collectors.toList());
            //根据roleid查权限
            List<AuthPermission> permissionList = authPermissionService.queryByRoleList(permissionIdList);
//            String permissionKey = redisUtil.buildKey(authPermissionPrefix, authUserDTO.getUserName());
            redisUtil.set(permissionKey, new Gson().toJson(permissionList));


            // 登录
            StpUtil.login(authUserDTO.getUserName());
            // 返回
            return Result.ok(StpUtil.getTokenInfo());

        } catch (Exception e) {
            log.error("UserController.doLoginTest.error:{}", e.getMessage(), e);
            return Result.fail("用户登录失败");
        }
    }

    // 查询登录状态，浏览器访问： http://localhost:3010/user/isLogin
    @RequestMapping("isLogin")
    public String isLogin() {
        return "当前会话是否登录：" + StpUtil.isLogin();
    }

}

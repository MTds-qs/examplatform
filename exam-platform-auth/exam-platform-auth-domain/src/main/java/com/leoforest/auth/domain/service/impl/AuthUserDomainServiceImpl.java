package com.leoforest.auth.domain.service.impl;

import cn.dev33.satoken.secure.SaSecureUtil;
import cn.dev33.satoken.stp.SaTokenInfo;
import cn.dev33.satoken.stp.StpUtil;
import com.alibaba.fastjson.JSON;
import com.google.gson.Gson;
import com.leoforest.auth.common.enums.AuthUserStatusEnum;
import com.leoforest.auth.common.enums.isDeletedFlagEnum;
import com.leoforest.auth.domain.constants.AuthConstant;
import com.leoforest.auth.domain.convert.AuthUserBOConverter;
import com.leoforest.auth.domain.entity.AuthUserBO;
import com.leoforest.auth.domain.redis.RedisUtil;
import com.leoforest.auth.domain.service.AuthUserDomainService;
import com.leoforest.auth.infra.basic.entity.*;
import com.leoforest.auth.infra.basic.service.*;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class AuthUserDomainServiceImpl implements AuthUserDomainService {

    private static final String LOGIN_PREFIX = "loginCode";
    @Resource
    private AuthUserService authUserService;
    @Resource
    private AuthUserRoleService authUserRoleService;
    @Resource
    private AuthPermissionService authPermissionService;
    @Resource
    private AuthRolePermissionService authRolePermissionService;
    @Resource
    private AuthRoleService authRoleService;
    private String salt = "leoforest";
    @Resource
    private RedisUtil redisUtil;
    private String authPermissionPrefix = "auth.permission";
    private String authRolePrefix = "auth.role";

    /**
     * 用户注册
     **/
    @Override
    @SneakyThrows
    @Transactional(rollbackFor = Exception.class)
    public Boolean register(AuthUserBO authUserBO) {
        // 日志
        if (log.isInfoEnabled()) {
            log.info("AuthUserDomainServiceImpl.register.bo:{}", JSON.toJSONString(authUserBO));
        }

        // 校验用户是否存在
        AuthUser existAuthUser = new AuthUser();
        existAuthUser.setUserName(authUserBO.getUserName());
        List<AuthUser> existUser = authUserService.queryByCondition(existAuthUser);
        if (!existUser.isEmpty()) {
            return false;
        }
        // BO转entity
        AuthUser authUser = AuthUserBOConverter.INSTANCE.convertBOToEntity(authUserBO);
        if (!StringUtils.isBlank(authUser.getPassword())) {
            // 加密
            authUser.setPassword(SaSecureUtil.md5BySalt(authUser.getPassword(), salt));
        }
        // 默认账号启用
        authUser.setStatus(AuthUserStatusEnum.OPEN.getCode());
        // 默认未删除
        authUser.setIsDeleted(isDeletedFlagEnum.UN_DELETE.getCode());
        // 默认头像
        authUser.setAvatar("http://39.105.63.214:9000/examplatform/icon/moren.png");
        // 插入 注册
        Integer count = authUserService.insert(authUser);

        // 建立一个初步的角色的关联
        AuthRole authRole = new AuthRole();
        authRole.setRoleKey(AuthConstant.NORMAL_USER);
        AuthRole roleResult = authRoleService.queryByCondition(authRole);
        Long roleId = roleResult.getId();
        Long userId = authUser.getId();
        AuthUserRole authUserRole = new AuthUserRole();
        // 建立用户id和角色id的关联
        authUserRole.setRoleId(roleId);
        authUserRole.setUserId(userId);
        // 默认未删除
        authUserRole.setIsDeleted(isDeletedFlagEnum.UN_DELETE.getCode());
        // 插入
        authUserRoleService.insert(authUserRole);


        String roleKey = redisUtil.buildKey(authRolePrefix, authUser.getUserName());
        List<AuthRole> roleList = new LinkedList<>();
        roleList.add(authRole);
        redisUtil.set(roleKey, new Gson().toJson(roleList));

        AuthRolePermission authRolePermission = new AuthRolePermission();
        authRolePermission.setRoleId(roleId);
        List<AuthRolePermission> rolePermissionList = authRolePermissionService.queryByCondition(authRolePermission);

        List<Long> permissionIdList = rolePermissionList.stream()
                .map(AuthRolePermission::getPermissionId).collect(Collectors.toList());
        //根据roleId查权限
        List<AuthPermission> permissionList = authPermissionService.queryByRoleList(permissionIdList);
        String permissionKey = redisUtil.buildKey(authPermissionPrefix, authUser.getUserName());
        redisUtil.set(permissionKey, new Gson().toJson(permissionList));


        // 是否插入成功
        return count > 0;
    }

    /**
     * 用户更新
     **/
    @Override
    public Boolean update(AuthUserBO authUserBO) {
        // 日志
        if (log.isInfoEnabled()) {
            log.info("AuthUserDomainServiceImpl.update.bo:{}", JSON.toJSONString(authUserBO));
        }
        // BO转entity
        AuthUser authUser = AuthUserBOConverter.INSTANCE.convertBOToEntity(authUserBO);
        // 更新
        Integer count = authUserService.update(authUser);
        // 是否更新成功
        return count > 0;
    }

    /**
     * 删除用户 逻辑删除
     *
     **/
    @Override
    public Boolean delete(AuthUserBO authUserBO) {
        AuthUser authUser = new AuthUser();
        authUser.setId(authUserBO.getId());
        // 逻辑删除用户
        authUser.setIsDeleted(isDeletedFlagEnum.DELETE.getCode());
        Integer count = authUserService.update(authUser);
        //有任何的更新，都要与缓存进行同步的修改
        return count > 0;

    }

    /**
     * 用户登录
     *
     **/
    @Override
    public SaTokenInfo doLogin(String validCode) {
        String loginKey = redisUtil.buildKey(LOGIN_PREFIX, validCode);
        String openId = redisUtil.get(loginKey);
        if (StringUtils.isBlank(openId)) {
            return null;
        }
        AuthUserBO authUserBO = new AuthUserBO();
        authUserBO.setUserName(openId);
        this.register(authUserBO);
        StpUtil.login(openId);
        SaTokenInfo tokenInfo = StpUtil.getTokenInfo();
        return tokenInfo;
    }

    /**
     * 获取用户信息
     *
     **/
    @Override
    public AuthUserBO getUserInfo(AuthUserBO authUserBO) {
        AuthUser authUser = new AuthUser();
        authUser.setUserName(authUserBO.getUserName());
        List<AuthUser> userList = authUserService.queryByCondition(authUser);
        if (CollectionUtils.isEmpty(userList)) {
            return new AuthUserBO();
        }
        AuthUser user = userList.get(0);
        return AuthUserBOConverter.INSTANCE.convertEntityToBO(user);
    }

    /**
     * 批量获取用户信息
     *
     **/
    @Override
    public List<AuthUserBO> listUserInfoByIds(List<String> userNameList) {
        List<AuthUser> userList = authUserService.listUserInfoByIds(userNameList);
        if (CollectionUtils.isEmpty(userList)) {
            return Collections.emptyList();
        }
        return AuthUserBOConverter.INSTANCE.convertEntityListToBOList(userList);
    }

    /**
     * 用户名密码登录
     **/
    @Override
    public SaTokenInfo doLoginTest(String username, String password) {
        AuthUser authUser = new AuthUser();
        authUser.setUserName(username);
        List<AuthUser> userList = authUserService.queryByCondition(authUser);
        log.info(userList.toString());
        if (!userList.isEmpty()) {
            authUser = userList.get(0);
            if (username.equals(authUser.getUserName()) && password.equals(authUser.getPassword())) {
                StpUtil.login(authUser.getUserName());
                return StpUtil.getTokenInfo();
            }
            return null;
        }
        return null;
    }


}

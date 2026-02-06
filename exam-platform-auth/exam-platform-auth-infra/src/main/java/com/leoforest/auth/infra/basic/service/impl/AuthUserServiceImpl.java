package com.leoforest.auth.infra.basic.service.impl;

import com.alibaba.fastjson.JSON;
import com.leoforest.auth.infra.basic.entity.AuthUser;
import com.leoforest.auth.infra.basic.mapper.AuthUserDao;
import com.leoforest.auth.infra.basic.service.AuthUserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * 用户信息表(AuthUser)表服务实现类
 *
 */
@Service("authUserService")
@Slf4j
public class AuthUserServiceImpl implements AuthUserService {
    @Resource
    private AuthUserDao authUserDao;

    /**
     * 通过ID查询单条数据
     *
     * @param id 主键
     * @return 实例对象
     */
    @Override
    public AuthUser queryById(Long id) {
        return this.authUserDao.queryById(id);
    }


    /**
     * 新增数据
     *
     * @param authUser 实例对象
     * @return 实例对象
     */
    @Override
    public Integer insert(AuthUser authUser) {
        // 日志
        if (log.isInfoEnabled()) {
            log.info("AuthUserServiceImpl.insert.entity:{}", JSON.toJSONString(authUser));
        }
        return this.authUserDao.insert(authUser);
    }

    /**
     * 修改数据
     *
     * @param authUser 实例对象
     * @return 实例对象
     */
    @Override
    public Integer update(AuthUser authUser) {
        // 日志
        if (log.isInfoEnabled()) {
            log.info("AuthUserServiceImpl.update.entity:{}", JSON.toJSONString(authUser));
        }
        return this.authUserDao.update(authUser);

    }

    /**
     * 通过主键删除数据
     *
     * @param id 主键
     * @return 是否成功
     */
    @Override
    public boolean deleteById(Long id) {
        return this.authUserDao.deleteById(id) > 0;
    }

    /**
     * 条件查询数量
     *
     **/
    @Override
    public List<AuthUser> queryByCondition(AuthUser authUser) {
        return this.authUserDao.queryAllByLimit(authUser);
    }

    @Override
    public Integer updateByUserName(AuthUser authUser) {
        return null;
    }

    @Override
    public List<AuthUser> listUserInfoByIds(List<String> ids) {
        return null;
    }


}

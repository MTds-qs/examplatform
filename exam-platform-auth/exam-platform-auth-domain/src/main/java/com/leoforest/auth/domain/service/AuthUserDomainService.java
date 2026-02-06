package com.leoforest.auth.domain.service;

import cn.dev33.satoken.stp.SaTokenInfo;
import com.leoforest.auth.domain.entity.AuthUserBO;

import java.util.List;

/**
 * 用户领域service
 *
 **/
public interface AuthUserDomainService {


    // 用户注册
    Boolean register(AuthUserBO authUserBO);

    // 用户更新
    Boolean update(AuthUserBO authUserBO);

    // 删除用户 逻辑删除
    Boolean delete(AuthUserBO authUserBO);

    // 用户登录
    SaTokenInfo doLogin(String validCode);

    // 获取用户信息
    AuthUserBO getUserInfo(AuthUserBO authUserBO);

    // 批量获取用户信息
    List<AuthUserBO> listUserInfoByIds(List<String> userNameList);


    // 用户名密码登录
    SaTokenInfo doLoginTest(String username, String password);
}

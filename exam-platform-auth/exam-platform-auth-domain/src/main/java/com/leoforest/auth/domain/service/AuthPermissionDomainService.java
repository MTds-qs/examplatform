package com.leoforest.auth.domain.service;

import com.leoforest.auth.domain.entity.AuthPermissionBO;

import java.util.List;

/**
 * 权限service
 *
 **/
public interface AuthPermissionDomainService {

    // 新增权限
    Boolean add(AuthPermissionBO authPermissionBO);

    // 更新权限
    Boolean update(AuthPermissionBO authPermissionBO);

    // 删除权限
    Boolean delete(AuthPermissionBO authPermissionBO);

    // 查询权限
    List<String> getPermission(String userName);
}

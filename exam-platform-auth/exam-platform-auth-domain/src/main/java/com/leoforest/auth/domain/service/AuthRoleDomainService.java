package com.leoforest.auth.domain.service;


import com.leoforest.auth.domain.entity.AuthRoleBO;

/**
 * 角色领域service
 **/
public interface AuthRoleDomainService {

    // 新增角色
    Boolean add(AuthRoleBO authRoleBO);

    // 更新角色
    Boolean update(AuthRoleBO authRoleBO);

    // 删除角色
    Boolean delete(AuthRoleBO authRoleBO);

}

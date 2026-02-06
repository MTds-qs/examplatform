package com.leoforest.auth.domain.service.impl;

import com.leoforest.auth.common.enums.isDeletedFlagEnum;
import com.leoforest.auth.domain.convert.AuthRoleBOConverter;
import com.leoforest.auth.domain.entity.AuthRoleBO;
import com.leoforest.auth.domain.service.AuthRoleDomainService;
import com.leoforest.auth.infra.basic.entity.AuthRole;
import com.leoforest.auth.infra.basic.service.AuthRoleService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
@Slf4j
public class AuthRoleDomainServiceImpl implements AuthRoleDomainService {

    @Resource
    private AuthRoleService authRoleService;

    // 新增角色
    @Override
    public Boolean add(AuthRoleBO authRoleBO) {
        AuthRole authRole = AuthRoleBOConverter.INSTANCE.convertBOToEntity(authRoleBO);
        // 默认未删除
        authRole.setIsDeleted(isDeletedFlagEnum.UN_DELETE.getCode());
        Integer count = authRoleService.insert(authRole);
        return count > 0;
    }

    // 更新角色
    @Override
    public Boolean update(AuthRoleBO authRoleBO) {
        AuthRole authRole = AuthRoleBOConverter.INSTANCE.convertBOToEntity(authRoleBO);
        Integer count = authRoleService.update(authRole);
        return count > 0;
    }

    // 删除角色
    @Override
    public Boolean delete(AuthRoleBO authRoleBO) {
        AuthRole authRole = new AuthRole();
        authRole.setId(authRoleBO.getId());
        authRole.setIsDeleted(isDeletedFlagEnum.DELETE.getCode());
        Integer count = authRoleService.update(authRole);
        return count > 0;
    }

}

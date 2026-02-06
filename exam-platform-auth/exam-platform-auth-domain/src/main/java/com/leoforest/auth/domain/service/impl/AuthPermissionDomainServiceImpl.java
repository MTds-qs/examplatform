package com.leoforest.auth.domain.service.impl;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.leoforest.auth.common.enums.isDeletedFlagEnum;
import com.leoforest.auth.domain.convert.AuthPermissionBOConverter;
import com.leoforest.auth.domain.entity.AuthPermissionBO;
import com.leoforest.auth.domain.redis.RedisUtil;
import com.leoforest.auth.domain.service.AuthPermissionDomainService;
import com.leoforest.auth.infra.basic.entity.AuthPermission;
import com.leoforest.auth.infra.basic.service.AuthPermissionService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class AuthPermissionDomainServiceImpl implements AuthPermissionDomainService {

    @Resource
    private AuthPermissionService authPermissionService;

    @Resource
    private RedisUtil redisUtil;

    private String authPermissionPrefix = "auth.permission";


    // 新增权限
    @Override
    public Boolean add(AuthPermissionBO authPermissionBO) {
        AuthPermission authPermission = AuthPermissionBOConverter.INSTANCE.convertBOToEntity(authPermissionBO);
        authPermission.setIsDeleted(isDeletedFlagEnum.UN_DELETE.getCode());
        Integer count = authPermissionService.insert(authPermission);
        return count > 0;
    }

    // 更新权限
    @Override
    public Boolean update(AuthPermissionBO authPermissionBO) {
        AuthPermission authPermission = AuthPermissionBOConverter.INSTANCE.convertBOToEntity(authPermissionBO);
        Integer count = authPermissionService.update(authPermission);
        return count > 0;
    }

    // 删除权限
    @Override
    public Boolean delete(AuthPermissionBO authPermissionBO) {
        AuthPermission authPermission = new AuthPermission();
        authPermission.setId(authPermissionBO.getId());
        // 逻辑删除
        authPermission.setIsDeleted(isDeletedFlagEnum.DELETE.getCode());
        Integer count = authPermissionService.update(authPermission);
        return count > 0;
    }

    /**
     * 查询权限
     *
     **/
    @Override
    public List<String> getPermission(String userName) {
        String permissionKey = redisUtil.buildKey(authPermissionPrefix, userName);
        String permissionValue = redisUtil.get(permissionKey);
        if (StringUtils.isBlank(permissionValue)) {
//            log.info("1111");
            return Collections.emptyList();
        }
        List<AuthPermission> permissionList = new Gson().fromJson(permissionValue,
                new TypeToken<List<AuthPermission>>() {
                }.getType());
        List<String> authList = permissionList.stream().map(AuthPermission::getPermissionKey).collect(Collectors.toList());
        return authList;
    }


}

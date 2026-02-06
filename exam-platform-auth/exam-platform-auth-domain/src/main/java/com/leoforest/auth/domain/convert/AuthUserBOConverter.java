package com.leoforest.auth.domain.convert;


import com.leoforest.auth.domain.entity.AuthUserBO;
import com.leoforest.auth.infra.basic.entity.AuthUser;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 用户BO转换器
 * <p>
 * 3
 **/
@Mapper
public interface AuthUserBOConverter {

    AuthUserBOConverter INSTANCE = Mappers.getMapper(AuthUserBOConverter.class);

    // BO转entity
    AuthUser convertBOToEntity(AuthUserBO authUserBO);

    // entity转BO
    AuthUserBO convertEntityToBO(AuthUser authUser);

    // entityList转BOList
    List<AuthUserBO> convertEntityListToBOList(List<AuthUser> authUserList);

}

package com.leoforest.auth.domain.convert;


import com.leoforest.auth.domain.entity.AuthRoleBO;
import com.leoforest.auth.infra.basic.entity.AuthRole;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

/**
 * 角色bo转换器
 * <p>
 * 7
 **/
@Mapper
public interface AuthRoleBOConverter {

    AuthRoleBOConverter INSTANCE = Mappers.getMapper(AuthRoleBOConverter.class);

    // BO转entity
    AuthRole convertBOToEntity(AuthRoleBO authRoleBO);

}

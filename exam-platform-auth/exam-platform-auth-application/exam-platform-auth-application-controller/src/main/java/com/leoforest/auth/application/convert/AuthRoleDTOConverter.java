package com.leoforest.auth.application.convert;

import com.leoforest.auth.application.dto.AuthRoleDTO;
import com.leoforest.auth.domain.entity.AuthRoleBO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

/**
 * 角色dto转换器
 *
 **/
@Mapper
public interface AuthRoleDTOConverter {

    AuthRoleDTOConverter INSTANCE = Mappers.getMapper(AuthRoleDTOConverter.class);

    // DTO转BO
    AuthRoleBO convertDTOToBO(AuthRoleDTO authRoleDTO);

}

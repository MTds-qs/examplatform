package com.leoforest.auth.application.convert;


import com.leoforest.auth.application.dto.AuthUserDTO;
import com.leoforest.auth.domain.entity.AuthUserBO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 用户dto转换器
 *
 **/
@Mapper
public interface AuthUserDTOConverter {

    AuthUserDTOConverter INSTANCE = Mappers.getMapper(AuthUserDTOConverter.class);

    // DTO转BO
    AuthUserBO convertDTOToBO(AuthUserDTO authUserDTO);

    // BO转DTO
    AuthUserDTO convertBOToDTO(AuthUserBO authUserBO);

    // BOList转DTOList
    List<AuthUserDTO> convertBOListToDTOList(List<AuthUserBO> authUserBO);

}

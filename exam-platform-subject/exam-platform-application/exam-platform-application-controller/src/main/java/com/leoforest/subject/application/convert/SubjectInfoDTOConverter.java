package com.leoforest.subject.application.convert;

import com.leoforest.subject.application.dto.SubjectInfoDTO;
import com.leoforest.subject.domain.entity.SubjectInfoBO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface SubjectInfoDTOConverter {

    SubjectInfoDTOConverter INSTANCE = Mappers.getMapper(SubjectInfoDTOConverter.class);

    //DTO转BO
    SubjectInfoBO convertDtoToInfoBO(SubjectInfoDTO subjectInfoDTO);

    //BO转DTO
    SubjectInfoDTO convertBoToDto(SubjectInfoBO subjectInfoBO);

    SubjectInfoBO convertDTOToBO(SubjectInfoDTO subjectInfoDTO);

    SubjectInfoDTO convertBOToDTO(SubjectInfoBO subjectInfoBO);

    //BOList转DTOList
//    List<SubjectInfoDTO> convertBoListToDtoList(List<SubjectInfoBO> subjectInfoBOList);


}

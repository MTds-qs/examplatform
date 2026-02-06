package com.leoforest.subject.application.convert;

import com.leoforest.subject.application.dto.SubjectLabelDTO;
import com.leoforest.subject.domain.entity.SubjectLabelBO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * 标签DTO转换
 *
 **/
@Mapper(componentModel = "spring")
public interface SubjectLabelDTOConverter {

    SubjectLabelDTOConverter INSTANCE = Mappers.getMapper(SubjectLabelDTOConverter.class);

    //DTO转BO
    SubjectLabelBO convertLabelDtoToLabelBO(SubjectLabelDTO subjectLabelDTO);

    //BOList转DTOList
    List<SubjectLabelDTO> convertBoListToDtoList(List<SubjectLabelBO> subjectLabelBOList);

    //BO转DTO
    SubjectLabelDTO convertBoToLabelDto(SubjectLabelBO subjectLabelBO);

}

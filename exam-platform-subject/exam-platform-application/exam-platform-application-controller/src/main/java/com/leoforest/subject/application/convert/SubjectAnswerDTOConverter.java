package com.leoforest.subject.application.convert;

import com.leoforest.subject.application.dto.SubjectAnswerDTO;
import com.leoforest.subject.domain.entity.SubjectAnswerBO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface SubjectAnswerDTOConverter {

    SubjectAnswerDTOConverter INSTANCE = Mappers.getMapper(SubjectAnswerDTOConverter.class);

    //DTO转BO
    SubjectAnswerBO convertDtoToAnswerBO(SubjectAnswerDTO subjectAnswerDTO);

    //BO转DTO
    SubjectAnswerDTO convertBoToAnswerDTO(SubjectAnswerBO subjectAnswerBO);

    //BOList转DTOList
    List<SubjectAnswerDTO> convertBoListToDtoList(List<SubjectAnswerBO> subjectAnswerBOList);

    //DTOList转BOList
    List<SubjectAnswerBO> convertDtoListToBoList(List<SubjectAnswerDTO> subjectAnswerDTOList);


}

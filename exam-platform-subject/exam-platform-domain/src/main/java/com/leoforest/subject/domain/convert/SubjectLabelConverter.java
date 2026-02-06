package com.leoforest.subject.domain.convert;

import com.leoforest.subject.domain.entity.SubjectLabelBO;
import com.leoforest.subject.infra.basic.entity.SubjectLabel;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface SubjectLabelConverter {

    SubjectLabelConverter INSTANCE = Mappers.getMapper(SubjectLabelConverter.class);

    //BO转entity
    SubjectLabel convertBoToLabel(SubjectLabelBO subjectLabelBO);

    //entityList转BOList
    List<SubjectLabelBO> convertLabelListToBoList(List<SubjectLabel> subjectLabelList);

    // labelList转BOList
    List<SubjectLabelBO> convertLabelToBoList(List<SubjectLabel> labelList);
}

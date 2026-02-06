package com.leoforest.subject.domain.convert;

import com.leoforest.subject.domain.entity.SubjectInfoBO;
import com.leoforest.subject.infra.basic.entity.SubjectBrief;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

/**
 * 多选
 *
 **/
@Mapper
public interface BriefSubjectConverter {

    BriefSubjectConverter INSTANCE = Mappers.getMapper(BriefSubjectConverter.class);

    //BO转entity
    SubjectBrief convertBoToEntity(SubjectInfoBO subjectInfoBO);

}

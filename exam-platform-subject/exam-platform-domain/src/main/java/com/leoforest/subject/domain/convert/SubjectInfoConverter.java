package com.leoforest.subject.domain.convert;

import com.leoforest.subject.domain.entity.SubjectInfoBO;
import com.leoforest.subject.domain.entity.SubjectOptionBO;
import com.leoforest.subject.infra.basic.entity.SubjectInfo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface SubjectInfoConverter {

    SubjectInfoConverter INSTANCE = Mappers.getMapper(SubjectInfoConverter.class);

    //BO转entity
    SubjectInfo convertBoToInfo(SubjectInfoBO subjectInfoBO);

    //BO转entity
    SubjectInfoBO convertOptionToInfoBO(SubjectOptionBO subjectOptionBO);

    // 两次转化
    SubjectInfoBO convertOptionAndInfoToInfoBO(SubjectOptionBO subjectOptionBO, SubjectInfo subjectInfo);

    //entityList转BOList
    List<SubjectInfoBO> convertInfoListToBoList(List<SubjectInfo> subjectInfoList);
}

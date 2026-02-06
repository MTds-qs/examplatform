package com.leoforest.subject.domain.convert;

import com.leoforest.subject.domain.entity.SubjectCategoryBO;
import com.leoforest.subject.infra.basic.entity.SubjectCategory;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface SubjectCategoryConverter {

    SubjectCategoryConverter INSTANCE = Mappers.getMapper(SubjectCategoryConverter.class);

    //BO转entity
    SubjectCategory convertBoToCategory(SubjectCategoryBO subjectCategoryBO);

    //entityList转BOList
    List<SubjectCategoryBO> convertCategoryListToBoList(List<SubjectCategory> subjectCategoryList);
}

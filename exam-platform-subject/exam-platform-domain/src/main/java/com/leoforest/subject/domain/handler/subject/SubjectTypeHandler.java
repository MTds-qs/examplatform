package com.leoforest.subject.domain.handler.subject;

import com.leoforest.subject.common.enums.SubjectInfoTypeEnum;
import com.leoforest.subject.domain.entity.SubjectInfoBO;
import com.leoforest.subject.domain.entity.SubjectOptionBO;


public interface SubjectTypeHandler {

    /**
     * 返回题目类型
     * 枚举身份的识别
     *
     **/
    SubjectInfoTypeEnum getHandlerType();

    /**
     * 实际的题目的插入  各种类型的题目
     *
     **/
    void add(SubjectInfoBO subjectInfoBO);


    // 实际的题目查询 各种类型的题目
    SubjectOptionBO query(Long subjectId);
}

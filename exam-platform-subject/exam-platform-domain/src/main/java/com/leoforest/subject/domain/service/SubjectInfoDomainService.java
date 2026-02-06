package com.leoforest.subject.domain.service;

import com.leoforest.subject.common.entity.PageResult;
import com.leoforest.subject.domain.entity.SubjectInfoBO;

/**
 * 题目信息
 *
 **/
public interface SubjectInfoDomainService {


    /**
     * 新增题目
     *
     **/
    void add(SubjectInfoBO subjectInfoBO);

    // 分页查询
    PageResult<SubjectInfoBO> getSubjectPage(SubjectInfoBO subjectInfoBO);

    // 查询题目详情
    SubjectInfoBO querySubjectInfo(SubjectInfoBO subjectInfoBO);
}

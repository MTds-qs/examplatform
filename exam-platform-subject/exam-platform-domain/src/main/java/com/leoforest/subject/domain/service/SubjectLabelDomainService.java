package com.leoforest.subject.domain.service;

import com.leoforest.subject.domain.entity.SubjectLabelBO;

import java.util.List;

/**
 * 题目标签
 *
 */
public interface SubjectLabelDomainService {


    /**
     * 新增标签
     *
     **/
    Boolean add(SubjectLabelBO subjectLabelBO);

    /**
     * 更新标签
     *
     **/
    Boolean update(SubjectLabelBO subjectLabelBO);

    /**
     * 删除标签
     *
     **/
    Boolean delete(SubjectLabelBO subjectLabelBO);

    /**
     * 查询分类下标签
     *
     **/
    List<SubjectLabelBO> queryLabelByCategory(SubjectLabelBO subjectLabelBO);
}

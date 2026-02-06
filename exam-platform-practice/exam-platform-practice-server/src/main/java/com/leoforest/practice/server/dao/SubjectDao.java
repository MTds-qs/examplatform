package com.leoforest.practice.server.dao;

import com.leoforest.practice.server.entity.dto.PracticeSubjectDTO;
import com.leoforest.practice.server.entity.po.SubjectPO;

import java.util.List;

public interface SubjectDao {


    /**
     * 获取练习面试题目
     */
    List<SubjectPO> getPracticeSubject(PracticeSubjectDTO dto);

    SubjectPO selectById(Long subjectId);


}
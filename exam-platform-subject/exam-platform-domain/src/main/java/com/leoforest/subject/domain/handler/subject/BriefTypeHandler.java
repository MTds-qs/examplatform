package com.leoforest.subject.domain.handler.subject;

import com.leoforest.subject.common.enums.SubjectInfoTypeEnum;
import com.leoforest.subject.common.enums.isDeletedFalgEnum;
import com.leoforest.subject.domain.convert.BriefSubjectConverter;
import com.leoforest.subject.domain.entity.SubjectInfoBO;
import com.leoforest.subject.domain.entity.SubjectOptionBO;
import com.leoforest.subject.infra.basic.entity.SubjectBrief;
import com.leoforest.subject.infra.basic.service.SubjectBriefService;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * 简答题目的策略类
 *
 */
@Component
public class BriefTypeHandler implements SubjectTypeHandler {

    @Resource
    private SubjectBriefService subjectBriefService;

    @Override
    public SubjectInfoTypeEnum getHandlerType() {
        return SubjectInfoTypeEnum.BRIFE;
    }

    /**
     * 简答题目的插入
     *
     **/
    @Override
    public void add(SubjectInfoBO subjectInfoBO) {
        SubjectBrief subjectBrief = BriefSubjectConverter.INSTANCE.convertBoToEntity(subjectInfoBO);
        subjectBrief.setSubjectId(subjectInfoBO.getId());
        subjectBrief.setIsDeleted(isDeletedFalgEnum.UN_DELETE.getCode());
        subjectBriefService.insert(subjectBrief);
    }

    /**
     * 查询简答题信息
     *
     **/
    @Override
    public SubjectOptionBO query(Long subjectId) {
        SubjectBrief subjectBrief = new SubjectBrief();
        // 设置题目id
        subjectBrief.setSubjectId(subjectId);
        // 查询简答信息
        SubjectBrief result = subjectBriefService.queryByCondition(subjectBrief);
        // 新建返回实体
        SubjectOptionBO subjectOptionBO = new SubjectOptionBO();
        // 设置简答题答案
        subjectOptionBO.setSubjectAnswer(result.getSubjectAnswer());
        // 返回
        return subjectOptionBO;

    }
}

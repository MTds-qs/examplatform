package com.leoforest.subject.domain.handler.subject;

import com.leoforest.subject.common.enums.SubjectInfoTypeEnum;
import com.leoforest.subject.common.enums.isDeletedFalgEnum;
import com.leoforest.subject.domain.convert.JudgeSubjectConverter;
import com.leoforest.subject.domain.entity.SubjectAnswerBO;
import com.leoforest.subject.domain.entity.SubjectInfoBO;
import com.leoforest.subject.domain.entity.SubjectOptionBO;
import com.leoforest.subject.infra.basic.entity.SubjectJudge;
import com.leoforest.subject.infra.basic.service.SubjectJudgeService;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;

/**
 * 判断题目的策略类
 *
 */
@Component
public class JudgeTypeHandler implements SubjectTypeHandler {

    @Resource
    private SubjectJudgeService subjectJudgeService;

    @Override
    public SubjectInfoTypeEnum getHandlerType() {
        return SubjectInfoTypeEnum.JUDGE;
    }

    /**
     * 判断题目的插入
     *
     **/
    @Override
    public void add(SubjectInfoBO subjectInfoBO) {
        SubjectJudge subjectJudge = new SubjectJudge();
        SubjectAnswerBO subjectAnswerBO = subjectInfoBO.getOptionList().get(0);
        subjectJudge.setSubjectId(subjectInfoBO.getId());
        subjectJudge.setIsCorrect(subjectAnswerBO.getIsCorrect());
        subjectJudge.setIsDeleted(isDeletedFalgEnum.UN_DELETE.getCode());
        subjectJudgeService.insert(subjectJudge);
    }

    /**
     * 查询判断题信息
     *
     **/
    @Override
    public SubjectOptionBO query(Long subjectId) {
        // 新建实体类
        SubjectJudge subjectJudge = new SubjectJudge();
        // 设置题目id
        subjectJudge.setSubjectId(subjectId);
        // 查询判断题
        List<SubjectJudge> result = subjectJudgeService.queryByCondition(subjectJudge);
        // 转化
        List<SubjectAnswerBO> subjectAnswerBOList = JudgeSubjectConverter.INSTANCE.convertEntityToBoList(result);
        // 新建返回类
        SubjectOptionBO subjectOptionBO = new SubjectOptionBO();
        // 设置答案
        subjectOptionBO.setOptionList(subjectAnswerBOList);
        // 返回
        return subjectOptionBO;

    }
}

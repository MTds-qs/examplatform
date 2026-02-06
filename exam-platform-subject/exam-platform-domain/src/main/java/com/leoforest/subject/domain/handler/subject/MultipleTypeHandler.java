package com.leoforest.subject.domain.handler.subject;

import com.google.common.base.Preconditions;
import com.leoforest.subject.common.enums.SubjectInfoTypeEnum;
import com.leoforest.subject.common.enums.isDeletedFalgEnum;
import com.leoforest.subject.domain.convert.MultipleSubjectConverter;
import com.leoforest.subject.domain.entity.SubjectAnswerBO;
import com.leoforest.subject.domain.entity.SubjectInfoBO;
import com.leoforest.subject.domain.entity.SubjectOptionBO;
import com.leoforest.subject.infra.basic.entity.SubjectMultiple;
import com.leoforest.subject.infra.basic.service.SubjectMultipleService;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.LinkedList;
import java.util.List;

/**
 * 多选题目的策略类
 *
 */
@Component
public class MultipleTypeHandler implements SubjectTypeHandler {

    @Resource
    private SubjectMultipleService subjectMultipleService;

    @Override
    public SubjectInfoTypeEnum getHandlerType() {
        return SubjectInfoTypeEnum.MULTIPLE;
    }

    /**
     * 多选题目的插入
     *
     **/
    @Override
    public void add(SubjectInfoBO subjectInfoBO) {

        List<SubjectMultiple> subjectMultipleList = new LinkedList<>();

        //check
        Preconditions.checkArgument(!CollectionUtils.isEmpty(subjectInfoBO.getOptionList()), "选项列表不能为空");

        subjectInfoBO.getOptionList().forEach(option -> {
            // 使用RadioSubjectConverter将option转换为SubjectRadio实体
            SubjectMultiple subjectMultiple = MultipleSubjectConverter.INSTANCE.convertBoToEntity(option);
            subjectMultiple.setSubjectId(subjectInfoBO.getId());
            // 设置是否删除的标志，使用未删除的状态码
            subjectMultiple.setIsDeleted(isDeletedFalgEnum.UN_DELETE.getCode());
            // 将处理好的SubjectRadio对象加入列表
            subjectMultipleList.add(subjectMultiple);
        });
        subjectMultipleService.batchInsert(subjectMultipleList);
    }

    /**
     * 查询多选题信息
     *
     **/
    @Override
    public SubjectOptionBO query(Long subjectId) {
        SubjectMultiple subjectMultiple = new SubjectMultiple();
        subjectMultiple.setSubjectId(subjectId);
        // 查询多选题信息
        List<SubjectMultiple> result = subjectMultipleService.queryByCondition(subjectMultiple);
        // 转化
        List<SubjectAnswerBO> subjectAnswerBOList = MultipleSubjectConverter.INSTANCE.convertEntityToBoList(result);
        // 新建返回类
        SubjectOptionBO subjectOptionBO = new SubjectOptionBO();
        // 设置答案
        subjectOptionBO.setOptionList(subjectAnswerBOList);
        // 返回
        return subjectOptionBO;

    }
}

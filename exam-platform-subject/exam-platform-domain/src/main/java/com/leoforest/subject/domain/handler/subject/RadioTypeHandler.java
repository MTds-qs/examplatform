package com.leoforest.subject.domain.handler.subject;

import com.google.common.base.Preconditions;
import com.leoforest.subject.common.enums.SubjectInfoTypeEnum;
import com.leoforest.subject.common.enums.isDeletedFalgEnum;
import com.leoforest.subject.domain.convert.RadioSubjectConverter;
import com.leoforest.subject.domain.entity.SubjectAnswerBO;
import com.leoforest.subject.domain.entity.SubjectInfoBO;
import com.leoforest.subject.domain.entity.SubjectOptionBO;
import com.leoforest.subject.infra.basic.entity.SubjectRadio;
import com.leoforest.subject.infra.basic.service.SubjectRadioService;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.LinkedList;
import java.util.List;

/**
 * 单选题目的策略类
 *
 */
@Component
public class RadioTypeHandler implements SubjectTypeHandler {

    @Resource
    private SubjectRadioService subjectRadioService;

    @Override
    public SubjectInfoTypeEnum getHandlerType() {
        return SubjectInfoTypeEnum.RADIO;
    }

    /**
     * 单选题目的插入
     *
     **/
    @Override
    public void add(SubjectInfoBO subjectInfoBO) {

        List<SubjectRadio> subjectRadioList = new LinkedList<>();

        //check
        Preconditions.checkArgument(!CollectionUtils.isEmpty(subjectInfoBO.getOptionList()), "选项列表不能为空");

        subjectInfoBO.getOptionList().forEach(option -> {
            // 使用RadioSubjectConverter将option转换为SubjectRadio实体
            SubjectRadio subjectRadio = RadioSubjectConverter.INSTANCE.convertBoToEntity(option);
            subjectRadio.setSubjectId(subjectInfoBO.getId());
            // 设置是否删除的标志，使用未删除的状态码
            subjectRadio.setIsDeleted(isDeletedFalgEnum.UN_DELETE.getCode());
            // 将处理好的SubjectRadio对象加入列表
            subjectRadioList.add(subjectRadio);
        });
        // 批量插入所有SubjectRadio对象到数据库
        subjectRadioService.batchInsert(subjectRadioList);
    }

    /**
     * 查询单选题信息
     *
     **/
    @Override
    public SubjectOptionBO query(Long subjectId) {
        SubjectRadio subjectRadio = new SubjectRadio();
        subjectRadio.setSubjectId(subjectId);
        // 查询单选信息
        List<SubjectRadio> result = subjectRadioService.queryByCondition(subjectRadio);
        // 转化
        List<SubjectAnswerBO> subjectAnswerBOList = RadioSubjectConverter.INSTANCE.convertEntityToBoList(result);
        // 新建返回类
        SubjectOptionBO subjectOptionBO = new SubjectOptionBO();
        // 设置答案
        subjectOptionBO.setOptionList(subjectAnswerBOList);
        // 返回
        return subjectOptionBO;

    }
}

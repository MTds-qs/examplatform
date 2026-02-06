package com.leoforest.subject.domain.service.impl;

import com.alibaba.fastjson.JSON;
import com.leoforest.subject.common.enums.CategoryTypeEnum;
import com.leoforest.subject.common.enums.isDeletedFalgEnum;
import com.leoforest.subject.domain.convert.SubjectLabelConverter;
import com.leoforest.subject.domain.entity.SubjectLabelBO;
import com.leoforest.subject.domain.service.SubjectLabelDomainService;
import com.leoforest.subject.infra.basic.entity.SubjectCategory;
import com.leoforest.subject.infra.basic.entity.SubjectLabel;
import com.leoforest.subject.infra.basic.service.SubjectCategoryService;
import com.leoforest.subject.infra.basic.service.SubjectLabelService;
import com.leoforest.subject.infra.basic.service.SubjectMappingService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 题目标签
 *
 */
@Service
@Slf4j
public class SubjectLabelDomainServiceImpl implements SubjectLabelDomainService {

    @Resource
    private SubjectLabelService subjectLabelService;

    @Resource
    private SubjectMappingService subjectMappingService;

    @Resource
    private SubjectCategoryService subjectCategoryService;


    /**
     * 新增标签
     *
     * @param subjectLabelBO
     */
    @Override
    public Boolean add(SubjectLabelBO subjectLabelBO) {

        //日志
        if (log.isInfoEnabled()) {
            log.info("SubjectLabelDomainServiceImpl.add.bo:{}", JSON.toJSONString(subjectLabelBO));
        }
        //LabelBO转Label
        SubjectLabel subjectLabel = SubjectLabelConverter.INSTANCE.convertBoToLabel(subjectLabelBO);

        //设置是否删除标志，默认未删除
        subjectLabel.setIsDeleted(isDeletedFalgEnum.UN_DELETE.getCode());

        //查询
        int count = subjectLabelService.insert(subjectLabel);

        //返回
        return count > 0;

    }

    /**
     * 更新标签
     **/
    @Override
    public Boolean update(SubjectLabelBO subjectLabelBO) {
        //日志
        if (log.isInfoEnabled()) {
            log.info("SubjectLabelDomainServiceImpl.add.bo:{}", JSON.toJSONString(subjectLabelBO));
        }
        //BO转Label
        SubjectLabel subjectLabel = SubjectLabelConverter.INSTANCE.convertBoToLabel(subjectLabelBO);
        //更新
        int count = subjectLabelService.update(subjectLabel);

        return count > 0;
    }

    /**
     * 删除标签
     **/
    @Override
    public Boolean delete(SubjectLabelBO subjectLabelBO) {
        if (log.isInfoEnabled()) {
            log.info("SubjectLabelDomainServiceImpl.add.bo:{}", JSON.toJSONString(subjectLabelBO));
        }
        // BO转Category
        SubjectLabel subjectLabel = SubjectLabelConverter.INSTANCE.convertBoToLabel(subjectLabelBO);

        subjectLabel.setIsDeleted(isDeletedFalgEnum.DELETE.getCode());
        //逻辑删除
        int count = subjectLabelService.update(subjectLabel);

        return count > 0;
    }

    /**
     * 根据分类查标签
     *
     **/
    @Override
    public List<SubjectLabelBO> queryLabelByCategory(SubjectLabelBO subjectLabelBO) {

        //如果当前分类是1级分类，则查询所有标签
        SubjectCategory subjectCategory = subjectCategoryService.queryById(subjectLabelBO.getCategoryId());
        if (CategoryTypeEnum.PRIMARY.getCode() == subjectCategory.getCategoryType()) {
            SubjectLabel subjectLabel = new SubjectLabel();
            subjectLabel.setCategoryId(subjectLabelBO.getCategoryId());
            List<SubjectLabel> labelList = subjectLabelService.queryByCondition(subjectLabel);
            List<SubjectLabelBO> labelResultList = SubjectLabelConverter.INSTANCE.convertLabelToBoList(labelList);
            return labelResultList;
        }


        //分类id
        Long categoryId = subjectLabelBO.getCategoryId();

//        SubjectMapping subjectMapping = new SubjectMapping();
//        //设置分类id
//        subjectMapping.setCategoryId(categoryId);
//        //设置是否已经删除，默认未删除
//        subjectMapping.setIsDeleted(isDeletedFalgEnum.UN_DELETE.getCode());
//        //查询标签id
//        List<SubjectMapping> subjectMappingList = subjectMappingService.queryLabelId(subjectMapping);

        SubjectLabel subjectLabel = new SubjectLabel();
        subjectLabel.setCategoryId(categoryId);
        subjectLabel.setIsDeleted(isDeletedFalgEnum.UN_DELETE.getCode());
        List<SubjectLabel> subjectMappingList = subjectLabelService.queryByCondition(subjectLabel);

        //如果为空
        if (CollectionUtils.isEmpty(subjectMappingList)) {
            return Collections.emptyList();
        }
        // 将 subjectMappingList 转换为流，提取每个 SubjectMapping 对象的 labelId 属性，
        // 并将结果收集为一个 List<Long> 类型的列表
        List<Long> labelIdList = subjectMappingList.stream().map(SubjectLabel::getId).collect(Collectors.toList());
        // 调用 subjectLabelService 的 batchQueryById 方法，使用 labelIdList 批量查询对应的 SubjectLabel 对象
        // 返回的结果是一个包含查询结果的 List<SubjectLabel>


        List<SubjectLabel> subjectLabelList = subjectLabelService.batchQueryById(labelIdList);
        LinkedList<SubjectLabelBO> subjectLabelBOList = new LinkedList<>();
        //组装BOList
        subjectLabelList.forEach(label -> {
            SubjectLabelBO bo = new SubjectLabelBO();
            bo.setId(label.getId());
            bo.setLabelName(label.getLabelName());
            bo.setSortNum(label.getSortNum());
            bo.setCategoryId(categoryId);
            subjectLabelBOList.add(bo);
        });
        //返回
        return subjectLabelBOList;
    }
}

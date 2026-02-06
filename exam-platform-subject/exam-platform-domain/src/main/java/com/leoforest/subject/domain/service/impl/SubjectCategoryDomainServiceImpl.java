package com.leoforest.subject.domain.service.impl;

import com.alibaba.fastjson.JSON;
import com.leoforest.subject.common.enums.isDeletedFalgEnum;
import com.leoforest.subject.domain.convert.SubjectCategoryConverter;
import com.leoforest.subject.domain.convert.SubjectLabelConverter;
import com.leoforest.subject.domain.entity.SubjectCategoryBO;
import com.leoforest.subject.domain.entity.SubjectLabelBO;
import com.leoforest.subject.domain.service.SubjectCategoryDomainService;
import com.leoforest.subject.domain.util.CacheUtil;
import com.leoforest.subject.infra.basic.entity.SubjectCategory;
import com.leoforest.subject.infra.basic.entity.SubjectLabel;
import com.leoforest.subject.infra.basic.entity.SubjectMapping;
import com.leoforest.subject.infra.basic.service.SubjectCategoryService;
import com.leoforest.subject.infra.basic.service.SubjectLabelService;
import com.leoforest.subject.infra.basic.service.SubjectMappingService;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.MapUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.stream.Collectors;


/**
 *
 */

@Service("SubjectCategoryDomainService")
@Slf4j
public class SubjectCategoryDomainServiceImpl implements SubjectCategoryDomainService {


    @Resource
    private SubjectCategoryService subjectCategoryService;

    @Resource
    private SubjectMappingService subjectMappingService;

    @Resource
    private SubjectLabelService subjectLabelService;

    @Resource
    private ThreadPoolExecutor labelThreadPool;

    @Resource
    private CacheUtil cacheUtil;


    /**
     * 新增分类
     *
     **/
    @Override
    public void add(SubjectCategoryBO subjectCategoryBO) {

        if (log.isInfoEnabled()) {
            log.info("SubjectCategoryDomainServiceImpl.add.bo:{}", JSON.toJSONString(subjectCategoryBO));
        }
        SubjectCategory subjectCategory = SubjectCategoryConverter.INSTANCE.convertBoToCategory(subjectCategoryBO);

        //设置是否删除标志，默认未删除
        subjectCategory.setIsDeleted(isDeletedFalgEnum.UN_DELETE.getCode());

        subjectCategoryService.insert(subjectCategory);
    }

    /**
     * 查询岗位大类
     *
     **/
    @Override
    public List<SubjectCategoryBO> queryCategory(SubjectCategoryBO subjectCategoryBO) {
        if (log.isInfoEnabled()) {
            log.info("SubjectCategoryDomainServiceImpl.add.bo:{}", JSON.toJSONString(subjectCategoryBO));
        }
        // BO转Category
        SubjectCategory subjectCategory = SubjectCategoryConverter.INSTANCE.convertBoToCategory(subjectCategoryBO);

        //未删除的分类
        subjectCategory.setIsDeleted(isDeletedFalgEnum.UN_DELETE.getCode());

        //查询
        List<SubjectCategory> subjectCategoryList = subjectCategoryService.queryCategory(subjectCategory);
        // Category转BOList
        List<SubjectCategoryBO> subjectCategoryBOList = SubjectCategoryConverter.INSTANCE.convertCategoryListToBoList(subjectCategoryList);

        //日志
        if (log.isInfoEnabled()) {
            log.info("SubjectCategoryController.queryPrimaryCategory.subjectCategoryBOList:{}",
                    JSON.toJSONString(subjectCategoryBOList));
        }

        subjectCategoryBOList.forEach(bo -> {
            Integer subjectCount = subjectCategoryService.querySubjectCount(bo.getId());
            bo.setCount(subjectCount);
        });

        return subjectCategoryBOList;
    }

    /**
     * 更新分类
     *
     **/
    @Override
    public Boolean update(SubjectCategoryBO subjectCategoryBO) {
        if (log.isInfoEnabled()) {
            log.info("SubjectCategoryDomainServiceImpl.add.bo:{}", JSON.toJSONString(subjectCategoryBO));
        }
        // BO转Category
        SubjectCategory subjectCategory = SubjectCategoryConverter.INSTANCE.convertBoToCategory(subjectCategoryBO);

        //更新
        int count = subjectCategoryService.update(subjectCategory);

        return count > 0;
    }

    /**
     * 删除分类（逻辑删除）
     *
     **/
    @Override
    public Boolean delete(SubjectCategoryBO subjectCategoryBO) {
        if (log.isInfoEnabled()) {
            log.info("SubjectCategoryDomainServiceImpl.add.bo:{}", JSON.toJSONString(subjectCategoryBO));
        }
        // BO转Category
        SubjectCategory subjectCategory = SubjectCategoryConverter.INSTANCE.convertBoToCategory(subjectCategoryBO);

        subjectCategory.setIsDeleted(isDeletedFalgEnum.DELETE.getCode());
        //逻辑删除
        int count = subjectCategoryService.update(subjectCategory);

        return count > 0;
    }

    /**
     * 一次性查询
     *
     **/
//    @SneakyThrows
//    @Override
//    public List<SubjectCategoryBO> queryCategoryAndLabel(SubjectCategoryBO subjectCategoryBO) {
//        // 查询分类下大类
//        SubjectCategory subjectCategory = new SubjectCategory();
//        subjectCategory.setParentId(subjectCategoryBO.getId());
//        subjectCategory.setIsDeleted(isDeletedFalgEnum.UN_DELETE.getCode());
//        List<SubjectCategory> subjectCategoryList = subjectCategoryService.queryCategory(subjectCategory);
//        if (log.isInfoEnabled()) {
//            log.info("SubjectCategoryDomainServiceImpl.queryCategoryAndLabel.subjectCategoryList:{}", JSON.toJSONString(subjectCategoryList));
//        }
//        List<SubjectCategoryBO> subjectCategoryBOList = SubjectCategoryConverter.INSTANCE.convertCategoryListToBoList(subjectCategoryList);
//        // 一次性获取标签信息
//        subjectCategoryBOList.forEach(category -> {
//            SubjectMapping subjectMapping = new SubjectMapping();
//            subjectMapping.setCategoryId(category.getId());
//            List<SubjectMapping> mappingList = subjectMappingService.queryLabelId(subjectMapping);
//            if (CollectionUtils.isEmpty(mappingList)) {
//                return;
//            }
//            List<Long> LabelIdList = mappingList.stream().map(SubjectMapping::getLabelId).collect(Collectors.toList());
//            List<SubjectLabel> LabelList = subjectLabelService.batchQueryById(LabelIdList);
//            List<SubjectLabelBO> labelBOList = new LinkedList<>();
//            LabelList.forEach(label -> {
//                SubjectLabelBO subjectLabelBO = new SubjectLabelBO();
//                subjectLabelBO.setId(label.getId());
//                subjectLabelBO.setLabelName(label.getLabelName());
//                subjectLabelBO.setCategoryId(label.getCategoryId());
//                subjectLabelBO.setSortNum(label.getSortNum());
//                labelBOList.add(subjectLabelBO);
//            });
//            category.setLabelBOList(labelBOList);
//        });
//        return subjectCategoryBOList;
//    }

    /**
     * 一次性查询
     *
     **/
    @SneakyThrows
    @Override
    public List<SubjectCategoryBO> queryCategoryAndLabel(SubjectCategoryBO subjectCategoryBO) {
        Long id = subjectCategoryBO.getId();
//        SubjectCategory subjectCategory = SubjectCategoryConverter.INSTANCE.convertBoToCategory(subjectCategoryBO);
        SubjectCategory subjectCategory = new SubjectCategory();
        subjectCategory.setParentId(id);
        List<SubjectCategory> subjectCategoryList = subjectCategoryService.queryCategory(subjectCategory);

        List<SubjectCategoryBO> subjectCategoryBOList = SubjectCategoryConverter.INSTANCE.convertCategoryListToBoList(subjectCategoryList);
//        String cacheKey = "categoryAndLabel." + subjectCategoryBO.getId();
//        List<SubjectCategoryBO> subjectCategoryBOS = cacheUtil.getResult(cacheKey,
//                SubjectCategoryBO.class, (key) -> getSubjectCategoryBOS(id));

        for (SubjectCategoryBO categoryBO : subjectCategoryBOList) {
            SubjectLabel subjectLabel = new SubjectLabel();
            subjectLabel.setCategoryId(categoryBO.getId());
            List<SubjectLabel> subjectLabelList = subjectLabelService.queryByCondition(subjectLabel);
            List<SubjectLabelBO> subjectLabelBOList = SubjectLabelConverter.INSTANCE.convertLabelListToBoList(subjectLabelList);
            categoryBO.setLabelBOList(subjectLabelBOList);
        }
        return subjectCategoryBOList;
//        return subjectCategoryBOS;

    }

    private List<SubjectCategoryBO> getSubjectCategoryBOS(Long categoryId) {
        SubjectCategory subjectCategory = new SubjectCategory();
        subjectCategory.setParentId(categoryId);
        subjectCategory.setIsDeleted(isDeletedFalgEnum.UN_DELETE.getCode());
        List<SubjectCategory> subjectCategoryList = subjectCategoryService.queryCategory(subjectCategory);
        if (log.isInfoEnabled()) {
            log.info("SubjectCategoryController.queryCategoryAndLabel.subjectCategoryList:{}",
                    JSON.toJSONString(subjectCategoryList));
        }
        List<SubjectCategoryBO> categoryBOList = SubjectCategoryConverter.INSTANCE.convertCategoryListToBoList(subjectCategoryList);
        Map<Long, List<SubjectLabelBO>> map = new HashMap<>();
        List<CompletableFuture<Map<Long, List<SubjectLabelBO>>>> completableFutureList = categoryBOList.stream().map(category ->
                CompletableFuture.supplyAsync(() -> getLabelBOList(category), labelThreadPool)
        ).collect(Collectors.toList());
        completableFutureList.forEach(future -> {
            try {
                Map<Long, List<SubjectLabelBO>> resultMap = future.get();
                if (!MapUtils.isEmpty(resultMap)) {
                    map.putAll(resultMap);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        categoryBOList.forEach(categoryBO -> {
            if (!CollectionUtils.isEmpty(map.get(categoryBO.getId()))) {
                categoryBO.setLabelBOList(map.get(categoryBO.getId()));
            }
        });
        return categoryBOList;
    }

    private Map<Long, List<SubjectLabelBO>> getLabelBOList(SubjectCategoryBO category) {
        if (log.isInfoEnabled()) {
            log.info("getLabelBOList:{}", JSON.toJSONString(category));
        }
        Map<Long, List<SubjectLabelBO>> labelMap = new HashMap<>();
        SubjectMapping subjectMapping = new SubjectMapping();
        subjectMapping.setCategoryId(category.getId());
        List<SubjectMapping> mappingList = subjectMappingService.queryLabelId(subjectMapping);
        if (CollectionUtils.isEmpty(mappingList)) {
            return null;
        }
        List<Long> labelIdList = mappingList.stream().map(SubjectMapping::getLabelId).collect(Collectors.toList());
        List<SubjectLabel> labelList = subjectLabelService.batchQueryById(labelIdList);
        List<SubjectLabelBO> labelBOList = new LinkedList<>();
        labelList.forEach(label -> {
            SubjectLabelBO subjectLabelBO = new SubjectLabelBO();
            subjectLabelBO.setId(label.getId());
            subjectLabelBO.setLabelName(label.getLabelName());
            subjectLabelBO.setCategoryId(label.getCategoryId());
            subjectLabelBO.setSortNum(label.getSortNum());
            labelBOList.add(subjectLabelBO);
        });
        labelMap.put(category.getId(), labelBOList);
        return labelMap;
    }


}

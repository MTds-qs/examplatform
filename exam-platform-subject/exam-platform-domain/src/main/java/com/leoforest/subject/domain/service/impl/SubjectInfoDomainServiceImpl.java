package com.leoforest.subject.domain.service.impl;

import com.alibaba.fastjson.JSON;
import com.leoforest.subject.common.entity.PageResult;
import com.leoforest.subject.common.enums.isDeletedFalgEnum;
import com.leoforest.subject.domain.convert.SubjectInfoConverter;
import com.leoforest.subject.domain.entity.SubjectInfoBO;
import com.leoforest.subject.domain.entity.SubjectOptionBO;
import com.leoforest.subject.domain.handler.subject.SubjectTypeHandler;
import com.leoforest.subject.domain.handler.subject.SubjectTypeHandlerFactory;
import com.leoforest.subject.domain.service.SubjectInfoDomainService;
import com.leoforest.subject.infra.basic.entity.SubjectInfo;
import com.leoforest.subject.infra.basic.entity.SubjectLabel;
import com.leoforest.subject.infra.basic.entity.SubjectMapping;
import com.leoforest.subject.infra.basic.service.SubjectBriefService;
import com.leoforest.subject.infra.basic.service.SubjectInfoService;
import com.leoforest.subject.infra.basic.service.SubjectLabelService;
import com.leoforest.subject.infra.basic.service.SubjectMappingService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 题目信息
 *
 */
@Service
@Slf4j
public class SubjectInfoDomainServiceImpl implements SubjectInfoDomainService {


    @Resource
    private SubjectInfoService subjectInfoService;

    @Resource
    private SubjectMappingService subjectMappingService;

    @Resource
    private SubjectLabelService subjectLabelService;

    @Resource
    private SubjectTypeHandlerFactory subjectTypeHandlerFactory;

    @Resource
    private SubjectBriefService subjectBriefService;

    /**
     * 新增题目
     *
     **/
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void add(SubjectInfoBO subjectInfoBO) {
        //日志
        if (log.isInfoEnabled()) {
            log.info("SubjectInfoDomainServiceImpl.add.bo:{}", JSON.toJSONString(subjectInfoBO));
        }
        // 将业务对象SubjectInfoBO转换为实体对象SubjectInfo
        SubjectInfo subjectInfo = SubjectInfoConverter.INSTANCE.convertBoToInfo(subjectInfoBO);
        // 设置是否删除 默认未删除
        subjectInfo.setIsDeleted(isDeletedFalgEnum.UN_DELETE.getCode());
        // 将转换后的SubjectInfo实体插入数据库
        subjectInfoService.insert(subjectInfo);
        // 根据题目类型获取对应的处理器
        SubjectTypeHandler handler = subjectTypeHandlerFactory.getHandler(subjectInfo.getSubjectType());
        subjectInfoBO.setId(subjectInfo.getId());
        // 使用对应的处理器执行新增逻辑
        handler.add(subjectInfoBO);

        List<Long> categoryIds = subjectInfoBO.getCategoryIds();
        List<Long> labelIds = subjectInfoBO.getLabelIds();
        List<SubjectMapping> subjectMappingList = new LinkedList<>();
        // 遍历分类ID和标签ID，创建SubjectMapping对象并添加到列表中
        categoryIds.forEach(categoryId -> {
            labelIds.forEach(labelId -> {
                SubjectMapping subjectMapping = new SubjectMapping();
                // 设置题目ID
                subjectMapping.setSubjectId(subjectInfo.getId());
                // 设置分类ID
                subjectMapping.setCategoryId(categoryId);
                // 设置标签ID
                subjectMapping.setLabelId(labelId);
                // 设置是否删除
                subjectMapping.setIsDeleted(isDeletedFalgEnum.UN_DELETE.getCode());
                // 添加到列表
                subjectMappingList.add(subjectMapping);
            });
        });
        // 批量插入所有SubjectMapping对象到数据库
        subjectMappingService.batchInsert(subjectMappingList);
    }

    /**
     * 分页查询
     *
     **/
    @Override
    public PageResult<SubjectInfoBO> getSubjectPage(SubjectInfoBO subjectInfoBO) {

        //日志
        if (log.isInfoEnabled()) {
            log.info("SubjectInfoDomainServiceImpl.getSubjectPage.bo:{}", JSON.toJSONString(subjectInfoBO));
        }

        PageResult<SubjectInfoBO> pageResult = new PageResult<>();

        pageResult.setPageNo(subjectInfoBO.getPageNo());

        pageResult.setPageSize(subjectInfoBO.getPageSize());

        int start = (subjectInfoBO.getPageNo() - 1) * subjectInfoBO.getPageSize();

        // BO转entity
        SubjectInfo subjectInfo = SubjectInfoConverter.INSTANCE.convertBoToInfo(subjectInfoBO);


        // 查询数据量
        int count = subjectInfoService.countByCondition(subjectInfo, subjectInfoBO.getCategoryId(), subjectInfoBO.getLabelId());
        // 查询记录0
        if (count == 0)
            return pageResult;

        //查询分页信息
        List<SubjectInfo> subjectInfoList = subjectInfoService.queryPage(subjectInfo,
                subjectInfoBO.getCategoryId(),
                subjectInfoBO.getLabelId(),
                start,
                subjectInfoBO.getPageSize());

        // entityList转BOList
        List<SubjectInfoBO> infoBOList = SubjectInfoConverter.INSTANCE.convertInfoListToBoList(subjectInfoList);


        infoBOList.forEach(info -> {
            SubjectMapping subjectMapping = new SubjectMapping();
            subjectMapping.setSubjectId(info.getId());
            List<SubjectMapping> mappingList = subjectMappingService.queryLabelId(subjectMapping);
            List<Long> labelIds = mappingList.stream().map(SubjectMapping::getLabelId).collect(Collectors.toList());
            List<SubjectLabel> labelList = subjectLabelService.batchQueryById(labelIds);
            List<String> labelNames = labelList.stream().map(SubjectLabel::getLabelName).collect(Collectors.toList());
            info.setLabelNames(labelNames);
        });

        //设置相关数据
        pageResult.setRecords(infoBOList);
        pageResult.setTotal(count);

        //返回
        return pageResult;
    }

    /**
     * 查询题目详情
     *
     **/
    @Override
    public SubjectInfoBO querySubjectInfo(SubjectInfoBO subjectInfoBO) {
        //日志
        if (log.isInfoEnabled()) {
            log.info("SubjectInfoDomainServiceImpl.querySubjectInfo.bo:{}", JSON.toJSONString(subjectInfoBO));
        }
        // 查询题目信息
        SubjectInfo subjectInfo = subjectInfoService.queryById(subjectInfoBO.getId());
//        log.info("subjectInfo:{}", subjectInfo);
        // 获取题目类型
        Integer subjectType = subjectInfo.getSubjectType();
        // handler处理类型
        SubjectTypeHandler handler = subjectTypeHandlerFactory.getHandler(subjectType);

        // 查询各个类型的题目信息
        SubjectOptionBO subjectOptionBO = handler.query(subjectInfo.getId());
        // OptionBO转SubjectInfoBO
        SubjectInfoBO infoBO = SubjectInfoConverter.INSTANCE.convertOptionAndInfoToInfoBO(subjectOptionBO, subjectInfo);

//        ArrayList<String> labelNameList = new ArrayList<>();
//        // 设置标签name
//        infoBO.setLabelNames(labelNameList);
//        return infoBO;

        SubjectMapping subjectMapping = new SubjectMapping();
        subjectMapping.setSubjectId(subjectInfo.getId());
        subjectMapping.setIsDeleted(isDeletedFalgEnum.UN_DELETE.getCode());
        List<SubjectMapping> mappingList = subjectMappingService.queryLabelId(subjectMapping);
        List<Long> labelIdList = mappingList.stream().map(SubjectMapping::getLabelId).collect(Collectors.toList());
        log.info("labelIdList:{}", labelIdList);
        List<SubjectLabel> labelList = subjectLabelService.batchQueryById(labelIdList);
        List<String> labelNameList = labelList.stream().map(SubjectLabel::getLabelName).collect(Collectors.toList());
//        log.info("labelNameList:{}", labelNameList);
        infoBO.setLabelNames(labelNameList);
//        log.info("infoBO:{}", infoBO);


        return infoBO;
    }
}

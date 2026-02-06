package com.leoforest.subject.application.controller;

import com.alibaba.fastjson.JSON;
import com.google.common.base.Preconditions;
import com.leoforest.subject.application.convert.SubjectAnswerDTOConverter;
import com.leoforest.subject.application.convert.SubjectInfoDTOConverter;
import com.leoforest.subject.application.dto.SubjectInfoDTO;
import com.leoforest.subject.common.entity.PageResult;
import com.leoforest.subject.common.entity.Result;
import com.leoforest.subject.domain.entity.SubjectAnswerBO;
import com.leoforest.subject.domain.entity.SubjectInfoBO;
import com.leoforest.subject.domain.service.SubjectInfoDomainService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * 刷题Controller
 *
 */
@RestController
@Slf4j
@RequestMapping("/subject")
public class SubjectController {

    @Resource
    private SubjectInfoDomainService subjectInfoDomainService;

    /**
     * 新增题目
     *
     **/
    @PostMapping("/add")
    public Result<Boolean> add(@RequestBody SubjectInfoDTO subjectInfoDTO) {
        try {
            //日志
            if (log.isInfoEnabled()) {
                log.info("SubjectController.add.dto:{}", JSON.toJSONString(subjectInfoDTO));
            }

            // check
            Preconditions.checkArgument(!StringUtils.isBlank(subjectInfoDTO.getSubjectName()), "题目名称不能为空");
            Preconditions.checkNotNull(subjectInfoDTO.getSubjectDifficult(), "题目难度不能为空");
            Preconditions.checkNotNull(subjectInfoDTO.getSubjectType(), "题目类型不能为空");
            Preconditions.checkNotNull(subjectInfoDTO.getSubjectScore(), "题目分数不能为空");

            Preconditions.checkArgument(!CollectionUtils.isEmpty(subjectInfoDTO.getCategoryIds()), "分类id不能为空");
            Preconditions.checkArgument(!CollectionUtils.isEmpty(subjectInfoDTO.getLabelIds()), "标签id不能为空");


            //DTO转BO
            SubjectInfoBO subjectInfoBO = SubjectInfoDTOConverter.INSTANCE.convertDtoToInfoBO(subjectInfoDTO);
            // Info中OptionList的转化
            List<SubjectAnswerBO> subjectAnswerBOList = SubjectAnswerDTOConverter.INSTANCE.convertDtoListToBoList(subjectInfoDTO.getOptionList());
            // 设置BO中的OptionList
            subjectInfoBO.setOptionList(subjectAnswerBOList);
            //新增
            subjectInfoDomainService.add(subjectInfoBO);
            //返回
            return Result.ok(true);
        } catch (Exception e) {
            log.error("SubjectController.add.error:{}", e.getMessage(), e);
            return Result.fail("新增题目失败");
        }

    }


    /**
     * 查询题目列表
     *
     **/
    @PostMapping("/getSubjectPage")
    public Result<PageResult<SubjectInfoDTO>> getSubjectPage(@RequestBody SubjectInfoDTO subjectInfoDTO) {
        try {
            //日志
            if (log.isInfoEnabled()) {
                log.info("SubjectController.getSubjectPage.dto:{}", JSON.toJSONString(subjectInfoDTO));
            }

            // check
            Preconditions.checkNotNull(subjectInfoDTO.getCategoryId(), "需要查询的分类id不能为空");
            Preconditions.checkNotNull(subjectInfoDTO.getLabelId(), "需要查询的标签id不能为空");

            //DTO转BO
            SubjectInfoBO subjectInfoBO = SubjectInfoDTOConverter.INSTANCE.convertDtoToInfoBO(subjectInfoDTO);

            // 设置分页信息
            subjectInfoBO.setPageNo(subjectInfoDTO.getPageNo());
            subjectInfoBO.setPageSize(subjectInfoDTO.getPageSize());

            //新增
            PageResult<SubjectInfoBO> boPageResult = subjectInfoDomainService.getSubjectPage(subjectInfoBO);


            //返回
            return Result.ok(boPageResult);
        } catch (Exception e) {
            log.error("SubjectController.getSubjectPage.error:{}", e.getMessage(), e);
            return Result.fail("查询题目列表失败");
        }

    }


    /**
     * 查询题目详情
     *
     **/
    @PostMapping("/querySubjectInfo")
    public Result<SubjectInfoDTO> querySubjectInfo(@RequestBody SubjectInfoDTO subjectInfoDTO) {
        try {
            //日志
            if (log.isInfoEnabled()) {
                log.info("SubjectController.querySubjectInfo.dto:{}", JSON.toJSONString(subjectInfoDTO));
            }

            // check
            Preconditions.checkNotNull(subjectInfoDTO.getId(), "题目id不能为空");

            //DTO转BO
            SubjectInfoBO subjectInfoBO = SubjectInfoDTOConverter.INSTANCE.convertDtoToInfoBO(subjectInfoDTO);

            // 查询
            SubjectInfoBO BoResult = subjectInfoDomainService.querySubjectInfo(subjectInfoBO);

            // BO转DTO
            SubjectInfoDTO infoDTO = SubjectInfoDTOConverter.INSTANCE.convertBoToDto(BoResult);
            log.info("infoDTO：{}", infoDTO);
            //返回
            return Result.ok(infoDTO);
        } catch (Exception e) {
            log.error("SubjectController.querySubjectInfo.error:{}", e.getMessage(), e);
            return Result.fail("查询题目详情失败");
        }

    }


}

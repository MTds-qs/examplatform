package com.leoforest.subject.application.controller;

import com.alibaba.fastjson.JSON;
import com.google.common.base.Preconditions;
import com.leoforest.subject.application.convert.SubjectLabelDTOConverter;
import com.leoforest.subject.application.dto.SubjectLabelDTO;
import com.leoforest.subject.common.entity.Result;
import com.leoforest.subject.domain.entity.SubjectLabelBO;
import com.leoforest.subject.domain.service.SubjectLabelDomainService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * 标签Controller
 *
 */

@RestController
@RequestMapping("/subject/label")
@Slf4j
public class SubjectLabelController {


    @Resource
    private SubjectLabelDomainService subjectLabelDomainService;

    /**
     * 新增标签
     *
     **/
    @PostMapping("/add")
    public Result<Boolean> add(@RequestBody SubjectLabelDTO subjectLabelDTO) {
        try {
            //日志
            if (log.isInfoEnabled()) {
                log.info("SubjectLabelController.add.dto:{}", JSON.toJSONString(subjectLabelDTO));
            }
            //判断
            Preconditions.checkArgument(!StringUtils.isBlank(subjectLabelDTO.getLabelName()), "标签名称不能为空");
            //LabelDTO转LabelBO
            SubjectLabelBO subjectLabelBO = SubjectLabelDTOConverter.INSTANCE.convertLabelDtoToLabelBO(subjectLabelDTO);
            //查询
            Boolean result = subjectLabelDomainService.add(subjectLabelBO);
            ///返回
            return Result.ok(result);
        } catch (Exception e) {
            log.error("SubjectLabelController.add.error:{}", e.getMessage(), e);
            return Result.fail("新增标签失败");
        }
    }


    /**
     * 更新标签
     *
     **/
    @PostMapping("/update")
    public Result<Boolean> update(@RequestBody SubjectLabelDTO subjectLabelDTO) {
        try {

            //日志
            if (log.isInfoEnabled()) {
                log.info("SubjectLabelController.update.dto:{}", JSON.toJSONString(subjectLabelDTO));
            }
            //判断
            Preconditions.checkNotNull(subjectLabelDTO.getId(), "标签id不能为空");
            //DTO转BO
            SubjectLabelBO subjectLabelBO = SubjectLabelDTOConverter.INSTANCE.convertLabelDtoToLabelBO(subjectLabelDTO);

            //更新结果
            Boolean result = subjectLabelDomainService.update(subjectLabelBO);

            return Result.ok(result);
        } catch (Exception e) {
            log.error("SubjectLabelController.update.error:{}", e.getMessage(), e);
            return Result.fail("更新标签失败");
        }
    }


    /**
     * 删除标签
     *
     **/
    @PostMapping("/delete")
    public Result<Boolean> delete(@RequestBody SubjectLabelDTO subjectLabelDTO) {
        try {

            //日志
            if (log.isInfoEnabled()) {
                log.info("SubjectLabelController.delete.dto:{}", JSON.toJSONString(subjectLabelDTO));
            }

            //DTO转BO
            SubjectLabelBO subjectLabelBO = SubjectLabelDTOConverter.INSTANCE.convertLabelDtoToLabelBO(subjectLabelDTO);

            //删除结果
            Boolean result = subjectLabelDomainService.delete(subjectLabelBO);

            return Result.ok(result);
        } catch (Exception e) {
            log.error("SubjectLabelController.delete.error:{}", e.getMessage(), e);
            return Result.fail("删除标签失败");
        }
    }


    /**
     * 查询分类下标签
     **/
    @PostMapping("/queryLabelByCategory")
    public Result<List<SubjectLabelDTO>> queryLabelByCategory(@RequestBody SubjectLabelDTO subjectLabelDTO) {
        try {

            //日志
            if (log.isInfoEnabled()) {
                log.info("SubjectLabelController.queryLabelByCategory.dto:{}", JSON.toJSONString(subjectLabelDTO));
            }

            //判断
            Preconditions.checkNotNull(subjectLabelDTO.getCategoryId(), "分类id不能为空");

            //DTO转BO
            SubjectLabelBO subjectLabelBO = SubjectLabelDTOConverter.INSTANCE.convertLabelDtoToLabelBO(subjectLabelDTO);

            log.info("subjectLabelBO:{}", JSON.toJSONString(subjectLabelBO));

            //查询结果
            List<SubjectLabelBO> subjectLabelBOList = subjectLabelDomainService.queryLabelByCategory(subjectLabelBO);

            log.info("subjectLabelBOList:{}", subjectLabelBOList);

            //BOList转DTOList
            List<SubjectLabelDTO> subjectLabelDTOList = SubjectLabelDTOConverter.INSTANCE.convertBoListToDtoList(subjectLabelBOList);

            log.info("subjectLabelDTOList:{}", subjectLabelDTOList);

            return Result.ok(subjectLabelDTOList);
        } catch (Exception e) {
            log.error("SubjectLabelController.queryLabelByCategory.error:{}", e.getMessage(), e);
            return Result.fail("查询分类下标签失败");
        }
    }
}

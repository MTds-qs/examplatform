package com.leoforest.subject.application.dto;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 题目分类DTO
 *
 * @author makejava
 * @since 2025-01-01 14:25:02
 */
@Data
public class SubjectCategoryDTO implements Serializable {
    /**
     * 主键
     */
    private Long id;
    /**
     * 分类名称
     */
    private String categoryName;
    /**
     * 分类类型
     */
    private Integer categoryType;
    /**
     * 图标连接
     */
    private String imageUrl;
    /**
     * 父级id
     */
    private Long parentId;
    /**
     * 数量
     */
    private Integer count;
    /**
     * 标签bo数量
     */
    private List<SubjectLabelDTO> labelDTOList;

    public List<SubjectLabelDTO> getLabelDTOList() {
        return labelDTOList;
    }

    public void setLabelDTOList(List<SubjectLabelDTO> labelDTOList) {
        this.labelDTOList = labelDTOList;
    }

    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public void setCategoryType(Integer categoryType) {
        this.categoryType = categoryType;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public void setParentId(Long parentId) {
        this.parentId = parentId;
    }

    public Long getId() {
        return id;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public Integer getCategoryType() {
        return categoryType;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public Long getParentId() {
        return parentId;
    }
}


package com.leoforest.practice.server.entity.dto;

import lombok.Data;

import java.util.List;

@Data
public class CategoryDTO {

    private List<Integer> subjectTypeList;

    private Integer categoryType;

    private Long parentId;

}

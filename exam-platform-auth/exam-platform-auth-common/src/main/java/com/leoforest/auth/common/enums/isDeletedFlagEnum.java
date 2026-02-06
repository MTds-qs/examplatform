package com.leoforest.auth.common.enums;

import lombok.Getter;

/**
 * 删除状态枚举
 *
 **/
@Getter
public enum isDeletedFlagEnum {

    DELETE(1, "已删除"),

    UN_DELETE(0, "未删除");

    public int code;

    public String desc;

    isDeletedFlagEnum(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static isDeletedFlagEnum getByCode(int codeval) {
        for (isDeletedFlagEnum isDeletedFlagEnum : isDeletedFlagEnum.values()) {
            if (isDeletedFlagEnum.code == codeval)
                return isDeletedFlagEnum;
        }
        return null;
    }

}

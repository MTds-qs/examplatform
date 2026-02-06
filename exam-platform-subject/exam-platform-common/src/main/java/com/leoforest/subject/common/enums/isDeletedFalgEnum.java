package com.leoforest.subject.common.enums;

import lombok.Getter;

/**
 * 删除状态枚举
 *
 **/
@Getter
public enum isDeletedFalgEnum {

    DELETE(1, "已删除"),

    UN_DELETE(0, "未删除");

    public int code;

    public String desc;

    isDeletedFalgEnum(int code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static isDeletedFalgEnum getByCode(int codeval) {
        for (isDeletedFalgEnum isDeletedFalgEnum : isDeletedFalgEnum.values()) {
            if (isDeletedFalgEnum.code == codeval)
                return isDeletedFalgEnum;
        }
        return null;
    }

}

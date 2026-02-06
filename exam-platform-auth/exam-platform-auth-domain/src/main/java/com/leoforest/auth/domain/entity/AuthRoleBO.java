package com.leoforest.auth.domain.entity;

import lombok.Data;

import java.io.Serializable;

/**
 * (AuthRole)BO
 *
 */
@Data
public class AuthRoleBO implements Serializable {
    private static final long serialVersionUID = 193262417268720887L;

    private Long id;
    /**
     * 角色名称
     */
    private String roleName;
    /**
     * 角色唯一标识
     */
    private String roleKey;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRoleName() {
        return roleName;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }

    public String getRoleKey() {
        return roleKey;
    }

    public void setRoleKey(String roleKey) {
        this.roleKey = roleKey;
    }
}


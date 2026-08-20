package com.rc.rcpicturebackend.manager.auth.model;

import lombok.Data;

import java.util.List;

@Data
public class SpaceUserAuthConfig{

    /**
     * 权限列表
     */
    private List<SpaceUserPermission> permissions;

    /**
     * 角色列表
     */
    private List<SpaceUserRole> roles;

}

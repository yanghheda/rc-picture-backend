package com.rc.rcpicturebackend.manager.auth.model;

import lombok.Data;

@Data
public class SpaceUserPermission{

    /**
     * 权限键
     */
    private String key;

    /**
     * 权限名称
     */
    private String name;

    /**
     * 权限描述
     */
    private String description;


}

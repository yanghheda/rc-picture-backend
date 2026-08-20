package com.rc.rcpicturebackend.model.dto.spaceuser;

import lombok.Data;

@Data
public class SpaceUserAddRequest {

    /**
     * 空间 ID
     */
    private Long spaceId;

    /**
     * 用户 ID
     */
    private Long userId;

    /**
     * 空间角色：viewer/editor/admin
     */
    private String spaceRole;

}

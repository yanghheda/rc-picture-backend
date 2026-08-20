package com.rc.rcpicturebackend.model.dto.spaceuser;

import lombok.Data;

@Data
public class SpaceUserQueryRequest {

    /**
     * ID
     */
    private Long id;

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

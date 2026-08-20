package com.rc.rcpicturebackend.model.dto.spaceuser;

import lombok.Data;

@Data
public class SpaceUserEditRequest {

    /**
     * id
     */
    private Long id;

    /**
     * 空间角色：viewer/editor/admin
     */
    private String spaceRole;

}

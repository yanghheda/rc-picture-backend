package com.rc.rcpicturebackend.model.dto.space;

import lombok.Data;


@Data
public class SpaceEditRequest {

    /**
     * 空间 id
     */
    private Long id;

    /**
     * 空间名称
     */
    private String spaceName;

}

package com.rc.rcpicturebackend.model.dto.analyze;

import lombok.Data;

@Data
public class SpaceAnalyzeRequest {

    /**
     * 空间 ID
     */
    private Long spaceId;

    /**
     * 是否查询公共图库
     */
    private boolean queryPublic;

    /**
     * 全空间分析
     */
    private boolean queryAll;

}

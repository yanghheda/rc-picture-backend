package com.rc.rcpicturebackend.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.rc.rcpicturebackend.model.dto.space.SpaceAddRequest;
import com.rc.rcpicturebackend.model.dto.space.SpaceQueryRequest;
import com.rc.rcpicturebackend.model.entity.Picture;
import com.rc.rcpicturebackend.model.entity.Space;
import com.baomidou.mybatisplus.extension.service.IService;
import com.rc.rcpicturebackend.model.vo.SpaceVO;
import com.rc.rcpicturebackend.model.vo.UserVO;

/**
* @author ruicheng
* @description 针对表【space(空间表)】的数据库操作Service
* @createDate 2026-08-14 17:27:54
*/
public interface SpaceService extends IService<Space> {


    long addSpace(SpaceAddRequest spaceAddRequest, UserVO loginUser);

    void validSpace(Space space, boolean add);

    void fillSpaceBySpaceLevel(Space space);

    QueryWrapper<Space> getQueryWrapper(SpaceQueryRequest spaceQueryRequest);

    Page<SpaceVO> getSpaceVOPage(Page<Space> spacePage);

    void checkSpaceAuth(UserVO loginUser, Space space);

    SpaceVO toVO(Space space);
}

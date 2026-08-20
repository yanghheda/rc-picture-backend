package com.rc.rcpicturebackend.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.rc.rcpicturebackend.model.dto.analyze.*;
import com.rc.rcpicturebackend.model.dto.space.SpaceAddRequest;
import com.rc.rcpicturebackend.model.dto.space.SpaceQueryRequest;
import com.rc.rcpicturebackend.model.entity.Space;
import com.rc.rcpicturebackend.model.vo.SpaceVO;
import com.rc.rcpicturebackend.model.vo.UserVO;

import java.util.List;

/**
* @author ruicheng
* @description 针对表【space(空间表)】的数据库操作Service
* @createDate 2026-08-14 17:27:54
*/
public interface SpaceAnalyzeService extends IService<Space> {


    SpaceUsageAnalyzeResponse getSpaceUsageAnalyze(SpaceUsageAnalyzeRequest spaceUsageAnalyzeRequest, UserVO loginUser);

    List<SpaceCategoryAnalyzeResponse> getSpaceCategoryAnalyze(SpaceCategoryAnalyzeRequest spaceCategoryAnalyzeRequest, UserVO loginUser);

    List<SpaceTagAnalyzeResponse> getSpaceTagAnalyze(SpaceTagAnalyzeRequest spaceTagAnalyzeRequest, UserVO loginUser);

    List<SpaceSizeAnalyzeResponse> getSpaceSizeAnalyze(SpaceSizeAnalyzeRequest spaceSizeAnalyzeRequest, UserVO loginUser);

    List<SpaceUserAnalyzeResponse> getSpaceUserAnalyze(SpaceUserAnalyzeRequest spaceUserAnalyzeRequest, UserVO loginUser);

    List<Space> getSpaceRankAnalyze(SpaceRankAnalyzeRequest spaceRankAnalyzeRequest, UserVO loginUser);
}

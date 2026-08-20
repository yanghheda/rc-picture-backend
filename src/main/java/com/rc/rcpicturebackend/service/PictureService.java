package com.rc.rcpicturebackend.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.rc.rcpicturebackend.model.dto.picture.*;
import com.rc.rcpicturebackend.model.entity.Picture;
import com.baomidou.mybatisplus.extension.service.IService;
import com.rc.rcpicturebackend.model.entity.User;
import com.rc.rcpicturebackend.model.vo.PictureVO;
import com.rc.rcpicturebackend.model.vo.UserVO;
import org.springframework.scheduling.annotation.Async;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

/**
* @author ruicheng
* @description 针对表【picture(图片表)】的数据库操作Service
* @createDate 2026-07-31 14:12:04
*/
public interface PictureService extends IService<Picture> {
    /**
     * 上传图片
     *
     * @param inputSource
     * @param pictureUploadRequest
     * @param loginUser
     * @return
     */
    PictureVO uploadPicture(Object inputSource, PictureUploadRequest pictureUploadRequest, UserVO loginUser);

    QueryWrapper<Picture> getQueryWrapper(PictureQueryRequest pictureQueryRequest);

    PictureVO getPictureVO(Picture picture);

    Page<PictureVO> getPictureVOPage(Page<Picture> picturePage);

    void validPicture(Picture picture);

    /**
     * 图片审核
     *
     * @param pictureReviewRequest
     * @param loginUser
     */
    void doPictureReview(PictureReviewRequest pictureReviewRequest, UserVO loginUser);

    void fillReviewParams(Picture picture, UserVO loginUser);

    /**
     * 批量抓取和创建图片
     *
     * @param pictureUploadByBatchRequest
     * @param loginUser
     * @return 成功创建的图片数
     */
    Integer uploadPictureByBatch(
            PictureUploadByBatchRequest pictureUploadByBatchRequest,
            UserVO loginUser
    );

    @Async
    void clearPictureFile(Picture oldPicture);

    void checkPictureAuth(UserVO loginUser, Picture picture);

    boolean deletePicture(long pictureId, UserVO loginUser);

    boolean editPicture(PictureEditRequest pictureEditRequest, UserVO loginUser);

    @Transactional(rollbackFor = Exception.class)
    void editPictureByBatch(PictureEditByBatchRequest pictureEditByBatchRequest, UserVO loginUser);
}

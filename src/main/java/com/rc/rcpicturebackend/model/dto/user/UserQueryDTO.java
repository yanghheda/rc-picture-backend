package com.rc.rcpicturebackend.model.dto.user;

import lombok.Data;

/**
 * 用户查询请求
 */
@Data
public class UserQueryDTO {

    private String username;
    private String email;
    private String phone;
    private String role;
    private Integer status;
}

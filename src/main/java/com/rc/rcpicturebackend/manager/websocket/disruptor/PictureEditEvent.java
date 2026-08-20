package com.rc.rcpicturebackend.manager.websocket.disruptor;

import com.rc.rcpicturebackend.manager.websocket.model.PictureEditRequestMessage;
import com.rc.rcpicturebackend.model.entity.User;
import com.rc.rcpicturebackend.model.vo.UserVO;
import lombok.Data;
import org.springframework.web.socket.WebSocketSession;

@Data
public class PictureEditEvent {

    /**
     * 消息
     */
    private PictureEditRequestMessage pictureEditRequestMessage;

    /**
     * 当前用户的 session
     */
    private WebSocketSession session;
    
    /**
     * 当前用户
     */
    private UserVO user;

    /**
     * 图片 id
     */
    private Long pictureId;

}

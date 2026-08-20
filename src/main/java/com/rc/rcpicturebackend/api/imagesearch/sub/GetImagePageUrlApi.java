package com.rc.rcpicturebackend.api.imagesearch.sub;

import cn.hutool.core.util.URLUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.hutool.http.HttpStatus;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONUtil;
import com.rc.rcpicturebackend.common.BusinessException;
import com.rc.rcpicturebackend.common.ErrorCode;
import lombok.extern.slf4j.Slf4j;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

@Slf4j
public class GetImagePageUrlApi {

    /**
     * 获取图片页面地址
     *
     * @param imageUrl
     * @return
     */
    public static String getImagePageUrl(String imageUrl) {

        // 1. 准备请求参数
        Map<String, Object> formData = new HashMap<>();
        formData.put("image", imageUrl);
        formData.put("tn", "pc");
        formData.put("from", "pc");
        formData.put("image_source", "PC_UPLOAD_IMAGE_MOVE");
        // 获取当前时间戳
        long uptime = System.currentTimeMillis();
        // 请求地址
        String url = "https://graph.baidu.com/upload?uptime=" + uptime;

        try {
            // 2. 发送 POST 请求到百度接口
            HttpResponse response = HttpRequest.post(url)
                    .header("Acs-Token", "1786770969069_1786786834503_zzN7MNevntDuiNLFVILIYTsvBqGoGkc/cHKx5hKDO4REROTsPvSNm/vInRGiuroQfCmK1Uv4pJDyu88sQTiBKaNJX4uHlt6iJp2YkRNmVwZIhCr40v/Bnc7D8BoepeHMo8ZuPmqG5Wpf/4Ap7EK4Xoju6iK6EtoxsZqfjzgttAhnj0ZFkaUw18Hk7+UtJYharrE5cWClW/uhrOGEY6EFxpp6iNfeztkrgnBwtllrISNtN3cqXrVe0fvDtYQFQFlj5Si1mUAKBPRYY2HFK7cIWYsGMQFGnAEvlnEr6bu52yhtd+HG8wTgyL9v6boFXfG4SPNluIpT/icaSW0e6jHWb7V46D7RaJQH9UGu4NfTT1woJ2S3E/4Mslm97jFh6x5HzDUfFq06U65qIvjfl2c6oQkN2Qkkqz/KLpXr2cEVH9/ckIua9n1a42AgXNKf+jOMQLFZooyIvrHYBnIeBjfSIJqh+/A7jkMg6ivVv9d7UOk=")
                    .form(formData)
                    .timeout(5000)
                    .execute();
            // 判断响应状态
            if (HttpStatus.HTTP_OK != response.getStatus()) {
                throw new BusinessException(ErrorCode.OPERATION_ERROR, "接口调用失败");
            }
            // 解析响应
            String responseBody = response.body();
            Map<String, Object> result = JSONUtil.toBean(responseBody, Map.class);
            log.info(result.toString());

            // 3. 处理响应结果
            if (result == null || !Integer.valueOf(0).equals(result.get("status"))) {
                throw new BusinessException(ErrorCode.OPERATION_ERROR, "接口调用失败");
            }
            Map<String, Object> data = (Map<String, Object>) result.get("data");
            String rawUrl = (String) data.get("url");
            // 对 URL 进行解码
            String searchResultUrl = URLUtil.decode(rawUrl, StandardCharsets.UTF_8);
            // 如果 URL 为空
            if (searchResultUrl == null) {
                throw new BusinessException(ErrorCode.OPERATION_ERROR, "未返回有效结果");
            }
            return searchResultUrl;
        } catch (Exception e) {
            log.error("搜索失败", e);
            throw new BusinessException(ErrorCode.OPERATION_ERROR, "搜索失败");
        }
    }

    public static void main(String[] args) {
        // 测试以图搜图功能
        String imageUrl = "https://www.codefather.cn/logo.png";
        String result = getImagePageUrl(imageUrl);
        System.out.println("搜索成功，结果 URL：" + result);
    }
}

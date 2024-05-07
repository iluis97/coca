package cn.luis.coca.dto.response;

import cn.luis.coca.base.enums.code.ResponseCodeDescEnumAble;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

import java.io.Serializable;

/**
 * 前端返回值
 *
 * @author luis
 * @since 1.0
 * created 2022/2/17 8:59
 */
@Getter
@ToString
public class ApiResponse<T> implements Serializable {

    private static final long serialVersionUID = 5508412906173429839L;

    /**
     * 是否请求成功
     */
    private final boolean success;

    /**
     * 消息类型
     */
    private final String messageType;

    /**
     * 消息code
     */
    private final String code;

    /**
     * 消息详情
     */
    private final String desc;

    /**
     * 返回前端的数据
     */
    private final T data;

    @Getter
    @AllArgsConstructor
    private enum MessageTypeEnum {
        /**
         * 绿色
         */
        SUCCESS("success"),
        /**
         * 黄色
         */
        WARN("warn"),
        /**
         * 灰色
         */
        MESSAGE("message"),
        /**
         * 红色
         */
        ERROR("error");

        private final String type;
    }

    private ApiResponse(boolean success, MessageTypeEnum messageTypeEnum, ResponseCodeDescEnumAble responseCodeDesc, T data) {
        this.success = success;
        this.messageType = messageTypeEnum.getType();
        this.code = responseCodeDesc.getCode();
        this.desc = responseCodeDesc.getDesc();
        this.data = data;
    }

    private ApiResponse(boolean success, MessageTypeEnum messageTypeEnum, String code, String desc, T data) {
        this.success = success;
        this.messageType = messageTypeEnum.getType();
        this.code = code;
        this.desc = desc;
        this.data = data;
    }

    public static <T> ApiResponse<T> success() {
        return new ApiResponse<>(true, MessageTypeEnum.SUCCESS, ResponseCodeDescEnumAble.respOk(), null);
    }

    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>(true, MessageTypeEnum.SUCCESS, ResponseCodeDescEnumAble.respOk(), data);
    }

    public static <T> ApiResponse<T> success(T data, String message) {
        return new ApiResponse<>(true, MessageTypeEnum.SUCCESS, ResponseCodeDescEnumAble.OK, message, data);
    }

    public static <T> ApiResponse<T> successMessage(String message) {
        return new ApiResponse<>(true, MessageTypeEnum.SUCCESS, ResponseCodeDescEnumAble.OK, message, null);
    }

    public static <T> ApiResponse<T> warn(T data, String errorMessage) {
        return new ApiResponse<>(true, MessageTypeEnum.WARN, ResponseCodeDescEnumAble.OK, errorMessage, data);
    }

    public static <T> ApiResponse<T> warn(String errorMessage) {
        return new ApiResponse<>(true, MessageTypeEnum.WARN, ResponseCodeDescEnumAble.OK, errorMessage, null);
    }

    public static ApiResponse<Void> errorMessage(String errorMessage) {
        return new ApiResponse<>(false, MessageTypeEnum.ERROR, ResponseCodeDescEnumAble.FAIL, errorMessage, null);
    }

    public static ApiResponse<Void> errorMessage(ResponseCodeDescEnumAble responseCodeDesc) {
        return new ApiResponse<>(false, MessageTypeEnum.ERROR, responseCodeDesc, null);
    }

}
package cn.luis.coca.jackson.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum PayEnum {

    WECHAT("wei xin pay"),
    ALI("alibaba pay");

    private final String description;

}

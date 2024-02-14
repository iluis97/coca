package cn.luis.coca.jackson.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ChatEnum {

    WECHAT("wei xin chat"),
    ALI("alibaba chat");

    private final String description;

    @Override
    public String toString() {
        return "ChatEnum{" +
                "description='" + description + '\'' +
                '}';
    }
}

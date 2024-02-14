package cn.luis.coca.jackson.domain;

import cn.luis.coca.jackson.enums.ChatEnum;
import cn.luis.coca.jackson.enums.PayEnum;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@ToString
public class SuperMan {

    private String name;

    private ChatEnum chatEnum;

    private PayEnum payEnum;

    public SuperMan(String name, ChatEnum chatEnum, PayEnum payEnum) {
        this.name = name;
        this.chatEnum = chatEnum;
        this.payEnum = payEnum;
    }
}

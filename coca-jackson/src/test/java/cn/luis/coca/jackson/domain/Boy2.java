package cn.luis.coca.jackson.domain;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

/**
 * @author Luis
 * @version 1.0
 * @since 1.0
 */
@Getter
@ToString
@EqualsAndHashCode
public class Boy2 {

    private int age;

    private int studyNo;

    private Boy2() {
    }

    public Boy2(int age) {
        this.age = age;
    }

}

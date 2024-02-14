package cn.luis.coca.jackson.domain;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * @author Luis
 * @version 1.0
 * @since 1.0
 */
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class Boy {

    private int age;

    private int studyNo;

    private Boy() {
    }

    public Boy(int age) {
        this.age = age;
    }

}

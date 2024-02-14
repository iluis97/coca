package cn.luis.coca.jackson.domain;

import lombok.EqualsAndHashCode;
import lombok.Setter;
import lombok.ToString;

/**
 * @author Luis
 * @version 1.0
 * @since 1.0
 */
@Setter
@ToString
@EqualsAndHashCode
public class Boy1 {

    private int age;

    private int studyNo;

    private Boy1() {
    }

    public Boy1(int age) {
        this.age = age;
    }

}

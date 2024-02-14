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
public class Boy3 {

    private int age;

    private int studyNo;

    public Boy3(int age) {
        this.age = age;
    }

    public Boy3(int age, int studyNo) {
        this.age = age;
        this.studyNo = studyNo;
    }
}

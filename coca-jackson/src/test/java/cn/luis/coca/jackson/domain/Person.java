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
public class Person {

    private int age;

    private Person() {
    }

    public Person(int age) {
        this.age = age;
    }

}

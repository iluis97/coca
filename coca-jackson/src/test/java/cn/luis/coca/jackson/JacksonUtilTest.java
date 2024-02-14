package cn.luis.coca.jackson;

import cn.luis.coca.jackson.domain.Person;
import cn.luis.coca.jackson.util.JacksonUtils;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class JacksonUtilTest {

    @Test
    public void test() {
        Person person = new Person(12);

        String json = JacksonUtils.toJson(person);
        Person personFromJson = JacksonUtils.fromJson(json, Person.class);

        Assertions.assertEquals(person, personFromJson);
    }


}

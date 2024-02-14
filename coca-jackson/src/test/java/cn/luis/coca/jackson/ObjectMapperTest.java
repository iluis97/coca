package cn.luis.coca.jackson;

import cn.luis.coca.jackson.domain.*;
import cn.luis.coca.jackson.enums.ChatEnum;
import cn.luis.coca.jackson.enums.PayEnum;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.exc.MismatchedInputException;
import com.fasterxml.jackson.datatype.jdk8.Jdk8Module;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import com.fasterxml.jackson.module.paramnames.ParameterNamesModule;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class ObjectMapperTest {

    private static final String PATTERN = "YYYY-MM-DD HH:mm:ss";


    /**
     * 它提供了对Java8新类型的一些支持，如：Optional\Stream等
     *
     * @throws JsonProcessingException ex
     */
    @Test
    public void testDataTypeJDK8() throws JsonProcessingException {
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new Jdk8Module());

        System.out.println(objectMapper.writeValueAsString(Optional.of("aaa")));
        System.out.println(objectMapper.writeValueAsString(OptionalInt.of(6)));

        System.out.println(objectMapper.writeValueAsString(Stream.of("bbb")));
        System.out.println(objectMapper.writeValueAsString(IntStream.of(1, 2, 3, 4, 5)));

    }

    /**
     * 解决反序列化对象无默认构造函数时报错
     * <p>
     * <a href="https://blog.csdn.net/qq_41071876/article/details/114713234">csdn</a>
     * <p>
     * <a href="https://segmentfault.com/a/1190000041734426#">思否</a>
     *
     * @throws JsonProcessingException ex
     */
    @Test
    public void testParameterNamesModule() throws JsonProcessingException {
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new ParameterNamesModule());

        System.out.println(objectMapper.writeValueAsString(new Person(13)));


    }

    /**
     * 支持JDK8 LocalDateTime、LocalDate、 LocalTime
     *
     * @throws JsonProcessingException ex
     */
    @Test
    public void testDataTypeJsr301() throws JsonProcessingException {
        ObjectMapper objectMapper = new ObjectMapper();
        JavaTimeModule javaTimeModule = new JavaTimeModule();
        javaTimeModule.addSerializer(LocalDateTime.class, new LocalDateTimeSerializer(DateTimeFormatter.ofPattern(PATTERN)));
        javaTimeModule.addDeserializer(LocalDateTime.class, new LocalDateTimeDeserializer(DateTimeFormatter.ofPattern(PATTERN)));
        objectMapper.registerModule(javaTimeModule);

        System.out.println(objectMapper.writeValueAsString(LocalDateTime.now()));


    }

    @Test
    public void testDateTimeFormatter() {
        System.out.println(DateTimeFormatter.ISO_LOCAL_DATE.format(LocalDateTime.now()));
        //System.out.println(DateTimeFormatter.ISO_OFFSET_DATE.format(LocalDateTime.now()));
        System.out.println(DateTimeFormatter.ISO_DATE.format(LocalDateTime.now()));
        System.out.println(DateTimeFormatter.ISO_LOCAL_TIME.format(LocalDateTime.now()));
        //System.out.println(DateTimeFormatter.ISO_OFFSET_TIME.format(LocalDateTime.now()));
        System.out.println(DateTimeFormatter.ISO_TIME.format(LocalDateTime.now()));
        System.out.println(DateTimeFormatter.ISO_LOCAL_DATE_TIME.format(LocalDateTime.now()));
        //System.out.println(DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(LocalDateTime.now()));
        //System.out.println(DateTimeFormatter.ISO_ZONED_DATE_TIME.format(LocalDateTime.now()));
        System.out.println(DateTimeFormatter.ISO_DATE_TIME.format(LocalDateTime.now()));
        System.out.println(DateTimeFormatter.ISO_ORDINAL_DATE.format(LocalDateTime.now()));
        System.out.println(DateTimeFormatter.ISO_WEEK_DATE.format(LocalDateTime.now()));
        //System.out.println(DateTimeFormatter.ISO_INSTANT.format(LocalDateTime.now()));
        System.out.println(DateTimeFormatter.BASIC_ISO_DATE.format(LocalDateTime.now()));
        //System.out.println(DateTimeFormatter.RFC_1123_DATE_TIME.format(LocalDateTime.now()));
    }


    /**
     * 1. 有getter、setter、默认构造函数、单参数构造函数
     * 2. 无getter 不行，需要添加配置才支持
     * 3. 无setter
     * 4. 无默认构造
     *
     * @throws JsonProcessingException ex
     */
    @Test
    public void testBeanNoGetter() throws JsonProcessingException {
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new ParameterNamesModule());
        objectMapper.disable(SerializationFeature.FAIL_ON_EMPTY_BEANS); // 如果序列化的Java对象中没有任何属性(或者属性无getter方法)，将不会抛出异常

        // serializer,没getter就是{}
        String s = objectMapper.writeValueAsString(new Boy1(14));
        System.out.println(s);

        Boy1 boy1 = objectMapper.readValue("{\"age\":14}", Boy1.class);
        System.out.println(boy1);
    }

    /**
     * 1. 有getter、setter、默认构造函数、单参数构造函数
     * 2. 无getter
     * 3. 无setter ok,没啥问题
     * 4. 无默认构造
     *
     * @throws JsonProcessingException ex
     */
    @Test
    public void testBeanNoSetter() throws JsonProcessingException {
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new ParameterNamesModule());

        String s = objectMapper.writeValueAsString(new Boy2(14));
        System.out.println(s);

        Boy2 boy2 = objectMapper.readValue("{\"age\":14}", Boy2.class);
        System.out.println(boy2);
    }


    /**
     * 1. 有getter、setter、默认构造函数、单参数构造函数
     * 2. 无getter
     * 3. 无setter
     * 4. 无默认构造 不行
     *
     * @throws JsonProcessingException ex
     */
    @Test
    public void testBeanNoDefaultConstructor() throws JsonProcessingException {
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new ParameterNamesModule());

        String s = objectMapper.writeValueAsString(new Boy3(14));
        System.out.println(s);

        // 反序列化的对象一定要有默认构造函数（private修饰都行）
        // 否则报错：com.fasterxml.jackson.databind.exc.MismatchedInputException: Cannot construct instance of `cn.luis.coca.jackson.domain.Boy` (although at least one Creator exists): cannot deserialize from Object value (no delegate- or property-based Creator)
        Assertions.assertThrows(MismatchedInputException.class, () -> {
            objectMapper.readValue("{\"age\":14}", Boy3.class);
        });
    }


    @Test
    public void testEnum() throws JsonProcessingException {
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.enable(SerializationFeature.WRITE_ENUMS_USING_TO_STRING);

        System.out.println(objectMapper.writeValueAsString(PayEnum.ALI));
        System.out.println(objectMapper.writeValueAsString(ChatEnum.ALI));
        String str = objectMapper.writeValueAsString(new SuperMan("z3", ChatEnum.WECHAT, PayEnum.ALI));

        objectMapper.enable(DeserializationFeature.READ_ENUMS_USING_TO_STRING);

        // error
        // System.out.println(objectMapper.readValue(PayEnum.ALI.toString(),PayEnum.class));
        SuperMan superMan = objectMapper.readValue(str, SuperMan.class);
        Assertions.assertEquals(ChatEnum.WECHAT, superMan.getChatEnum());
        Assertions.assertEquals(PayEnum.ALI, superMan.getPayEnum());

    }


}

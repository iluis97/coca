package cn.luis.coca.utils;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class GzipBase64UtilsTest {

    private static final String TIP = "你好，我是一只小小鸟！";

    @Test
    public void testEncode() {
        String encodeContext = GzipBase64Utils.encode(TIP);
        System.out.println(encodeContext);
        String context = GzipBase64Utils.decode(encodeContext);
        Assertions.assertEquals(TIP, context);
    }

}

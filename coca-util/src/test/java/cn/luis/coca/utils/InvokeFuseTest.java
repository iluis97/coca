package cn.luis.coca.utils;

import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.concurrent.Callable;

/**
 * @author luis
 */
@Slf4j
public class InvokeFuseTest {

    /**
     * mock ok
     */
    Callable<Integer> OK = () -> 1;

    /**
     * mock error
     */
    Callable<Integer> FAIL = () -> {
        throw new IllegalArgumentException("mock fail");
    };

    /**
     * test of func
     */
    @Test
    public void testOf() {
        Integer ansOk = InvokeFuse.of(OK, e -> 3)
                .log(log::info, "{}-{}", Thread.currentThread().getId(), Thread.currentThread().getName())
                .get();
        Assertions.assertEquals(1, ansOk);

        Integer ansFail = InvokeFuse.of(FAIL, e -> 3)
                .log(log::error, "{}-{}", "wtf", Thread.currentThread().getName())
                .get();
        Assertions.assertEquals(3, ansFail);

        Integer ansFailEx = InvokeFuse.of(FAIL, e -> 4)
                .logEx(log::error, "{}-{}", "wtf", Thread.currentThread().getName())
                .get();
        Assertions.assertEquals(4, ansFailEx);
    }

    /**
     * test of value func
     */
    @Test
    public void testOfValue() {
        Integer ansOk = InvokeFuse.ofValue(OK, 3)
                .log(log::info, "{}-{}", "wtf", Thread.currentThread().getName())
                .get();
        Assertions.assertEquals(1, ansOk);

        Integer ansFail = InvokeFuse.ofValue(FAIL, 3)
                .log(log::warn, "{}-{}", "wtf", Thread.currentThread().getName())
                .get();
        Assertions.assertEquals(3, ansFail);

        Integer ansFailEx = InvokeFuse.ofValue(FAIL, 4)
                .logEx(log::error, "{}-{}", "wtf", Thread.currentThread().getName())
                .get();
        Assertions.assertEquals(4, ansFailEx);
    }


}

package com.roamer.javase.demo.se;

import org.junit.Assert;
import org.junit.Test;

/**
 * @author roamer
 * @version v1.0
 * @date 2021/2/19 17:04
 */
public class JSETest {

    @Test
    public void variableParamsTest() {
        Assert.assertEquals(JSE.variableParams(new Integer[]{1, 3}).length, 2);
        Assert.assertEquals(JSE.variableParams((Object) new Integer[]{1, 3}).length, 1);
    }
}

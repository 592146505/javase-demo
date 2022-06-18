package com.roamer.javase.demo.se.util;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.JUnit4;


/**
 * @author roamer
 * @version v1.0
 * @date 2021/2/22 18:09
 */
@RunWith(JUnit4.class)
public class HashMapTest {

    HashMap<Integer, String> map;

    @Before
    public void setUp() {
        map = new HashMap<>(4, 4);
    }

    @Test
    public void putTest() {
        for (int i = 0; i < 17; i++) {
            map.put(i, String.valueOf(i * 16));
        }
    }

    @Test
    public void tableSizeFor() {
        int cap = map.tableSizeFor(8);
        Assert.assertEquals(8, cap);
    }
}
package com.roamer.javase.demo.algorithm;

import com.roamer.javase.demo.algorithm.QueryMinNumber;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author roamer
 * @version v1.0
 * @date 2019/9/21 18:01
 */
class QueryMinNumberTest {

    @Test
    void booleanFilter() {
        int[] resultArray = QueryMinNumber.booleanFilter(
                new int[]{8, 3, 1, 7, 9}, 3);
        assertArrayEquals(new int[]{1, 3, 7}, resultArray);
    }
}
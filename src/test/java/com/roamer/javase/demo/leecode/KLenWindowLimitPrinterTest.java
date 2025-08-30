package com.roamer.javase.demo.leecode;

import org.junit.Assert;
import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class KLenWindowLimitPrinterTest {

    @Test
    public void testPrint() {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
        int[] arr = new int[]{1, 3, -1, -3, 5, 3, 6, 7};
        int[][] expect = new int[][]{
                new int[]{-1, 3},
                new int[]{-3, 3},
                new int[]{-3, 5},
                new int[]{-3, 5},
                new int[]{3, 6},
                new int[]{3, 7},
        };
        int[][] actual = new KLenWindowLimitPrinter().print(arr, 3);
        Assert.assertArrayEquals(expect, actual);
    }
}
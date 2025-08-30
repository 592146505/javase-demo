package com.roamer.javase.demo.culture;

import org.junit.Assert;
import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;


public class Sort1Test {


    @Test
    public void bubbleSort() {
        int[] arr = buildActualArr();
        int[] expectedArr = buildAscExpectArr();
        Sort1 sort = new Sort1.BubbleSort();
        sort.sort(arr);
        Assert.assertArrayEquals(expectedArr, arr);


        arr = buildActualArr();
        expectedArr = buildDescExpectArr();
        sort.reverseSort(arr);
        Assert.assertArrayEquals(expectedArr, arr);
    }

    @Test
    public void heapSort() {
        int[] arr = buildActualArr();
        int[] expectedArr = buildAscExpectArr();
        Sort1 sort = new Sort1.HeapSort();
        sort.sort(arr);
        Assert.assertArrayEquals(expectedArr, arr);


        arr = buildActualArr();
        expectedArr = buildDescExpectArr();
        sort.reverseSort(arr);
        Assert.assertArrayEquals(expectedArr, arr);

    }

    @Test
    public void insertionSort() {
        int[] arr = buildActualArr();
        int[] expectedArr = buildAscExpectArr();
        Sort1 sort = new Sort1.InsertionSort();
        sort.sort(arr);
        Assert.assertArrayEquals(expectedArr, arr);


        arr = buildActualArr();
        expectedArr = buildDescExpectArr();
        sort.reverseSort(arr);
        Assert.assertArrayEquals(expectedArr, arr);
    }

    @Test
    public void shellSort() {
        int[] arr = buildActualArr();
        int[] expectedArr = buildAscExpectArr();
        Sort1 sort = new Sort1.ShellSort();
        sort.sort(arr);
        Assert.assertArrayEquals(expectedArr, arr);


        arr = buildActualArr();
        expectedArr = buildDescExpectArr();
        sort.reverseSort(arr);
        Assert.assertArrayEquals(expectedArr, arr);
    }

    //
    @Test
    public void quickSort() {
        int[] arr = buildActualArr();
        int[] expectedArr = buildAscExpectArr();
        Sort1 sort = new Sort1.QuickSort();
        sort.sort(arr);
        Assert.assertArrayEquals(expectedArr, arr);


        arr = buildActualArr();
        expectedArr = buildDescExpectArr();
        sort.reverseSort(arr);
        Assert.assertArrayEquals(expectedArr, arr);
    }


    @Test
    public void testPrint() {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
        int[] arr = new int[]{1, 3, -1, -3, 5, 3, 6, 7};
        new Sort1.PrintKLengthWindows().print(arr, 3);
        Assert.assertEquals("min = -1, max=3 \n" +
                "min = -3, max=3 \n" +
                "min = -3, max=5 \n" +
                "min = -3, max=5 \n" +
                "min = 3, max=6 \n",out.toString());
    }

    private static int[] buildActualArr() {
        return new int[]{4, 2, 100, 5, 6, 1, -1};
    }

    private static int[] buildAscExpectArr() {
        return new int[]{-1, 1, 2, 4, 5, 6, 100};
    }

    private static int[] buildDescExpectArr() {
        return new int[]{100, 6, 5, 4, 2, 1, -1};
    }

}
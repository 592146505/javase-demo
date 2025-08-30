package com.roamer.javase.demo.culture;

import org.junit.Assert;
import org.junit.Test;


public class SortTest {


    @Test
    public void heapSort() {
        int[] arr = buildActualArr();
        int[] expectedArr = buildAscExpectArr();
        Sort sort = new Sort.HeapSort();
        sort.sort(arr);
        Assert.assertArrayEquals(expectedArr, arr);


        arr = buildActualArr();
        expectedArr = buildDescExpectArr();
        sort.reverseSort(arr);
        Assert.assertArrayEquals(expectedArr, arr);

    }

    @Test
    public void bubbleSort() {
        int[] arr = buildActualArr();
        int[] expectedArr = buildAscExpectArr();
        Sort sort = new Sort.BubbleSort();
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
        Sort sort = new Sort.InsertionSort();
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
        Sort sort = new Sort.ShellSort();
        sort.sort(arr);
        Assert.assertArrayEquals(expectedArr, arr);


        arr = buildActualArr();
        expectedArr = buildDescExpectArr();
        sort.reverseSort(arr);
        Assert.assertArrayEquals(expectedArr, arr);
    }

    @Test
    public void quickSort() {
        int[] arr = buildActualArr();
        int[] expectedArr = buildAscExpectArr();
        Sort sort = new Sort.QuickSort();
        sort.sort(arr);
        Assert.assertArrayEquals(expectedArr, arr);


        arr = buildActualArr();
        expectedArr = buildDescExpectArr();
        sort.reverseSort(arr);
        Assert.assertArrayEquals(expectedArr, arr);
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
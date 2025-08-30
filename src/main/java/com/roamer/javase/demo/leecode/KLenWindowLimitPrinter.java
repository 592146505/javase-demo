package com.roamer.javase.demo.leecode;

/**
 * KLengthLimitPrinter
 *
 * @author roamer
 * @since 2025-08-30
 */
public class KLenWindowLimitPrinter {

    /**
     * 给定长度为n的数组，要求打印长度为k(n<=k)的子数组中的最大值最小值
     *
     * @param arr
     */
    public int[][] print(int[] arr, int k) {
        if (arr.length < k) {
            return new int[0][];
        }
        int size = arr.length - k + 1;
        int[][] windows = new int[size][2];
        for (int i = 0; i <= arr.length - k; i++) {
            int min = arr[i];
            int max = arr[i];
            for (int j = 0; j < k; j++) {
                if (arr[i + j] < min) {
                    min = arr[i + j];
                }
                if (arr[i + j] > max) {
                    max = arr[i + j];
                }
            }
            windows[i] = new int[]{min, max};
        }
        return windows;
    }
}

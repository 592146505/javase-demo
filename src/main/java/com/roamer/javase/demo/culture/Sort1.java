package com.roamer.javase.demo.culture;

/**
 * Sort1
 *
 * @author roamer
 * @since 2025-08-18
 */
public interface Sort1 {

    void sort(int[] arr);


    void reverseSort(int[] arr);

    static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    static boolean valid(int[] arr) {
        return arr != null && arr.length > 1;
    }


    class BubbleSort implements Sort1 {

        @Override
        public void sort(int[] arr) {
            for (int i = 0; i < arr.length - 1; i++) {
                for (int j = 0; j < arr.length - 1 - i; j++) {
                    if (arr[j] > arr[j + 1]) {
                        int temp = arr[j];
                        arr[j] = arr[j + 1];
                        arr[j + 1] = temp;
                    }
                }
            }
        }

        @Override
        public void reverseSort(int[] arr) {
            for (int i = 0; i < arr.length - 1; i++) {
                for (int j = 0; j < arr.length - 1 - i; j++) {
                    if (arr[j] < arr[j + 1]) {
                        int temp = arr[j];
                        arr[j] = arr[j + 1];
                        arr[j + 1] = temp;
                    }
                }
            }
        }
    }


    class HeapSort implements Sort1 {
        @Override
        public void sort(int[] arr) {
            // 堆 arr[i] 子节点为 arr[2i+1] 和 arr[2i+2]
            // 先从最后一个非叶子节点(arr.len/2-1)开始构建大顶堆
            for (int i = arr.length / 2 - 1; i >= 0; i--) {
                adjustUpHeap(arr, i, arr.length);
            }

            for (int i = arr.length - 1; i > 0; i--) {
                // 交换堆顶的到末尾
                int temp = arr[0];
                arr[0] = arr[i];
                arr[i] = temp;

                // 再次构建大顶堆
                adjustUpHeap(arr, 0, i);
            }
        }

        private void adjustUpHeap(int[] arr, int i, int length) {
            int temp = arr[i];
            // 大顶堆 arr[i] >= arr[2i+1] && arr[i] >= arr[2i+2]
            for (int j = 2 * i + 1; j < length; j = 2 * j + 1) {
                // 先对比左右子节点
                if (j + 1 < length && arr[j] < arr[j + 1]) {
                    j++;
                }
                if (temp < arr[j]) {
                    // 调换位置
                    arr[i] = arr[j];
                    // 记录
                    i = j;
                } else {
                    break;
                }
            }
            arr[i] = temp;
        }

        @Override
        public void reverseSort(int[] arr) {
            // 从最后一个非叶子节点(arr.len/2-1) 构建小顶堆
            for (int i = arr.length / 2 - 1; i >= 0; i--) {
                adjustDownHeap(arr, i, arr.length);
            }

            // 交换堆顶的元素到末尾
            for (int i = arr.length - 1; i > 0; i--) {
                int temp = arr[0];
                arr[0] = arr[i];
                arr[i] = temp;

                // 再次构建
                adjustDownHeap(arr, 0, i);
            }
        }

        private void adjustDownHeap(int[] arr, int i, int length) {
            int temp = arr[i];
            // arr[i] >= arr[2i+1] && arr[i] >= arr[2i+2]
            for (int j = i * 2 + 1; j < length; j = j * 2 + 1) {
                // 左右子节点先对比
                if (j + 1 < length && arr[j] > arr[j + 1]) {
                    j++;
                }
                if (temp > arr[j]) {
                    // 交换位置
                    arr[i] = arr[j];
                    i = j;
                } else {
                    break;
                }
            }
            arr[i] = temp;
        }
    }

    class InsertionSort implements Sort1 {

        @Override
        public void sort(int[] arr) {
            // 从第2个元素开始对比
            for (int i = 1; i < arr.length; i++) {
                for (int j = i; j > 0; j--) {
                    if (arr[j] < arr[j - 1]) {
                        int temp = arr[j];
                        arr[j] = arr[j - 1];
                        arr[j - 1] = temp;
                    } else {
                        break;
                    }
                }
            }
        }

        @Override
        public void reverseSort(int[] arr) {

            for (int i = 1; i < arr.length; i++) {
                for (int j = i; j > 0 && arr[j] > arr[j - 1]; j--) {
                    int temp = arr[j];
                    arr[j] = arr[j - 1];
                    arr[j - 1] = temp;
                }
            }
        }
    }

    class ShellSort implements Sort1 {

        @Override
        public void sort(int[] arr) {
            // 间距{len/2,(len/2)/2...1}
            for (int gap = arr.length / 2; gap > 0; gap = gap / 2) {
                for (int i = gap; i < arr.length; i++) {
                    for (int j = i; j >= gap && arr[j] < arr[j - gap]; j = j - gap) {
                        int temp = arr[j];
                        arr[j] = arr[j - gap];
                        arr[j - gap] = temp;
                    }
                }
            }
        }

        @Override
        public void reverseSort(int[] arr) {
            // 间距 = {len/2,(len/2)/2...1}
            for (int gap = arr.length / 2; gap > 0; gap = gap / 2) {
                for (int i = gap; i < arr.length; i++) {
                    for (int j = i; j >= gap && arr[j] > arr[j - gap]; j = j - gap) {
                        int temp = arr[j];
                        arr[j] = arr[j - gap];
                        arr[j - gap] = temp;
                    }
                }
            }
        }
    }

    class QuickSort implements Sort1 {

        @Override
        public void sort(int[] arr) {
            sort(arr, 0, arr.length - 1);
        }

        private void sort(int[] arr, int left, int right) {
            // 左右交汇，则结束
            if (left >= right) {
                return;
            }
            int i = left;
            int j = right;
            int key = arr[left];
            while (true) {
                // 从左往右找比key大的
                while (arr[i] <= key) {
                    i++;
                    if (i == right) {
                        break;
                    }
                }
                while (arr[j] >= key) {
                    j--;
                    if (j == left) {
                        break;
                    }
                }
                // 交汇了，则结束
                if (i >= j) {
                    break;
                }
                // 交换i,j
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }

            // 交换基准和交汇点的值
            arr[left] = arr[j];
            arr[j] = key;

            // 递归左
            sort(arr, left, j - 1);
            // 递归右
            sort(arr, j + 1, right);
        }

        @Override
        public void reverseSort(int[] arr) {
            reverseSort(arr, 0, arr.length - 1);
        }

        private void reverseSort(int[] arr, int left, int right) {
            if (left >= right) {
                return;
            }
            int i = left;
            int j = right;
            int key = arr[left];

            while (true) {
                // 从左往右找比key小的
                while (arr[i] >= key) {
                    i++;
                    if (i == right) {
                        break;
                    }
                }

                // 从右往左找比key大的
                while (arr[j] <= key) {
                    j--;
                    if (j == left) {
                        break;
                    }
                }

                // 交汇了
                if (i >= j) {
                    break;
                }

                // 交换i,j
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
            // 交换key和交叉点
            arr[left] = arr[j];
            arr[j] = key;

            // 递归左
            reverseSort(arr, left, j - 1);
            // 递归右
            reverseSort(arr, j + 1, right);
        }
    }

    class PrintKLengthWindows {
        void print(int[] arr, int k) {
            for (int i = 0; i < arr.length - k; i++) {
                int min = arr[i];
                int max = arr[i];
                for (int j = 0; j < k; j++) {
                    int temp = arr[i + j];
                    if (temp < min) {
                        min = temp;
                    } else if (temp > max) {
                        max = temp;
                    }
                }
                System.out.printf("min = %s, max=%s \n", min, max);
            }
        }
    }
}

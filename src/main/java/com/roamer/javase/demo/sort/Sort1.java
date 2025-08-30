package com.roamer.javase.demo.sort;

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

    /**
     * 冒泡排序
     */
    class BubbleSort implements Sort1 {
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


    /**
     * 插入排序
     */
    class InsertionSort implements Sort1 {
        public void sort(int[] arr) {
            // 和前一位进行对比
            for (int i = 1; i < arr.length; i++) {
                int j = i;
                int temp = arr[j];
                for (; j > 0 && temp < arr[j - 1]; j--) {
                    arr[j] = arr[j - 1];
                }
                arr[j] = temp;
            }
        }

        public void reverseSort(int[] arr) {
            for (int i = 1; i < arr.length; i++) {
                int j = i;
                int temp = arr[j];
                for (; j > 0 && temp > arr[j - 1]; j--) {
                    arr[j] = arr[j - 1];
                }
                arr[j] = temp;
            }
        }
    }

    /**
     * 希尔排序
     */
    class ShellSort implements Sort1 {

        @Override
        public void sort(int[] arr) {
            // 定义间隔，间隔为{len/2,(len/2)/2...1}的形式
            for (int gap = arr.length / 2; gap > 0; gap = gap / 2) {
                for (int i = gap; i < arr.length; i++) {
                    int j = i;
                    int temp = arr[j];
                    for (; j >= gap && temp < arr[j - gap]; j -= gap) {
                        arr[j] = arr[j - gap];
                    }
                    arr[j] = temp;
                }
            }
        }

        @Override
        public void reverseSort(int[] arr) {
            // 间隔{len/2,(len/2)/2...1}
            for (int gap = arr.length; gap > 0; gap = gap / 2) {
                for (int i = gap; i < arr.length; i++) {
                    int j = i;
                    int temp = arr[j];
                    for (; j >= gap && temp > arr[j - gap]; j -= gap) {
                        arr[j] = arr[j - gap];
                    }
                    arr[j] = temp;
                }
            }
        }
    }

    /**
     * 堆排序
     */
    class HeapSort implements Sort1 {
        public void sort(int[] arr) {
            // 从最后一个非叶子节点开始 arr.len/2-1构建大顶堆
            for (int i = arr.length / 2 - 1; i >= 0; i--) {
                adjustUpHeap(arr, i, arr.length);
            }

            // 交换堆顶的元素到末尾
            for (int i = arr.length - 1; i > 0; i--) {
                int temp = arr[0];
                arr[0] = arr[i];
                arr[i] = temp;

                // 重新头构建大顶堆
                adjustUpHeap(arr, 0, i);
            }

        }

        private void adjustUpHeap(int[] arr, int i, int len) {
            int temp = arr[i];
            // 大顶堆 arr[i] >= arr[2i+1] && arr[i] >= arr[2i+2]
            for (int j = 2 * i + 1; j < len; j = j * 2 + 1) {
                // 先对比左右子节点
                if (j + 1 < len && arr[j + 1] > arr[j]) {
                    j++;
                }
                // 对比
                if (arr[j] > temp) {
                    // 交换
                    arr[i] = arr[j];
                    i = j;
                } else {
                    break;
                }
            }
            // 交换
            arr[i] = temp;
        }

        public void reverseSort(int[] arr) {
            // 从最后一个非叶子{len/2-1}节点构建小顶堆
            for (int i = arr.length / 2 - 1; i >= 0; i--) {
                adjustDownHeap(arr, i, arr.length);
            }

            // 把堆顶的元素交换到末尾
            for (int i = arr.length - 1; i > 0; i--) {
                int temp = arr[0];
                arr[0] = arr[i];
                arr[i] = temp;

                // 从顶部构建小顶堆
                adjustDownHeap(arr, 0, i);
            }
        }

        private void adjustDownHeap(int[] arr, int i, int len) {
            int temp = arr[i];
            // 小顶堆  arr[i] <= arr[2i+1] && arr[i] <= arr[2i+2]
            for (int j = i * 2 + 1; j < len; j = j * 2 + 1) {
                // 先对比左右
                if (j + 1 < len && arr[j + 1] < arr[j]) {
                    j++;
                }
                if (arr[j] < temp) {
                    arr[i] = arr[j];
                    i = j;
                } else {
                    break;
                }
            }
            // 交换
            arr[i] = temp;
        }
    }

    class QuickSort implements Sort1 {
        public void sort(int[] arr) {
            sort(arr, 0, arr.length - 1);
        }

        private void sort(int[] arr, int left, int right) {
            // 左右交汇则结束
            if (left >= right) {
                return;
            }
            int i = left;
            int j = right;
            // 选择第一个元素作为基准
            int key = arr[left];

            while (true) {
                // 从左往右找比基准大的
                while (arr[i] <= key) {
                    i++;
                    if (i == right) {
                        break;
                    }
                }

                // 从右往左找比基准小的
                while (arr[j] >= key) {
                    j--;
                    if (j == left) {
                        break;
                    }
                }

                // 交叉了
                if (i >= j) {
                    break;
                }

                // 交换
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }

            // 交换基准和交叉点
            arr[left] = arr[j];
            arr[j] = key;

            // 递归左
            sort(arr, left, j - 1);
            // 递归右
            sort(arr, j + 1, right);
        }

        public void reverseSort(int[] arr) {
            reverseSort(arr, 0, arr.length - 1);
        }

        private void reverseSort(int[] arr, int left, int right) {
            if (left >= right) {
                return;
            }

            int key = arr[left];
            int i = left;
            int j = right;

            while (true) {
                // 从左往右找比基准小的
                while (arr[i] >= key) {
                    i++;
                    if (i == right) {
                        break;
                    }
                }
                // 从右往左找比基准大的
                while (arr[j] <= key) {
                    j--;
                    if (j == left) {
                        break;
                    }
                }

                // 交叉了
                if (i >= j) {
                    break;
                }
                // 交换
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }

            // 交换基准到交叉点
            arr[left] = arr[j];
            arr[j] = key;

            // 递归左
            reverseSort(arr, left, j - 1);
            // 递归右
            reverseSort(arr, j + 1, right);
        }
    }
}

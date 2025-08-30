package com.roamer.javase.demo.culture;

/**
 * Sort
 *
 * @author roamer
 * @since 2025-08-17
 */
public interface Sort {

    void sort(int[] arr);


    void reverseSort(int[] arr);


    static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }


    /**
     * 堆排序
     * 1. 二叉堆使用数组时，节点的定义，i的子节点下标 = i*2+1 和 1*2+2
     * 2. 堆排序基于完全二叉堆
     */
    class HeapSort implements Sort {

        @Override
        public void sort(int[] arr) {
            // 从最后一个非叶子节点(arr.len/2-1)构建大顶堆
            for (int i = arr.length / 2 - 1; i >= 0; i--) {
                adjustUpHeap(arr, i, arr.length);
            }

            // 每次把堆顶的元素移动到末尾
            for (int i = arr.length - 1; i > 0; i--) {
                int upTemp = arr[0];
                arr[0] = arr[i];
                arr[i] = upTemp;
                adjustUpHeap(arr, 0, i);
            }

        }


        private void adjustUpHeap(int[] arr, int i, int length) {
            int temp = arr[i];
            // arr[i] >= arr[2i+1] && arr[i] >= arr[2i+2]
            for (int k = i * 2 + 1; k < length; k = k * 2 + 1) {
                // 先对比左右子节点大小，大的后续和i节点对比
                if (k + 1 < length && arr[k + 1] > arr[k]) {
                    k++;
                }
                // 对比大小
                if (arr[k] > temp) {
                    arr[i] = arr[k];
                    // 进行下一轮的调整
                    i = k;
                } else {
                    break;
                }
            }
            // 循环结束后，最大值就放在以i(入参时的i)为父节点的最上方了。
            arr[i] = temp;
        }


        @Override
        public void reverseSort(int[] arr) {
            // 从最后一个非叶子节点(arr.len/2-1)开始构建小顶堆
            for (int i = arr.length / 2 - 1; i >= 0; i--) {
                adjustLowHeap(arr, i, arr.length);
            }

            for (int i = arr.length - 1; i > 0; i--) {
                int lowTemp = arr[0];
                arr[0] = arr[i];
                arr[i] = lowTemp;
                adjustLowHeap(arr, 0, i);
            }
        }

        private void adjustLowHeap(int[] arr, int i, int length) {
            int temp = arr[i];
            // 对比左右子节点，如果比i小，则进行交换
            for (int k = i * 2 + 1; k < length; k = k * 2 + 1) {
                // 先左右子节点进行对比，最小的那个进行后续交换
                if (k + 1 < length && arr[k + 1] < arr[k]) {
                    k++;
                }
                // 如果比i值小，则交换
                if (arr[k] < temp) {
                    arr[i] = arr[k];
                    i = k;
                } else {
                    break;
                }
            }
            arr[i] = temp;
        }
    }

    /**
     * 冒泡排序
     */
    class BubbleSort implements Sort {

        @Override
        public void sort(int[] arr) {
            for (int i = 0; i < arr.length - 1; i++) {
                boolean unchange = true;
                for (int j = 0; j < arr.length - 1 - i; j++) {
                    if (arr[j] > arr[j + 1]) {
                        int temp = arr[j];
                        arr[j] = arr[j + 1];
                        arr[j + 1] = temp;
                        unchange = false;
                    }
                }
                if (unchange) {
                    break;
                }
            }
        }

        @Override
        public void reverseSort(int[] arr) {

            for (int i = 0; i < arr.length - 1; i++) {
                boolean unchange = true;
                for (int j = 0; j < arr.length - 1 - i; j++) {
                    if (arr[j] < arr[j + 1]) {
                        int temp = arr[j];
                        arr[j] = arr[j + 1];
                        arr[j + 1] = temp;
                        unchange = false;
                    }
                }
                if (unchange) {
                    break;
                }
            }
        }
    }

    class InsertionSort implements Sort {

        @Override
        public void sort(int[] arr) {
            for (int i = 1; i < arr.length; i++) {
                for (int j = i; j > 0 && arr[j] < arr[j - 1]; j--) {
                    swap(arr, j, j - 1);
                }
            }
        }

        @Override
        public void reverseSort(int[] arr) {
            for (int i = 1; i < arr.length; i++) {
                for (int j = i; j > 0 && arr[j] > arr[j - 1]; j--) {
                    swap(arr, j, j - 1);
                }
            }

        }
    }


    class ShellSort implements Sort {

        @Override
        public void sort(int[] arr) {
            // 间隔长度为 {len/2,(len/2)/2...1}
            for (int gap = arr.length / 2; gap > 0; gap = gap / 2) {
                for (int i = gap; i < arr.length; i++) {
                    for (int j = i; j >= gap && arr[j] < arr[j - gap]; j = j - gap) {
                        swap(arr, j, j - gap);
                    }
                }
            }
        }

        @Override
        public void reverseSort(int[] arr) {
            for (int gap = arr.length / 2; gap > 0; gap = gap / 2) {
                for (int i = gap; i < arr.length; i++) {
                    for (int j = i; j >= gap && arr[j] > arr[j - gap]; j = j - gap) {
                        swap(arr, j, j - gap);
                    }
                }
            }

        }
    }

    class QuickSort implements Sort {

        @Override
        public void sort(int[] arr) {
            sort(arr, 0, arr.length - 1);
        }

        private void sort(int[] arr, int left, int right) {
            // 左右指针碰撞了则代表结束
            if (left >= right) {
                return;
            }
            int i = left;
            int j = right;
            int key = arr[left];
            while (true) {
                // 从前向后找比基准大的
                while (arr[i] <= key) {
                    i++;
                    if (i == right) {
                        break;
                    }
                }
                // 从后往前找比基准小的
                while (arr[j] >= key) {
                    j--;
                    if (j == left) {
                        break;
                    }
                }
                // 说明这轮已经结束了
                if (i >= j) {
                    break;
                }
                // 交换
                swap(arr, i, j);
            }

            // 把基准和相逢的点进行交换
            arr[left] = arr[j];
            arr[j] = key;

            // 进行左边的递归
            sort(arr, left, j - 1);
            // 进行右边的递归
            sort(arr, j + 1, right);
        }


        @Override
        public void reverseSort(int[] arr) {
            reverseSort(arr, 0, arr.length - 1);
        }

        private void reverseSort(int[] arr, int left, int right) {
            // 左右指针碰撞，则结束
            if (left >= right) {
                return;
            }
            int i = left;
            int j = right;
            int key = arr[left];
            while (true) {
                // 从左往右查找比基准值小的
                while (arr[i] >= key) {
                    i++;
                    if (i == right) {
                        break;
                    }
                }
                // 从右往左找比基准值大的
                while (arr[j] <= key) {
                    j--;
                    if (j == left) {
                        break;
                    }
                }
                // 碰撞了，则结束
                if (i >= j) {
                    break;
                }
                swap(arr, i, j);
            }
            // 交换基准值和i，j的交接点
            arr[left] = arr[j];
            arr[j] = key;
            // 递归左边
            reverseSort(arr, left, j - 1);
            // 递归右边
            reverseSort(arr, j + 1, right);
        }
    }


}

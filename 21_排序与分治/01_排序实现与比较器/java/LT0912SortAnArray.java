package com.shinnlove.springall.algorithm.leetcode.sorting_21.sort;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.time.*;
import java.time.temporal.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 912 · 排序数组 / Sort an Array · Medium
 * 配套笔记  ../LT_0912_排序与分治_排序数组.md
 * 掌握稳定归并或原地快速排序，并说明最坏复杂度。
 * 手算样例 1（参数列表 → 参考结果）  [[5,2,3,1]] → [1,2,3,5]
 * 自测  当两个排序键相等时，检查是否还要保留原来的相对顺序或增加第二个比较条件。
 * 21_排序与分治 / 01_排序实现与比较器 · 全局 #244
 * https://leetcode.cn/problems/sort-an-array/
 * 快速排序、归并排序、堆 Sort
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0912.Sort%20an%20Array/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sort-an-array.md
 */
public class LT0912SortAnArray {
    public int[] sortArray(int[] nums) {
        return new Method1.Solution().sortArray(nums);
    }

    public int[] sortArrayV2(int[] nums) {
        return new Method2.Solution().sortArray(nums);
    }

    public int[] sortArrayV3(int[] nums) {
        return new Method3.Solution().sortArray(nums);
    }

    /**
     * 解法 1 · 快速排序
     * $n≤ 5× 10^4$，需要平均 $O(n log n)$ 的排序，且不能依赖会超时或超空间的朴素算法。三路快排按随机主元划分小于、等于、大于三段，避免大量重复值导致退化，再递归两侧。 快速排序是一种高效的排序算法。它的基本思想是通过一趟排序将待排序的数据分割成独立的两部分，其中一部分的所有数据都比另外一部分的所有数据都要小，然后再按此方法对这两部分数据分别进行快速排序，整个排序过程可以递归进行，以此达到整个数据变成有序序列。
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0912.Sort%20an%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[] nums;

            public int[] sortArray(int[] nums) {
                // n\le 5\times 10^4，需要平均 O(n \log n) 的排序，且不能依赖会超时或超空间的朴素算法。三路快排按随机主元划分小于、等于、大于三段，避免大量重复值导致退化，再递归两侧。
                this.nums = nums;
                quikcSort(0, nums.length - 1);
                return nums;
            }

            private void quikcSort(int l, int r) {
                // 边界自测  令 l 恰好等于 r，仍会进入这一分支。若改变比较符号，最小反例是什么？
                if (l >= r) {
                    return;
                }
                int x = nums[(l + r) >> 1];
                int i = l - 1, j = r + 1;
                while (i < j) {
                    while (nums[++i] < x) {
                    }
                    while (nums[--j] > x) {
                    }
                    if (i < j) {
                        int t = nums[i];
                        nums[i] = nums[j];
                        nums[j] = t;
                    }
                }
                quikcSort(l, j);
                quikcSort(j + 1, r);
            }
        }
    }

    /**
     * 解法 2 · 归并排序
     * 快排平均很快，最坏仍可能不平衡，且不是稳定排序。归并每次折半再线性合并，时间稳定为 $O(n log n)$，需要线性辅助数组。 归并排序是一种分治算法，其思想是将待排序的数据序列不断地折半拆分，直到每个数据块只有一个元素为止，然后再按照拆分的顺序将每个数据块两两合并，在合并的过程中进行排序，最终得到一个有序的数据序列。
     * 归并排序是一种稳定的排序算法，时间复杂度为 O(n log n)，空间复杂度为 O(n)。其中 n 为数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0912.Sort%20an%20Array/README.md
     */
    public static class Method2 {
        public static class Solution {
            private int[] nums;
            private int[] tmp;

            public int[] sortArray(int[] nums) {
                // 快排平均很快，最坏仍可能不平衡，且不是稳定排序。归并每次折半再线性合并，时间稳定为 O(n \log n)，需要线性辅助数组。
                this.nums = nums;
                tmp = new int[nums.length];
                mergeSort(0, nums.length - 1);
                return nums;
            }

            private void mergeSort(int l, int r) {
                // 1. 边界自测  令 l 恰好等于 r，仍会进入这一分支。若改变比较符号，最小反例是什么？
                if (l >= r) {
                    return;
                }
                // 2. 样例 1 中，观察本行执行后 mid 的变化（节选）  1 → 0 → 2。
                int mid = (l + r) >> 1;
                mergeSort(l, mid);
                mergeSort(mid + 1, r);
                int i = l, j = mid + 1, k = 0;
                while (i <= mid && j <= r) {
                    if (nums[i] <= nums[j]) {
                        tmp[k++] = nums[i++];
                    } else {
                        tmp[k++] = nums[j++];
                    }
                }
                while (i <= mid) {
                    tmp[k++] = nums[i++];
                }
                while (j <= r) {
                    tmp[k++] = nums[j++];
                }
                for (i = l; i <= r; ++i) {
                    nums[i] = tmp[i - l];
                }
            }
        }
    }

    /**
     * 解法 3 · 堆 Sort
     * Heap sort uses a binary heap data structure to sort elements. First, we build a max-heap from the array, which places the largest element at the root. Then we repeatedly extract the maximum (swap it to the end) and restore the heap property. This process naturally sorts the array from smallest to largest.
     * 时间: O(n log n) 空间: O(log n) for recursive stack.
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sort-an-array.md
     */
    public static class Method3 {
        public static class Solution {
            public int[] sortArray(int[] nums) {
                heapSort(nums);
                return nums;
            }

            private void heapify(int[] arr, int n, int i) {
                // 样例 1 中，观察本行执行后 l 的变化（节选）  3 → 1 → 1 → 5。
                int l = (i << 1) + 1;
                int r = (i << 1) + 2;
                int largestNode = i;

                if (l < n && arr[l] > arr[largestNode]) {
                    largestNode = l;
                }

                if (r < n && arr[r] > arr[largestNode]) {
                    largestNode = r;
                }

                if (largestNode != i) {
                    int temp = arr[i];
                    arr[i] = arr[largestNode];
                    arr[largestNode] = temp;
                    heapify(arr, n, largestNode);
                }
            }

            private void heapSort(int[] arr) {
                int n = arr.length;
                for (int i = n / 2 - 1; i >= 0; i--) {
                    heapify(arr, n, i);
                }

                for (int i = n - 1; i > 0; i--) {
                    int temp = arr[0];
                    arr[0] = arr[i];
                    arr[i] = temp;
                    heapify(arr, i, 0);
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(912, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":912,\"name\":\"sortArray\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[5,2,3,1]],\"expected\":[1,2,3,5]},{\"inputs\":[[5,1,1,2,0,0]],\"expected\":[0,0,1,1,2,5]},{\"inputs\":[[5,-5,-5]],\"expected\":[-5,-5,5]},{\"inputs\":[[-5,-1,3]],\"expected\":[-5,-1,3]},{\"inputs\":[[5,-3,2]],\"expected\":[-3,2,5]},{\"inputs\":[[0,0,-1,-5]],\"expected\":[-5,-1,0,0]},{\"inputs\":[[3,-3,3,4,-1]],\"expected\":[-3,-1,3,3,4]},{\"inputs\":[[5,-5,1,4,-3,1]],\"expected\":[-5,-3,1,1,4,5]},{\"inputs\":[[4,-1,-3,-3,0]],\"expected\":[-3,-3,-1,0,4]},{\"inputs\":[[-1]],\"expected\":[-1]},{\"inputs\":[[5,-5,5,1,3,4]],\"expected\":[-5,1,3,4,5,5]},{\"inputs\":[[-4,0,5,-5,5,-3,-4,4,0]],\"expected\":[-5,-4,-4,-3,0,0,4,5,5]},{\"inputs\":[[5,-2,-1,2,-4,1,0,-3,5]],\"expected\":[-4,-3,-2,-1,0,1,2,5,5]},{\"inputs\":[[2,-4,1,0,-4,-4,3]],\"expected\":[-4,-4,-4,0,1,2,3]},{\"inputs\":[[3,-5,-2,3,-4,0,2]],\"expected\":[-5,-4,-2,0,2,3,3]},{\"inputs\":[[3,3,5,2,2,-5,-2]],\"expected\":[-5,-2,2,2,3,3,5]},{\"inputs\":[[-3,5]],\"expected\":[-3,5]},{\"inputs\":[[5,1,-2,5,-1,-1]],\"expected\":[-2,-1,-1,1,5,5]},{\"inputs\":[[1,5,5,2,-4,1,-3]],\"expected\":[-4,-3,1,1,2,5,5]},{\"inputs\":[[1,4,5,5]],\"expected\":[1,4,5,5]},{\"inputs\":[[4,4,3,4,0,2,1,-4,-1]],\"expected\":[-4,-1,0,1,2,3,4,4,4]},{\"inputs\":[[1,3,4,4,-1,2]],\"expected\":[-1,1,2,3,4,4]},{\"inputs\":[[4,0,0,3]],\"expected\":[0,0,3,4]},{\"inputs\":[[-1,-2,3,-3,0,-4,1,-1,-3]],\"expected\":[-4,-3,-3,-2,-1,-1,0,1,3]},{\"inputs\":[[-2,4,3,-2,1,4]],\"expected\":[-2,-2,1,3,4,4]},{\"inputs\":[[1,0,-3,-4,1,-5,2]],\"expected\":[-5,-4,-3,0,1,1,2]},{\"inputs\":[[3,-4,5,-5,5]],\"expected\":[-5,-4,3,5,5]},{\"inputs\":[[-1,-4,-4,-5,3]],\"expected\":[-5,-4,-4,-1,3]},{\"inputs\":[[-3,1,1,0]],\"expected\":[-3,0,1,1]},{\"inputs\":[[4,0]],\"expected\":[0,4]},{\"inputs\":[[-1,4,4,0,-2,4,0,4,3]],\"expected\":[-2,-1,0,0,3,4,4,4,4]},{\"inputs\":[[-3,5,-5,-5,-4,5]],\"expected\":[-5,-5,-4,-3,5,5]},{\"inputs\":[[-4,2,1,-2,4]],\"expected\":[-4,-2,1,2,4]},{\"inputs\":[[1,1,0,3,3,4,-5]],\"expected\":[-5,0,1,1,3,3,4]}]}";
}

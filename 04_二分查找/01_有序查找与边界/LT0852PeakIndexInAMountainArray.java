package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.boundary;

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
 * LeetCode 852 · 山脉数组的峰顶索引 / Peak Index in a Mountain Array · Medium
 * 04_二分查找 / 01_有序查找与边界 · 全局 #357
 * https://leetcode.cn/problems/peak-index-in-a-mountain-array/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0852.Peak%20Index%20in%20a%20Mountain%20Array/README.md
 */
public class LT0852PeakIndexInAMountainArray {
    public int peakIndexInMountainArray(int[] arr) {
        return new Method1.Solution().peakIndexInMountainArray(arr);
    }

    /**
     * 解法 1 · 按斜率二分峰顶
     * 数组保证先严格上升再严格下降，求峰下标。线性扫描可行，但 $n≤ 10^5$ 且题目暗示对数时间。峰左侧 $arr[i]<arr[i+1]$，右侧相反。 在 $[1,n-2]$ 上二分：若 $arr[mid]>arr[mid+1]$ 则峰在左半（含 $mid$），否则在右半。收缩后左端点即峰。
     * 时间 O(log n)，辅助 O(1)。每次排除一半候选下标。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0852.Peak%20Index%20in%20a%20Mountain%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int peakIndexInMountainArray(int[] arr) {
                int left = 1, right = arr.length - 2;
                while (left < right) {
                    int mid = (left + right) >> 1;
                    if (arr[mid] > arr[mid + 1]) {
                        right = mid;
                    } else {
                        left = mid + 1;
                    }
                }
                return left;
            }
        }
    }


    /**
     * 解法 2 · 逐项维护状态
     * 完整实现位于本题的 Java 文件。返回处 `return -1` 给出了这一版最终取值的位置。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0801_0900/s0852_peak_index_in_a_mountain_array/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int peakIndexInMountainArray(int[] arr) {
                for (int i = 1; i < arr.length - 1; i++) {
                    if (arr[i] > arr[i + 1]) {
                        return i;
                    }
                }
                return -1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(852, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":852,\"name\":\"peakIndexInMountainArray\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[0,1,0]],\"expected\":1},{\"inputs\":[[0,2,1,0]],\"expected\":1},{\"inputs\":[[0,10,5,2]],\"expected\":1}]}";
}

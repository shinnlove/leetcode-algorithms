package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;
import java.util.PriorityQueue;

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
 * LeetCode 1299 · 将每个元素替换为右侧最大元素 / Replace Elements with Greatest Element on Right Side · Easy
 * 配套笔记  ../LT_1299_数组与哈希_将每个元素替换为右侧最大元素.md
 * 手算样例 1（参数列表 → 参考结果）  [[17,18,5,4,6,1]] → [18,6,6,6,1,-1]
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #722
 * https://leetcode.cn/problems/replace-elements-with-greatest-element-on-right-side/
 * 逆序遍历、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1299.Replace%20Elements%20with%20Greatest%20Element%20on%20Right%20Side/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/replace-elements-with-greatest-element-on-right-side.md
 */
public class LT1299ReplaceElementsWithGreatestElementOnRightSide {
    public int[] replaceElements(int[] arr) {
        return new Method1.Solution().replaceElements(arr);
    }

    public int[] replaceElementsV2(int[] arr) {
        return new Method2.Solution().replaceElements(arr);
    }

    /**
     * 解法 1 · 逆序遍历
     * 每位要换成右侧最大值，末位为 $-1$。从左再扫右侧会重复工作。自右向左维护后缀最大值 $mx$，先把当前位置写成旧的 $mx$，再用当前原值更新 $mx$。一遍逆序， $O(1)$ 额外空间。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1299.Replace%20Elements%20with%20Greatest%20Element%20on%20Right%20Side/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] replaceElements(int[] arr) {
                for (int i = arr.length - 1, mx = -1; i >= 0; --i) {
                    int x = arr[i];
                    arr[i] = mx;
                    // mx 是滚动维护的历史最大值。新候选 x 不能改进时保留原值。
                    mx = Math.max(mx, x);
                }
                return arr;
            }
        }
    }

    /**
     * 解法 2 · 枚举所有候选
     * For each element at index `i`, we need to find the maximum value among all elements to its right. The most straightforward approach is to scan every element to the right for each position using index `j`. The last element has no elements to its right, so it becomes `-1`.
     * 时间: O(n ^ 2) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/replace-elements-with-greatest-element-on-right-side.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] replaceElements(int[] arr) {
                int n = arr.length;
                int[] ans = new int[n];
                for (int i = 0; i < n; i++) {
                    int rightMax = -1;
                    // 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
                    for (int j = i + 1; j < n; j++) {
                        rightMax = Math.max(rightMax, arr[j]);
                    }
                    ans[i] = rightMax;
                }
                return ans;
            }
        }
    }


    /**
     * 解法 3 · 优先队列、队列
     * 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1299.java
     */
    public static class Method3 {
        public static class Solution {
        public int[] replaceElements(int[] arr) {
            PriorityQueue<Integer> heap = new PriorityQueue<>((a, b) -> b - a);
            for (int num : arr) {
                // 样例 1 中，观察本行执行后 heap 的变化（节选）  [17] → [18,17] → [18,17,5] → [18,17,5,4]。
                heap.offer(num);
            }
            int[] result = new int[arr.length];
            for (int i = 0; i < arr.length - 1; i++) {
                heap.remove(arr[i]);
                result[i] = heap.peek();
            }
            result[arr.length - 1] = -1;
            return result;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1299, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1299,\"name\":\"replaceElements\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[17,18,5,4,6,1]],\"expected\":[18,6,6,6,1,-1]},{\"inputs\":[[400]],\"expected\":[-1]}]}";
}

package com.shinnlove.springall.algorithm.leetcode.twopointers_02.opposite;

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
 * LeetCode 941 · 有效的山脉数组 / Valid Mountain Array · Easy
 * 配套笔记  ../LT_0941_双指针_有效的山脉数组.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,1]] → false
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #546
 * https://leetcode.cn/problems/valid-mountain-array/
 * 双指针、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0941.Valid%20Mountain%20Array/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/941.%20Valid%20Mountain%20Array
 */
public class LT0941ValidMountainArray {
    public boolean validMountainArray(int[] arr) {
        return new Method1.Solution().validMountainArray(arr);
    }

    public boolean validMountainArrayV2(int[] arr) {
        return new Method2.Solution().validMountainArray(arr);
    }

    /**
     * 解法 1 · 双指针
     * 山脉须严格升再严格降，长度至少 $3$。从两端分别走到第一个不升/不降的位置，峰应重合且不能落在端点。左右指针各自只走一趟。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0941.Valid%20Mountain%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean validMountainArray(int[] arr) {
                int n = arr.length;
                // 边界自测  令 n 恰好等于 3，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (n < 3) {
                    return false;
                }
                int i = 0, j = n - 1;
                while (i + 1 < n - 1 && arr[i] < arr[i + 1]) {
                    ++i;
                }
                while (j - 1 > 0 && arr[j - 1] > arr[j]) {
                    --j;
                }
                return i == j;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 指针或累积值顺序推进，共 O(n) 时间、O(1) 辅助；若有两条输入则 n 取两者长度之和。
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/941.%20Valid%20Mountain%20Array
     */
    public static class Method2 {
        public static class Solution {
          public boolean validMountainArray(int[] arr) {
            if (arr.length < 3)
              return false;

            int l = 0;
            // r 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
            int r = arr.length - 1;

            while (l + 1 < arr.length && arr[l] < arr[l + 1])
              ++l;
            while (r > 0 && arr[r] < arr[r - 1])
              --r;

            return l > 0 && r < arr.length - 1 && l == r;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(941, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":941,\"name\":\"validMountainArray\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,1]],\"expected\":false},{\"inputs\":[[3,5,5]],\"expected\":false},{\"inputs\":[[0,3,2,1]],\"expected\":true}]}";
}

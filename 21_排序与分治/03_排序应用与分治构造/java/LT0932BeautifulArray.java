package com.shinnlove.springall.algorithm.leetcode.sorting_21.divide;
import java.util.HashMap;
import java.util.Map;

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
 * LeetCode 932 · 漂亮数组 / Beautiful Array · Medium
 * 配套笔记  ../LT_0932_排序与分治_漂亮数组.md
 * 手算样例 1（参数列表 → 参考结果）  [4] → [2,1,4,3]
 * 自测  排序会改变原来的位置，检查题目是否仍需要用原下标恢复结果。
 * 21_排序与分治 / 03_排序应用与分治构造 · 全局 #896
 * https://leetcode.cn/problems/beautiful-array/
 * 分治
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0932.Beautiful%20Array/README.md
 */
public class LT0932BeautifulArray {
    public int[] beautifulArray(int n) {
        return new Method1.Solution().beautifulArray(n);
    }

    /**
     * 解法 1 · 分治
     * 漂亮数组禁止 $2A_k=A_i+A_j$。左侧为偶数，故只要 $A_i$ 与 $A_j$ 奇偶不同，中间任意 $k$ 都安全。把较小规模的漂亮数组仿射成全奇、全偶两段再拼接，仿射保持漂亮性，分治即可构造 $1..n$。 根据题意，漂亮数组 $A$ 需要满足对于任意 $i<k<j$, $A_k*2 \neq A_i+A_j$。 我们可以发现，不等式左侧一定是偶数，那么我们只要保证不等式右侧 $A_i$ 和 $A_j$ 分别是一奇一偶，那么不等式就恒成立。 利用分治，我们将 $n$ 缩小规模为原来的一半，递归调用，可以得到两个漂亮数组 $left$, $right$。我们将 $left$ 中每个元素 $x_i$ 变为 $x_i*2-1$ 可以得到一个奇数数组；将 $right$ 中每个元素 $x_i$ 变为 $x_i*2$，可以得到一个偶数数组。这两个数组仍然是漂亮数组。
     * 时间复杂度 O(n log n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0932.Beautiful%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] beautifulArray(int n) {
                // 漂亮数组禁止 2A_k=A_i+A_j。左侧为偶数，故只要 A_i 与 A_j 奇偶不同，中间任意 k 都安全。把较小规模的漂亮数组仿射成全奇、全偶两段再拼接，仿射保持漂亮性，分治即可构造 1..n。
                if (n == 1) {
                    return new int[] {1};
                }
                int[] left = beautifulArray((n + 1) >> 1);
                int[] right = beautifulArray(n >> 1);
                int[] ans = new int[n];
                int i = 0;
                for (int x : left) {
                    ans[i++] = x * 2 - 1;
                }
                for (int x : right) {
                    ans[i++] = x * 2;
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 位运算
     * 时间 O(nlog n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/932.%20Beautiful%20Array
     */
    public static class Method2 {
        public static class Solution {
          public int[] beautifulArray(int n) {
            int[] arr = new int[n];
            for (int i = 0; i < n; ++i)
              arr[i] = i + 1;
            divide(arr, 0, n - 1, 1);
            return arr;
          }

          private void divide(int[] arr, int l, int r, int mask) {
            // 1. 边界自测  令 l 恰好等于 r，仍会进入这一分支。若改变比较符号，最小反例是什么？
            if (l >= r)
              return;
            final int m = partition(arr, l, r, mask);
            divide(arr, l, m, mask << 1);
            divide(arr, m + 1, r, mask << 1);
          }

          private int partition(int[] arr, int l, int r, int mask) {
            // 2. 样例 1 中，观察本行执行后 nextSwapped 的变化（节选）  0 → 0 → 2。
            int nextSwapped = l;
            for (int i = l; i <= r; ++i)
              if ((arr[i] & mask) > 0)
                swap(arr, i, nextSwapped++);
            return nextSwapped - 1;
          }

          private void swap(int[] arr, int i, int j) {
            final int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
          }
        }
    }

    /**
     * 解法 3 · 哈希表、记忆化
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0901_1000/s0932_beautiful_array/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            private Map<Integer, int[]> memo;

            public int[] beautifulArray(int n) {
                memo = new HashMap<>();
                return helper(n);
            }

            private int[] helper(int n) {
                if (n == 1) {
                    memo.put(1, new int[] {1});
                    return new int[] {1};
                }
                if (memo.containsKey(n)) {
                    return memo.get(n);
                }
                // 样例 1 中，观察本行执行后 mid 的变化（节选）  2 → 1。
                int mid = (n + 1) / 2;
                int[] left = helper(mid);
                int[] right = helper(n - mid);
                int[] rst = new int[n];
                for (int i = 0; i < mid; i++) {
                    rst[i] = left[i] * 2 - 1;
                }
                for (int i = mid; i < n; i++) {
                    rst[i] = right[i - mid] * 2;
                }
                memo.put(n, rst);
                return rst;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(932, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":932,\"name\":\"beautifulArray\",\"systemdesign\":false,\"examples\":[{\"inputs\":[4],\"expected\":[2,1,4,3]},{\"inputs\":[5],\"expected\":[3,1,2,5,4]}]}";
}

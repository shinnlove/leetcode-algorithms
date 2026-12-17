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
 * LeetCode 1089 · 复写零 / Duplicate Zeros · Easy
 * 配套笔记  ../LT_1089_双指针_复写零.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,0,2,3,0,4,5,0]] → [1,0,0,2,3,0,0,4]
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #1186
 * https://leetcode.cn/problems/duplicate-zeros/
 * 双指针、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1089.Duplicate%20Zeros/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1089.%20Duplicate%20Zeros
 */
public class LT1089DuplicateZeros {
    public void duplicateZeros(int[] arr) {
        new Method1.Solution().duplicateZeros(arr);
    }

    public void duplicateZerosV2(int[] arr) {
        new Method2.Solution().duplicateZeros(arr);
    }

    /**
     * 解法 1 · 双指针
     * 要求原地把每个 $0$ 复写成两个，超出原长度的部分丢弃。 $n≤ 10^4$，另开数组再拷回不符合原地。从左写入会覆盖尚未处理的元素，应先算能留下的最右原下标，再从右回填。 指针 $i$ 与虚拟长度 $k$ 同步前进：非零 $k$ 加 $1$，零加 $2$，直到 $k≥ n$。若最后一次因零使 $k=n+1$，该零只能写一次，先放在末尾。 然后 $j$ 从 $n-1$ 回写：零连续写两格，非零写一格。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1089.Duplicate%20Zeros/README.md
     */
    public static class Method1 {
        public static class Solution {
            public void duplicateZeros(int[] arr) {
                int n = arr.length;
                int i = -1, k = 0;
                // 边界自测  令 k 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？
                while (k < n) {
                    ++i;
                    k += arr[i] > 0 ? 1 : 2;
                }
                int j = n - 1;
                if (k == n + 1) {
                    arr[j--] = 0;
                    --i;
                }
                while (j >= 0) {
                    arr[j] = arr[i];
                    if (arr[i] == 0) {
                        arr[--j] = arr[i];
                    }
                    --i;
                    --j;
                }
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 先统计截断位置之前有多少个 0 会被重复写入，随后从数组末尾倒着复制。若最后一个 0 只能容下一份，要先单独写入。
     * 指针或累积值顺序推进，共 O(n) 时间、O(1) 辅助；若有两条输入则 n 取两者长度之和。
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1089.%20Duplicate%20Zeros
     */
    public static class Method2 {
        public static class Solution {
          public void duplicateZeros(int[] arr) {
            int zeros = 0;

            for (int a : arr)
              if (a == 0)
                ++zeros;

            for (int i = arr.length - 1, j = arr.length + zeros - 1; i < j; --i, --j) {
              // 边界自测  令 j 恰好等于 arr.length，不会进入这一分支。若改变比较符号，最小反例是什么？
              if (j < arr.length)
                arr[j] = arr[i];
              if (arr[i] == 0)
                if (--j < arr.length)
                  arr[j] = arr[i];
            }
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1089, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1089,\"name\":\"duplicateZeros\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,0,2,3,0,4,5,0]],\"expected\":[1,0,0,2,3,0,0,4]},{\"inputs\":[[1,2,3]],\"expected\":[1,2,3]}]}";
}

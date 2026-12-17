package com.shinnlove.springall.algorithm.leetcode.bit_19.mask;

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
 * LeetCode 868 · 二进制间距 / Binary Gap · Easy
 * 配套笔记  ../LT_0868_位运算_二进制间距.md
 * 手算样例 1（参数列表 → 参考结果）  [22] → 2
 * 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
 * 19_位运算 / 01_异或位掩码与统计 · 全局 #1075
 * https://leetcode.cn/problems/binary-gap/
 * 位运算、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0868.Binary%20Gap/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/868.%20Binary%20Gap
 */
public class LT0868BinaryGap {
    public int binaryGap(int n) {
        return new Method1.Solution().binaryGap(n);
    }

    public int binaryGapV2(int n) {
        return new Method2.Solution().binaryGap(n);
    }

    /**
     * 解法 1 · 位运算
     * 求二进制中两个相邻 $1$ 的最大距离。 $n≤ 10^9$，移位扫描全部比特即可，不必转成字符串。 记下上一个 $1$ 的位次，再遇到 $1$ 时用间距更新答案。没有两个 $1$ 则间距保持为 $0$。
     * 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 是题目给定的整数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0868.Binary%20Gap/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int binaryGap(int n) {
                int ans = 0;
                for (int pre = 100, cur = 0; n != 0; n >>= 1) {
                    if (n % 2 == 1) {
                        // ans 是滚动维护的历史最大值。新候选 cur - pre 不能改进时保留原值。
                        ans = Math.max(ans, cur - pre);
                        pre = cur;
                    }
                    ++cur;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(log n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/868.%20Binary%20Gap
     */
    public static class Method2 {
        public static class Solution {
          public int binaryGap(int n) {
            int ans = 0;

            // d := the distance between any two 1s
            for (int d = -32; n > 0; n /= 2, ++d)
              if (n % 2 == 1) {
                // ans 是滚动维护的历史最大值。新候选 d 不能改进时保留原值。
                ans = Math.max(ans, d);
                d = 0;
              }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(868, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":868,\"name\":\"binaryGap\",\"systemdesign\":false,\"examples\":[{\"inputs\":[22],\"expected\":2},{\"inputs\":[8],\"expected\":0},{\"inputs\":[5],\"expected\":2}]}";
}

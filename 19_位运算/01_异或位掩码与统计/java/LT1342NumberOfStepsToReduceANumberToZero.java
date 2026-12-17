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
 * LeetCode 1342 · 将数字变成 0 的操作次数 / Number of Steps to Reduce a Number to Zero · Easy
 * 19_位运算 / 01_异或位掩码与统计 · 全局 #744
 * https://leetcode.cn/problems/number-of-steps-to-reduce-a-number-to-zero/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1342.Number%20of%20Steps%20to%20Reduce%20a%20Number%20to%20Zero/README.md
 */
public class LT1342NumberOfStepsToReduceANumberToZero {
    public int numberOfSteps(int num) {
        return new Method1.Solution().numberOfSteps(num);
    }

    /**
     * 解法 1 · 偶数移位、奇数减一
     * 偶数除以 $2$，奇数减 $1$，问到 $0$ 的步数。 $num ≤ 10^6$，直接模拟即可：奇数则减一，否则右移，计数直到变为 $0$。
     * 时间 O(n)，额外空间 O(1)，n 为送入扫描的元素数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1342.Number%20of%20Steps%20to%20Reduce%20a%20Number%20to%20Zero/README.md
     */
    public static class Method1 {
        public static class Solution {

            public int numberOfSteps(int num) {
                int ans = 0;
                while (num != 0) {
                    num = (num & 1) == 1 ? num - 1 : num >> 1;
                    ++ans;
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 位运算
     * 完整实现位于本题的 Java 文件。返回处 `return subtractSteps + divideSteps` 给出了这一版最终取值的位置。
     * 时间 O(1)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1342.%20Number%20of%20Steps%20to%20Reduce%20a%20Number%20to%20Zero
     */
    public static class Method2 {
        public static class Solution {
          public int numberOfSteps(int num) {
            if (num == 0)
              return 0;
            final int subtractSteps = Integer.bitCount(num);
            final int divideSteps = 31 - Integer.numberOfLeadingZeros(num);
            return subtractSteps + divideSteps;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1342, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1342,\"name\":\"numberOfSteps\",\"systemdesign\":false,\"examples\":[{\"inputs\":[14],\"expected\":6},{\"inputs\":[8],\"expected\":4},{\"inputs\":[123],\"expected\":12}]}";
}

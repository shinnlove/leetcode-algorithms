package com.shinnlove.springall.algorithm.leetcode.math_20.arithmetic;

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
 * LeetCode 66 · 加一 / Plus One · Easy
 * 配套笔记  ../LT_0066_数学与数论_加一.md
 * 数字数组加一，注意连续九与最终扩容。
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3]] → [1,2,4]
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #137
 * https://leetcode.cn/problems/plus-one/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0066.Plus%20One/README.md
 */
public class LT0066PlusOne {
    public int[] plusOne(int[] digits) {
        return new Method1.Solution().plusOne(digits);
    }

    /**
     * 解法 1 · 模拟
     * 数组表示的整数最长可达 $100$ 位，远超普通整型范围，不能拼成整数再加一。 加一产生的进位至多为 $1$，且只会从最低位向高位传播。因此从右向左模拟即可：若某位加一后不再进位，则后续高位不变，可以直接返回；若每一位都变为 $0$，再在开头补上 $1$。不必将整个大数转换成其他表示。 我们从数组的最后一个元素开始遍历，将当前元素加一，然后对 $10$ 取模，如果取模后的结果不为 $0$，说明当前元素没有进位，直接返回数组即可。否则，当前元素为 $0$，需要进位，继续遍历前一个元素，重复上述操作。如果遍历完数组后，仍然没有返回，说明数组中所有元素都为 $0$，需要在数组的头部插入一个 $1$。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0066.Plus%20One/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] plusOne(int[] digits) {
                int n = digits.length;
                for (int i = n - 1; i >= 0; --i) {
                    ++digits[i];
                    digits[i] %= 10;
                    if (digits[i] != 0) {
                        return digits;
                    }
                }
                digits = new int[n + 1];
                digits[0] = 1;
                return digits;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(66, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":66,\"name\":\"plusOne\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3]],\"expected\":[1,2,4]},{\"inputs\":[[4,3,2,1]],\"expected\":[4,3,2,2]},{\"inputs\":[[9]],\"expected\":[1,0]}]}";
}

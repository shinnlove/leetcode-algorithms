package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;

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
 * LeetCode 1323 · 6 和 9 组成的最大数字 / Maximum 69 Number · Easy
 * 配套笔记  ../LT_1323_贪心_6_和_9_组成的最大数字.md
 * 手算样例 1（参数列表 → 参考结果）  [9669] → 9969
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #842
 * https://leetcode.cn/problems/maximum-69-number/
 * 贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1323.Maximum%2069%20Number/README.md
 */
public class LT1323Maximum69Number {
    public int maximum69Number(int num) {
        return new Method1.Solution().maximum69Number(num);
    }

    /**
     * 解法 1 · 贪心
     * 只能把 $6$ 改成 $9$，改一处后要让数值最大。高位的提升大于低位，因此把最左边的 $6$ 换成 $9$ 即可；若没有 $6$，原数已是最大。字符串上只替换首次出现的 `'6'` 与这一观察一致。 我们将数组转换为字符串，然后从左到右遍历字符串，找到第一个出现的 $6$，将其替换为 $9$，然后返回转换后的字符串对应的整数即可。
     * 时间复杂度 O(log num)，空间复杂度 O(log num)。其中 num 为给定的整数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1323.Maximum%2069%20Number/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maximum69Number(int num) {
                return Integer.valueOf(String.valueOf(num).replaceFirst("6", "9"));
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1323, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1323,\"name\":\"maximum69Number\",\"systemdesign\":false,\"examples\":[{\"inputs\":[9669],\"expected\":9969},{\"inputs\":[9996],\"expected\":9999},{\"inputs\":[9999],\"expected\":9999}]}";
}

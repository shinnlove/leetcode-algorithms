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
 * LeetCode 412 · Fizz Buzz / Fizz Buzz · Easy
 * 配套笔记  ../LT_0412_数学与数论_Fizz_Buzz.md
 * 先检查同时整除三与五的情况。
 * 手算样例 1（参数列表 → 参考结果）  [3] → ["1","2","Fizz"]
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #326
 * https://leetcode.cn/problems/fizz-buzz/
 * 模拟
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0412.Fizz%20Buzz/README.md
 */
public class LT0412FizzBuzz {
    public List<String> fizzBuzz(int n) {
        return new Method1.Solution().fizzBuzz(n);
    }

    /**
     * 解法 1 · 模拟
     * 按规则输出 $1$ 到 $n$ 的读法，约束下线性扫描即可。 对每个 $i$ 先判断能否被 $15$ 整除，再判断 $3$ 与 $5$，最后才写入数字本身。先判 $15$，避免同时满足两个条件时漏写 $FizzBuzz$。 我们遍历从 1 到 n 的每个整数，对于每个整数，我们检查它是否是 3 和 5 的倍数，或者只是 3 的倍数，或者只是 5 的倍数。根据检查的结果，我们将相应的字符串添加到答案数组中。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是题目给定的整数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0412.Fizz%20Buzz/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<String> fizzBuzz(int n) {
                List<String> ans = new ArrayList<>();
                for (int i = 1; i <= n; ++i) {
                    String s = "";
                    if (i % 3 == 0) {
                        s += "Fizz";
                    }
                    if (i % 5 == 0) {
                        s += "Buzz";
                    }
                    if (s.length() == 0) {
                        // 1. 本轮对 s 的贡献是 i。手推时保留累加前后的两个值，检查是否多算了一次。
                        s += i;
                    }
                    // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  ["1"] → ["1","2"] → ["1","2","Fizz"]。
                    ans.add(s);
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(412, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":412,\"name\":\"fizzBuzz\",\"systemdesign\":false,\"examples\":[{\"inputs\":[3],\"expected\":[\"1\",\"2\",\"Fizz\"]},{\"inputs\":[5],\"expected\":[\"1\",\"2\",\"Fizz\",\"4\",\"Buzz\"]},{\"inputs\":[15],\"expected\":[\"1\",\"2\",\"Fizz\",\"4\",\"Buzz\",\"Fizz\",\"7\",\"8\",\"Fizz\",\"Buzz\",\"11\",\"Fizz\",\"13\",\"14\",\"FizzBuzz\"]}]}";
}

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
 * LeetCode 481 · 神奇字符串 / Magical String · Medium
 * 配套笔记  ../LT_0481_双指针_神奇字符串.md
 * 手算样例 1（参数列表 → 参考结果）  [6] → 3
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #1458
 * https://leetcode.cn/problems/magical-string/
 * 模拟构造过程
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0481.Magical%20String/README.md
 */
public class LT0481MagicalString {
    public int magicalString(int n) {
        return new Method1.Solution().magicalString(n);
    }

    /**
     * 解法 1 · 模拟构造过程
     * 魔术串由自身的游程长度描述：第一组一个 $1$，第二组两个 $2$，之后 $1$ 与 $2$ 交替，组大小由串本身给出。要求前 $n$ 位中 $1$ 的个数。 从已知前缀 $122$ 出发，指针 $i$ 指向「下一组该出现几次」，末位决定下一组是 $1$ 还是 $2$（用 $3-pre$ 翻转），直到长度达到 $n$。 构造与计数同一趟完成。组大小读的是已经写下的字符，因此指针 $i$ 不会超过当前长度。
     * 时间复杂度 O(n)，空间复杂度 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0481.Magical%20String/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int magicalString(int n) {
                List<Integer> s = new ArrayList<>(List.of(1, 2, 2));
                for (int i = 2; s.size() < n; ++i) {
                    // 样例 1 中，观察本行执行后 pre 的变化（节选）  2 → 1。
                    int pre = s.get(s.size() - 1);
                    int cur = 3 - pre;
                    for (int j = 0; j < s.get(i); ++j) {
                        s.add(cur);
                    }
                }
                int ans = 0;
                for (int i = 0; i < n; ++i) {
                    if (s.get(i) == 1) {
                        ++ans;
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(481, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":481,\"name\":\"magicalString\",\"systemdesign\":false,\"examples\":[{\"inputs\":[6],\"expected\":3},{\"inputs\":[1],\"expected\":1}]}";
}

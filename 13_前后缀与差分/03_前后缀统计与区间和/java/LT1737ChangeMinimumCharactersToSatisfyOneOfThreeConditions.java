package com.shinnlove.springall.algorithm.leetcode.prefix_13.sum;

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
 * LeetCode 1737 · 满足三条件之一需改变的最少字符数 / Change Minimum Characters to Satisfy One of Three Conditions · Medium
 * 配套笔记  ../LT_1737_前后缀与差分_满足三条件之一需改变的最少字符数.md
 * 手算样例 1（参数列表 → 参考结果）  ["aba","caa"] → 2
 * 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
 * 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1797
 * https://leetcode.cn/problems/change-minimum-characters-to-satisfy-one-of-three-conditions/
 * 计数 + 枚举
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1737.Change%20Minimum%20Characters%20to%20Satisfy%20One%20of%20Three%20Conditions/README.md
 */
public class LT1737ChangeMinimumCharactersToSatisfyOneOfThreeConditions {
    public int minCharacters(String a, String b) {
        return new Method1.Solution().minCharacters(a, b);
    }

    /**
     * 解法 1 · 计数 + 枚举
     * 三种目标：整段 $a$ 严格小于整段 $b$、相反、或两串都变成同一字母。字母只有 $26$ 个，可枚举分界或目标字母。 先计数。第三种对每个字母 $c$ 统计两串中非 $c$ 的个数。前两种枚举分界 $c$，把一侧全部改到 $c$ 之前、另一侧改到 $c$ 及之后。 三种最小值即为答案。
     * 时间复杂度 O(m + n + C^2)。其中 m 和 n 分别为字符串 a 和 b 的长度，而 C 为字符集大小。本题中 C = 26。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1737.Change%20Minimum%20Characters%20to%20Satisfy%20One%20of%20Three%20Conditions/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int ans;

            public int minCharacters(String a, String b) {
                int m = a.length(), n = b.length();
                int[] cnt1 = new int[26];
                int[] cnt2 = new int[26];
                for (int i = 0; i < m; ++i) {
                    // 1. cnt1 以 a.charAt(i) - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt1[a.charAt(i) - 'a'];
                }
                for (int i = 0; i < n; ++i) {
                    // 2. cnt2 以 b.charAt(i) - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    ++cnt2[b.charAt(i) - 'a'];
                }
                ans = m + n;
                for (int i = 0; i < 26; ++i) {
                    // 3. ans 是滚动维护的历史最小值。新候选 m + n - cnt1[i] - cnt2[i] 不能改进时保留原值。
                    ans = Math.min(ans, m + n - cnt1[i] - cnt2[i]);
                }
                f(cnt1, cnt2);
                f(cnt2, cnt1);
                return ans;
            }

            private void f(int[] cnt1, int[] cnt2) {
                for (int i = 1; i < 26; ++i) {
                    int t = 0;
                    for (int j = i; j < 26; ++j) {
                        t += cnt1[j];
                    }
                    for (int j = 0; j < i; ++j) {
                        t += cnt2[j];
                    }
                    ans = Math.min(ans, t);
                }
            }
        }
    }


    /**
     * 解法 2 · 字符排序键实现
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1701_1800/s1737_change_minimum_characters_to_satisfy_one_of_three_conditions/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int minCharacters(String s1, String s2) {
                int[] a = new int[26];
                int[] b = new int[26];
                int l1 = s1.length();
                int l2 = s2.length();
                for (char i : s1.toCharArray()) {
                    // 1. a 以 i - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    a[i - 'a']++;
                }
                for (char i : s2.toCharArray()) {
                    // 2. b 以 i - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    b[i - 'a']++;
                }
                // 3. 给 min 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int min = Integer.MAX_VALUE;
                int t1 = 0;
                int t2 = 0;
                int max = -1;
                for (int i = 0; i < 25; i++) {
                    // 4. 样例 1 中，观察本行执行后 t1 的变化（节选）  2 → 3 → 3 → 3。
                    t1 += a[i];
                    t2 += b[i];
                    min = Math.min(min, Math.min(t1 + l2 - t2, t2 + l1 - t1));
                    max = Math.max(max, a[i] + b[i]);
                }
                max = Math.max(max, a[25] + b[25]);
                return Math.min(min, l1 + l2 - max);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1737, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1737,\"name\":\"minCharacters\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"aba\",\"caa\"],\"expected\":2},{\"inputs\":[\"dabadd\",\"cda\"],\"expected\":3}]}";
}

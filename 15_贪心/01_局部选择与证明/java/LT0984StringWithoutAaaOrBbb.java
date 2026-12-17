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
 * LeetCode 984 · 不含 AAA 或 BBB 的字符串 / String Without AAA or BBB · Medium
 * 配套笔记  ../LT_0984_贪心_不含_AAA_或_BBB_的字符串.md
 * 手算样例 1（参数列表 → 参考结果）  [1,2] → "abb"
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1702
 * https://leetcode.cn/problems/string-without-aaa-or-bbb/
 * 贪心 + 构造
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0984.String%20Without%20AAA%20or%20BBB/README.md
 */
public class LT0984StringWithoutAaaOrBbb {
    public String strWithout3a3b(int a, int b) {
        return new Method1.Solution().strWithout3a3b(a, b);
    }

    /**
     * 解法 1 · 贪心 + 构造
     * 用 $a$ 个 `'a'` 与 $b$ 个 `'b'` 构造不含 `aaa`/`bbb` 的串。较多的字母应优先成对输出并夹一个较少的，以免局部堆积。 $a>b$ 时放 `aab`， $b>a$ 时放 `bba`，相等放 `ab`，最后把剩余单字母接上。
     * 时间复杂度 O(a+b)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0984.String%20Without%20AAA%20or%20BBB/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String strWithout3a3b(int a, int b) {
                StringBuilder ans = new StringBuilder();
                while (a > 0 && b > 0) {
                    // 边界自测  令 a 恰好等于 b，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (a > b) {
                        ans.append("aab");
                        a -= 2;
                        b -= 1;
                    } else if (a < b) {
                        ans.append("bba");
                        a -= 1;
                        b -= 2;
                    } else {
                        ans.append("ab");
                        --a;
                        --b;
                    }
                }
                if (a > 0) {
                    ans.append("a".repeat(a));
                }
                if (b > 0) {
                    ans.append("b".repeat(b));
                }
                return ans.toString();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(984, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":984,\"name\":\"strWithout3a3b\",\"systemdesign\":false,\"examples\":[{\"inputs\":[1,2],\"expected\":\"abb\"},{\"inputs\":[4,1],\"expected\":\"aabaa\"}]}";
}

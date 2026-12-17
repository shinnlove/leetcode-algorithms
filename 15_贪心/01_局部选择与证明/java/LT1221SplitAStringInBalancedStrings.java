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
 * LeetCode 1221 · 分割平衡字符串 / Split a String in Balanced Strings · Easy
 * 配套笔记  ../LT_1221_贪心_分割平衡字符串.md
 * 手算样例 1（参数列表 → 参考结果）  ["RLRRLLRLRL"] → 4
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #950
 * https://leetcode.cn/problems/split-a-string-in-balanced-strings/
 * 贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1221.Split%20a%20String%20in%20Balanced%20Strings/README.md
 */
public class LT1221SplitAStringInBalancedStrings {
    public int balancedStringSplit(String s) {
        return new Method1.Solution().balancedStringSplit(s);
    }

    /**
     * 解法 1 · 贪心
     * 题目保证整串平衡，并求最多切成多少个平衡子串。尽可能早地切开不会妨碍后面再切：每多切一刀答案加一，且剩余后缀仍是平衡串。 用计数器记录 $L$ 与 $R$ 的差额，归零即得到一段平衡前缀，计入答案并继续。贪心切分与计数器同步，一遍线性完成。 我们用变量 $l$ 维护当前字符串的平衡度，即 $l$ 的值为当前字符串中 $L$ 的数量减去 $R$ 的数量。当 $l$ 的值为 0 时，我们就找到了一个平衡字符串。 遍历字符串 $s$，当遍历到第 $i$ 个字符时，如果 $s[i] = L$，则 $l$ 的值加 1，否则 $l$ 的值减 1。当 $l$ 的值为 0 时，我们将答案加 1。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1221.Split%20a%20String%20in%20Balanced%20Strings/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int balancedStringSplit(String s) {
                int ans = 0, l = 0;
                for (char c : s.toCharArray()) {
                    if (c == 'L') {
                        ++l;
                    } else {
                        --l;
                    }
                    if (l == 0) {
                        ++ans;
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1221, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1221,\"name\":\"balancedStringSplit\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"RLRRLLRLRL\"],\"expected\":4},{\"inputs\":[\"RLRRRLLRLL\"],\"expected\":2},{\"inputs\":[\"LLLLRRRR\"],\"expected\":1}]}";
}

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
 * LeetCode 3228 · 将 1 移动到末尾的最大操作次数 / Maximum Number of Operations to Move Ones to the End · Medium
 * 15_贪心 / 01_局部选择与证明 · 全局 #901
 * https://leetcode.cn/problems/maximum-number-of-operations-to-move-ones-to-the-end/
 * 贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3228.Maximum%20Number%20of%20Operations%20to%20Move%20Ones%20to%20the%20End/README.md
 */
public class LT3228MaximumNumberOfOperationsToMoveOnesToTheEnd {
    public int maxOperations(String s) {
        return new Method1.Solution().maxOperations(s);
    }

    /**
     * 解法 1 · 贪心
     * 每次把某个 $10$ 变成 $01$，即把一个 $1$ 右移一格。 $n≤ 10^5$，模拟每一步移位次数可能达平方。一次操作对应「某个 $1$ 越过其后的一个 $0$」，且同一段 $1$ 可以反复越过后续每个 $0$ 段。 从左统计已出现的 $1$ 的个数 $cnt$，每当遇到由 $1$ 转入 $0$ 的边界，这 $cnt$ 个 $1$ 都可以再向右移动一次，答案加上 $cnt$。一遍线性。 我们用一个变量 $ans$ 记录答案，用一个变量 $cnt$ 记录当前的 $1$ 的个数。 然后我们遍历字符串 $s$，如果当前字符是 $1$，则 $cnt$ 加一，否则如果存在前一个字符，且前一个字符是 $1$，那么前面的 $cnt$ 个 $1$ 可以往后移动，答案加上 $cnt$。 最后返回答案即可。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3228.Maximum%20Number%20of%20Operations%20to%20Move%20Ones%20to%20the%20End/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxOperations(String s) {
                // 每次把某个 10 变成 01，即把一个 1 右移一格。 n\le 10^5，模拟每一步移位次数可能达平方。一次操作对应「某个 1 越过其后的一个 0」，且同一段 1 可以反复越过后续每个 0 段。 从左统计已出现的 1 的个数 cnt，每当遇到由 1 转入 0 的边界，这 cnt 个 1 都可以再向右移动一次，答案加上 cnt。一遍线性。
                int ans = 0, cnt = 0;
                int n = s.length();
                for (int i = 0; i < n; ++i) {
                    if (s.charAt(i) == '1') {
                        ++cnt;
                    } else if (i > 0 && s.charAt(i - 1) == '1') {
                        ans += cnt;
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3228, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3228,\"name\":\"maxOperations\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"1001101\"],\"expected\":4},{\"inputs\":[\"00111\"],\"expected\":0}]}";
}

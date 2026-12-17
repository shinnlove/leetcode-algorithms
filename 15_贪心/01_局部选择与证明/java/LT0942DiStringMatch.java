package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;
import java.util.Queue;
import java.util.ArrayDeque;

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
 * LeetCode 942 · 增减字符串匹配 / DI String Match · Easy
 * 配套笔记  ../LT_0942_贪心_增减字符串匹配.md
 * 手算样例 1（参数列表 → 参考结果）  ["IDID"] → [0,4,1,3,2]
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1079
 * https://leetcode.cn/problems/di-string-match/
 * 贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0942.DI%20String%20Match/README.md
 */
public class LT0942DiStringMatch {
    public int[] diStringMatch(String s) {
        return new Method1.Solution().diStringMatch(s);
    }

    /**
     * 解法 1 · 贪心
     * 用 $0..n$ 各一次构造排列，使 `'I'`/`'D'` 对应相邻升降。 $n≤ 10^5$，不能回溯。遇 `'I'` 放当前最小剩余，遇 `'D'` 放当前最大剩余，最后补上剩下的那个数，贪心即可满足所有相邻关系。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0942.DI%20String%20Match/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] diStringMatch(String s) {
                int n = s.length();
                int low = 0, high = n;
                int[] ans = new int[n + 1];
                for (int i = 0; i < n; i++) {
                    if (s.charAt(i) == 'I') {
                        ans[i] = low++;
                    } else {
                        ans[i] = high--;
                    }
                }
                ans[n] = low;
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 队列
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_942.java
     */
    public static class Method2 {
        public static class Solution {
        public int[] diStringMatch(String S) {
            Queue<Integer> deque = new ArrayDeque<>();
            for (int i = 0; i <= S.length(); i++) {
                // 样例 1 中，观察本行执行后 deque 的变化（节选）  [0] → [0,1] → [0,1,2] → [0,1,2,3]。
                deque.add(i);
            }
            int[] result = new int[S.length() + 1];
            for (int i = 0; i <= S.length(); i++) {
                if (i == S.length()) {
                    result[i] = ((ArrayDeque<Integer>) deque).pollLast();
                } else if (S.charAt(i) == 'I') {
                    result[i] = ((ArrayDeque<Integer>) deque).pollFirst();
                } else {
                    result[i] = ((ArrayDeque<Integer>) deque).pollLast();
                }
            }
            return result;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(942, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":942,\"name\":\"diStringMatch\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"IDID\"],\"expected\":[0,4,1,3,2]},{\"inputs\":[\"III\"],\"expected\":[0,1,2,3]},{\"inputs\":[\"DDI\"],\"expected\":[3,2,0,1]}]}";
}

package com.shinnlove.springall.algorithm.leetcode.backtracking_10.search;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import java.time.*;
import java.time.temporal.*;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 681 · 最近时刻 / Next Closest Time · Medium
 * 配套笔记  ../LT_0681_回溯_最近时刻.md
 * 手算样例 1（参数列表 → 参考结果）  ["19:34"] → "19:39"
 * 自测  从 23:59 出发，为什么可以返回 22:22？如果输入 11:11，下一次合法时刻相隔多久？
 * 10_回溯 / 03_构造枚举与剪枝 · 全局 #1684
 * https://leetcode.cn/problems/next-closest-time/
 * 按位进位与有序查找、逐分钟枚举并检查可用数字、DFS 枚举四位数字
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/681.%20Next%20Closest%20Time
 * https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/next-closest-time.cpp
 */
public class LT0681NextClosestTime {
    public String nextClosestTime(String time) {
        return new Method1.Solution().nextClosestTime(time);
    }

    public String nextClosestTimeV2(String time) {
        return new Method2.Solution().nextClosestTime(time);
    }

    /**
     * 解法 1 · 按位进位与有序查找
     * 从分钟个位开始向左尝试进位。在当前位找出严格更大且不超过上限的最小可用数字，一旦找到即可返回。
     * 如果找不到，就把该位重置为最小可用数字，继续尝试高一位。保留的高位越多，时间增量就越小。四位都无法增大时，结果落在次日。
     * TreeSet.higher 跳过相等的数字。分钟十位最多为 5，小时十位为 2 时，小时个位最多为 3。
     * 时间 O(1)，辅助空间 O(1)。最多处理四个数位。
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/681.%20Next%20Closest%20Time
     */
    public static class Method1 {
        public static class Solution {
          public String nextClosestTime(String time) {
            char[] ans = time.toCharArray();
            Character[] digits = {ans[0], ans[1], ans[3], ans[4]};
            TreeSet<Character> digitsSet = new TreeSet<Character>(Arrays.asList(digits));

            ans[4] = nextClosest(digitsSet, ans[4], '9');
            if (time.charAt(4) < ans[4])
              return new String(ans);

            ans[3] = nextClosest(digitsSet, ans[3], '5');
            if (time.charAt(3) < ans[3])
              return new String(ans);

            // 小时十位为 2 时，小时个位最多取 3，避免构造出 24 点。
            ans[1] = nextClosest(digitsSet, ans[1], ans[0] == '2' ? '3' : '9');
            if (time.charAt(1) < ans[1])
              return new String(ans);

            ans[0] = nextClosest(digitsSet, ans[0], '2');
            return new String(ans);
          }

          private char nextClosest(TreeSet<Character> digitsSet, char digit, char limit) {
            Character next = digitsSet.higher(digit);
            return next == null || next > limit ? digitsSet.first() : next;
          }
        }
    }

    /**
     * 解法 2 · 逐分钟枚举并检查可用数字
     * 从下一分钟开始检查，每次对 1440 取模以处理跨天。第一个四位数字都可用的时刻就是答案。即使只有一个数字可用，次日同一时刻也必定满足条件。
     * 用 allowed 检查四个数字。只要一个数字不可用，break search 就会跳过当前时刻。
     * 时间 O(1)，辅助空间 O(1)。最多检查 1440 个时刻。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_681.java
     */
    public static class Method2 {
        public static class Solution {
        public String nextClosestTime(String time) {
            int cur = 60 * Integer.parseInt(time.substring(0, 2));
            cur += Integer.parseInt(time.substring(3));
            Set<Integer> allowed = new HashSet();
            for (char c : time.toCharArray()) {
                if (c != ':') {
                    // 样例 1 中，观察本行执行后 allowed 的变化（节选）  [1] → [1,9] → [1,3,9] → [1,3,4,9]。
                    allowed.add(c - '0');
                }
            }

            while (true) {
                cur = (cur + 1) % (24 * 60);
                int[] digits =
                        new int[] {cur / 60 / 10, cur / 60 % 10, cur % 60 / 10, cur % 60 % 10};
                search:
                {
                    for (int d : digits) {
                        if (!allowed.contains(d)) {
                            break search;
                        }
                    }
                    return String.format("%02d:%02d", cur / 60, cur % 60);
                }
            }
        }

        }
    }


    /**
     * 解法 3 · DFS 枚举四位数字
     * 每一位都可从原有的数字中重复选取。若有 d 个不同数字，就有 d⁴ 个四位串，其中一部分时分非法。
     * 把合法时刻换算成分钟，只保留当天严格晚于当前时刻且间隔最小的候选。若找不到，就用最小数字填满四位，得到次日最早的时刻。
     * 时间 O(1)，辅助空间 O(1)。最多检查 4⁴ 个候选，递归只填四位。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0681.Next%20Closest%20Time/README.md
     */
    public static class Method3 {
        public static class Solution {
            private int t;
            private int d;
            private String ans;
            private Set<Character> s;

            public String nextClosestTime(String time) {
                t = Integer.parseInt(time.substring(0, 2)) * 60 + Integer.parseInt(time.substring(3));
                d = Integer.MAX_VALUE;
                s = new HashSet<>();
                char mi = 'z';
                for (char c : time.toCharArray()) {
                    if (c != ':') {
                        // 样例 1 中，观察本行执行后 s 的变化（节选）  [1] → [1,9] → [1,3,9] → [1,3,4,9]。
                        s.add(c);
                        if (c < mi) {
                            mi = c;
                        }
                    }
                }
                ans = null;
                dfs("");
                if (ans == null) {
                    ans = "" + mi + mi + ":" + mi + mi;
                }
                return ans;
            }

            private void dfs(String curr) {
                if (curr.length() == 4) {
                    if (!check(curr)) {
                        return;
                    }
                    int p
                        = Integer.parseInt(curr.substring(0, 2)) * 60 + Integer.parseInt(curr.substring(2));
                    if (p > t && p - t < d) {
                        d = p - t;
                        ans = curr.substring(0, 2) + ":" + curr.substring(2);
                    }
                    return;
                }
                for (char c : s) {
                    dfs(curr + c);
                }
            }

            private boolean check(String t) {
                int h = Integer.parseInt(t.substring(0, 2));
                int m = Integer.parseInt(t.substring(2));
                return 0 <= h && h < 24 && 0 <= m && m < 60;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(681, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":681,\"name\":\"nextClosestTime\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"19:34\"],\"expected\":\"19:39\"},{\"inputs\":[\"23:59\"],\"expected\":\"22:22\"}]}";
}

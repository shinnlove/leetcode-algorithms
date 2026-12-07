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
 * 10_回溯 / 03_构造枚举与剪枝 · 全局 #1684
 * https://leetcode.cn/problems/next-closest-time/
 * 二分查找、排序、哈希集合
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
     * 解法 1 · 二分查找、排序
     * 完整实现位于本题的 Java 文件。返回处 `return next == null || next > limit ? digitsSet.first() : next` 给出了这一版最终取值的位置。
     * 时间 O(1)，空间 O(1)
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
     * 解法 2 · 哈希集合
     * 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 时间 O(1)，空间 O(1)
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
     * 解法 3 · DFS与哈希集合
     * 用当前时刻出现过的数字组成下一个最近合法时间，可跨天。四个数字全排列只有 $4^4$ 种，可全部生成。 DFS 填四位并校验时分合法，换成分钟后取严格大于当前时刻的最小者；若没有，则用最小数字组成的时刻，表示次日最早。
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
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

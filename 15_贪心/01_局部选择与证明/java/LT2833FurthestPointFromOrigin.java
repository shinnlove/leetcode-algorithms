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
 * LeetCode 2833 · 距离原点最远的点 / Furthest Point From Origin · Easy
 * 配套笔记  ../LT_2833_贪心_距离原点最远的点.md
 * 手算样例 1（参数列表 → 参考结果）  ["L_RL__R"] → 3
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1391
 * https://leetcode.cn/problems/furthest-point-from-origin/
 * 贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2833.Furthest%20Point%20From%20Origin/README.md
 */
public class LT2833FurthestPointFromOrigin {
    public int furthestDistanceFromOrigin(String moves) {
        return new Method1.Solution().furthestDistanceFromOrigin(moves);
    }

    /**
     * 解法 1 · 贪心
     * 下划线可任意走向，最远距离在把全部空位加到较多的那一侧时取到。因而答案是 $|\#L-\#R|$ 加上下划线个数，不必分别模拟两种定向。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2833.Furthest%20Point%20From%20Origin/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int furthestDistanceFromOrigin(String moves) {
                return Math.abs(count(moves, 'L') - count(moves, 'R')) + count(moves, '_');
            }

            private int count(String s, char c) {
                int cnt = 0;
                for (int i = 0; i < s.length(); ++i) {
                    if (s.charAt(i) == c) {
                        ++cnt;
                    }
                }
                return cnt;
            }
        }
    }


    /**
     * 解法 2 · 字符排序键实现
     * 时间 O(n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2833.%20Furthest%20Point%20From%20Origin
     */
    public static class Method2 {
        public static class Solution {
          public int furthestDistanceFromOrigin(String moves) {
            int countL = 0;
            int countR = 0;
            int countUnderline = 0;

            for (final char c : moves.toCharArray())
              if (c == 'L')
                ++countL;
              else if (c == 'R')
                ++countR;
              else // c == '_'
                ++countUnderline;

            return Math.abs(countL - countR) + countUnderline;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2833, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2833,\"name\":\"furthestDistanceFromOrigin\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"L_RL__R\"],\"expected\":3},{\"inputs\":[\"_R__LL_\"],\"expected\":5},{\"inputs\":[\"_______\"],\"expected\":7}]}";
}

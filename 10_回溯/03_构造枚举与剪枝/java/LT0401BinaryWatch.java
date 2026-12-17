package com.shinnlove.springall.algorithm.leetcode.backtracking_10.search;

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
 * LeetCode 401 · 二进制手表 / Binary Watch · Easy
 * 配套笔记  ../LT_0401_回溯_二进制手表.md
 * 手算样例 1（参数列表 → 参考结果）  [1] → ["0:01","0:02","0:04","0:08","0:16","0:32","1:00","2:00","4:00","8:00"]
 * 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
 * 10_回溯 / 03_构造枚举与剪枝 · 全局 #713
 * https://leetcode.cn/problems/binary-watch/
 * 枚举组合、二进制枚举、深度优先搜索
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0401.Binary%20Watch/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/401.%20Binary%20Watch
 */
public class LT0401BinaryWatch {
    public List<String> readBinaryWatch(int turnedOn) {
        return new Method1.Solution().readBinaryWatch(turnedOn);
    }

    public List<String> readBinaryWatchV2(int turnedOn) {
        return new Method2.Solution().readBinaryWatch(turnedOn);
    }

    public List<String> readBinaryWatchV3(int turnedOn) {
        return new Method3.Solution().readBinaryWatch(turnedOn);
    }

    /**
     * 解法 1 · 枚举组合
     * 小时取值 $[0,12)$、分钟取值 $[0,60)$，合法时分只有 $720$ 种。题目要求点亮的灯数等于二进制中 $1$ 的个数之和，因此直接枚举每一对 $(i,j)$ 并统计 $1$ 的个数即可。 规模为常数，不必按灯位做组合再验证时分是否合法；先枚举合法读数、再对照 $turnedOn$，实现更短。 题目可以转换为求 $i \in [0, 12)$ 和 $j \in [0, 60)$ 的所有可能组合。 合法组合需要满足的条件是 $i$ 的二进制形式中 1 的个数加上 $j$ 的二进制形式中 1 的个数，结果等于 $turnedOn$。
     * 时间复杂度 O(1)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0401.Binary%20Watch/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<String> readBinaryWatch(int turnedOn) {
                List<String> ans = new ArrayList<>();
                for (int i = 0; i < 12; ++i) {
                    for (int j = 0; j < 60; ++j) {
                        if (Integer.bitCount(i) + Integer.bitCount(j) == turnedOn) {
                            ans.add(String.format("%d:%02d", i, j));
                        }
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 二进制枚举
     * 方法一按合法时分枚举。也可以把 $10$ 盏灯看成 $[0,2^{10})$ 的位掩码：高 $4$ 位为时、低 $6$ 位为分，再过滤 $h<12$、 $m<60$ 且 $popcount$ 等于 $turnedOn$。 一层循环即与灯位一一对应，语义更贴近「选哪些灯」，渐近复杂度不变。 我们可以利用 $10$ 个二进制位表示手表，其中前 $4$ 位代表小时，后 $6$ 位代表分钟。枚举 $[0, 2^{10})$ 中的每个数，判断其二进制表示中 1 的个数是否等于 $turnedOn$，如果是，则将其转换为时间格式加入答案中。
     * 时间复杂度 O(1)，空间复杂度 O(1)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0401.Binary%20Watch/README.md
     */
    public static class Method2 {
        public static class Solution {
            public List<String> readBinaryWatch(int turnedOn) {
                List<String> ans = new ArrayList<>();
                for (int i = 0; i < 1 << 10; ++i) {
                    int h = i >> 6, m = i & 0b111111;
                    if (h < 12 && m < 60 && Integer.bitCount(i) == turnedOn) {
                        ans.add(String.format("%d:%02d", h, m));
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 深度优先搜索
     * 时间 O(2^{10})，空间 O(2^{10})
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/401.%20Binary%20Watch
     */
    public static class Method3 {
        public static class Solution {
          public List<String> readBinaryWatch(int turnedOn) {
            List<String> ans = new LinkedList<>();

            for (int h = 0; h < 12; ++h)
              for (int m = 0; m < 60; ++m)
                if (Integer.bitCount(h) + Integer.bitCount(m) == turnedOn)
                  ans.add(h + (m < 10 ? ":0" : ":") + m);

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(401, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":401,\"name\":\"readBinaryWatch\",\"systemdesign\":false,\"examples\":[{\"inputs\":[1],\"expected\":[\"0:01\",\"0:02\",\"0:04\",\"0:08\",\"0:16\",\"0:32\",\"1:00\",\"2:00\",\"4:00\",\"8:00\"]},{\"inputs\":[9],\"expected\":[]}]}";
}

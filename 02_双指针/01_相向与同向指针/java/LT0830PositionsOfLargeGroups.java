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
 * LeetCode 830 · 较大分组的位置 / Positions of Large Groups · Easy
 * 配套笔记  ../LT_0830_双指针_较大分组的位置.md
 * 手算样例 1（参数列表 → 参考结果）  ["abbxxxxzzy"] → [[3,6]]
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #1978
 * https://leetcode.cn/problems/positions-of-large-groups/
 * 双指针、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0830.Positions%20of%20Large%20Groups/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/830.%20Positions%20of%20Large%20Groups
 */
public class LT0830PositionsOfLargeGroups {
    public List<List<Integer>> largeGroupPositions(String s) {
        return new Method1.Solution().largeGroupPositions(s);
    }

    public List<List<Integer>> largeGroupPositionsV2(String s) {
        return new Method2.Solution().largeGroupPositions(s);
    }

    /**
     * 解法 1 · 双指针
     * 大分组是长度至少为 $3$ 的连续相同字母段。串由小写字母组成，一次扫描找出所有这样的区间即可。 双指针圈定每一段，长度达到 $3$ 则记下起止下标，然后跳到下一段。
     * 时间复杂度 O(n)。其中 n 为字符串 s 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0830.Positions%20of%20Large%20Groups/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<List<Integer>> largeGroupPositions(String s) {
                int n = s.length();
                int i = 0;
                List<List<Integer>> ans = new ArrayList<>();
                // 边界自测  令 i 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？
                while (i < n) {
                    int j = i;
                    while (j < n && s.charAt(j) == s.charAt(i)) {
                        ++j;
                    }
                    if (j - i >= 3) {
                        ans.add(List.of(i, j - 1));
                    }
                    i = j;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 位运算
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/830.%20Positions%20of%20Large%20Groups
     */
    public static class Method2 {
        public static class Solution {
          public List<List<Integer>> largeGroupPositions(String s) {
            final int n = s.length();
            List<List<Integer>> ans = new ArrayList<>();

            for (int i = 0, j = 0; i < n; i = j) {
              while (j < n && s.charAt(j) == s.charAt(i))
                ++j;
              if (j - i >= 3)
                ans.add(Arrays.asList(i, j - 1));
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(830, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":830,\"name\":\"largeGroupPositions\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"abbxxxxzzy\"],\"expected\":[[3,6]]},{\"inputs\":[\"abc\"],\"expected\":[]},{\"inputs\":[\"abcdddeeeeaabbbcd\"],\"expected\":[[3,5],[6,9],[12,14]]},{\"inputs\":[\"aba\"],\"expected\":[]}]}";
}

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
 * LeetCode 2193 · 得到回文串的最少操作次数 / Minimum Number of Moves to Make Palindrome · Hard
 * 配套笔记  ../LT_2193_贪心_得到回文串的最少操作次数.md
 * 手算样例 1（参数列表 → 参考结果）  ["aabb"] → 2
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1857
 * https://leetcode.cn/problems/minimum-number-of-moves-to-make-palindrome/
 * 贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2193.Minimum%20Number%20of%20Moves%20to%20Make%20Palindrome/README.md
 */
public class LT2193MinimumNumberOfMovesToMakePalindrome {
    public int minMovesToMakePalindrome(String s) {
        return new Method1.Solution().minMovesToMakePalindrome(s);
    }

    /**
     * 解法 1 · 贪心
     * 相邻交换把串变成回文，保证有解。交换次数等于把配对字符移到对称位置的距离之和。搜索全部交换序列过长， $n≤ 2000$ 可用 $O(n^2)$ 贪心。 固定左端字符 $a$，在右侧找最近的 $a$ 并邻接交换到右端，去掉头尾后变成子问题。若左侧字符在右侧没有配对（奇数次字符），则把它换到正中，代价为到中点的距离。 每次对外层字母配对不劣于先处理内层，因而该贪心最优。
     * 直接寻找配对字符并模拟移动最多 O(n²) 时间，可变字符数组 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2193.Minimum%20Number%20of%20Moves%20to%20Make%20Palindrome/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minMovesToMakePalindrome(String s) {
                int n = s.length();
                int ans = 0;
                char[] cs = s.toCharArray();
                for (int i = 0, j = n - 1; i < j; ++i) {
                    boolean even = false;
                    for (int k = j; k != i; --k) {
                        if (cs[i] == cs[k]) {
                            even = true;
                            for (; k < j; ++k) {
                                char t = cs[k];
                                cs[k] = cs[k + 1];
                                cs[k + 1] = t;
                                ++ans;
                            }
                            --j;
                            break;
                        }
                    }
                    if (!even) {
                        ans += n / 2 - i;
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2193, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2193,\"name\":\"minMovesToMakePalindrome\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"aabb\"],\"expected\":2},{\"inputs\":[\"letelt\"],\"expected\":2}]}";
}

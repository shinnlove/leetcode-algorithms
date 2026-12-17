package com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.fixed;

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
 * LeetCode 2379 · 得到 K 个黑块的最少涂色次数 / Minimum Recolors to Get K Consecutive Black Blocks · Easy
 * 配套笔记  ../LT_2379_滑动窗口_得到_K_个黑块的最少涂色次数.md
 * 手算样例 1（参数列表 → 参考结果）  ["WBBWWBBWBW",7] → 3
 * 自测  首个完整窗口只需要加入元素。下一次滑动时，离开窗口的是哪一项？
 * 03_滑动窗口 / 02_定长窗口 · 全局 #797
 * https://leetcode.cn/problems/minimum-recolors-to-get-k-consecutive-black-blocks/
 * 滑动窗口、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2379.Minimum%20Recolors%20to%20Get%20K%20Consecutive%20Black%20Blocks/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-recolors-to-get-k-consecutive-black-blocks.md
 */
public class LT2379MinimumRecolorsToGetKConsecutiveBlackBlocks {
    public int minimumRecolors(String blocks, int k) {
        return new Method1.Solution().minimumRecolors(blocks, k);
    }

    public int minimumRecolorsV2(String blocks, int k) {
        return new Method2.Solution().minimumRecolors(blocks, k);
    }

    /**
     * 解法 1 · 滑动窗口
     * 把某一段长 $k$ 的窗口染成全黑，代价等于其中白块个数。扫描所有窗口即可，不必搜索染色方案。 先统计前 $k$ 个白块，再滑窗加减两端，维护白块数的最小值。 我们观察发现，题目实际上求的是一个 $k$ 大小的滑动窗口中白色块的最小数量。 因此，我们只需要遍历字符串 $blocks$，用一个变量 $cnt$ 统计当前窗口中白色块的数量，然后用一个变量 $ans$ 维护最小值即可。 遍历结束后即可得到答案。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 blocks 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2379.Minimum%20Recolors%20to%20Get%20K%20Consecutive%20Black%20Blocks/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minimumRecolors(String blocks, int k) {
                int cnt = 0;
                for (int i = 0; i < k; ++i) {
                    // 1. 样例 1 中，观察本行执行后 cnt 的变化（节选）  1 → 1 → 1 → 2。
                    cnt += blocks.charAt(i) == 'W' ? 1 : 0;
                }
                int ans = cnt;
                for (int i = k; i < blocks.length(); ++i) {
                    cnt += blocks.charAt(i) == 'W' ? 1 : 0;
                    cnt -= blocks.charAt(i - k) == 'W' ? 1 : 0;
                    // 2. ans 是滚动维护的历史最小值。新候选 cnt 不能改进时保留原值。
                    ans = Math.min(ans, cnt);
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 枚举所有候选
     * We need to find a window of `k` consecutive blocks that requires the fewest recolors to become all black. A recolor is needed for each white block ('W') in the window. We can check every possible window of size `k` and count the white blocks in each, keeping track of the minimum count.
     * 时间: O(n * k) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-recolors-to-get-k-consecutive-black-blocks.md
     */
    public static class Method2 {
        public static class Solution {
            public int minimumRecolors(String blocks, int k) {
                int res = blocks.length();
                for (int i = 0; i <= blocks.length() - k; i++) {
                    int count_w = 0;
                    for (int j = i; j < i + k; j++) {
                        if (blocks.charAt(j) == 'W') {
                            // 1. 样例 1 中，观察本行执行后 count_w 的变化（节选）  1 → 2 → 3 → 1。
                            count_w++;
                        }
                    }
                    // 2. res 是滚动维护的历史最小值。新候选 count_w 不能改进时保留原值。
                    res = Math.min(res, count_w);
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2379, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2379,\"name\":\"minimumRecolors\",\"systemdesign\":false,\"examples\":[{\"inputs\":[\"WBBWWBBWBW\",7],\"expected\":3},{\"inputs\":[\"WBWBBBW\",2],\"expected\":0}]}";
}

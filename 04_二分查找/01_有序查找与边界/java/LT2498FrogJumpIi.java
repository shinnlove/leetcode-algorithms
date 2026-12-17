package com.shinnlove.springall.algorithm.leetcode.binarysearch_04.boundary;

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
 * LeetCode 2498 · 青蛙过河 II / Frog Jump II · Medium
 * 配套笔记  ../LT_2498_二分查找_青蛙过河_II.md
 * 手算样例 1（参数列表 → 参考结果）  [[0,2,5,6,7]] → 5
 * 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
 * 04_二分查找 / 01_有序查找与边界 · 全局 #1136
 * https://leetcode.cn/problems/frog-jump-ii/
 * 脑筋急转弯
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2498.Frog%20Jump%20II/README.md
 */
public class LT2498FrogJumpIi {
    public int maxJump(int[] stones) {
        return new Method1.Solution().maxJump(stones);
    }

    /**
     * 解法 1 · 脑筋急转弯
     * 去程与回程必须访问所有石块且方向各一次，最小化最大跳距。 $n ≤ 10^5$，最优是间隔跳：去程走偶数下标，回程走奇数（或反之），最大跨度即相邻隔一块的距离，还要计入第一步 $stones[1]-stones[0]$。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 stones 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2498.Frog%20Jump%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxJump(int[] stones) {
                int ans = stones[1] - stones[0];
                for (int i = 2; i < stones.length; ++i) {
                    // ans 是滚动维护的历史最大值。新候选 stones[i] - stones[i - 2] 不能改进时保留原值。
                    ans = Math.max(ans, stones[i] - stones[i - 2]);
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2498, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2498,\"name\":\"maxJump\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[0,2,5,6,7]],\"expected\":5},{\"inputs\":[[0,3,9]],\"expected\":9}]}";
}

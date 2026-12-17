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
 * LeetCode 3075 · 幸福值最大化的选择方案 / Maximize Happiness of Selected Children · Medium
 * 配套笔记  ../LT_3075_贪心_幸福值最大化的选择方案.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3],2] → 4
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1461
 * https://leetcode.cn/problems/maximize-happiness-of-selected-children/
 * 贪心 + 排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3075.Maximize%20Happiness%20of%20Selected%20Children/README.md
 */
public class LT3075MaximizeHappinessOfSelectedChildren {
    public long maximumHappinessSum(int[] happiness, int k) {
        return new Method1.Solution().maximumHappinessSum(happiness, k);
    }

    /**
     * 解法 1 · 贪心 + 排序
     * 每次选一个孩子，其余未选者幸福值减 $1$（不低于 $0$）。 $n ≤ 2 × 10^5$，选 $k$ 个。 后选的人会被前面的选择连减多次，因此应先选当前幸福值更大者，第 $i$ 个被选者实际贡献 $max(h-i,0)$。 降序排序后取前 $k$ 项按上式求和。
     * 时间复杂度 O(n log n + k)，空间复杂度 O(log n)。其中 n 是数组 happiness 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3075.Maximize%20Happiness%20of%20Selected%20Children/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long maximumHappinessSum(int[] happiness, int k) {
                // 1. 先确定 happiness 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
                Arrays.sort(happiness);
                long ans = 0;
                for (int i = 0, n = happiness.length; i < k; ++i) {
                    int x = happiness[n - i - 1] - i;
                    // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  3 → 4。
                    ans += Math.max(x, 0);
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3075, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3075,\"name\":\"maximumHappinessSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3],2],\"expected\":4},{\"inputs\":[[1,1,1,1],2],\"expected\":1},{\"inputs\":[[2,3,4,5],1],\"expected\":5}]}";
}

package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;
import java.util.Arrays;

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
 * LeetCode 594 · 最长和谐子序列 / Longest Harmonious Subsequence · Easy
 * 配套笔记  ../LT_0594_数组与哈希_最长和谐子序列.md
 * 候选值只能相差一，比较相邻频次。
 * 手算样例 1（参数列表 → 参考结果）  [[1,3,2,2,5,2,3,7]] → 5
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #458
 * https://leetcode.cn/problems/longest-harmonious-subsequence/
 * 哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0594.Longest%20Harmonious%20Subsequence/README.md
 */
public class LT0594LongestHarmoniousSubsequence {
    public int findLHS(int[] nums) {
        return new Method1.Solution().findLHS(nums);
    }

    /**
     * 解法 1 · 哈希表
     * 和谐子序列的最大值与最小值之差恰为 $1$。子序列可打乱顺序，因此只关心取值。枚举所有子序列不现实。 计数每个值的出现次数。对每个 $x$，若 $x+1$ 也出现，则 $cnt[x]+cnt[x+1]$ 就是以这两值为元素的最长和谐子序列。取这些长度的最大。 我们可以用一个哈希表 $cnt$ 记录数组 $nums$ 中每个元素出现的次数，然后遍历哈希表中的每个键值对 $(x, c)$，如果哈希表中存在键 $x + 1$，那么 $nums$ 中元素 $x$ 和 $x + 1$ 出现的次数之和 $c + cnt[x + 1]$ 就是一个和谐子序列，我们只需要在所有和谐子序列中找到最大的长度即可。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0594.Longest%20Harmonious%20Subsequence/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int findLHS(int[] nums) {
                Map<Integer, Integer> cnt = new HashMap<>();
                for (int x : nums) {
                    // 1. cnt 用 x 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    cnt.merge(x, 1, Integer::sum);
                }
                int ans = 0;
                for (Map.Entry<Integer, Integer> e : cnt.entrySet()) {
                    int x = e.getKey(), c = e.getValue();
                    if (cnt.containsKey(x + 1)) {
                        // 2. ans 是滚动维护的历史最大值。新候选 c + cnt.get(x + 1) 不能改进时保留原值。
                        ans = Math.max(ans, c + cnt.get(x + 1));
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 排序
     * L 为所有输入字符总数。字符频次或映射的处理通常期望 O(L)，辅助最多 O(L)；对每条字符串排序的实现可用 O(L log(L+1)) 作上界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0501_0600/s0594_longest_harmonious_subsequence/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int findLHS(int[] nums) {
                // 1. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(nums);
                int max = 0;
                int lastN = 0;
                int curN = 1;
                int cur = nums[0];
                for (int i = 1; i < nums.length; i++) {
                    if (nums[i] > cur) {
                        if (lastN > 0 && curN > 0 && lastN + curN > max) {
                            max = lastN + curN;
                        }
                        // if diff more than 1, don't count
                        lastN = nums[i] - cur == 1 ? curN : 0;
                        curN = 1;
                        // 2. 样例 1 中，观察本行执行后 cur 的变化（节选）  2 → 3 → 5 → 7。
                        cur = nums[i];
                    } else {
                        curN++;
                    }
                }
                if (lastN > 0 && curN > 0 && lastN + curN > max) {
                    max = lastN + curN;
                }
                return max;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(594, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":594,\"name\":\"findLHS\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,3,2,2,5,2,3,7]],\"expected\":5},{\"inputs\":[[1,2,3,4]],\"expected\":2},{\"inputs\":[[1,1,1,1]],\"expected\":0}]}";
}

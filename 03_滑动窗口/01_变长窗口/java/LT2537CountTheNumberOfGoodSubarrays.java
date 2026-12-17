package com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.variable;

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
 * LeetCode 2537 · 统计好子数组的数目 / Count the Number of Good Subarrays · Medium
 * 配套笔记  ../LT_2537_滑动窗口_统计好子数组的数目.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,1,1,1,1],10] → 1
 * 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
 * 03_滑动窗口 / 01_变长窗口 · 全局 #783
 * https://leetcode.cn/problems/count-the-number-of-good-subarrays/
 * 哈希表 + 双指针、哈希计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2537.Count%20the%20Number%20of%20Good%20Subarrays/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/328/c/README.md
 */
public class LT2537CountTheNumberOfGoodSubarrays {
    public long countGood(int[] nums, int k) {
        return new Method1.Solution().countGood(nums, k);
    }

    public long countGoodV2(int[] nums, int k) {
        return new Method2.Solution().countGood(nums, k);
    }

    /**
     * 解法 1 · 哈希表 + 双指针
     * 子数组“好”当且仅当其中相同元素对不少于 $k$。枚举左右端点再统计对数是立方或平方级， $n≤ 10^5$ 不可行。 对数随窗口增大而单调不减。右端点右移时，新元素 $x$ 贡献已有的 $cnt[x]$ 对。左端点尽量右移，只要移出后对数仍至少为 $k$。此时 $[0,i]$ 都可作为左端，答案加上 $i+1$。 如果一个子数组中包含 $k$ 对相同的元素，那么这个子数组一定包含至少 $k$ 对相同的元素。 我们用一个哈希表 $cnt$ 统计窗口内数组元素出现的次数，用 $cur$ 统计窗口内相同元素的对数，用 $i$ 维护窗口的左端点。 遍历数组 $nums$，我们将当前元素 $x$ 作为右端点，那么窗口内相同元素的对数将增加 $cnt[x]$，同时将 $x$ 的出现次数加一，即 $cnt[x] ≤ftarrow cnt[x] + 1$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2537.Count%20the%20Number%20of%20Good%20Subarrays/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long countGood(int[] nums, int k) {
                // 子数组“好”当且仅当其中相同元素对不少于 k。枚举左右端点再统计对数是立方或平方级， n\le 10^5 不可行。 对数随窗口增大而单调不减。右端点右移时，新元素 x 贡献已有的 cnt[x] 对。左端点尽量右移，只要移出后对数仍至少为 k。此时 [0,i] 都可作为左端，答案加上 i+1。
                Map<Integer, Integer> cnt = new HashMap<>();
                long ans = 0, cur = 0;
                int i = 0;
                for (int x : nums) {
                    // 1. cnt 用 x 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    cur += cnt.merge(x, 1, Integer::sum) - 1;
                    while (cur - cnt.get(nums[i]) + 1 >= k) {
                        cur -= cnt.merge(nums[i++], -1, Integer::sum);
                    }
                    if (cur >= k) {
                        // 2. 本轮对 ans 的贡献是 i + 1。手推时保留累加前后的两个值，检查是否多算了一次。
                        ans += i + 1;
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 哈希计数
     * 前置知识：滑动窗口【基础算法精讲 03】。 核心思路： 1. 如果窗口中有 $c$ 个元素 $x$，再进来一个 $x$，会新增 $c$ 个相等数对。 2. 如果窗口中有 $c$ 个元素 $x$，再去掉一个 $x$，会减少 $c-1$ 个相等数对。 用一个哈希表 $cnt$ 维护子数组（窗口）中的每个元素的出现次数，以及相同数对的个数 $pairs$。 外层循环：从小到大枚举子数组右端点 $right$。现在准备把 $x=nums[right]$ 移入窗口，那么窗口中有 $cnt[x]$ 个数和 $x$ 相同，所以 $pairs$ 会增加 $cnt[x]$。然后把 $cnt[x]$ 加一。 内层循环：如果发现 $pairs≥ k$，说明子数组符合要求，右移左端点 $left$，先把 $cnt[nums[left]]$ 减少一，然后把 $pairs$ 减少 $cnt[nums[left]]$。
     * 时间复杂度：O(n)，其中 n 为 nums 的长度。虽然写了个二重循环，但是内层循环中对 left 加一的总执行次数不会超过 n 次，所以总的时间复杂度为 O(n)。 空间复杂度：O(n)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/328/c/README.md
     */
    public static class Method2 {
        public static class Solution {
            public long countGood(int[] nums, int k) {
                long ans = 0;
                Map<Integer, Integer> cnt = new HashMap<>();
                int pairs = 0;
                int left = 0;
                for (int x : nums) {
                    // 1. 查 cnt 时，键 x 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    int c = cnt.getOrDefault(x, 0);
                    pairs += c; // 进
                    cnt.put(x, c + 1);
                    while (pairs >= k) {
                        x = nums[left];
                        c = cnt.get(x);
                        pairs -= c - 1; // 出
                        cnt.put(x, c - 1);
                        left++;
                    }
                    // 2. 本轮对 ans 的贡献是 left。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += left;
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2537, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2537,\"name\":\"countGood\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,1,1,1,1],10],\"expected\":1},{\"inputs\":[[3,1,4,3,2,2,4],2],\"expected\":4}]}";
}

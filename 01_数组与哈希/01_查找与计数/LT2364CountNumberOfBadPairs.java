package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;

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
 * LeetCode 2364 · 统计坏数对的数目 / Count Number of Bad Pairs · Medium
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1059
 * https://leetcode.cn/problems/count-number-of-bad-pairs/
 * 式子转换 + 哈希表、枚举所有候选
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2364.Count%20Number%20of%20Bad%20Pairs/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-number-of-bad-pairs.md
 */
public class LT2364CountNumberOfBadPairs {
    public long countBadPairs(int[] nums) {
        return new Method1.Solution().countBadPairs(nums);
    }

    public long countBadPairsV2(int[] nums) {
        return new Method2.Solution().countBadPairs(nums);
    }

    /**
     * 解法 1 · 式子转换 + 哈希表
     * 坏数对满足 $j-i \ne nums[j]-nums[i]$，即 $i-nums[i] \ne j-nums[j]$。 $n ≤ 10^5$，应统计互补的好对。 从左到右扫描，当前下标 $i$ 与此前同余 $i-nums[i]$ 的个数之差即新增坏对，再把该键加一。前缀计数避免双重循环。 根据题目描述，我们可以得知，对于任意的 $i \lt j$，如果 $j - i \neq nums[j] - nums[i]$，则 $(i, j)$ 是一个坏数对。 我们可以将式子转换为 $i - nums[i] \neq j - nums[j]$。这启发我们用哈希表 $cnt$ 来统计 $i - nums[i]$ 的出现次数。 遍历数组，对于当前元素 $nums[i]$，我们将 $i - cnt[i - nums[i]]$ 加到答案中，然后将 $i - nums[i]$ 的出现次数加 $1$。 最后，我们返回答案即可。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2364.Count%20Number%20of%20Bad%20Pairs/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long countBadPairs(int[] nums) {
                // 坏数对满足 j-i \ne nums[j]-nums[i]，即 i-nums[i] \ne j-nums[j]。 n \le 10^5，应统计互补的好对。 从左到右扫描，当前下标 i 与此前同余 i-nums[i] 的个数之差即新增坏对，再把该键加一。前缀计数避免双重循环。
                Map<Integer, Integer> cnt = new HashMap<>();
                long ans = 0;
                for (int i = 0; i < nums.length; ++i) {
                    int x = i - nums[i];
                    ans += i - cnt.merge(x, 1, Integer::sum) + 1;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 枚举所有候选
     * A bad pair is defined as `i < j` where `j - i != nums[j] - nums[i]`. We can check every possible pair of indices and count how many satisfy this condition.
     * 时间: O(n ^ 2) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-number-of-bad-pairs.md
     */
    public static class Method2 {
        public static class Solution {
            public long countBadPairs(int[] nums) {
                int n = nums.length;
                long res = 0;
                for (int i = 0; i < n - 1; i++) {
                    for (int j = i + 1; j < n; j++) {
                        if (j - i != nums[j] - nums[i]) {
                            res++;
                        }
                    }
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2364, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2364,\"name\":\"countBadPairs\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[4,1,3,3]],\"expected\":5},{\"inputs\":[[1,2,3,4,5]],\"expected\":0}]}";
}

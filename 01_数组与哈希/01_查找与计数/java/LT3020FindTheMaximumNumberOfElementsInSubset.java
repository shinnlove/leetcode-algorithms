package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;
import java.util.HashMap;
import java.util.Map;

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
 * LeetCode 3020 · 子集中元素的最大数量 / Find the Maximum Number of Elements in Subset · Medium
 * 配套笔记  ../LT_3020_数组与哈希_子集中元素的最大数量.md
 * 手算样例 1（参数列表 → 参考结果）  [[5,4,1,2,2]] → 3
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #747
 * https://leetcode.cn/problems/find-the-maximum-number-of-elements-in-subset/
 * 哈希表 + 枚举
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3020.Find%20the%20Maximum%20Number%20of%20Elements%20in%20Subset/README.md
 */
public class LT3020FindTheMaximumNumberOfElementsInSubset {
    public int maximumLength(int[] nums) {
        return new Method1.Solution().maximumLength(nums);
    }

    /**
     * 解法 1 · 哈希表 + 枚举
     * 子集须排成 $x, x^2, x^4, \ldots, x^{2^{k}}, \ldots, x^4, x^2, x$，长度为奇数， $n ≤ 10^5$。枚举所有子集不可行。 链由反复平方确定，中间元素只出现一次，其余每个值需要偶数次。从每个 $x$ 沿平方走，直到次数不足 $2$。 $x=1$ 的平方链退化，单独按「尽量取奇数长度」处理。哈希表提供 $O(1)$ 次数查询。 我们用一个哈希表 $cnt$ 记录数组 $nums$ 中每个元素出现的次数。对于每个元素 $x$，我们可以将其不断平方，直到其值在哈希表 $cnt$ 中的出现次数小于 $2$ 为止。此时，我们判断 $x$ 在哈希表 $cnt$ 中的出现次数是否为 $1$，如果是则说明 $x$ 仍然可以被选入子集中，否则我们需要从子集中删除一个元素，确保子集个数为奇数。然后我们更新答案。继续枚举下一个元素。 注意我们需要特殊处理 $x = 1$ 的情况。
     * 时间复杂度 O(n log log M)，空间复杂度 O(n)。其中 n 和 M 分别是数组 nums 的长度和数组 nums 中的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3020.Find%20the%20Maximum%20Number%20of%20Elements%20in%20Subset/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maximumLength(int[] nums) {
                // 子集须排成 x, x^2, x^4, \ldots, x^{2^{k}}, \ldots, x^4, x^2, x，长度为奇数， n \le 10^5。枚举所有子集不可行。 链由反复平方确定，中间元素只出现一次，其余每个值需要偶数次。从每个 x 沿平方走，直到次数不足 2。 x=1 的平方链退化，单独按「尽量取奇数长度」处理。哈希表提供 O(1) 次数查询。
                Map<Long, Integer> cnt = new HashMap<>();
                for (int x : nums) {
                    // 1. cnt 用 (long) x 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    cnt.merge((long) x, 1, Integer::sum);
                }
                Integer t = cnt.remove(1L);
                int ans = t == null ? 0 : t - (t % 2 ^ 1);
                for (long x : cnt.keySet()) {
                    t = 0;
                    // 2. 查 cnt 时，键 x 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    while (cnt.getOrDefault(x, 0) > 1) {
                        x = x * x;
                        t += 2;
                    }
                    // 3. 查 cnt 时，键 x 不存在就按 -1 处理。仅读取默认值不会向表里插入新键。
                    t += cnt.getOrDefault(x, -1);
                    ans = Math.max(ans, t);
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 哈希表
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3001_3100/s3020_find_the_maximum_number_of_elements_in_subset/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int maximumLength(int[] nums) {
                return withHashMap(nums);
            }

            private int withHashMap(int[] nums) {
                Map<Integer, Integer> map = new HashMap<>();
                for (int i : nums) {
                    // 1. 查 map 时，键 i 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    map.put(i, map.getOrDefault(i, 0) + 1);
                }
                int ans = 0;
                if (map.containsKey(1)) {
                    if (map.get(1) % 2 == 0) {
                        ans = map.get(1) - 1;
                    } else {
                        ans = map.get(1);
                    }
                }
                for (int key : map.keySet()) {
                    if (key == 1) {
                        continue;
                    }
                    int len = findSeries(map, key);
                    // 2. ans 是滚动维护的历史最大值。新候选 len 不能改进时保留原值。
                    ans = Math.max(ans, len);
                }
                return ans;
            }

            private int findSeries(Map<Integer, Integer> map, int key) {
                // 3. 样例 1 中，观察本行执行后 sqr 的变化（节选）  4 → 16 → 16 → 25。
                int sqr = key * key;
                if (map.containsKey(sqr)) {
                    if (map.get(key) >= 2) {
                        return 2 + findSeries(map, sqr);
                    } else {
                        return 1;
                    }
                } else {
                    return 1;
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3020, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3020,\"name\":\"maximumLength\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[5,4,1,2,2]],\"expected\":3},{\"inputs\":[[1,3,2,4]],\"expected\":1}]}";
}

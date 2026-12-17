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
 * LeetCode 2190 · 数组中紧跟 key 之后出现最频繁的数字 / Most Frequent Number Following Key In an Array · Easy
 * 配套笔记  ../LT_2190_数组与哈希_数组中紧跟_key_之后出现最频繁的数字.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,100,200,1,100],1] → 100
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1918
 * https://leetcode.cn/problems/most-frequent-number-following-key-in-an-array/
 * 遍历计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2190.Most%20Frequent%20Number%20Following%20Key%20In%20an%20Array/README.md
 */
public class LT2190MostFrequentNumberFollowingKeyInAnArray {
    public int mostFrequent(int[] nums, int key) {
        return new Method1.Solution().mostFrequent(nums, key);
    }

    /**
     * 解法 1 · 遍历计数
     * 统计每个紧跟在 $key$ 之后的值出现次数，返回最频繁者（保证唯一）。一次扫描相邻对即可。 对 $nums$ 的相邻对，若左元等于 $key$ 则给右元计数，并维护当前最大值对应的答案。 哈希表大小不超过值域。
     * 时间复杂度 O(n)，空间复杂度 O(M)。其中 n 和 M 分别为数组 nums 的长度和数组 nums 中元素的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2190.Most%20Frequent%20Number%20Following%20Key%20In%20an%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int mostFrequent(int[] nums, int key) {
                int[] cnt = new int[1001];
                int ans = 0, mx = 0;
                for (int i = 0; i < nums.length - 1; ++i) {
                    if (nums[i] == key) {
                        if (mx < ++cnt[nums[i + 1]]) {
                            // 样例 1 中，观察本行执行后 mx 的变化（节选）  1 → 2。
                            mx = cnt[nums[i + 1]];
                            ans = nums[i + 1];
                        }
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 哈希表
     * 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/thirdthousand/_2190.java
     */
    public static class Method2 {
        public static class Solution {
        public int mostFrequent(int[] nums, int key) {
            Map<Integer, Integer> map = new HashMap<>();
            for (int i = 0; i < nums.length - 1; i++) {
                if (nums[i] == key) {
                    // 查 map 时，键 nums[i + 1] 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    map.put(nums[i + 1], map.getOrDefault(nums[i + 1], 0) + 1);
                }
            }
            int most = 0;
            int ans = 0;
            for (int k : map.keySet()) {
                if (map.get(k) > most) {
                    ans = k;
                    most = map.get(k);
                }
            }
            return ans;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2190, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2190,\"name\":\"mostFrequent\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,100,200,1,100],1],\"expected\":100},{\"inputs\":[[2,2,2,2,3],2],\"expected\":2}]}";
}

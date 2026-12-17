package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;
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
 * LeetCode 3785 · 避免禁用值的最小交换次数 / Minimum Swaps to Avoid Forbidden Values · Hard
 * 配套笔记  ../LT_3785_贪心_避免禁用值的最小交换次数.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3],[3,2,1]] → 1
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1809
 * https://leetcode.cn/problems/minimum-swaps-to-avoid-forbidden-values/
 * 多数投票与冲突配对
 * https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-swaps-to-avoid-forbidden-values.cpp
 */
public class LT3785MinimumSwapsToAvoidForbiddenValues {
    public int minSwaps(int[] nums,int[] forbidden) {
        return new Method1.Solution().minSwaps(nums, forbidden);
    }

    /**
     * 解法 1 · 多数投票与冲突配对
     * 先只在冲突位置确定可能的多数值，再判断非冲突位置能否替它吸收多余冲突。一次交换最多处理两个坏位置，也最多处理一个这个多数值的冲突。
     * 时间 O(n)，空间 O(1)
     * 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-swaps-to-avoid-forbidden-values.cpp
     */
    public static class Method1 {
        public static class Solution {
            public int minSwaps(int[] nums,int[] forbidden){
                int candidate=0,balance=0,bad=0;
                for(int i=0;i<nums.length;i++) if(nums[i]==forbidden[i]){
                    bad++; if(balance==0) candidate=nums[i]; balance+=nums[i]==candidate?1:-1;
                }
                int majority=0,available=0;
                for(int i=0;i<nums.length;i++){
                    if(nums[i]==candidate && forbidden[i]==candidate) majority++;
                    if(nums[i]!=candidate && forbidden[i]!=candidate) available++;
                }
                return majority>available?-1:Math.max(majority,(bad+1)/2);
            }
        }
    }


    /**
     * 解法 2 · 哈希表
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3701_3800/s3785_minimum_swaps_to_avoid_forbidden_values/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int minSwaps(int[] nums, int[] forbidden) {
                int n = nums.length;
                Map<Integer, Integer> map = new HashMap<>();
                for (int num : nums) {
                    // 1. 查 map 时，键 num 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    map.put(num, map.getOrDefault(num, 0) + 1);
                }
                for (int num : forbidden) {
                    // 2. 样例 1 中，观察本行执行后 map 的变化（节选）  {1:1,2:1,3:2} → {1:1,2:2,3:2} → {1:2,2:2,3:2}。
                    map.put(num, map.getOrDefault(num, 0) + 1);
                }
                for (int val : map.values()) {
                    if (val > n) {
                        return -1;
                    }
                }
                Map<Integer, Integer> map2 = new HashMap<>();
                int total = 0;
                for (int i = 0; i < n; i++) {
                    if (nums[i] == forbidden[i]) {
                        // 3. 查 map2 时，键 nums[i] 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                        map2.put(nums[i], map2.getOrDefault(nums[i], 0) + 1);
                        total++;
                    }
                }
                if (total == 0) {
                    return 0;
                }
                int maxSwaps = 0;
                for (int num : map2.values()) {
                    // 4. maxSwaps 是滚动维护的历史最大值。新候选 num 不能改进时保留原值。
                    maxSwaps = Math.max(maxSwaps, num);
                }
                return Math.max(maxSwaps, (total + 1) / 2);
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3785, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3785,\"name\":\"minSwaps\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3],[3,2,1]],\"expected\":1},{\"inputs\":[[4,6,6,5],[4,6,5,5]],\"expected\":2},{\"inputs\":[[7,7],[8,7]],\"expected\":-1},{\"inputs\":[[1,2],[2,1]],\"expected\":0}]}";
}

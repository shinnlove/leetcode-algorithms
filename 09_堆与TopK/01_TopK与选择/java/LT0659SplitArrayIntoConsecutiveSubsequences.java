package com.shinnlove.springall.algorithm.leetcode.heap_09.topk;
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
 * LeetCode 659 · 分割数组为连续子序列 / Split Array into Consecutive Subsequences · Medium
 * 配套笔记  ../LT_0659_堆与TopK_分割数组为连续子序列.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,3,4,5]] → true
 * 自测  检查 k 恰好为 1 以及两个候选优先级相同的情况，确认留下的是题目要求的候选。
 * 09_堆与TopK / 01_TopK与选择 · 全局 #1254
 * https://leetcode.cn/problems/split-array-into-consecutive-subsequences/
 * 哈希表 + 优先队列（小根堆）
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0659.Split%20Array%20into%20Consecutive%20Subsequences/README.md
 */
public class LT0659SplitArrayIntoConsecutiveSubsequences {
    public boolean isPossible(int[] nums) {
        return new Method1.Solution().isPossible(nums);
    }

    /**
     * 解法 1 · 哈希表 + 优先队列（小根堆）
     * 要把数组拆成若干长度至少为 $3$ 的连续递增子序列。贪心「总是开新序列」可能让短序列无法延长。 哈希表把结尾为 $v$ 的各序列长度放进小根堆。当前值优先接到 $v-1$ 的最短序列上，否则新开长度为 $1$ 的序列。最后堆顶都不小于 $3$ 则可行。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0659.Split%20Array%20into%20Consecutive%20Subsequences/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean isPossible(int[] nums) {
                Map<Integer, PriorityQueue<Integer>> d = new HashMap<>();
                for (int v : nums) {
                    if (d.containsKey(v - 1)) {
                        // 1. 样例 1 中，观察本行执行后 q 的变化（节选）  [1] → [2] → [1,3] → [2]。
                        var q = d.get(v - 1);
                        // 2. 只有第一次遇到键 v 才创建并写入 d，后续操作都复用同一份值。
                        d.computeIfAbsent(v, k -> new PriorityQueue<>()).offer(q.poll() + 1);
                        if (q.isEmpty()) {
                            d.remove(v - 1);
                        }
                    } else {
                        d.computeIfAbsent(v, k -> new PriorityQueue<>()).offer(1);
                    }
                }
                for (var v : d.values()) {
                    if (v.peek() < 3) {
                        return false;
                    }
                }
                return true;
            }
        }
    }


    /**
     * 解法 2 · 逐项维护状态
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0601_0700/s0659_split_array_into_consecutive_subsequences/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public boolean isPossible(int[] nums) {
                int[] element = new int[2001];
                for (int num : nums) {
                    // 1. element 以 num + 1000 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    element[num + 1000] += 1;
                }
                for (int i = 0; i < element.length; i++) {
                    while (element[i] > 0) {
                        int length = 1;
                        while (i + length < element.length
                                && element[i + length] >= element[i + length - 1]) {
                            // 2. 样例 1 中，观察本行执行后 length 的变化（节选）  2 → 3 → 2 → 3。
                            length += 1;
                        }
                        if (length < 3) {
                            return false;
                        } else {
                            for (int j = i; j < i + length; j++) {
                                // 3. element 以 j 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                                element[j] -= 1;
                            }
                        }
                    }
                }
                return true;
            }
        }
    }


    /**
     * 解法 3 · 哈希表
     * 与首解相比，省去优先队列、显式栈。 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_659.java
     */
    public static class Method3 {
        public static class Solution {
        /*
         * reference: https://discuss.leetcode.com/topic/99187/java-o-n-time-o-n-space
         */
        public boolean isPossible(int[] nums) {
            Map<Integer, Integer> freqMap = new HashMap<>();
            for (int i : nums) {
                // 1. 查 freqMap 时，键 i 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                freqMap.put(i, freqMap.getOrDefault(i, 0) + 1);
            }
            Map<Integer, Integer> appendFreqMap = new HashMap<>();
            for (int i : nums) {
                if (freqMap.get(i) == 0) {
                    continue;
                } else if (appendFreqMap.getOrDefault(i, 0) > 0) {
                    appendFreqMap.put(i, appendFreqMap.get(i) - 1);
                    // 2. 查 appendFreqMap 时，键 i + 1 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    appendFreqMap.put(i + 1, appendFreqMap.getOrDefault(i + 1, 0) + 1);
                } else if (freqMap.getOrDefault(i + 1, 0) > 0
                        // 3. 查 freqMap 时，键 i + 2 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                        && freqMap.getOrDefault(i + 2, 0) > 0) {
                    freqMap.put(i + 1, freqMap.get(i + 1) - 1);
                    freqMap.put(i + 2, freqMap.get(i + 2) - 1);
                    // 4. 样例 1 中，观察本行执行后 appendFreqMap 的变化（节选）  {4:1} → {4:1,6:1}。
                    appendFreqMap.put(i + 3, appendFreqMap.getOrDefault(i + 3, 0) + 1);
                } else {
                    return false;
                }
                freqMap.put(i, freqMap.get(i) - 1);
            }
            return true;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(659, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":659,\"name\":\"isPossible\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,3,4,5]],\"expected\":true},{\"inputs\":[[1,2,3,3,4,4,5,5]],\"expected\":true},{\"inputs\":[[1,2,3,4,4,5]],\"expected\":false}]}";
}

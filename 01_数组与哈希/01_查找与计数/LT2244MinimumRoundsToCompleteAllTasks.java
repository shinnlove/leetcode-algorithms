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
 * LeetCode 2244 · 完成所有任务需要的最少轮数 / Minimum Rounds to Complete All Tasks · Medium
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1581
 * https://leetcode.cn/problems/minimum-rounds-to-complete-all-tasks/
 * 哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2244.Minimum%20Rounds%20to%20Complete%20All%20Tasks/README.md
 */
public class LT2244MinimumRoundsToCompleteAllTasks {
    public int minimumRounds(int[] tasks) {
        return new Method1.Solution().minimumRounds(tasks);
    }

    /**
     * 解法 1 · 哈希表
     * 每轮只能完成 $2$ 或 $3$ 个相同难度的任务，求最少轮数。不同难度互不影响，先按难度计数。某个难度出现 $1$ 次则无法完成。 出现 $v ≥ 2$ 次时，应尽量每轮做 $3$ 个： $⌊ v/3 ⌋$ 轮，若有余数再加一轮（余 $1$ 时把一组 $3$ 拆成两个 $2$）。对各难度求和。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 tasks 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2244.Minimum%20Rounds%20to%20Complete%20All%20Tasks/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minimumRounds(int[] tasks) {
                Map<Integer, Integer> cnt = new HashMap<>();
                for (int t : tasks) {
                    cnt.merge(t, 1, Integer::sum);
                }
                int ans = 0;
                for (int v : cnt.values()) {
                    if (v == 1) {
                        return -1;
                    }
                    ans += v / 3 + (v % 3 == 0 ? 0 : 1);
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 排序
     * 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2201_2300/s2244_minimum_rounds_to_complete_all_tasks/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int minimumRounds(int[] tasks) {
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(tasks);
                int rounds = 0;
                int c = 1;
                for (int i = 0; i < tasks.length - 1; i++) {
                    if (tasks[i] == tasks[i + 1]) {
                        c++;
                    } else {
                        if (c == 1) {
                            return -1;
                        }
                        if (c % 3 == 0) {
                            rounds += c / 3;
                        }
                        if (c % 3 >= 1) {
                            rounds += c / 3 + 1;
                        }
                        c = 1;
                    }
                }
                if (c == 1) {
                    return -1;
                }
                if (c % 3 == 0) {
                    rounds += c / 3;
                }
                if (c % 3 >= 1) {
                    rounds += c / 3 + 1;
                }
                return rounds;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2244, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2244,\"name\":\"minimumRounds\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,2,3,3,2,4,4,4,4,4]],\"expected\":4},{\"inputs\":[[2,3,3]],\"expected\":-1}]}";
}

package com.shinnlove.springall.algorithm.leetcode.heap_09.greedy;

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
 * LeetCode 2974 · 最小数字游戏 / Minimum Number Game · Easy
 * 配套笔记  ../LT_2974_堆与TopK_最小数字游戏.md
 * 手算样例 1（参数列表 → 参考结果）  [[5,4,2,3]] → [3,2,5,4]
 * 自测  加入一个新候选后，若资源限制被打破，应当舍弃哪一个？用两个优先级相反的候选检验。
 * 09_堆与TopK / 04_堆辅助贪心 · 全局 #1112
 * https://leetcode.cn/problems/minimum-number-game/
 * 模拟 + 优先队列（小根堆）、排序 + 交换
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2974.Minimum%20Number%20Game/README.md
 */
public class LT2974MinimumNumberGame {
    public int[] numberGame(int[] nums) {
        return new Method1.Solution().numberGame(nums);
    }

    public int[] numberGameV2(int[] nums) {
        return new Method2.Solution().numberGame(nums);
    }

    /**
     * 解法 1 · 模拟 + 优先队列（小根堆）
     * 每轮取出两个当前最小数，却按「先放较大、再放较小」写入答案。等价于反复弹出堆顶两个元素并交换顺序追加。 $n ≤ 100$ 且为偶数，堆模拟与题面过程一致。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2974.Minimum%20Number%20Game/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] numberGame(int[] nums) {
                PriorityQueue<Integer> pq = new PriorityQueue<>();
                for (int x : nums) {
                    // 样例 1 中，观察本行执行后 pq 的变化（节选）  [5] → [4,5] → [2,5,4] → [2,3,4,5]。
                    pq.offer(x);
                }
                int[] ans = new int[nums.length];
                int i = 0;
                while (!pq.isEmpty()) {
                    int a = pq.poll();
                    ans[i++] = pq.poll();
                    ans[i++] = a;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 排序 + 交换
     * 方法一维护堆，但全局最小值序列在排序后即确定：相邻的 $(a_{2i},a_{2i+1})$ 正是每轮弹出的一对。交换这两位后写入，无需动态结构。时间仍由排序主导。
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2974.Minimum%20Number%20Game/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int[] numberGame(int[] nums) {
                // 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(nums);
                for (int i = 0; i < nums.length; i += 2) {
                    int t = nums[i];
                    nums[i] = nums[i + 1];
                    nums[i + 1] = t;
                }
                return nums;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2974, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2974,\"name\":\"numberGame\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[5,4,2,3]],\"expected\":[3,2,5,4]},{\"inputs\":[[2,5]],\"expected\":[5,2]}]}";
}

package com.shinnlove.springall.algorithm.leetcode.dp_11.linear;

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
 * LeetCode 3660 · 跳跃游戏 IX / Jump Game IX · Medium
 * 配套笔记  ../LT_3660_动态规划_跳跃游戏_IX.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,1,3]] → [2,2,3]
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #1472
 * https://leetcode.cn/problems/jump-game-ix/
 * 动态规划
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3660.Jump%20Game%20IX/README.md
 */
public class LT3660JumpGameIx {
    public int[] maxValue(int[] nums) {
        return new Method1.Solution().maxValue(nums);
    }

    /**
     * 解法 1 · 动态规划
     * 从 $i$ 出发按规则跳跃，求能到达的最大值。直接模拟每点的跳跃链为平方级。 前缀最大值 $preMax[i]$ 是向左能「抬升」到的上界；右侧最小值 $sufMin$ 决定能否跨过 $i$ 继续向右。 从右往左：若 $preMax[i]>sufMin$，则 $i$ 能走到 $i+1$ 所能到的值，故 $ans[i]=ans[i+1]$；否则停留在 $preMax[i]$。再更新 $sufMin$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3660.Jump%20Game%20IX/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] maxValue(int[] nums) {
                int n = nums.length;
                int[] ans = new int[n];
                int[] preMax = new int[n];
                preMax[0] = nums[0];
                for (int i = 1; i < n; ++i) {
                    preMax[i] = Math.max(preMax[i - 1], nums[i]);
                }
                int sufMin = 1 << 30;
                for (int i = n - 1; i >= 0; --i) {
                    ans[i] = preMax[i] > sufMin ? ans[i + 1] : preMax[i];
                    // sufMin 是滚动维护的历史最小值。新候选 nums[i] 不能改进时保留原值。
                    sufMin = Math.min(sufMin, nums[i]);
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 状态递推
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3601_3700/s3660_jump_game_ix/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int[] maxValue(int[] nums) {
                int[] f = new int[nums.length];
                int cur = 0;
                for (int i = 0; i < nums.length; i++) {
                    // 1. cur 是滚动维护的历史最大值。新候选 nums[i] 不能改进时保留原值。
                    cur = Math.max(cur, nums[i]);
                    f[i] = cur;
                }
                int min = nums[nums.length - 1];
                for (int i = nums.length - 2; i >= 0; i--) {
                    if (f[i] > min) {
                        // 2. 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                        f[i] = Math.max(f[i], f[i + 1]);
                    }
                    // 3. min 是滚动维护的历史最小值。新候选 nums[i] 不能改进时保留原值。
                    min = Math.min(min, nums[i]);
                }
                return f;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3660, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3660,\"name\":\"maxValue\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,1,3]],\"expected\":[2,2,3]},{\"inputs\":[[2,3,1]],\"expected\":[3,3,3]}]}";
}

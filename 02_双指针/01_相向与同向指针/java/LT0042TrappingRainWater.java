package com.shinnlove.springall.algorithm.leetcode.twopointers_02.opposite;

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
 * LeetCode 42 · 接雨水 / Trapping Rain Water · Hard
 * 配套笔记  ../LT_0042_双指针_接雨水.md
 * 手算样例 1（参数列表 → 参考结果）  [[0,1,0,2,1,0,1,3,2,1,2,1]] → 6
 * 自测  每列可蓄水的高度由左右最高挡板中较低者决定，扣掉该列原有柱高才是水量。
 * 02_双指针 / 01_相向与同向指针 · 全局 #26
 * https://leetcode.cn/problems/trapping-rain-water/
 * 动态规划、栈、双指针
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0042.Trapping%20Rain%20Water/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/trapping-rain-water.md
 */
public class LT0042TrappingRainWater {
    public int trap(int[] height) {
        return new Method1.Solution().trap(height);
    }

    public int trapV2(int[] height) {
        return new Method2.Solution().trap(height);
    }

    public int trapV3(int[] height) {
        return new Method3.Solution().trap(height);
    }

    /**
     * 解法 1 · 动态规划
     * 位置 $i$ 能接的雨水量等于 $min(leftMax, rightMax) - height[i]$。若对每个 $i$ 都向左右重新扫描最高柱，时间复杂度为 $O(n^2)$。 $n ≤ 2 × 10^4$，容易超时。 左侧最高只取决于 $i$ 及其左边，右侧最高只取决于 $i$ 及其右边，都可以线性预处理。用两个数组分别记录每个位置「含自身」的左侧最高柱与右侧最高柱，再对每个位置取两侧最小值减去自身高度并求和。 我们定义 $left[i]$ 表示下标 $i$ 位置及其左边的最高柱子的高度，定义 $right[i]$ 表示下标 $i$ 位置及其右边的最高柱子的高度。那么下标 $i$ 位置能接的雨水量为 $min(left[i], right[i]) - height[i]$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0042.Trapping%20Rain%20Water/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int trap(int[] height) {
                // 位置 i 能接的雨水量等于 \min(leftMax, rightMax) - height[i]。若对每个 i 都向左右重新扫描最高柱，时间复杂度为 O(n^2)。 n \le 2 \times 10^4，容易超时。 左侧最高只取决于 i 及其左边，右侧最高只取决于 i 及其右边，都可以线性预处理。用两个数组分别记录每个位置「含自身」的左侧最高柱与右侧最高柱，再对每个位置取两侧最小值减去自身高度并求和。
                int n = height.length;
                int[] left = new int[n];
                int[] right = new int[n];
                left[0] = height[0];
                right[n - 1] = height[n - 1];
                for (int i = 1; i < n; ++i) {
                    left[i] = Math.max(left[i - 1], height[i]);
                    right[n - i - 1] = Math.max(right[n - i], height[n - i - 1]);
                }
                int ans = 0;
                for (int i = 0; i < n; ++i) {
                    // 样例 1 中，观察本行执行后 ans 的变化（节选）  0 → 0 → 1 → 1。
                    ans += Math.min(left[i], right[i]) - height[i];
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 栈
     * The stack helps us find places where water can collect. When we see a bar that is taller than the bar on top of the stack, it means we've found a right wall for a container. The bar we pop is the bottom, and the new top of the stack becomes the left wall. With a left wall, bottom, and right wall, we can calculate how much water fits in between. We keep doing this as long as the current bar keeps forming valid containers.
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/trapping-rain-water.md
     */
    public static class Method2 {
        public static class Solution {
            public int trap(int[] height) {
                if (height.length == 0) {
                    return 0;
                }

                Stack<Integer> stack = new Stack<>();
                int res = 0;

                for (int i = 0; i < height.length; i++) {
                    while (!stack.isEmpty() && height[i] >= height[stack.peek()]) {
                        int mid = height[stack.pop()];
                        if (!stack.isEmpty()) {
                            int right = height[i];
                            int left = height[stack.peek()];
                            int h = Math.min(right, left) - mid;
                            int w = i - stack.peek() - 1;
                            res += h * w;
                        }
                    }
                    // 样例 1 中，观察本行执行后 stack 的变化（节选）  [0] → [1] → [1,2] → [3]。
                    stack.push(i);
                }
                return res;
            }
        }
    }

    /**
     * 解法 3 · 双指针
     * Water at any position depends on the shorter wall between the left and right sides. So if the left wall is shorter, the right wall can't help us—water is limited by the left side. That means we safely move the left pointer inward and calculate how much water can be trapped there. Similarly, if the right wall is shorter, we move the right pointer left. As we move the pointers, we keep track of the highest wall seen so far on…
     * 时间: O(n) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/trapping-rain-water.md
     */
    public static class Method3 {
        public static class Solution {
            public int trap(int[] height) {
                if (height == null || height.length == 0) {
                    return 0;
                }

                // 1. r 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
                int l = 0, r = height.length - 1;
                int leftMax = height[l], rightMax = height[r];
                int res = 0;
                while (l < r) {
                    if (leftMax < rightMax) {
                        l++;
                        // 2. leftMax 是滚动维护的历史最大值。新候选 height[l] 不能改进时保留原值。
                        leftMax = Math.max(leftMax, height[l]);
                        res += leftMax - height[l];
                    } else {
                        r--;
                        // 3. rightMax 是滚动维护的历史最大值。新候选 height[r] 不能改进时保留原值。
                        rightMax = Math.max(rightMax, height[r]);
                        res += rightMax - height[r];
                    }
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(42, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":42,\"name\":\"trap\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[0,1,0,2,1,0,1,3,2,1,2,1]],\"expected\":6},{\"inputs\":[[4,2,0,3,2,5]],\"expected\":9},{\"inputs\":[[6,9,3]],\"expected\":0},{\"inputs\":[[8,6,3]],\"expected\":0},{\"inputs\":[[5,8,5]],\"expected\":0},{\"inputs\":[[3,3,3,8]],\"expected\":0},{\"inputs\":[[2,5,5,5,8]],\"expected\":0},{\"inputs\":[[2,8,4,8,9,9]],\"expected\":4},{\"inputs\":[[5,7,5,4,4]],\"expected\":0},{\"inputs\":[[5]],\"expected\":0},{\"inputs\":[[3,0,4,6,1,7]],\"expected\":8},{\"inputs\":[[6,7,9,0,5,1,1,4,9]],\"expected\":34},{\"inputs\":[[8,8,3,2,2,0,7,6,9]],\"expected\":28},{\"inputs\":[[2,7,0,1,5,9,6]],\"expected\":15},{\"inputs\":[[4,5,7,9,4,1,3]],\"expected\":2},{\"inputs\":[[4,7,1,6,2,9,2]],\"expected\":12},{\"inputs\":[[2,0]],\"expected\":0},{\"inputs\":[[8,6,8,7,0,7]],\"expected\":9},{\"inputs\":[[8,1,6,0,8,9,8]],\"expected\":17},{\"inputs\":[[2,4,0,7]],\"expected\":4},{\"inputs\":[[9,7,3,2,4,5,4,5,8]],\"expected\":26},{\"inputs\":[[6,9,3,9,9,6]],\"expected\":6},{\"inputs\":[[8,5,8,1]],\"expected\":3},{\"inputs\":[[4,7,4,4,4,7,3,7,5]],\"expected\":13},{\"inputs\":[[6,6,7,6,3,8]],\"expected\":5},{\"inputs\":[[9,2,1,2,9,0,7]],\"expected\":29},{\"inputs\":[[7,9,3,0,3]],\"expected\":3},{\"inputs\":[[1,8,1,5,7]],\"expected\":8},{\"inputs\":[[4,7,2,5]],\"expected\":3},{\"inputs\":[[4,8]],\"expected\":0},{\"inputs\":[[5,2,5,6,3,7,6,0,5]],\"expected\":11},{\"inputs\":[[9,5,1,2,2,6]],\"expected\":14},{\"inputs\":[[4,8,6,9,7]],\"expected\":2},{\"inputs\":[[7,9,1,0,1,8,4]],\"expected\":22}]}";
}

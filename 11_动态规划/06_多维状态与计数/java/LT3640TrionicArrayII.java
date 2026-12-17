package com.shinnlove.springall.algorithm.leetcode.dp_11.states;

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
 * LeetCode 3640 · 三段式数组 II / Trionic Array II · Hard
 * 配套笔记  ../LT_3640_动态规划_三段式数组_II.md
 * 手算样例 1（参数列表 → 参考结果）  [[0,-2,-1,-3,0,2,-1]] → -4
 * 自测  若把两个状态的某一维合并，后续可选的转移是否仍一致？据此判断这一维能否省去。
 * 11_动态规划 / 06_多维状态与计数 · 全局 #861
 * https://leetcode.cn/problems/trionic-array-ii/
 * 分组循环
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3640.Trionic%20Array%20II/README.md
 */
public class LT3640TrionicArrayII {
    public long maxSumTrionic(int[] nums) {
        return new Method1.Solution().maxSumTrionic(nums);
    }

    /**
     * 解法 1 · 分组循环
     * 求权和最大的三段式子数组。枚举所有峰谷为平方级。相邻三段式会共享上升段，可用分组循环在线性时间内枚举极大三段。 指针依次切出升、降、升三段；中段或末段退化则跳过。极大段的和由中部固定部分、左升段向左的最大后缀、右升段向右的最大前缀组成。 第三段上升可作为下一段的第一段，故将指针回退到谷底 $q$。全程每个下标进出常数次。 我们可以遍历数组，寻找所有可能的极大三段式子数组，从而计算其和并更新最大值。 我们定义一个指针 $i$，初始时 $i = 0$，表示当前指向数组的第一个元素。我们将 $i$ 向右移动，直到找到第一个不满足严格递增的元素，即 $nums[i-1] ≥ nums[i]$。如果此时 $i = l + 1$，说明这一段只有一个元素，无法形成递增序列，因此继续下一个循环。 接下来，我们定义指针 $p$，表示当前递增段的结束位置。然后找出第二段严格递减的部分，如果这一段只有一个元素或者到达数组末尾，或者出现相等的元素，则继续下一个循环。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3640.Trionic%20Array%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long maxSumTrionic(int[] nums) {
                // 求权和最大的三段式子数组。枚举所有峰谷为平方级。相邻三段式会共享上升段，可用分组循环在线性时间内枚举极大三段。 指针依次切出升、降、升三段；中段或末段退化则跳过。极大段的和由中部固定部分、左升段向左的最大后缀、右升段向右的最大前缀组成。 第三段上升可作为下一段的第一段，故将指针回退到谷底 q。全程每个下标进出常数次。
                int n = nums.length;
                int i = 0;
                long ans = Long.MIN_VALUE;
                while (i < n) {
                    // 1. 样例 1 中，观察本行执行后 l 的变化（节选）  0 → 1 → 3。
                    int l = i;
                    i += 1;
                    while (i < n && nums[i - 1] < nums[i]) {
                        i += 1;
                    }
                    if (i == l + 1) {
                        continue;
                    }

                    int p = i - 1;
                    long s = nums[p - 1] + nums[p];
                    while (i < n && nums[i - 1] > nums[i]) {
                        // 2. 本轮对 s 的贡献是 nums[i]。手推时保留累加前后的两个值，检查是否多算了一次。
                        s += nums[i];
                        i += 1;
                    }
                    if (i == p + 1 || i == n || nums[i - 1] == nums[i]) {
                        continue;
                    }

                    int q = i - 1;
                    s += nums[i];
                    i += 1;
                    long mx = 0, t = 0;
                    while (i < n && nums[i - 1] < nums[i]) {
                        t += nums[i];
                        i += 1;
                        // 3. mx 是滚动维护的历史最大值。新候选 t 不能改进时保留原值。
                        mx = Math.max(mx, t);
                    }
                    // 4. 本轮对 s 的贡献是 mx。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += mx;

                    mx = 0;
                    t = 0;
                    for (int j = p - 2; j >= l; j--) {
                        t += nums[j];
                        mx = Math.max(mx, t);
                    }
                    s += mx;

                    ans = Math.max(ans, s);
                    i = q;
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3640, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3640,\"name\":\"maxSumTrionic\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[0,-2,-1,-3,0,2,-1]],\"expected\":-4},{\"inputs\":[[1,4,2,7]],\"expected\":14}]}";
}

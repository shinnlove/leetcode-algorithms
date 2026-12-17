package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;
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
 * LeetCode 1509 · 三次操作后最大值与最小值的最小差 / Minimum Difference Between Largest and Smallest Value in Three Moves · Medium
 * 配套笔记  ../LT_1509_贪心_三次操作后最大值与最小值的最小差.md
 * 手算样例 1（参数列表 → 参考结果）  [[5,3,2,4]] → 0
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1408
 * https://leetcode.cn/problems/minimum-difference-between-largest-and-smallest-value-in-three-moves/
 * 排序 + 贪心
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1509.Minimum%20Difference%20Between%20Largest%20and%20Smallest%20Value%20in%20Three%20Moves/README.md
 */
public class LT1509MinimumDifferenceBetweenLargestAndSmallestValueInThreeMoves {
    public int minDifference(int[] nums) {
        return new Method1.Solution().minDifference(nums);
    }

    /**
     * 解法 1 · 排序 + 贪心
     * 最多改三个数，使最大值与最小值之差尽量小。 $n≤ 10^5$，不能枚举被改的三元组。长度不足 $5$ 时改三个数后只剩至多一个有效值，差为 $0$。 排序之后，未改动的值构成一段连续区间，三次修改等价于从两端一共丢掉三个极端值。枚举左边丢掉 $l\in\{0,1,2,3\}$ 个、右边丢掉 $3-l$ 个，取 $nums[n-1-r]-nums[l]$ 的最小值即可。
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1509.Minimum%20Difference%20Between%20Largest%20and%20Smallest%20Value%20in%20Three%20Moves/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minDifference(int[] nums) {
                int n = nums.length;
                if (n < 5) {
                    return 0;
                }
                // 1. 先确定 nums 的处理优先级。相邻两项互换时，检查当前贪心选择的代价会不会变差。
                Arrays.sort(nums);
                long ans = 1L << 60;
                for (int l = 0; l <= 3; ++l) {
                    int r = 3 - l;
                    // 2. ans 是滚动维护的历史最小值。新候选 (long) nums[n - 1 - r] - nums[l] 不能改进时保留原值。
                    ans = Math.min(ans, (long) nums[n - 1 - r] - nums[l]);
                }
                return (int) ans;
            }
        }
    }


    /**
     * 解法 2 · 排序
     * 与首解相比，省去位集合。 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1501_1600/s1509_minimum_difference_between_largest_and_smallest_value_in_three_moves/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int minDifference(int[] nums) {
                // 1. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(nums);
                int n = nums.length;
                // 2. 给 res 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int res = Integer.MAX_VALUE;
                if (n < 4) {
                    return 0;
                }
                // 3. res 是滚动维护的历史最小值。新候选 nums[n - 4] - nums[0] 不能改进时保留原值。
                res = Math.min(res, nums[n - 4] - nums[0]);
                res = Math.min(res, nums[n - 3] - nums[1]);
                res = Math.min(res, nums[n - 2] - nums[2]);
                res = Math.min(res, nums[n - 1] - nums[3]);
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1509, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1509,\"name\":\"minDifference\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[5,3,2,4]],\"expected\":0},{\"inputs\":[[1,5,0,10,14]],\"expected\":1},{\"inputs\":[[3,100,20]],\"expected\":0}]}";
}

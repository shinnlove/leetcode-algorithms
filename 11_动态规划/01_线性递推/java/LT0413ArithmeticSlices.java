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
 * LeetCode 413 · 等差数列划分 / Arithmetic Slices · Medium
 * 配套笔记  ../LT_0413_动态规划_等差数列划分.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4]] → 3
 * 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
 * 11_动态规划 / 01_线性递推 · 全局 #537
 * https://leetcode.cn/problems/arithmetic-slices/
 * 遍历计数、$O(n)$ space
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0413.Arithmetic%20Slices/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/413.%20Arithmetic%20Slices
 */
public class LT0413ArithmeticSlices {
    public int numberOfArithmeticSlices(int[] nums) {
        return new Method1.Solution().numberOfArithmeticSlices(nums);
    }

    public int numberOfArithmeticSlicesV2(int[] nums) {
        return new Method2.Solution().numberOfArithmeticSlices(nums);
    }

    /**
     * 解法 1 · 遍历计数
     * 枚举所有长度至少为 $3$ 的子数组再验公差，需要 $O(n^2)$。 $n≤ 5000$ 勉强可行，但相邻公差一旦确定，整段贡献可以闭式累加。 一次扫描维护当前公差与连续段内新增切片数 $cnt$：公差不变则 $cnt$ 加一并计入答案，否则重置。 长度为 $L$ 的等差段恰好贡献 $1+2+…+(L-2)$ 个切片，边走边加 $cnt$ 即完成求和。 我们用 $d$ 表示当前相邻两个元素的差值，用 $cnt$ 表示当前等差数列的长度，初始时 $d = 3000$, $cnt = 2$。 遍历数组 `nums`，对于相邻的两个元素 $a$ 和 $b$，如果 $b - a = d$，则说明当前元素 $b$ 也属于当前等差数列，此时 $cnt$ 自增 1；否则说明当前元素 $b$ 不属于当前等差数列，此时更新 $d = b - a$，且 $cnt = 2$。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0413.Arithmetic%20Slices/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int numberOfArithmeticSlices(int[] nums) {
                // 枚举所有长度至少为 3 的子数组再验公差，需要 O(n^2)。 n\le 5000 勉强可行，但相邻公差一旦确定，整段贡献可以闭式累加。 一次扫描维护当前公差与连续段内新增切片数 cnt：公差不变则 cnt 加一并计入答案，否则重置。 长度为 L 的等差段恰好贡献 1+2+\cdots+(L-2) 个切片，边走边加 cnt 即完成求和。
                int ans = 0, cnt = 0;
                int d = 3000;
                for (int i = 0; i < nums.length - 1; ++i) {
                    if (nums[i + 1] - nums[i] == d) {
                        ++cnt;
                    } else {
                        d = nums[i + 1] - nums[i];
                        cnt = 0;
                    }
                    // 本轮对 ans 的贡献是 cnt。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += cnt;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · $O(n)$ space
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/413.%20Arithmetic%20Slices
     */
    public static class Method2 {
        public static class Solution {
          public int numberOfArithmeticSlices(int[] nums) {
            int ans = 0;
            int dp = 0; // the number of arithmetic slices ending in index i

            for (int i = 2; i < nums.length; ++i) {
              if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2])
                // 本轮对 ans 的贡献是 ++dp。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += ++dp;
              else
                dp = 0;
            }

            return ans;
          }
        }
    }


    /**
     * 解法 3 · 递归调用实现
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_413.java
     */
    public static class Method3 {
        public static class Solution {
        // credit: https://discuss.leetcode.com/topic/62884/2ms-java-o-n-time-o-1-space-solution
        public int numberOfArithmeticSlices(int[] A) {
            int sum = 0;
            int len = 2;
            for (int i = 2; i < A.length; i++) {
                if (A[i] - A[i - 1] == A[i - 1] - A[i - 2]) {
                    // 1. 样例 1 中，观察本行执行后 len 的变化（节选）  3 → 4。
                    len++;
                } else {
                    if (len > 2) {
                        // 2. 本轮对 sum 的贡献是 calculateSlices(len)。手推时保留累加前后的两个值，检查是否多算了一次。
                        sum += calculateSlices(len);
                    }
                    len = 2; // reset it to 2
                }
            }
            if (len > 2) {
                sum += calculateSlices(len);
            }
            return sum;
        }

        int calculateSlices(int len) {
            return (len - 1) * (len - 2) / 2;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(413, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":413,\"name\":\"numberOfArithmeticSlices\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4]],\"expected\":3},{\"inputs\":[[1]],\"expected\":0}]}";
}

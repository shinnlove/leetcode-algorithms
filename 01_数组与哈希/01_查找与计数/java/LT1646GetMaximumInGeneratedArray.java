package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.lookup;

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
 * LeetCode 1646 · 获取生成数组中的最大值 / Get Maximum in Generated Array · Easy
 * 配套笔记  ../LT_1646_数组与哈希_获取生成数组中的最大值.md
 * 手算样例 1（参数列表 → 参考结果）  [7] → 3
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1828
 * https://leetcode.cn/problems/get-maximum-in-generated-array/
 * 模拟、逐项迭代
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1646.Get%20Maximum%20in%20Generated%20Array/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1646.%20Get%20Maximum%20in%20Generated%20Array
 */
public class LT1646GetMaximumInGeneratedArray {
    public int getMaximumGenerated(int n) {
        return new Method1.Solution().getMaximumGenerated(n);
    }

    public int getMaximumGeneratedV2(int n) {
        return new Method2.Solution().getMaximumGenerated(n);
    }

    /**
     * 解法 1 · 模拟
     * 数组由下标奇偶的递推定义， $n$ 不超过百级，按定义填表后取最大值即可。 $n<2$ 时答案就是 $n$；否则令 $nums[0]=0,nums[1]=1$，偶数下标抄一半处，奇数下标取相邻两项之和。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为给定的整数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1646.Get%20Maximum%20in%20Generated%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int getMaximumGenerated(int n) {
                // 边界自测  令 n 恰好等于 2，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (n < 2) {
                    return n;
                }
                int[] nums = new int[n + 1];
                nums[1] = 1;
                for (int i = 2; i <= n; ++i) {
                    nums[i] = i % 2 == 0 ? nums[i >> 1] : nums[i >> 1] + nums[(i >> 1) + 1];
                }
                return Arrays.stream(nums).max().getAsInt();
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1646.%20Get%20Maximum%20in%20Generated%20Array
     */
    public static class Method2 {
        public static class Solution {
          public int getMaximumGenerated(int n) {
            if (n == 0)
              return 0;
            if (n == 1)
              return 1;

            int[] nums = new int[n + 1];
            nums[1] = 1;

            for (int i = 1; (2 * i + 1) <= n; ++i) {
              nums[2 * i] = nums[i];
              nums[2 * i + 1] = nums[i] + nums[i + 1];
            }

            return Arrays.stream(nums).max().getAsInt();
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1646, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1646,\"name\":\"getMaximumGenerated\",\"systemdesign\":false,\"examples\":[{\"inputs\":[7],\"expected\":3},{\"inputs\":[2],\"expected\":1},{\"inputs\":[3],\"expected\":2}]}";
}

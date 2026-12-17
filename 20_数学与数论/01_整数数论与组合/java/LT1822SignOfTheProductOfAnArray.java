package com.shinnlove.springall.algorithm.leetcode.math_20.arithmetic;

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
 * LeetCode 1822 · 数组元素积的符号 / Sign of the Product of an Array · Easy
 * 配套笔记  ../LT_1822_数学与数论_数组元素积的符号.md
 * 手算样例 1（参数列表 → 参考结果）  [[-1,-2,-3,-4,3,2,1]] → 1
 * 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
 * 20_数学与数论 / 01_整数数论与组合 · 全局 #879
 * https://leetcode.cn/problems/sign-of-the-product-of-an-array/
 * 直接遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1822.Sign%20of%20the%20Product%20of%20an%20Array/README.md
 */
public class LT1822SignOfTheProductOfAnArray {
    public int arraySign(int[] nums) {
        return new Method1.Solution().arraySign(nums);
    }

    /**
     * 解法 1 · 直接遍历
     * 乘积的符号只取决于是否出现 $0$ 以及负数的个数。若先算出全部乘积再取符号，中间结果可能溢出。 从左到右维护符号 $ans$，遇 $0$ 立即返回，遇负数则翻转 $ans$。遍历结束即得乘积符号，全程使用常数空间且无需乘法。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1822.Sign%20of%20the%20Product%20of%20an%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int arraySign(int[] nums) {
                int ans = 1;
                for (int v : nums) {
                    if (v == 0) {
                        return 0;
                    }
                    // 边界自测  令 v 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (v < 0) {
                        ans *= -1;
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1822, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1822,\"name\":\"arraySign\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[-1,-2,-3,-4,3,2,1]],\"expected\":1},{\"inputs\":[[1,5,0,2,-3]],\"expected\":0},{\"inputs\":[[-1,1,-1,1,-1]],\"expected\":-1}]}";
}

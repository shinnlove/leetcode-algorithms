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
 * LeetCode 1550 · 存在连续三个奇数的数组 / Three Consecutive Odds · Easy
 * 配套笔记  ../LT_1550_数组与哈希_存在连续三个奇数的数组.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,6,4,1]] → false
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1046
 * https://leetcode.cn/problems/three-consecutive-odds/
 * 遍历 + 计数、遍历 + 位运算
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1550.Three%20Consecutive%20Odds/README.md
 */
public class LT1550ThreeConsecutiveOdds {
    public boolean threeConsecutiveOdds(int[] arr) {
        return new Method1.Solution().threeConsecutiveOdds(arr);
    }

    public boolean threeConsecutiveOddsV2(int[] arr) {
        return new Method2.Solution().threeConsecutiveOdds(arr);
    }

    /**
     * 解法 1 · 遍历 + 计数
     * 判断是否存在连续三个奇数。 $n$ 不大，一次扫描即可，无需额外下标结构。 用计数器累加当前奇数游程：遇到奇数加一，到 $3$ 便成功；遇到偶数清零。这样只依赖相邻关系，额外空间为常数。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 arr 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1550.Three%20Consecutive%20Odds/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean threeConsecutiveOdds(int[] arr) {
                int cnt = 0;
                for (int x : arr) {
                    if (x % 2 == 1) {
                        if (++cnt == 3) {
                            return true;
                        }
                    } else {
                        cnt = 0;
                    }
                }
                return false;
            }
        }
    }

    /**
     * 解法 2 · 遍历 + 位运算
     * 方法一单独判断每个数的奇偶，实现清晰但分支稍多。三个数均为奇数，当且仅当它们按位与的最低位为 $1$。对每个三元组做一次与运算即可，省去显式计数。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 arr 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1550.Three%20Consecutive%20Odds/README.md
     */
    public static class Method2 {
        public static class Solution {
            public boolean threeConsecutiveOdds(int[] arr) {
                for (int i = 2, n = arr.length; i < n; ++i) {
                    if ((arr[i - 2] & arr[i - 1] & arr[i] & 1) == 1) {
                        return true;
                    }
                }
                return false;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1550, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1550,\"name\":\"threeConsecutiveOdds\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,6,4,1]],\"expected\":false},{\"inputs\":[[1,2,34,3,4,5,7,23,12]],\"expected\":true}]}";
}

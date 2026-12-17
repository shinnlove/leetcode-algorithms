package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;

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
 * LeetCode 1764 · 通过连接另一个数组的子数组得到一个数组 / Form Array by Concatenating Subarrays of Another Array · Medium
 * 配套笔记  ../LT_1764_贪心_通过连接另一个数组的子数组得到一个数组.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,-1,-1],[3,-2,0]],[1,-1,0,1,-1,-1,3,-2,0]] → true
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #1667
 * https://leetcode.cn/problems/form-array-by-concatenating-subarrays-of-another-array/
 * 贪心枚举
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1764.Form%20Array%20by%20Concatenating%20Subarrays%20of%20Another%20Array/README.md
 */
public class LT1764FormArrayByConcatenatingSubarraysOfAnotherArray {
    public boolean canChoose(int[][] groups, int[] nums) {
        return new Method1.Solution().canChoose(groups, nums);
    }

    /**
     * 解法 1 · 贪心枚举
     * 要在 $nums$ 中按顺序找到互不重叠的子数组依次匹配 $groups$。组数与长度都很小，从左到右贪心匹配即可：能匹配当前组就消耗它，否则起点右移一格。 指针 $i$ 指向当前组、 $j$ 指向 $nums$。切片相等则 $j$ 跳过该组长度且 $i$ 加一，否则 $j$ 加一。 $i$ 走到组数则成功。
     * 时间复杂度 O(nm)，空间复杂度 O(1)。其中 n 和 m 分别为 groups 和 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1764.Form%20Array%20by%20Concatenating%20Subarrays%20of%20Another%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public boolean canChoose(int[][] groups, int[] nums) {
                int n = groups.length, m = nums.length;
                int i = 0;
                for (int j = 0; i < n && j < m;) {
                    if (check(groups[i], nums, j)) {
                        j += groups[i].length;
                        ++i;
                    } else {
                        ++j;
                    }
                }
                return i == n;
            }

            private boolean check(int[] a, int[] b, int j) {
                int m = a.length, n = b.length;
                int i = 0;
                for (; i < m && j < n; ++i, ++j) {
                    if (a[i] != b[j]) {
                        return false;
                    }
                }
                return i == m;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1764, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1764,\"name\":\"canChoose\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,-1,-1],[3,-2,0]],[1,-1,0,1,-1,-1,3,-2,0]],\"expected\":true},{\"inputs\":[[[10,-2],[1,2,3,4]],[1,2,3,4,10,-2]],\"expected\":false},{\"inputs\":[[[1,2,3],[3,4]],[7,7,1,2,3,4,7,7]],\"expected\":false}]}";
}

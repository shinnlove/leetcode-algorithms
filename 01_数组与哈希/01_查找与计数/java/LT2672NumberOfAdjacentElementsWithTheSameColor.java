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
 * LeetCode 2672 · 有相同颜色的相邻元素数目 / Number of Adjacent Elements With the Same Color · Medium
 * 配套笔记  ../LT_2672_数组与哈希_有相同颜色的相邻元素数目.md
 * 手算样例 1（参数列表 → 参考结果）  [4,[[0,2],[1,2],[3,1],[1,1],[2,1]]] → [0,1,1,0,2]
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #1249
 * https://leetcode.cn/problems/number-of-adjacent-elements-with-the-same-color/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2672.Number%20of%20Adjacent%20Elements%20With%20the%20Same%20Color/README.md
 */
public class LT2672NumberOfAdjacentElementsWithTheSameColor {
    public int[] colorTheArray(int n, int[][] queries) {
        return new Method1.Solution().colorTheArray(n, queries);
    }

    /**
     * 解法 1 · 局部更新相邻同色对的贡献
     * 每次只改一个位置的颜色，要报告当前相邻同色对数。若每次重扫整列， $n,q ≤ 10^5$ 平方。一对相邻关系只受该点及其左右影响。 改色前先撤掉与左右已形成的同色对，写入新色后再按新值补上。未着色（ $0$）不计入。维护全局计数 $x$。
     * 逐项更新有限状态、频率或当前位置。按 n 个输入和 q 次单点更新计，期望 O(n+q) 时间，O(n+q) 辅助上界。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2672.Number%20of%20Adjacent%20Elements%20With%20the%20Same%20Color/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] colorTheArray(int n, int[][] queries) {
                int m = queries.length;
                int[] nums = new int[n];
                int[] ans = new int[m];
                for (int k = 0, x = 0; k < m; ++k) {
                    int i = queries[k][0], c = queries[k][1];
                    if (i > 0 && nums[i] > 0 && nums[i - 1] == nums[i]) {
                        --x;
                    }
                    if (i < n - 1 && nums[i] > 0 && nums[i + 1] == nums[i]) {
                        --x;
                    }
                    if (i > 0 && nums[i - 1] == c) {
                        ++x;
                    }
                    if (i < n - 1 && nums[i + 1] == c) {
                        ++x;
                    }
                    ans[k] = x;
                    nums[i] = c;
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2672, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2672,\"name\":\"colorTheArray\",\"systemdesign\":false,\"examples\":[{\"inputs\":[4,[[0,2],[1,2],[3,1],[1,1],[2,1]]],\"expected\":[0,1,1,0,2]},{\"inputs\":[1,[[0,100000]]],\"expected\":[0]}]}";
}

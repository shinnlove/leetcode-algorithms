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
 * LeetCode 1564 · 把箱子放进仓库里 I / Put Boxes Into the Warehouse I · Medium
 * 配套笔记  ../LT_1564_双指针_把箱子放进仓库里_I.md
 * 手算样例 1（参数列表 → 参考结果）  [[4,3,4,1],[5,3,3,4,1]] → 3
 * 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
 * 02_双指针 / 01_相向与同向指针 · 全局 #1593
 * https://leetcode.cn/problems/put-boxes-into-the-warehouse-i/
 * 预处理 + 排序 + 双指针
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1564.Put%20Boxes%20Into%20the%20Warehouse%20I/README.md
 */
public class LT1564PutBoxesIntoTheWarehouseI {
    public int maxBoxesInWarehouse(int[] boxes, int[] warehouse) {
        return new Method1.Solution().maxBoxesInWarehouse(boxes, warehouse);
    }

    /**
     * 解法 1 · 预处理 + 排序 + 双指针
     * 箱子只能从仓库左侧依次推入，且不能翻越更矮的房间。 $n≤ 10^5$，不能枚举装箱排列。房间 $i$ 能容纳的高度受其左侧最矮房间限制。 预处理 $left[i]=min(warehouse[0..i])$，再把箱子升序排列。小箱子优先放入尽量靠里、仍够高的房间：右指针从最深处左移到第一个 $left[j]≥ boxes[i]$ 的位置，放入后两指针各进一步。这样大箱子留在外侧更高的房间。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为仓库的房间数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1564.Put%20Boxes%20Into%20the%20Warehouse%20I/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxBoxesInWarehouse(int[] boxes, int[] warehouse) {
                int n = warehouse.length;
                int[] left = new int[n];
                left[0] = warehouse[0];
                for (int i = 1; i < n; ++i) {
                    left[i] = Math.min(left[i - 1], warehouse[i]);
                }
                // 先把 boxes 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
                Arrays.sort(boxes);
                int i = 0, j = n - 1;
                while (i < boxes.length) {
                    while (j >= 0 && left[j] < boxes[i]) {
                        --j;
                    }
                    if (j < 0) {
                        break;
                    }
                    ++i;
                    --j;
                }
                return i;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1564, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1564,\"name\":\"maxBoxesInWarehouse\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[4,3,4,1],[5,3,3,4,1]],\"expected\":3},{\"inputs\":[[1,2,2,3,4],[3,4,1,2]],\"expected\":3},{\"inputs\":[[1,2,3],[1,2,3,4]],\"expected\":1}]}";
}

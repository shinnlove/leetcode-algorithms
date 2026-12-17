package com.shinnlove.springall.algorithm.leetcode.sorting_21.divide;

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
 * LeetCode 1200 · 最小绝对差 / Minimum Absolute Difference · Easy
 * 配套笔记  ../LT_1200_排序与分治_最小绝对差.md
 * 手算样例 1（参数列表 → 参考结果）  [[4,2,1,3]] → [[1,2],[2,3],[3,4]]
 * 自测  排序会改变原来的位置，检查题目是否仍需要用原下标恢复结果。
 * 21_排序与分治 / 03_排序应用与分治构造 · 全局 #571
 * https://leetcode.cn/problems/minimum-absolute-difference/
 * 排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1200.Minimum%20Absolute%20Difference/README.md
 */
public class LT1200MinimumAbsoluteDifference {
    public List<List<Integer>> minimumAbsDifference(int[] arr) {
        return new Method1.Solution().minimumAbsDifference(arr);
    }

    /**
     * 解法 1 · 排序
     * 若枚举全部数对计算绝对差，时间复杂度为 $O(n^2)$。 $n ≤ 10^5$ 时不可行。 注意到排序后任意两数之差不小于它们之间相邻对的差，因此全局最小绝对差只可能出现在相邻元素上。 为此先将 $arr$ 排序，一遍扫描相邻差得到最小值 $mi$，再收集所有差恰为 $mi$ 的相邻对。排序决定了候选集合，两次线性扫描分别求极值与收集答案。 根据题目描述，我们需要找出数组 $arr$ 中任意两个元素的最小绝对差，因此我们可以先对数组 $arr$ 排序，随后遍历相邻元素，得到最小绝对差 $mi$。 最后我们再遍历相邻元素，找出所有最小绝对差等于 $mi$ 的元素对。
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是数组 arr 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1200.Minimum%20Absolute%20Difference/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<List<Integer>> minimumAbsDifference(int[] arr) {
                // 1. 直接重排 arr 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(arr);
                int n = arr.length;
                int mi = 1 << 30;
                for (int i = 0; i < n - 1; ++i) {
                    // 2. mi 是滚动维护的历史最小值。新候选 arr[i + 1] - arr[i] 不能改进时保留原值。
                    mi = Math.min(mi, arr[i + 1] - arr[i]);
                }
                List<List<Integer>> ans = new ArrayList<>();
                for (int i = 0; i < n - 1; ++i) {
                    if (arr[i + 1] - arr[i] == mi) {
                        // 3. 样例 1 中，观察本行执行后 ans 的变化（节选）  [[1,2]] → [[1,2],[2,3]] → [[1,2],[2,3],[3,4]]。
                        ans.add(Arrays.asList(arr[i], arr[i + 1]));
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1200, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1200,\"name\":\"minimumAbsDifference\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[4,2,1,3]],\"expected\":[[1,2],[2,3],[3,4]]},{\"inputs\":[[1,3,6,10,15]],\"expected\":[[1,3]]},{\"inputs\":[[3,8,-10,23,19,-4,-14,27]],\"expected\":[[-14,-10],[19,23],[23,27]]}]}";
}

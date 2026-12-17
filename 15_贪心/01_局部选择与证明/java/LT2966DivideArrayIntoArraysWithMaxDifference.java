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
 * LeetCode 2966 · 划分数组并满足最大差限制 / Divide Array Into Arrays With Max Difference · Medium
 * 配套笔记  ../LT_2966_贪心_划分数组并满足最大差限制.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,3,4,8,7,9,3,5,1],2] → [[1,1,3],[3,4,5],[7,8,9]]
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #823
 * https://leetcode.cn/problems/divide-array-into-arrays-with-max-difference/
 * 排序、计数 Sort
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2966.Divide%20Array%20Into%20Arrays%20With%20Max%20Difference/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/divide-array-into-arrays-with-max-difference.md
 */
public class LT2966DivideArrayIntoArraysWithMaxDifference {
    public int[][] divideArray(int[] nums, int k) {
        return new Method1.Solution().divideArray(nums, k);
    }

    public int[][] divideArrayV2(int[] nums, int k) {
        return new Method2.Solution().divideArray(nums, k);
    }

    /**
     * 解法 1 · 排序
     * 把数组分成若干长为 $3$ 的组，组内最大差 $≤ k$，并按任意顺序返回。排序后相邻三元组是差最小的分法：跨更远的元素只会增大极差。 每三段检查 $t[2]-t[0]$，超限则无解。 $n$ 为 $3$ 的倍数且可达 $10^5$，排序后线性分组。 我们先对数组进行排序，然后每次取出三个元素，如果这三个元素的最大值和最小值的差大于 $k$，则无法满足条件，返回空数组。否则，我们将这三个元素组成的数组加入答案数组中。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2966.Divide%20Array%20Into%20Arrays%20With%20Max%20Difference/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[][] divideArray(int[] nums, int k) {
                // 把数组分成若干长为 3 的组，组内最大差 \le k，并按任意顺序返回。排序后相邻三元组是差最小的分法：跨更远的元素只会增大极差。 每三段检查 t[2]-t[0]，超限则无解。 n 为 3 的倍数且可达 10^5，排序后线性分组。
                // 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(nums);
                int n = nums.length;
                int[][] ans = new int[n / 3][];
                for (int i = 0; i < n; i += 3) {
                    int[] t = Arrays.copyOfRange(nums, i, i + 3);
                    if (t[2] - t[0] > k) {
                        return new int[][] {};
                    }
                    ans[i / 3] = t;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 计数 Sort
     * When the range of values is bounded, counting sort can be faster than comparison-based sorting. We count occurrences of each number, then iterate through possible values in order, building groups of three. As we form each group, we verify that the difference between the smallest and largest element in the group does not exceed `k`.
     * 时间: O(n + m) 空间: O(n + m)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/divide-array-into-arrays-with-max-difference.md
     */
    public static class Method2 {
        public static class Solution {
            public int[][] divideArray(int[] nums, int k) {
                int max = 0;
                for (int num : nums) {
                    // 1. max 是滚动维护的历史最大值。新候选 num 不能改进时保留原值。
                    max = Math.max(max, num);
                }

                int[] count = new int[max + 1];
                for (int num : nums) {
                    // 2. count 以 num 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    count[num]++;
                }

                int[][] res = new int[nums.length / 3][3];
                int[] group = new int[3];
                int i = 0;

                for (int num = 0, idx = 0; num <= max; num++) {
                    while (count[num] > 0) {
                        group[i++] = num;
                        // 3. count 以 num 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                        count[num]--;

                        if (i == 3) {
                            if (group[2] - group[0] > k) {
                                return new int[][]{};
                            }
                            for (int j = 0; j < 3; j++) {
                                res[idx][j] = group[j];
                            }
                            i = 0;
                            // 4. 样例 1 中，观察本行执行后 idx 的变化（节选）  1 → 2 → 3。
                            idx++;
                        }
                    }
                }

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2966, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2966,\"name\":\"divideArray\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,3,4,8,7,9,3,5,1],2],\"expected\":[[1,1,3],[3,4,5],[7,8,9]]},{\"inputs\":[[2,4,2,2,5,2],2],\"expected\":[]},{\"inputs\":[[4,2,9,8,2,12,7,12,10,5,8,5,5,7,9,2,5,11],14],\"expected\":[[2,2,2],[4,5,5],[5,5,7],[7,8,8],[9,9,10],[11,12,12]]}]}";
}

package com.shinnlove.springall.algorithm.leetcode.arrayhash_01.inplace;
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
 * LeetCode 3551 · 数位和排序需要的最小交换次数 / Minimum Swaps to Sort by Digit Sum · Medium
 * 配套笔记  ../LT_3551_数组与哈希_数位和排序需要的最小交换次数.md
 * 手算样例 1（参数列表 → 参考结果）  [[37,100]] → 1
 * 自测  在第一次覆盖原数组之前，找出尚未读取的区间。检查覆盖后的旧值是否仍有用途。
 * 01_数组与哈希 / 02_数组原地处理 · 全局 #1447
 * https://leetcode.cn/problems/minimum-swaps-to-sort-by-digit-sum/
 * 排序 + 置换环
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3551.Minimum%20Swaps%20to%20Sort%20by%20Digit%20Sum/README.md
 */
public class LT3551MinimumSwapsToSortByDigitSum {
    public int minSwaps(int[] nums) {
        return new Method1.Solution().minSwaps(nums);
    }

    /**
     * 解法 1 · 排序 + 置换环
     * 任意两个位置都可以交换。先求出目标序列，再逐个把错位元素换到目标位置，在样例上能够得到正确答案，但 $n$ 达到 $10^5$ 时，每一步重新扫描剩余元素会退化成平方时间。任意交换下，最少次数由当前排列到目标排列的循环分解决定：长度为 $\ell$ 的循环只需 $\ell-1$ 次即可归位，总数等于 $n$ 减去循环个数。目标序由 $(digitSum(x), x)$ 唯一确定，因此先排序建立每个值到目标下标的映射，再沿这条映射逐环访问；哈希表与遍历顺序都来自该置换本身。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3551.Minimum%20Swaps%20to%20Sort%20by%20Digit%20Sum/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minSwaps(int[] nums) {
                int n = nums.length;
                int[][] arr = new int[n][2];
                for (int i = 0; i < n; i++) {
                    arr[i][0] = f(nums[i]);
                    arr[i][1] = nums[i];
                }
                Arrays.sort(arr, (a, b) -> {
                    if (a[0] != b[0]) return Integer.compare(a[0], b[0]);
                    return Integer.compare(a[1], b[1]);
                });
                Map<Integer, Integer> d = new HashMap<>();
                for (int i = 0; i < n; i++) {
                    d.put(arr[i][1], i);
                }
                boolean[] vis = new boolean[n];
                int ans = n;
                for (int i = 0; i < n; i++) {
                    if (!vis[i]) {
                        ans--;
                        int j = i;
                        while (!vis[j]) {
                            vis[j] = true;
                            j = d.get(nums[j]);
                        }
                    }
                }
                return ans;
            }

            private int f(int x) {
                int s = 0;
                while (x != 0) {
                    // 样例 1 中，观察本行执行后 s 的变化（节选）  7 → 10 → 0 → 0。
                    s += x % 10;
                    x /= 10;
                }
                return s;
            }
        }
    }


    /**
     * 解法 2 · 排序、哈希集合
     * 先从 sortedNums[i] 的读写顺序入手，检查重复键再次出现时要保留什么信息。
     * 时间 O(sort)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3551.%20Minimum%20Swaps%20to%20Sort%20by%20Digit%20Sum
     */
    public static class Method2 {
        public static class Solution {
          public int minSwaps(int[] nums) {
            int ans = 0;
            Set<Integer> seen = new HashSet<>();
            Map<Integer, Integer> numToIndex = new HashMap<>();
            int[] sortedNums = Arrays.stream(nums)
                                   .boxed()
                                   .sorted(Comparator.comparingInt((Integer num) -> getDigitSum(num))
                                               .thenComparingInt(num -> num))
                                   .mapToInt(Integer::intValue)
                                   .toArray();

            for (int i = 0; i < sortedNums.length; ++i)
              numToIndex.put(sortedNums[i], i);

            for (int i = 0; i < nums.length; ++i) {
              if (seen.contains(i) || numToIndex.get(nums[i]) == i)
                continue;
              int cycleSize = 0;
              int j = i;
              while (seen.add(j)) {
                j = numToIndex.get(nums[j]);
                ++cycleSize;
              }
              ans += Math.max(cycleSize - 1, 0);
            }

            return ans;
          }

          private int getDigitSum(int num) {
            int sum = 0;
            while (num > 0) {
              // 样例 1 中，观察本行执行后 sum 的变化（节选）  0 → 0 → 1 → 7。
              sum += num % 10;
              num /= 10;
            }
            return sum;
          }
        }
    }


    /**
     * 解法 3 · 排序
     * 与首解相比，省去二维状态表、散列表、递归调用。 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3501_3600/s3551_minimum_swaps_to_sort_by_digit_sum/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            private static class Pair {
                int sum;
                int value;
                int index;

                Pair(int s, int v, int i) {
                    // 1. 样例 1 中，观察本行执行后 sum 的变化（节选）  10 → 1。
                    sum = s;
                    value = v;
                    index = i;
                }
            }

            public int minSwaps(int[] arr) {
                int n = arr.length;
                Pair[] pairs = new Pair[n];
                for (int i = 0; i < n; i++) {
                    int v = arr[i];
                    int s = 0;
                    // 2. 边界自测  令 v 恰好等于 0，不会进入循环体。若改变比较符号，最小反例是什么？
                    while (v > 0) {
                        s += v % 10;
                        v /= 10;
                    }
                    pairs[i] = new Pair(s, arr[i], i);
                }
                Arrays.sort(
                        pairs,
                        (a, b) -> {
                            if (a.sum != b.sum) {
                                return Integer.compare(a.sum, b.sum);
                            }
                            return Integer.compare(a.value, b.value);
                        });
                int[] posMap = new int[n];
                for (int i = 0; i < n; i++) {
                    posMap[i] = pairs[i].index;
                }
                boolean[] seen = new boolean[n];
                int swaps = 0;
                for (int i = 0; i < n; i++) {
                    if (seen[i] || posMap[i] == i) {
                        continue;
                    }
                    int cycleSize = 0;
                    int j = i;
                    while (!seen[j]) {
                        seen[j] = true;
                        j = posMap[j];
                        cycleSize++;
                    }
                    swaps += cycleSize - 1;
                }
                return swaps;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3551, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3551,\"name\":\"minSwaps\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[37,100]],\"expected\":1},{\"inputs\":[[22,14,33,7]],\"expected\":0},{\"inputs\":[[18,43,34,16]],\"expected\":2}]}";
}

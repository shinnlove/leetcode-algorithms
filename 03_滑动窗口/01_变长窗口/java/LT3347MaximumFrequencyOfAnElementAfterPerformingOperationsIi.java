package com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.variable;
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
 * LeetCode 3347 · 执行操作后元素的最高频率 II / Maximum Frequency of an Element After Performing Operations II · Hard
 * 配套笔记  ../LT_3347_滑动窗口_执行操作后元素的最高频率_II.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,4,5],1,2] → 2
 * 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
 * 03_滑动窗口 / 01_变长窗口 · 全局 #1374
 * https://leetcode.cn/problems/maximum-frequency-of-an-element-after-performing-operations-ii/
 * 差分、排序、哈希计数、哈希集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3347.Maximum%20Frequency%20of%20an%20Element%20After%20Performing%20Operations%20II/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3347.%20Maximum%20Frequency%20of%20an%20Element%20After%20Performing%20Operations%20II
 */
public class LT3347MaximumFrequencyOfAnElementAfterPerformingOperationsIi {
    public int maxFrequency(int[] nums, int k, int numOperations) {
        return new Method1.Solution().maxFrequency(nums, k, numOperations);
    }

    public int maxFrequencyV2(int[] nums, int k, int numOperations) {
        return new Method2.Solution().maxFrequency(nums, k, numOperations);
    }

    /**
     * 解法 1 · 差分
     * 题意与 I 相同，但 $x$ 与 $k$ 可至 $10^9$，不能开真实数组，只能用有序映射做离散差分。 覆盖关系不变：仍在 $x-k$、 $x+k+1$ 与 $x$ 三处打点，排序后扫前缀和。 频率公式同为 $min(s,cnt[x]+numOperations)$，实现与 I 共用。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3347.Maximum%20Frequency%20of%20an%20Element%20After%20Performing%20Operations%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxFrequency(int[] nums, int k, int numOperations) {
                Map<Integer, Integer> cnt = new HashMap<>();
                TreeMap<Integer, Integer> d = new TreeMap<>();
                for (int x : nums) {
                    // 1. cnt 用 x 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    cnt.merge(x, 1, Integer::sum);
                    d.putIfAbsent(x, 0);
                    // 2. d 用 x - k 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    d.merge(x - k, 1, Integer::sum);
                    d.merge(x + k + 1, -1, Integer::sum);
                }
                int ans = 0, s = 0;
                for (var e : d.entrySet()) {
                    int x = e.getKey(), t = e.getValue();
                    // 3. 本轮对 s 的贡献是 t。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += t;
                    ans = Math.max(ans, Math.min(s, cnt.getOrDefault(x, 0) + numOperations));
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 排序、哈希计数、哈希集合
     * 时间 O(nlog n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3347.%20Maximum%20Frequency%20of%20an%20Element%20After%20Performing%20Operations%20II
     */
    public static class Method2 {
        public static class Solution {
          // Same as 3346. Maximum Frequency of an Element After Performing Operations I
          public int maxFrequency(int[] nums, int k, int numOperations) {
            int ans = 1;
            int adjustable = 0;
            Map<Integer, Integer> count = new HashMap<>();
            TreeMap<Integer, Integer> line = new TreeMap<>();
            TreeSet<Integer> candidates = new TreeSet<>();

            for (final int num : nums) {
              // 1. count 用 num 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
              count.merge(num, 1, Integer::sum);
              line.merge(num - k, 1, Integer::sum);
              // 2. 样例 1 中，观察本行执行后 line 的变化（节选）  {0:1,3:-1} → {0:1,3:0,6:-1}。
              line.merge(num + k + 1, -1, Integer::sum);
              candidates.add(num);
              candidates.add(num - k);
              candidates.add(num + k + 1);
            }

            for (final int num : candidates) {
              // 3. 查 line 时，键 num 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
              adjustable += line.getOrDefault(num, 0);
              final int countNum = count.getOrDefault(num, 0);
              final int adjusted = adjustable - countNum;
              // 4. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
              ans = Math.max(ans, countNum + Math.min(numOperations, adjusted));
            }

            return ans;
          }
        }
    }


    /**
     * 解法 3 · 排序
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3301_3400/s3347_maximum_frequency_of_an_element_after_performing_operations_ii/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int maxFrequency(int[] nums, int k, int numOperations) {
                // 1. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(nums);
                int n = nums.length;
                int l = 0;
                int r = 0;
                int i = 0;
                int j = 0;
                int res = 0;
                while (i < n) {
                    while (j < n && nums[j] == nums[i]) {
                        j++;
                    }
                    while (l < i && nums[i] - nums[l] > k) {
                        l++;
                    }
                    while (r < n && nums[r] - nums[i] <= k) {
                        // 2. 样例 1 中，观察本行执行后 r 的变化（节选）  1 → 2 → 3。
                        r++;
                    }
                    // 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    res = Math.max(res, Math.min(i - l + r - j, numOperations) + j - i);
                    i = j;
                }
                i = 0;
                j = 0;
                while (i < n && j < n) {
                    while (j < n && j - i < numOperations && nums[j] - nums[i] <= k * 2) {
                        j++;
                    }
                    res = Math.max(res, j - i);
                    i++;
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3347, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3347,\"name\":\"maxFrequency\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,4,5],1,2],\"expected\":2},{\"inputs\":[[5,11,20,20],5,1],\"expected\":2}]}";
}

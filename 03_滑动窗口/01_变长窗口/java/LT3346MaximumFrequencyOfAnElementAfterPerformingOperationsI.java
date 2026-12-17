package com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.variable;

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
 * LeetCode 3346 · 执行操作后元素的最高频率 I / Maximum Frequency of an Element After Performing Operations I · Medium
 * 配套笔记  ../LT_3346_滑动窗口_执行操作后元素的最高频率_I.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,4,5],1,2] → 2
 * 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
 * 03_滑动窗口 / 01_变长窗口 · 全局 #826
 * https://leetcode.cn/problems/maximum-frequency-of-an-element-after-performing-operations-i/
 * 差分、排序、哈希计数、哈希集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3346.Maximum%20Frequency%20of%20an%20Element%20After%20Performing%20Operations%20I/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3346.%20Maximum%20Frequency%20of%20an%20Element%20After%20Performing%20Operations%20I
 */
public class LT3346MaximumFrequencyOfAnElementAfterPerformingOperationsI {
    public int maxFrequency(int[] nums, int k, int numOperations) {
        return new Method1.Solution().maxFrequency(nums, k, numOperations);
    }

    public int maxFrequencyV2(int[] nums, int k, int numOperations) {
        return new Method2.Solution().maxFrequency(nums, k, numOperations);
    }

    /**
     * 解法 1 · 差分
     * 每个 $x$ 可变成 $[x-k,x+k]$ 内任一整数，至多改 $numOperations$ 次，使某个值频率最大。 $n ≤ 10^5$，不能枚举目标再扫数组。 目标 $y$ 能吸引所有区间覆盖 $y$ 的元素；其中已经等于 $y$ 的不必改。差分数组在 $x-k$ 加一、 $x+k+1$ 减一，并在 $x$ 处插 $0$ 以便统计原值。 按坐标排序做前缀和得覆盖数 $s$，频率为 $min(s,cnt[y]+numOperations)$，取最大。 根据题目描述，对于数组 $nums$ 中的每个元素 $x$，我们可以将其变为 $[x-k, x+k]$ 范围内的任意整数。我们希望通过对 $nums$ 中的若干元素进行操作，使得某个整数在数组中出现的次数最多。 题目可以转化为，将每个元素 $x$ 对应的区间 $[x-k, x+k]$ 的所有元素进行合并，找出合并后区间中包含最多原始元素的整数。这可以通过差分数组来实现。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3346.Maximum%20Frequency%20of%20an%20Element%20After%20Performing%20Operations%20I/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxFrequency(int[] nums, int k, int numOperations) {
                // 每个 x 可变成 [x-k,x+k] 内任一整数，至多改 numOperations 次，使某个值频率最大。 n \le 10^5，不能枚举目标再扫数组。 目标 y 能吸引所有区间覆盖 y 的元素；其中已经等于 y 的不必改。差分数组在 x-k 加一、 x+k+1 减一，并在 x 处插 0 以便统计原值。 按坐标排序做前缀和得覆盖数 s，频率为 \min(s,cnt[y]+numOperations)，取最大。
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
                for (Map.Entry<Integer,Integer> e : d.entrySet()) {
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
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3346.%20Maximum%20Frequency%20of%20an%20Element%20After%20Performing%20Operations%20I
     */
    public static class Method2 {
        public static class Solution {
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
     * 解法 3 · 计数表
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3301_3400/s3346_maximum_frequency_of_an_element_after_performing_operations_i/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            private int getMax(int[] nums) {
                int max = nums[0];
                for (int num : nums) {
                    // 1. 样例 1 中，观察本行执行后 max 的变化（节选）  1 → 4 → 5。
                    max = Math.max(num, max);
                }
                return max;
            }

            public int maxFrequency(int[] nums, int k, int numOperations) {
                int maxNum = getMax(nums);
                int n = maxNum + k + 2;
                int[] freq = new int[n];
                for (int num : nums) {
                    // 2. freq 以 num 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    freq[num]++;
                }
                int[] pref = new int[n];
                pref[0] = freq[0];
                for (int i = 1; i < n; i++) {
                    pref[i] = pref[i - 1] + freq[i];
                }
                int res = 0;
                for (int i = 0; i < n; i++) {
                    int left = Math.max(0, i - k);
                    int right = Math.min(n - 1, i + k);
                    int tot = pref[right];
                    if (left > 0) {
                        tot -= pref[left - 1];
                    }
                    // 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                    res = Math.max(res, freq[i] + Math.min(numOperations, tot - freq[i]));
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3346, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3346,\"name\":\"maxFrequency\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,4,5],1,2],\"expected\":2},{\"inputs\":[[5,11,20,20],5,1],\"expected\":2}]}";
}

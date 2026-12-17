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
 * LeetCode 2561 · 重排水果 / Rearranging Fruits · Hard
 * 配套笔记  ../LT_2561_贪心_重排水果.md
 * 手算样例 1（参数列表 → 参考结果）  [[4,2,2,2],[1,4,1,2]] → 1
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #807
 * https://leetcode.cn/problems/rearranging-fruits/
 * 贪心 + 构造
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2561.Rearranging%20Fruits/README.md
 */
public class LT2561RearrangingFruits {
    public long minCost(int[] basket1, int[] basket2) {
        return new Method1.Solution().minCost(basket1, basket2);
    }

    /**
     * 解法 1 · 贪心 + 构造
     * 交换两篮中的水果使两边多重集相同，一次代价为二者较小值。先对每个取值做差：一侧多出的必须与另一侧多出的对换。差为奇数则无解。 需要换出的水果按值排序后，较小的一半应与较大的一半配对。直接交换代价是较小者本身；也可借全局最小水果 $mi$ 中转两次，代价 $2mi$。对较小一半取 $min(x,2mi)$ 之和。 我们可以先将两个数组中共有的元素去掉，对于剩下的每个数字，其出现的次数必须为偶数，否则无法构造出相同的数组。不妨记去除共有元素后，两数组分别为 $a$ 和 $b$。 接下来，我们考虑如何进行交换。 如果我们要交换 $a$ 中最小的数，那么我们要在 $b$ 中找到最大的数，与其进行交换；同理，如果我们要交换 $b$ 中最小的数，那么我们要在 $a$ 中找到最大的数，与其进行交换。可以通过排序来实现。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2561.Rearranging%20Fruits/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long minCost(int[] basket1, int[] basket2) {
                // 交换两篮中的水果使两边多重集相同，一次代价为二者较小值。先对每个取值做差：一侧多出的必须与另一侧多出的对换。差为奇数则无解。 需要换出的水果按值排序后，较小的一半应与较大的一半配对。直接交换代价是较小者本身；也可借全局最小水果 mi 中转两次，代价 2mi。对较小一半取 \min(x,2mi) 之和。
                int n = basket1.length;
                Map<Integer, Integer> cnt = new HashMap<>();
                for (int i = 0; i < n; ++i) {
                    // 1. cnt 用 basket1[i] 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    cnt.merge(basket1[i], 1, Integer::sum);
                    cnt.merge(basket2[i], -1, Integer::sum);
                }
                int mi = 1 << 30;
                List<Integer> nums = new ArrayList<>();
                for (Map.Entry<Integer,Integer> e : cnt.entrySet()) {
                    int x = e.getKey(), v = e.getValue();
                    if (v % 2 != 0) {
                        return -1;
                    }
                    for (int i = Math.abs(v) / 2; i > 0; --i) {
                        // 2. 样例 1 中，观察本行执行后 nums 的变化（节选）  [1] → [1,2]。
                        nums.add(x);
                    }
                    // 3. mi 是滚动维护的历史最小值。新候选 x 不能改进时保留原值。
                    mi = Math.min(mi, x);
                }
                Collections.sort(nums);
                int m = nums.size();
                long ans = 0;
                for (int i = 0; i < m / 2; ++i) {
                    ans += Math.min(nums.get(i), mi * 2);
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 排序、哈希计数
     * 与首解相比，省去位集合。 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 时间 Quickselect: O(n), Sort: O(nlog n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2561.%20Rearranging%20Fruits
     */
    public static class Method2 {
        public static class Solution {
          public long minCost(int[] basket1, int[] basket2) {
            long ans = 0;
            List<Integer> swapped = new ArrayList<>();
            Map<Integer, Integer> count = new HashMap<>();

            for (final int b : basket1)
              // count 用 b 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
              count.merge(b, 1, Integer::sum);

            for (final int b : basket2)
              count.merge(b, -1, Integer::sum);

            for (Map.Entry<Integer, Integer> entry : count.entrySet()) {
              final Integer num = entry.getKey();
              final Integer freq = entry.getValue();
              if (freq % 2 != 0)
                return -1;
              for (int i = 0; i < Math.abs(freq) / 2; ++i)
                swapped.add(num);
            }

            final int minNum =
                Math.min(Arrays.stream(basket1).min().getAsInt(), Arrays.stream(basket2).min().getAsInt());
            Collections.sort(swapped);

            for (int i = 0; i < swapped.size() / 2; ++i)
              ans += Math.min(minNum * 2, swapped.get(i));
            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2561, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2561,\"name\":\"minCost\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[4,2,2,2],[1,4,1,2]],\"expected\":1},{\"inputs\":[[2,3,4,1],[3,2,5,1]],\"expected\":-1}]}";
}

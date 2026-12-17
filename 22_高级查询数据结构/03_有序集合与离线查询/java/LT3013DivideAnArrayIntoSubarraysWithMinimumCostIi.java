package com.shinnlove.springall.algorithm.leetcode.advanced_22.ordered;
import java.util.Comparator;
import java.util.TreeSet;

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
 * LeetCode 3013 · 将数组分成最小总代价的子数组 II / Divide an Array Into Subarrays With Minimum Cost II · Hard
 * 配套笔记  ../LT_3013_高级查询数据结构_将数组分成最小总代价的子数组_II.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,3,2,6,4,2],3,3] → 5
 * 自测  两个事件键值相同时，先更新再查询与先查询再更新可能得到不同答案，按题意检查先后顺序。
 * 22_高级查询数据结构 / 03_有序集合与离线查询 · 全局 #1639
 * https://leetcode.cn/problems/divide-an-array-into-subarrays-with-minimum-cost-ii/
 * 有序集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3013.Divide%20an%20Array%20Into%20Subarrays%20With%20Minimum%20Cost%20II/README.md
 */
public class LT3013DivideAnArrayIntoSubarraysWithMinimumCostIi {
    public long minimumCost(int[] nums, int k, int dist) {
        return new Method1.Solution().minimumCost(nums, k, dist);
    }

    /**
     * 解法 1 · 有序集合
     * 与 I 不同， $k$ 与窗口跨度 $dist$ 可变且 $n ≤ 10^5$。第一段仍固定带走 $nums[0]$，其余 $k-1$ 个段首必须落在长度为 $dist+1$ 的窗口内。 每个窗口要求其中最小的 $k-1$ 个数之和。朴素对每个窗口排序过慢。 用两个有序集合分别保存窗口内最小的 $k-1$ 个数与其余数，并维护前者的和。窗口滑动时按大小决定插入左或右集合，再平衡两边的基数。
     * 时间复杂度 O(n log dist)，空间复杂度 O(dist)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3013.Divide%20an%20Array%20Into%20Subarrays%20With%20Minimum%20Cost%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            private final TreeMap<Integer, Integer> l = new TreeMap<>();
            private final TreeMap<Integer, Integer> r = new TreeMap<>();
            private long s;
            private int size;

            public long minimumCost(int[] nums, int k, int dist) {
                --k;
                s = nums[0];
                for (int i = 1; i < dist + 2; ++i) {
                    // 1. 本轮对 s 的贡献是 nums[i]。手推时保留累加前后的两个值，检查是否多算了一次。
                    s += nums[i];
                    l.merge(nums[i], 1, Integer::sum);
                }
                size = dist + 1;
                while (size > k) {
                    l2r();
                }
                long ans = s;
                for (int i = dist + 2; i < nums.length; ++i) {
                    int x = nums[i - dist - 1];
                    if (l.containsKey(x)) {
                        if (l.merge(x, -1, Integer::sum) == 0) {
                            l.remove(x);
                        }
                        s -= x;
                        --size;
                    } else if (r.merge(x, -1, Integer::sum) == 0) {
                        r.remove(x);
                    }
                    int y = nums[i];
                    if (y < l.lastKey()) {
                        // 2. l 用 y 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                        l.merge(y, 1, Integer::sum);
                        ++size;
                        // 3. 本轮对 s 的贡献是 y。手推时保留累加前后的两个值，检查是否多算了一次。
                        s += y;
                    } else {
                        r.merge(y, 1, Integer::sum);
                    }
                    while (size < k) {
                        r2l();
                    }
                    while (size > k) {
                        l2r();
                    }
                    ans = Math.min(ans, s);
                }
                return ans;
            }

            private void l2r() {
                int x = l.lastKey();
                // 4. 样例 1 中，观察本行执行后 s 的变化（节选）  10 → 6。
                s -= x;
                if (l.merge(x, -1, Integer::sum) == 0) {
                    l.remove(x);
                }
                --size;
                r.merge(x, 1, Integer::sum);
            }

            private void r2l() {
                int x = r.firstKey();
                if (r.merge(x, -1, Integer::sum) == 0) {
                    r.remove(x);
                }
                l.merge(x, 1, Integer::sum);
                s += x;
                ++size;
            }
        }
    }


    /**
     * 解法 2 · 省去递归调用的实现
     * 与首解相比，省去递归调用。 完整实现位于本题的 Java 文件。返回处 `return nums[0] + answer` 给出了这一版最终取值的位置。
     * 按操作计，时间 O(L+H log(M+1))。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3001_3100/s3013_divide_an_array_into_subarrays_with_minimum_cost_ii/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public long minimumCost(int[] nums, int k, int dist) {
                Comparator<Integer> comparator =
                        (i, j) ->
                                nums[i] == nums[j]
                                        ? Integer.compare(i, j)
                                        : Integer.compare(nums[i], nums[j]);
                TreeSet<Integer> used = new TreeSet<>(comparator);
                TreeSet<Integer> unused = new TreeSet<>(comparator);
                k--;
                long sum = 0;
                long n = nums.length;
                long answer = Long.MAX_VALUE;
                for (int currentWindow = 1;
                        currentWindow <= Math.min((long) dist + 1, n - 1);
                        currentWindow++) {
                    // 1. 本轮对 sum 的贡献是 nums[currentWindow]。手推时保留累加前后的两个值，检查是否多算了一次。
                    sum += nums[currentWindow];
                    used.add(currentWindow);
                }
                while (used.size() > k) {
                    // 2. 样例 1 中，观察本行执行后 largeValueIndex 的变化（节选）  3 → 4。
                    int largeValueIndex = used.pollLast();
                    sum -= nums[largeValueIndex];
                    unused.add(largeValueIndex);
                }
                answer = Math.min(sum, answer);
                for (int currentWindow = dist + 2, prevWindow = 1;
                        currentWindow < n;
                        currentWindow++, prevWindow++) {
                    unused.add(currentWindow);
                    if (used.contains(prevWindow)) {
                        sum -= nums[prevWindow];
                        used.remove(prevWindow);
                        int smallValueIndex = unused.pollFirst();
                        // 3. 本轮对 sum 的贡献是 nums[smallValueIndex]。手推时保留累加前后的两个值，检查是否多算了一次。
                        sum += nums[smallValueIndex];
                        used.add(smallValueIndex);
                    } else {
                        unused.remove(prevWindow);
                        if (nums[used.last()] > nums[unused.first()]) {
                            int largeValueIndex = used.pollLast();
                            sum -= nums[largeValueIndex];
                            unused.add(largeValueIndex);
                            int smallValueIndex = unused.pollFirst();
                            sum += nums[smallValueIndex];
                            used.add(smallValueIndex);
                        }
                    }
                    // 4. answer 是滚动维护的历史最小值。新候选 sum 不能改进时保留原值。
                    answer = Math.min(answer, sum);
                }
                return nums[0] + answer;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3013, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3013,\"name\":\"minimumCost\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,3,2,6,4,2],3,3],\"expected\":5},{\"inputs\":[[10,1,2,2,2,1],4,3],\"expected\":15},{\"inputs\":[[10,8,18,9],3,1],\"expected\":36}]}";
}

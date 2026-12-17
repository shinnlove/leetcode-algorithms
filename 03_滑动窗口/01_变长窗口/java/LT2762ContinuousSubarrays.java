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
 * LeetCode 2762 · 不间断子数组 / Continuous Subarrays · Medium
 * 配套笔记  ../LT_2762_滑动窗口_不间断子数组.md
 * 手算样例 1（参数列表 → 参考结果）  [[5,4,2,4]] → 8
 * 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
 * 03_滑动窗口 / 01_变长窗口 · 全局 #683
 * https://leetcode.cn/problems/continuous-subarrays/
 * 有序列表 + 双指针、逐项迭代、滑动窗口+有序集合/哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2762.Continuous%20Subarrays/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2762.%20Continuous%20Subarrays
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/352/c/README.md
 */
public class LT2762ContinuousSubarrays {
    public long continuousSubarrays(int[] nums) {
        return new Method1.Solution().continuousSubarrays(nums);
    }

    public long continuousSubarraysV2(int[] nums) {
        return new Method2.Solution().continuousSubarrays(nums);
    }

    public long continuousSubarraysV3(int[] nums) {
        return new Method3.Solution().continuousSubarrays(nums);
    }

    /**
     * 解法 1 · 有序列表 + 双指针
     * 子数组不间断当且仅当最大值与最小值之差不超过 $2$，统计这样的子数组个数。枚举端点再求最值是平方，长度 $10^5$ 不可行。 右端点纳入新元素后，有序列表中的最大最小之差若超过 $2$，就弹出左端元素直至合法。此时以右端结尾的合法子数组个数等于表的大小。 我们可以用双指针 $i$ 和 $j$ 维护当前子数组的左右端点，用一个有序列表维护当前子数组的所有元素。 遍历数组 $nums$，对于当前遍历到的数字 $nums[i]$，我们将其加到有序列表中，如果此时有序列表中的最大值与最小值的差值大于 $2$，那么我们循环右移指针 $i$，不断将 $nums[i]$ 从有序列表中移出，直到列表为空或者有序列表元素的最大差值不大于 $2$。此时不间断的子数组数目为 $j - i + 1$，我们将其添加到答案中。 遍历结束，返回答案即可。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2762.Continuous%20Subarrays/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long continuousSubarrays(int[] nums) {
                // 子数组不间断当且仅当最大值与最小值之差不超过 2，统计这样的子数组个数。枚举端点再求最值是平方，长度 10^5 不可行。 右端点纳入新元素后，有序列表中的最大最小之差若超过 2，就弹出左端元素直至合法。此时以右端结尾的合法子数组个数等于表的大小。
                long ans = 0;
                int i = 0, n = nums.length;
                TreeMap<Integer, Integer> tm = new TreeMap<>();
                for (int j = 0; j < n; ++j) {
                    // 1. tm 用 nums[j] 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    tm.merge(nums[j], 1, Integer::sum);
                    while (tm.lastEntry().getKey() - tm.firstEntry().getKey() > 2) {
                        tm.merge(nums[i], -1, Integer::sum);
                        if (tm.get(nums[i]) == 0) {
                            tm.remove(nums[i]);
                        }
                        ++i;
                    }
                    // 2. 本轮对 ans 的贡献是 j - i + 1。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += j - i + 1;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * 时间 O(n)，空间 O(1)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2762.%20Continuous%20Subarrays
     */
    public static class Method2 {
        public static class Solution {
          public long continuousSubarrays(int[] nums) {
            long ans = 1; // [nums[0]]
            int left = nums[0] - 2;
            int right = nums[0] + 2;
            int l = 0;

            // nums[l..r] is a valid window with range in [left, right].
            for (int r = 1; r < nums.length; r++) {
              if (left <= nums[r] && nums[r] <= right) {
                // 1. left 是滚动维护的历史最大值。新候选 nums[r] - 2 不能改进时保留原值。
                left = Math.max(left, nums[r] - 2);
                right = Math.min(right, nums[r] + 2);
              } else {
                // nums[r] is out-of-bounds, so reconstruct the window.
                left = nums[r] - 2;
                right = nums[r] + 2;
                l = r;
                // If we consistently move leftward in each iteration, it implies that
                // the entire left subarray satisfies the given condition. For every
                // subarray with l in the range [0, r], the condition is met, preventing
                // the code from reaching the final "else" condition. Instead, it stops
                // at the "if" condition.
                while (nums[r] - 2 <= nums[l] && nums[l] <= nums[r] + 2) {
                  // 2. left 是滚动维护的历史最大值。新候选 nums[l] - 2 不能改进时保留原值。
                  left = Math.max(left, nums[l] - 2);
                  right = Math.min(right, nums[l] + 2);
                  --l;
                }
                ++l;
              }
              // nums[l..r], nums[l + 1..r], ..., nums[r]
              ans += r - l + 1;
            }

            return ans;
          }
        }
    }

    /**
     * 解法 3 · 滑动窗口+有序集合/哈希表
     * 前置知识：滑动窗口【基础算法精讲 03】。 在遍历数组的同时，维护窗口内的元素及其出现次数。 由于绝对差至多为 $2$，所以用有序集合或者哈希表维护都行。 由于绝对差大于 $2$ 就会缩小窗口，所以当窗口包含 $4$ 个元素时，就一定会缩小窗口了。比如窗口有 $1,2,3,4$，绝对差等于 $3$。缩小窗口后，窗口至多包含 $3$ 个不同元素。所以无论用有序集合还是哈希表，其大小是 $O(1)$ 的，所以添加、删除和查询最值都是 $O(1)$ 时间的。 如果窗口内的最大值与最小值的差大于 $2$，就不断移动左端点 $left$，减少窗口内的数字。 内层循环结束后，$[left,right]$ 这个子数组是满足题目要求的。由于子数组越短，越能满足题目要求，所以除了 $[left,right]$，还有 $[left+1,right],[left+2,right],\ldots,[right,right]$ 都是满足要求的。
     * 两端单调移动，累计 O(n) 次窗口扩缩。哈希更新期望 O(1)，总期望 O(n)，计数表最多 O(n)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/352/c/README.md
     */
    public static class Method3 {
        public static class Solution {
            public long continuousSubarrays(int[] nums) {
                long ans = 0;
                TreeMap<Integer, Integer> t = new TreeMap<>();
                int left = 0;
                for (int right = 0; right < nums.length; right++) {
                    // 1. t 用 nums[right] 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                    t.merge(nums[right], 1, Integer::sum); // t[nums[right]]++
                    while (t.lastKey() - t.firstKey() > 2) {
                        int out = nums[left];
                        int c = t.get(out);
                        if (c == 1) {
                            t.remove(out);
                        } else {
                            t.put(out, c - 1);
                        }
                        left++;
                    }
                    // 2. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
                    ans += right - left + 1;
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2762, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2762,\"name\":\"continuousSubarrays\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[5,4,2,4]],\"expected\":8},{\"inputs\":[[1,2,3]],\"expected\":6}]}";
}

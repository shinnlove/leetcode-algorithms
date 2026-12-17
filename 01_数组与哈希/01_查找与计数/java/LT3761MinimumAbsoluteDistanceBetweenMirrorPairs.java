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
 * LeetCode 3761 · 镜像对之间最小绝对距离 / Minimum Absolute Distance Between Mirror Pairs · Medium
 * 配套笔记  ../LT_3761_数组与哈希_镜像对之间最小绝对距离.md
 * 手算样例 1（参数列表 → 参考结果）  [[12,21,45,33,54]] → 1
 * 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
 * 01_数组与哈希 / 01_查找与计数 · 全局 #974
 * https://leetcode.cn/problems/minimum-absolute-distance-between-mirror-pairs/
 * 哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3761.Minimum%20Absolute%20Distance%20Between%20Mirror%20Pairs/README.md
 */
public class LT3761MinimumAbsoluteDistanceBetweenMirrorPairs {
    public int minMirrorPairDistance(int[] nums) {
        return new Method1.Solution().minMirrorPairDistance(nums);
    }

    /**
     * 解法 1 · 哈希表
     * 镜像对要求 $reverse(nums[i])=nums[j]$。最近的 $j$ 一定来自该反转值最近一次出现的位置，从左到右扫描并用哈希表记下 $reverse(x)$ 的最后下标即可。 我们可以用一个哈希表 $pos$ 来记录每个反转后的数字最后一次出现的位置。 我们首先初始化答案 $ans = n + 1$，其中 $n$ 是数组 $nums$ 的长度。 接下来，遍历数组 $nums$，对于每个下标 $i$ 和对应的数字 $x = nums[i]$，如果 $pos$ 中存在键 $x$，则说明存在一个下标 $j$ 满足 $nums[j]$ 反转后等于 $x$，此时我们更新答案为 $min(ans, i - pos[x])$。然后，我们将 $pos[reverse(x)]$ 更新为 $i$。继续这个过程直到遍历完整个数组。 最后，如果答案 $ans$ 仍然等于 $n + 1$，则说明不存在镜像对，我们返回 $-1$；否则，返回答案 $ans$。
     * 时间复杂度 O(n log M)，空间复杂度 O(n)。其中 n 是数组 nums 的长度，而 M 是数组中数字的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3761.Minimum%20Absolute%20Distance%20Between%20Mirror%20Pairs/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minMirrorPairDistance(int[] nums) {
                // 镜像对要求 reverse(nums[i])=nums[j]。最近的 j 一定来自该反转值最近一次出现的位置，从左到右扫描并用哈希表记下 reverse(x) 的最后下标即可。
                int n = nums.length;
                Map<Integer, Integer> pos = new HashMap<>(n);
                int ans = n + 1;
                for (int i = 0; i < n; ++i) {
                    if (pos.containsKey(nums[i])) {
                        // 1. ans 是滚动维护的历史最小值。新候选 i - pos.get(nums[i]) 不能改进时保留原值。
                        ans = Math.min(ans, i - pos.get(nums[i]));
                    }
                    // 2. 样例 1 中，观察本行执行后 pos 的变化（节选）  {21:0} → {12:1,21:0} → {12:1,21:0,54:2} → {33:3,12:1,21:0,54:2}。
                    pos.put(reverse(nums[i]), i);
                }
                return ans > n ? -1 : ans;
            }

            private int reverse(int x) {
                int y = 0;
                for (; x > 0; x /= 10) {
                    y = y * 10 + x % 10;
                }
                return y;
            }
        }
    }


    /**
     * 解法 2 · 省去反转顺序、递归调用的实现
     * 与首解相比，省去反转顺序、递归调用。 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
     * 时间复杂度：O(nlog U)，其中 n 是 nums 的长度，U=max(nums)。反转一个数字需要 O(log U) 时间。 空间复杂度：O(n)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/478/c/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int minMirrorPairDistance(int[] nums) {
                int n = nums.length;
                int ans = n;
                Map<Integer, Integer> lastIndex = new HashMap<>(n, 1); // 预分配空间

                for (int j = 0; j < n; j++) {
                    int x = nums[j];
                    Integer i = lastIndex.get(x);
                    if (i != null) {
                        // 1. ans 是滚动维护的历史最小值。新候选 j - i 不能改进时保留原值。
                        ans = Math.min(ans, j - i);
                    }

                    // 计算 reverse(x)，不用字符串
                    int rev = 0;
                    for (; x > 0; x /= 10) {
                        // 2. 样例 1 中，观察本行执行后 rev 的变化（节选）  2 → 21 → 1 → 12。
                        rev = rev * 10 + x % 10;
                    }
                    lastIndex.put(rev, j);
                }

                return ans < n ? ans : -1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3761, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3761,\"name\":\"minMirrorPairDistance\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[12,21,45,33,54]],\"expected\":1},{\"inputs\":[[120,21]],\"expected\":1},{\"inputs\":[[21,120]],\"expected\":-1}]}";
}

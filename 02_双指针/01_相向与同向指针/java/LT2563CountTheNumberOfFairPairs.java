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
 * LeetCode 2563 · 统计公平数对的数目 / Count the Number of Fair Pairs · Medium
 * 02_双指针 / 01_相向与同向指针 · 全局 #598
 * https://leetcode.cn/problems/count-the-number-of-fair-pairs/
 * 排序 + 二分查找、两次相向双指针
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2563.Count%20the%20Number%20of%20Fair%20Pairs/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/332/b/README.md
 */
public class LT2563CountTheNumberOfFairPairs {
    public long countFairPairs(int[] nums, int lower, int upper) {
        return new Method1.Solution().countFairPairs(nums, lower, upper);
    }

    public long countFairPairsV2(int[] nums, int lower, int upper) {
        return new Method2.Solution().countFairPairs(nums, lower, upper);
    }

    /**
     * 解法 1 · 排序 + 二分查找
     * 统计满足 $lower≤ nums[i]+nums[j]≤ upper$ 的无序对。双重循环在 $n≤ 10^5$ 时不可行。 和只与取值有关，排序不改变答案。固定 $x=nums[i]$ 后，另一侧落在 $[lower-x,upper-x]$，两次下界之差即个数，下标从 $i+1$ 起以免重复。
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2563.Count%20the%20Number%20of%20Fair%20Pairs/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long countFairPairs(int[] nums, int lower, int upper) {
                // 统计满足 lower\le nums[i]+nums[j]\le upper 的无序对。双重循环在 n\le 10^5 时不可行。 和只与取值有关，排序不改变答案。固定 x=nums[i] 后，另一侧落在 [lower-x,upper-x]，两次下界之差即个数，下标从 i+1 起以免重复。
                // 此处排序会修改被排序数组；若它直接引用入参，需留意调用方是否要求保留原顺序。
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(nums);
                long ans = 0;
                int n = nums.length;
                for (int i = 0; i < n; ++i) {
                    int j = search(nums, lower - nums[i], i + 1);
                    int k = search(nums, upper - nums[i] + 1, i + 1);
                    ans += k - j;
                }
                return ans;
            }

            private int search(int[] nums, int x, int left) {
                int right = nums.length;
                while (left < right) {
                    int mid = (left + right) >> 1;
                    if (nums[mid] >= x) {
                        right = mid;
                    } else {
                        left = mid + 1;
                    }
                }
                return left;
            }
        }
    }

    /**
     * 解法 2 · 两次相向双指针
     * - 时间复杂度：$O(nlog n)$，其中 $n$ 为 $nums$ 的长度。瓶颈在排序上。 - 空间复杂度：$O(1)$。忽略排序的栈开销。 我们也可以枚举左边的 $i$，统计右边有多少个合法的 $j$。 枚举 $i$，计算满足 $j>i$ 且 $nums[j] ≤ upper - nums[i]$ 的 $j$ 的个数，记作 $\text{count}(upper)$。 枚举 $i$，计算满足 $j>i$ 且 $nums[j] < lower - nums[i]$，也就是 $nums[j] ≤ lower - 1 - nums[i]$ 的 $j$ 的个数，记作 $\text{count}(lower-1)$。 答案就是 $\text{count}(upper) - \text{count}(lower-1)$。 怎么计算 $\text{count}(upper)$？ 初始化 $j=n-1$。
     * 排序主导 O(n log n) 时间，计数、结果缓冲与排序工作空间保守上界 O(n)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/332/b/README.md
     */
    public static class Method2 {
        public static class Solution {
            public long countFairPairs(int[] nums, int lower, int upper) {
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(nums);
                return count(nums, upper) - count(nums, lower - 1);
            }

            private long count(int[] nums, int upper) {
                long res = 0;
                int j = nums.length - 1;
                for (int i = 0; i < nums.length; i++) {
                    while (j > i && nums[j] > upper - nums[i]) {
                        j--;
                    }
                    if (j == i) {
                        break;
                    }
                    res += j - i;
                }
                return res;
            }
        }
    }


    /**
     * 解法 3 · 相向三指针
     * 与首解相比，省去二分定位、递归调用。 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/332/b/README.md
     */
    public static class Method3 {
        public static class Solution {
            public long countFairPairs(int[] nums, int lower, int upper) {
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(nums);
                long ans = 0;
                int l = nums.length;
                int r = nums.length;
                for (int j = 0; j < nums.length; j++) {
                    while (r > 0 && nums[r - 1] > upper - nums[j]) {
                        r--;
                    }
                    while (l > 0 && nums[l - 1] >= lower - nums[j]) {
                        l--;
                    }
                    // 在方法一中，二分的结果必须 <= j
                    // 方法二同理，要保证 l 和 r 都 <= j
                    ans += Math.min(r, j) - Math.min(l, j);
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2563, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2563,\"name\":\"countFairPairs\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[0,1,7,4,4,5],3,6],\"expected\":6},{\"inputs\":[[1,7,9,2,5],11,11],\"expected\":1}]}";
}

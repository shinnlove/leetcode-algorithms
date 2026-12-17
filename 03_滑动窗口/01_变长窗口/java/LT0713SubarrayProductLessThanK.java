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
 * LeetCode 713 · 乘积小于 K 的子数组 / Subarray Product Less Than K · Medium
 * 配套笔记  ../LT_0713_滑动窗口_乘积小于_K_的子数组.md
 * 正数乘积窗口，k<=1 时答案为零。
 * 手算样例 1（参数列表 → 参考结果）  [[10,5,2,6],100] → 8
 * 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
 * 03_滑动窗口 / 01_变长窗口 · 全局 #311
 * https://leetcode.cn/problems/subarray-product-less-than-k/
 * 双指针、二分查找、滑动窗口
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0713.Subarray%20Product%20Less%20Than%20K/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/subarray-product-less-than-k.md
 */
public class LT0713SubarrayProductLessThanK {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        return new Method1.Solution().numSubarrayProductLessThanK(nums, k);
    }

    public int numSubarrayProductLessThanKV2(int[] nums, int k) {
        return new Method2.Solution().numSubarrayProductLessThanK(nums, k);
    }

    public int numSubarrayProductLessThanKV3(int[] nums, int k) {
        return new Method3.Solution().numSubarrayProductLessThanK(nums, k);
    }

    /**
     * 解法 1 · 双指针
     * 统计乘积严格小于 $k$ 的连续子数组个数。数组长度可达 $3× 10^4$，枚举左右端点再求积为 $O(n^2)$，偏紧。 元素均为正整数，窗口乘积随右端扩张而单调不减。一旦乘积达到 $k$，必须右移左端才能恢复合法，因此每个端点至多移动一次。 维护乘积 $p$ 与左端 $l$：右端纳入 $x$ 后，若 $p≥ k$ 则不断除掉 $nums[l]$。此时以 $r$ 结尾的合法子数组个数为 $r-l+1$。一遍扫描即可。 我们可以用双指针维护一个滑动窗口，窗口内所有元素的乘积小于 $k$。 定义两个指针 $l$ 和 $r$ 分别指向滑动窗口的左右边界，初始时 $l = r = 0$。我们用一个变量 $p$ 记录窗口内所有元素的乘积，初始时 $p = 1$。 每次，我们将 $r$ 右移一位，将 $r$ 指向的元素 $x$ 加入窗口，更新 $p = p × x$。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0713.Subarray%20Product%20Less%20Than%20K/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int numSubarrayProductLessThanK(int[] nums, int k) {
                // 统计乘积严格小于 k 的连续子数组个数。数组长度可达 3\times 10^4，枚举左右端点再求积为 O(n^2)，偏紧。 元素均为正整数，窗口乘积随右端扩张而单调不减。一旦乘积达到 k，必须右移左端才能恢复合法，因此每个端点至多移动一次。 维护乘积 p 与左端 l：右端纳入 x 后，若 p\ge k 则不断除掉 nums[l]。此时以 r 结尾的合法子数组个数为 r-l+1。一遍扫描即可。
                int ans = 0, l = 0;
                int p = 1;
                for (int r = 0; r < nums.length; ++r) {
                    // 1. 样例 1 中，观察本行执行后 p 的变化（节选）  10 → 50 → 100 → 60。
                    p *= nums[r];
                    while (l <= r && p >= k) {
                        p /= nums[l++];
                    }
                    // 2. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
                    ans += r - l + 1;
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 二分查找
     * Products grow multiplicatively, which makes binary search tricky with raw values. However, taking logarithms converts products into sums: `log(a * b) = log(a) + log(b)`. This means we can build a prefix sum of logarithms and binary search for the rightmost position where the prefix sum difference is less than `log(k)`. For each starting index, we find how many valid ending positions exist.
     * 时间: O(n log n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/subarray-product-less-than-k.md
     */
    public static class Method2 {
        public static class Solution {
            public int numSubarrayProductLessThanK(int[] nums, int k) {
                if (k <= 1) return 0;
                int n = nums.length;
                double[] logs = new double[n + 1];
                double logK = Math.log(k);
                for (int i = 0; i < n; i++) {
                    logs[i + 1] = logs[i] + Math.log(nums[i]);
                }
                int res = 0;
                for (int i = 0; i < n; i++) {
                    // 1. 样例 1 中，观察本行执行后 l 的变化（节选）  1 → 2 → 3 → 4。
                    int l = i + 1, r = n + 1;
                    while (l < r) {
                        int mid = (l + r) >> 1;
                        if (logs[mid] < logs[i] + logK - 1e-12) {
                            l = mid + 1;
                        } else {
                            r = mid;
                        }
                    }
                    // 2. 本轮对 res 的贡献是 l - (i + 1)。手推时保留累加前后的两个值，检查是否多算了一次。
                    res += l - (i + 1);
                }
                return res;
            }
        }
    }

    /**
     * 解法 3 · 滑动窗口
     * Since all numbers are positive, the product of a subarray increases as we add elements and decreases as we remove them. This monotonic property makes sliding window ideal. We maintain a window [l, r] where the product is less than `k`. When adding `nums[r]` causes the product to exceed or equal `k`, we shrink from the left until the product drops below `k` again. Each valid window ending at `r` contributes `r - l + 1` new s…
     * 时间: O(n) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/subarray-product-less-than-k.md
     */
    public static class Method3 {
        public static class Solution {
            public int numSubarrayProductLessThanK(int[] nums, int k) {
                int res = 0, l = 0;
                long product = 1;
                for (int r = 0; r < nums.length; r++) {
                    product *= nums[r];
                    // 1. 注意一次移出未必足够。每次移动边界后，都要让窗口内的统计量同步变化。
                    while (l <= r && product >= k) {
                        product /= nums[l++];
                    }
                    // 2. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
                    res += (r - l + 1);
                }
                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(713, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":713,\"name\":\"numSubarrayProductLessThanK\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[10,5,2,6],100],\"expected\":8},{\"inputs\":[[1,2,3],0],\"expected\":0},{\"inputs\":[[3,8,8],15],\"expected\":3},{\"inputs\":[[7,8,7],20],\"expected\":3},{\"inputs\":[[6,1,5],13],\"expected\":5},{\"inputs\":[[1,8,6,7],5],\"expected\":1},{\"inputs\":[[7,4,3,1,3],15],\"expected\":10},{\"inputs\":[[6,6,5,5,7,5],10],\"expected\":6},{\"inputs\":[[5,6,3,7,2],10],\"expected\":5},{\"inputs\":[[1],18],\"expected\":1},{\"inputs\":[[1,6,7,5,8,2],1],\"expected\":0},{\"inputs\":[[6,2,6,6,7,7,5,3,2],18],\"expected\":13},{\"inputs\":[[1,7,3,5,4,1,5,8,5],9],\"expected\":12},{\"inputs\":[[2,5,5,7,3,6,6],17],\"expected\":8},{\"inputs\":[[5,2,2,5,2,3,5],14],\"expected\":12},{\"inputs\":[[1,3,7,8,3,1,3],7],\"expected\":8},{\"inputs\":[[3,8],4],\"expected\":1},{\"inputs\":[[1,2,1,5,2,4],11],\"expected\":15},{\"inputs\":[[2,8,1,7,2,5,5],6],\"expected\":5},{\"inputs\":[[5,7,3,5],7],\"expected\":3},{\"inputs\":[[6,8,5,1,4,3,6,2,6],19],\"expected\":16},{\"inputs\":[[1,8,7,4,1,3],11],\"expected\":9},{\"inputs\":[[4,5,6,1],3],\"expected\":1},{\"inputs\":[[6,7,2,3,4,4,4,7,7],6],\"expected\":5},{\"inputs\":[[2,6,2,5,4,8],14],\"expected\":9},{\"inputs\":[[8,2,8,5,1,2,8],10],\"expected\":9},{\"inputs\":[[7,6,8,6,2],5],\"expected\":1},{\"inputs\":[[7,3,5,6,5],2],\"expected\":0},{\"inputs\":[[6,5,8,4],14],\"expected\":4},{\"inputs\":[[3,8],1],\"expected\":0},{\"inputs\":[[4,3,1,4,8,7,8,5,6],18],\"expected\":14},{\"inputs\":[[3,3,1,2,8,5],5],\"expected\":6},{\"inputs\":[[5,4,4,3,8],12],\"expected\":5},{\"inputs\":[[2,8,3,4,7,3,1],13],\"expected\":9}]}";
}

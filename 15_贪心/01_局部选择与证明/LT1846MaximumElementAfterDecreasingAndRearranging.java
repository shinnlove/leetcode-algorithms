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
 * LeetCode 1846 · 减小和重新排列数组后的最大元素 / Maximum Element After Decreasing and Rearranging · Medium
 * 15_贪心 / 01_局部选择与证明 · 全局 #1023
 * https://leetcode.cn/problems/maximum-element-after-decreasing-and-rearranging/
 * 排序 + 贪心、状态遍历
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1846.Maximum%20Element%20After%20Decreasing%20and%20Rearranging/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/51/c/1846.md
 */
public class LT1846MaximumElementAfterDecreasingAndRearranging {
    public int maximumElementAfterDecrementingAndRearranging(int[] arr) {
        return new Method1.Solution().maximumElementAfterDecrementingAndRearranging(arr);
    }

    public int maximumElementAfterDecrementingAndRearrangingV2(int[] arr) {
        return new Method2.Solution().maximumElementAfterDecrementingAndRearranging(arr);
    }

    /**
     * 解法 1 · 排序 + 贪心
     * 可任意重排并把元素减小（不可增大），要求首项为 $1$ 且相邻差的绝对值不超过 $1$，同时最大化最大值。增大被禁止，故应尽量少减。 排序后令首项为 $1$，其后每一项至多比前一项大 $1$，超过则削到 $arr[i-1]+1$。这样在满足约束的前提下保留了尽可能大的递增序列，末项即为答案。 我们先对数组进行排序，然后将数组的第一个元素设置为 $1$。 接下来，我们从第二个元素开始遍历数组，如果当前元素与前一个元素的差值大于 $1$，我们就贪心地将当前元素减小为前一个元素加 $1$。 最后，我们返回数组中最后一个元素的值。
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1846.Maximum%20Element%20After%20Decreasing%20and%20Rearranging/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maximumElementAfterDecrementingAndRearranging(int[] arr) {
                // 可任意重排并把元素减小（不可增大），要求首项为 1 且相邻差的绝对值不超过 1，同时最大化最大值。增大被禁止，故应尽量少减。 排序后令首项为 1，其后每一项至多比前一项大 1，超过则削到 arr[i-1]+1。这样在满足约束的前提下保留了尽可能大的递增序列，末项即为答案。
                int n = arr.length;
                // 此处排序会修改被排序数组；若它直接引用入参，需留意调用方是否要求保留原顺序。
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(arr);
                arr[0] = 1;
                int ans = 1;
                for (int i = 1; i < n; ++i) {
                    arr[i] = Math.min(arr[i], arr[i - 1] + 1);
                }
                return arr[n - 1];
            }
        }
    }

    /**
     * 解法 2 · 逐项维护状态
     * - 时间复杂度：$O(nlog n)$，其中 $n$ 是 $arr$ 的长度。瓶颈在排序上。 - 空间复杂度：$O(1)$。忽略排序的栈开销。 对于最终序列，从左到右看，从 $1$ 开始，每次至多增加 $1$，所以答案至多为 $n$。 这意味着，原数组 $arr$ 中的大于 $n$ 的数都要减小到 $≤ n$。所以 $≥ n$ 的数可以视作 $n$。这样我们就可以用 $O(n)$ 的计数排序了。 设 $cnt[x]$ 为 $arr$ 中的 $x$ 的个数。 和写法一一样，从小到大遍历。例如现在遍历完了所有 $≤ 4$ 的数，得到的最大值为 $2$。继续遍历： - 如果 $cnt[5] = 2$，新的最大值是多少？第一个 $5$ 减小为 $3$，第二个 $5$ 减小为 $4$，所以新的最大值为 $4$。
     * 逐项更新有限状态、频率或当前位置。按 n 个输入和 q 次单点更新计，期望 O(n+q) 时间，O(n+q) 辅助上界。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/51/c/1846.md
     */
    public static class Method2 {
        public static class Solution {
            public int maximumElementAfterDecrementingAndRearranging(int[] arr) {
                int n = arr.length;
                int[] cnt = new int[n + 1];
                for (int x : arr) {
                    cnt[Math.min(x, n)]++;
                }

                int ans = 0;
                for (int x = 1; x <= n; x++) {
                    ans = Math.min(ans + cnt[x], x);
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1846, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1846,\"name\":\"maximumElementAfterDecrementingAndRearranging\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,2,1,2,1]],\"expected\":2},{\"inputs\":[[100,1,1000]],\"expected\":3},{\"inputs\":[[1,2,3,4,5]],\"expected\":5}]}";
}

package com.shinnlove.springall.algorithm.leetcode.heap_09.topk;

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
 * LeetCode 2386 · 找出数组的第 K 大和 / Find the K-Sum of an Array · Hard
 * 配套笔记  ../LT_2386_堆与TopK_找出数组的第_K_大和.md
 * 手算样例 1（参数列表 → 参考结果）  [[2,4,-2],5] → 2
 * 自测  检查 k 恰好为 1 以及两个候选优先级相同的情况，确认留下的是题目要求的候选。
 * 09_堆与TopK / 01_TopK与选择 · 全局 #1681
 * https://leetcode.cn/problems/find-the-k-sum-of-an-array/
 * 优先队列（小根堆）、二分答案 + 暴搜
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2386.Find%20the%20K-Sum%20of%20an%20Array/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/307/d/README.md
 */
public class LT2386FindTheKSumOfAnArray {
    public long kSum(int[] nums, int k) {
        return new Method1.Solution().kSum(nums, k);
    }

    public long kSumV2(int[] nums, int k) {
        return new Method2.Solution().kSum(nums, k);
    }

    /**
     * 解法 1 · 优先队列（小根堆）
     * 子序列和的第 $k$ 大。最大和 $mx$ 是全体正数之和，其余和等于 $mx$ 减去某段绝对值子序列。 $n ≤ 10^5$ 且 $k ≤ 2000$，不能枚举 $2^n$。 把绝对值排序后，用小根堆按不降顺序展开子序列和：每次弹出 $(s,i)$，再压入「加上 $nums[i]$」与「用 $nums[i]$ 替换 $nums[i-1]$」。第 $k-1$ 次弹出后堆顶即第 $k$ 小的减去量。
     * 时间复杂度 O(n log n + k log k)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2386.Find%20the%20K-Sum%20of%20an%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long kSum(int[] nums, int k) {
                long mx = 0;
                int n = nums.length;
                for (int i = 0; i < n; ++i) {
                    if (nums[i] > 0) {
                        // 1. 样例 1 中，观察本行执行后 mx 的变化（节选）  2 → 6。
                        mx += nums[i];
                    } else {
                        nums[i] *= -1;
                    }
                }
                // 2. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
                Arrays.sort(nums);
                PriorityQueue<Pair<Long, Integer>> pq
                    = new PriorityQueue<>(Comparator.comparing(Pair::getKey));
                pq.offer(new Pair<>(0L, 0));
                while (--k > 0) {
                    var p = pq.poll();
                    long s = p.getKey();
                    int i = p.getValue();
                    if (i < n) {
                        pq.offer(new Pair<>(s + nums[i], i + 1));
                        if (i > 0) {
                            pq.offer(new Pair<>(s + nums[i] - nums[i - 1], i + 1));
                        }
                    }
                }
                return mx - pq.peek().getKey();
            }
        }
    }

    /**
     * 解法 2 · 二分答案 + 暴搜
     * 计算 $nums$ 中所有非负数的和，记作 $sum$。 $nums$ 的任意一个子序列的元素和，都等价于从 $sum$ 中减去某些非负数 / 加上某些负数得到。 例如 $nums=[1,2,3,-4]$，其非负数的和为 $1+2+3=6$，我们可以从 $6$ 中减去 $2$ 得到 $nums$ 的子序列 $[1,3]$ 的和 $1+3=4$，也可以把 $6$ 和 $-4$ 相加，得到 $nums$ 的子序列 $[1,2,3,-4]$ 的和 $2$。 注意到，「减去非负数」和「加上负数」都相当于减去 $|nums[i]|$。 $sum$ 减去的数越小，$nums$ 的子序列和就越大。 现在要解决的问题是： - 把每个 $nums[i]$ 取绝对值后，$nums$ 的第 $k$ 小的子序列和是多少？ 1. 二分原理 2. 子集型回溯 二分答案，设当前二分的值为 $sumLimit$。
     * 时间复杂度：O(nlog n + klog U)，其中 n 为 nums 的长度，U=Σ\limits_{i=0}^{n-1}／nums[i]／。注意 check 的时间复杂度取决于递归中 `cnt++` 的次数，这不超过 k-1。 空间复杂度：O(min(k,n))。空间复杂度取决于递归的栈开销，我们至多递归 min(k,n) 层。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/307/d/README.md
     */
    public static class Method2 {
        public static class Solution {
            public long kSum(int[] nums, int k) {
                long sum = 0, right = 0;
                for (int i = 0; i < nums.length; i++) {
                    if (nums[i] >= 0) {
                        // 1. 本轮对 sum 的贡献是 nums[i]。手推时保留累加前后的两个值，检查是否多算了一次。
                        sum += nums[i];
                    } else {
                        nums[i] = -nums[i];
                    }
                    // 2. 样例 1 中，观察本行执行后 right 的变化（节选）  2 → 6 → 8。
                    right += nums[i];
                }
                // 3. 先使 nums 有序，后面的二分才能根据中点判断整侧元素。
                Arrays.sort(nums);

                long left = -1;
                while (left + 1 < right) { // 开区间二分，原理见【前置知识】
                    long mid = (left + right) / 2;
                    cnt = k - 1; // 空子序列算一个
                    dfs(0, mid, nums);
                    if (cnt == 0) { // 找到 k 个元素和不超过 mid 的子序列
                        right = mid;
                    } else {
                        left = mid;
                    }
                }
                return sum - right;
            }

            private int cnt;

            // 反向递归，增加改成减少，这样可以少传一些参数
            private void dfs(int i, long s, int[] nums) {
                if (cnt == 0 || i == nums.length || s < nums[i]) {
                    return;
                }
                cnt--;
                dfs(i + 1, s - nums[i], nums); // 选
                dfs(i + 1, s, nums); // 不选
            }
        }
    }


    /**
     * 解法 3 · 堆、排序
     * 时间 O(max(sort(nums), klog k))，空间 O(n + k)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2386.%20Find%20the%20K-Sum%20of%20an%20Array
     */
    public static class Method3 {
        public static class Solution {
          public long kSum(int[] nums, int k) {
            final long maxSum = getMaxSum(nums);
            final int[] absNums = getAbsNums(nums);
            long ans = maxSum;
            // (the next maximum sum, the next index i)
            Queue<Pair<Long, Integer>> maxHeap =
                new PriorityQueue<>((a, b) -> Long.compare(b.getKey(), a.getKey()));
            maxHeap.offer(new Pair<>(maxSum - absNums[0], 0));

            for (int j = 0; j < k - 1; ++j) {
              Pair<Long, Integer> pair = maxHeap.poll();
              final long nextMaxSum = pair.getKey();
              final int i = pair.getValue();
              // 1. 样例 1 中，观察本行执行后 ans 的变化（节选）  4 → 4 → 2 → 2。
              ans = nextMaxSum;
              if (i + 1 < absNums.length) {
                maxHeap.offer(new Pair<>(nextMaxSum - absNums[i + 1], i + 1));
                maxHeap.offer(new Pair<>(nextMaxSum - absNums[i + 1] + absNums[i], i + 1));
              }
            }

            return ans;
          }

          private long getMaxSum(int[] nums) {
            long maxSum = 0;
            for (final int num : nums)
              if (num > 0)
                maxSum += num;
            return maxSum;
          }

          private int[] getAbsNums(int[] nums) {
            for (int i = 0; i < nums.length; ++i)
              nums[i] = Math.abs(nums[i]);
            // 2. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
            Arrays.sort(nums);
            return nums;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2386, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2386,\"name\":\"kSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,4,-2],5],\"expected\":2},{\"inputs\":[[1,-2,3,4,-10,12],16],\"expected\":10}]}";
}

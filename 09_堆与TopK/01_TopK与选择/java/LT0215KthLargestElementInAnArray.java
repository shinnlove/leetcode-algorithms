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
 * LeetCode 215 · 数组中的第K个最大元素 / Kth Largest Element in an Array · Medium
 * 配套笔记  ../LT_0215_堆与TopK_数组中的第K个最大元素.md
 * 手算样例 1（参数列表 → 参考结果）  [[3,2,1,5,6,4],2] → 5
 * 自测  [5,5,3] 的第二大仍为 5。重复元素各占一个名次，第 k 大在升序数组中的下标为 n−k。
 * 09_堆与TopK / 01_TopK与选择 · 全局 #6
 * https://leetcode.cn/problems/kth-largest-element-in-an-array/
 * 快速选择、优先队列（小根堆）、计数排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0215.Kth%20Largest%20Element%20in%20an%20Array/README.md
 */
public class LT0215KthLargestElementInAnArray {
    public int findKthLargest(int[] nums, int k) {
        return new Method1.Solution().findKthLargest(nums, k);
    }

    public int findKthLargestV2(int[] nums, int k) {
        return new Method2.Solution().findKthLargest(nums, k);
    }

    public int findKthLargestV3(int[] nums, int k) {
        return new Method3.Solution().findKthLargest(nums, k);
    }

    /**
     * 解法 1 · 快速选择
     * 全排序后取第 $k$ 大可行，但多做了对其余位置的排序。快速选择只关心第 $k$ 大所在的那一侧。 每次按基准划分后，仅递归包含目标名次的区间。第 $k$ 大对应升序数组中从 0 开始计数的下标 $n-k$。 快速选择算法是一种在未排序的数组中查找第 `k` 个最大元素或最小元素的算法。它的基本思想是每次选择一个基准元素，将数组分为两部分，左半段的元素不大于基准值，右半段的元素不小于基准值，然后根据分界位置，决定继续在左边还是右边查找，直到找到第 `k` 个最大元素。
     * 随机排列下平均时间 O(n)，平均递归栈 O(log n)。划分极不平衡时最坏时间 O(n²)，栈空间 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0215.Kth%20Largest%20Element%20in%20an%20Array/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[] nums;
            private int k;

            public int findKthLargest(int[] nums, int k) {
                // 全排序后取第 k 大可行，但多做了对其余位置的排序。快速选择只关心第 k 大所在的那一侧。 每次按基准划分后，仅递归包含目标名次的区间。第 k 大对应升序数组中从 0 开始计数的下标 n-k。
                this.nums = nums;
                // 1. 把从 1 起算的降序名次换成从 0 起算的升序下标。
                this.k = nums.length - k;
                return quickSort(0, nums.length - 1);
            }

            private int quickSort(int l, int r) {
                if (l == r) {
                    return nums[l];
                }
                int i = l - 1, j = r + 1;
                int x = nums[(l + r) >>> 1];
                while (i < j) {
                    while (nums[++i] < x) {
                    }
                    while (nums[--j] > x) {
                    }
                    if (i < j) {
                        int t = nums[i];
                        nums[i] = nums[j];
                        nums[j] = t;
                    }
                }
                // 2. 分界位置 j 不一定就是枢轴的最终位置。只在包含目标下标的那一段继续选择。
                if (j < k) {
                    return quickSort(j + 1, r);
                }
                return quickSort(l, j);
            }
        }
    }

    /**
     * 解法 2 · 优先队列（小根堆）
     * 快速选择平均线性，最坏可达平方。若只需第 $k$ 大，可维护大小为 $k$ 的小根堆。 扫过数组后堆中为最大的 $k$ 个数，堆顶即第 $k$ 大，时间为 $O(n log k)$。 我们可以维护一个大小为 $k$ 的小根堆 $minQ$，然后遍历数组 $nums$，将数组中的元素依次加入到小根堆中，当小根堆的大小超过 $k$ 时，我们将堆顶元素弹出，这样最终小根堆中的 $k$ 个元素就是数组中的 $k$ 个最大元素，堆顶元素就是第 $k$ 个最大元素。
     * 时间复杂度 O(n log k)，空间复杂度 O(k)。其中 n 为数组 nums 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0215.Kth%20Largest%20Element%20in%20an%20Array/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int findKthLargest(int[] nums, int k) {
                // 快速选择平均线性，最坏可达平方。若只需第 k 大，可维护大小为 k 的小根堆。 扫过数组后堆中为最大的 k 个数，堆顶即第 k 大，时间为 O(n \log k)。
                PriorityQueue<Integer> minQ = new PriorityQueue<>();
                for (int x : nums) {
                    minQ.offer(x);
                    // 边界自测  令 minQ.size() 恰好等于 k，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (minQ.size() > k) {
                        minQ.poll();
                    }
                }
                return minQ.peek();
            }
        }
    }

    /**
     * 解法 3 · 计数排序
     * 堆仍有对数因子。值域有界时，先统计每个值的出现次数，再从大到小累加次数，直到凑满 $k$。 时间与数组长度及值域上界成正比，无需比较排序。 我们可以使用计数排序的思想，统计数组 $nums$ 中每个元素出现的次数，记录在哈希表 $cnt$ 中，然后从大到小遍历元素 $i$，每次减去出现的次数 $cnt[i]$，直到 $k$ 小于等于 $0$，此时的元素 $i$ 就是数组中的第 $k$ 个最大元素。
     * 时间复杂度 O(n + m)，空间复杂度 O(n)。其中 n 为数组 nums 的长度，而 m 为数组 nums 中元素的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0215.Kth%20Largest%20Element%20in%20an%20Array/README.md
     */
    public static class Method3 {
        public static class Solution {
            public int findKthLargest(int[] nums, int k) {
                // 堆仍有对数因子。值域有界时，先统计每个值的出现次数，再从大到小累加次数，直到凑满 k。 时间与数组长度及值域上界成正比，无需比较排序。
                Map<Integer, Integer> cnt = new HashMap<>(nums.length);
                // 1. 给 m 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
                int m = Integer.MIN_VALUE;
                for (int x : nums) {
                    // 2. m 是滚动维护的历史最大值。新候选 x 不能改进时保留原值。
                    m = Math.max(m, x);
                    cnt.merge(x, 1, Integer::sum);
                }
                for (int i = m;; --i) {
                    // 3. 查 cnt 时，键 i 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    k -= cnt.getOrDefault(i, 0);
                    if (k <= 0) {
                        return i;
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(215, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":215,\"name\":\"findKthLargest\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,2,1,5,6,4],2],\"expected\":5},{\"inputs\":[[3,2,3,1,2,4,5,5,6],4],\"expected\":4},{\"inputs\":[[5,-5,-5],1],\"expected\":5},{\"inputs\":[[-5,-1,3],3],\"expected\":-5},{\"inputs\":[[5,-3,2],2],\"expected\":2},{\"inputs\":[[0,0,-1,-5],1],\"expected\":0},{\"inputs\":[[3,-3,3,4,-1],2],\"expected\":3},{\"inputs\":[[5,-5,1,4,-3,1],1],\"expected\":5},{\"inputs\":[[4,-1,-3,-3,0],3],\"expected\":-1},{\"inputs\":[[-1],1],\"expected\":-1},{\"inputs\":[[5,-5,5,1,3,4],1],\"expected\":5},{\"inputs\":[[-4,0,5,-5,5,-3,-4,4,0],7],\"expected\":-4},{\"inputs\":[[5,-2,-1,2,-4,1,0,-3,5],3],\"expected\":2},{\"inputs\":[[2,-4,1,0,-4,-4,3],3],\"expected\":1},{\"inputs\":[[3,-5,-2,3,-4,0,2],6],\"expected\":-4},{\"inputs\":[[3,3,5,2,2,-5,-2],6],\"expected\":-2},{\"inputs\":[[-3,5],2],\"expected\":-3},{\"inputs\":[[5,1,-2,5,-1,-1],2],\"expected\":5},{\"inputs\":[[1,5,5,2,-4,1,-3],6],\"expected\":-3},{\"inputs\":[[1,4,5,5],3],\"expected\":4},{\"inputs\":[[4,4,3,4,0,2,1,-4,-1],2],\"expected\":4},{\"inputs\":[[1,3,4,4,-1,2],5],\"expected\":1},{\"inputs\":[[4,0,0,3],1],\"expected\":4},{\"inputs\":[[-1,-2,3,-3,0,-4,1,-1,-3],8],\"expected\":-3},{\"inputs\":[[-2,4,3,-2,1,4],5],\"expected\":-2},{\"inputs\":[[1,0,-3,-4,1,-5,2],1],\"expected\":2},{\"inputs\":[[3,-4,5,-5,5],4],\"expected\":-4},{\"inputs\":[[-1,-4,-4,-5,3],5],\"expected\":-5},{\"inputs\":[[-3,1,1,0],3],\"expected\":0},{\"inputs\":[[4,0],1],\"expected\":4},{\"inputs\":[[-1,4,4,0,-2,4,0,4,3],8],\"expected\":-1},{\"inputs\":[[-3,5,-5,-5,-4,5],3],\"expected\":-3},{\"inputs\":[[-4,2,1,-2,4],1],\"expected\":4},{\"inputs\":[[1,1,0,3,3,4,-5],6],\"expected\":0}]}";
}

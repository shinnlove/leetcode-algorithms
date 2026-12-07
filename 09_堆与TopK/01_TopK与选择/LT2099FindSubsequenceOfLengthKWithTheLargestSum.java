package com.shinnlove.springall.algorithm.leetcode.heap_09.topk;
import java.util.HashSet;
import java.util.Set;
import java.util.PriorityQueue;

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
 * LeetCode 2099 · 找到和最大的长度为 K 的子序列 / Find Subsequence of Length K With the Largest Sum · Easy
 * 09_堆与TopK / 01_TopK与选择 · 全局 #717
 * https://leetcode.cn/problems/find-subsequence-of-length-k-with-the-largest-sum/
 * 排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2099.Find%20Subsequence%20of%20Length%20K%20With%20the%20Largest%20Sum/README.md
 */
public class LT2099FindSubsequenceOfLengthKWithTheLargestSum {
    public int[] maxSubsequence(int[] nums, int k) {
        return new Method1.Solution().maxSubsequence(nums, k);
    }

    /**
     * 解法 1 · 排序
     * 要和最大且保持相对顺序。等价于选出值最大的 $k$ 个下标，再按原下标排序。 $n ≤ 1000$，对下标按值排序即可。 取排序后的最后 $k$ 个下标，再按位置升序读出元素。 我们先创建一个索引数组 $idx$，数组中的每个元素是数组 $nums$ 的下标。然后我们根据数组 $nums$ 的值对索引数组 $idx$ 进行排序，排序的规则是 $nums[i] < nums[j]$，其中 $i$ 和 $j$ 是索引数组 $idx$ 中的两个下标。 排序完成后，我们取索引数组 $idx$ 的最后 $k$ 个元素，这 $k$ 个元素对应的就是数组 $nums$ 中最大的 $k$ 个元素。然后我们对这 $k$ 个下标进行排序，得到的就是最大的 $k$ 个元素在数组 $nums$ 中的顺序。
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2099.Find%20Subsequence%20of%20Length%20K%20With%20the%20Largest%20Sum/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] maxSubsequence(int[] nums, int k) {
                int n = nums.length;
                Integer[] idx = new Integer[n];
                Arrays.setAll(idx, i -> i);
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(idx, (i, j) -> nums[i] - nums[j]);
                Arrays.sort(idx, n - k, n);
                int[] ans = new int[k];
                for (int i = n - k; i < n; ++i) {
                    ans[i - (n - k)] = nums[idx[i]];
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 优先队列、哈希集合、队列
     * 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。
     * n 个元素排序 O(n log n)，随后线性扫描或每项 O(log n) 的查找。辅助 O(n) 上界；按字符串排序时另计每次键比较的长度。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2001_2100/s2099_find_subsequence_of_length_k_with_the_largest_sum/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int[] maxSubsequence(int[] nums, int k) {
                // Create proirity queue with min priority queue so that min element will be removed first,
                // with index
                // Add those unique index in a set
                // Loop from 0 to n-1 and add element in result if set contains those index
                // For ex. set has index 3,5,6 Just add those element. Order will be maintained
                // We are defining the min priority queue
                PriorityQueue<int[]> q = new PriorityQueue<>((a, b) -> (Integer.compare(a[0], b[0])));
                // Add element with index to priority queue
                for (int i = 0; i < nums.length; i++) {
                    q.offer(new int[] {nums[i], i});
                    if (q.size() > k) {
                        // 取出当前优先级最高的候选，后续更新可能产生新的候选。
                        q.poll();
                    }
                }
                // Set to keep index
                Set<Integer> index = new HashSet<>();
                // At the index in the set since index are unique
                while (!q.isEmpty()) {
                    // 从队首取出待扩展状态；新发现的状态从队尾加入。
                    int[] top = q.poll();
                    index.add(top[1]);
                }
                // Final result add here
                int[] result = new int[k];
                // Just add the element in the result for those index present in SET
                int p = 0;
                for (int i = 0; i < nums.length; i++) {
                    if (index.contains(i)) {
                        result[p] = nums[i];
                        ++p;
                    }
                }
                return result;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2099, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2099,\"name\":\"maxSubsequence\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[2,1,3,3],2],\"expected\":[3,3]},{\"inputs\":[[-1,-2,3,4],3],\"expected\":[-1,3,4]},{\"inputs\":[[3,4,3,3],2],\"expected\":[3,4]}]}";
}

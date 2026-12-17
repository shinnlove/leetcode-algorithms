package com.shinnlove.springall.algorithm.leetcode.heap_09.merge;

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
 * LeetCode 373 · 查找和最小的 K 对数字 / Find K Pairs with Smallest Sums · Medium
 * 配套笔记  ../LT_0373_堆与TopK_查找和最小的_K_对数字.md
 * 两个有序数组的笛卡尔积，用堆懒扩展候选。
 * 手算样例 1（参数列表 → 参考结果）  [[1,7,11],[2,4,6],3] → [[1,2],[1,4],[1,6]]
 * 自测  某一路已经耗尽时，检查下一项应由哪一路补入，空来源是否仍可能被取到。
 * 09_堆与TopK / 02_多路归并与调度 · 全局 #198
 * https://leetcode.cn/problems/find-k-pairs-with-smallest-sums/
 * 题解实现
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0373.Find%20K%20Pairs%20with%20Smallest%20Sums/README.md
 */
public class LT0373FindKPairsWithSmallestSums {
    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        return new Method1.Solution().kSmallestPairs(nums1, nums2, k);
    }

    /**
     * 解法 1 · 按数对和堆归并
     * 两升序数组中和最小的 $k$ 对。枚举全部对再排序为 $O(mn log(mn))$。固定 $nums1[i]$ 后， $j$ 增大则和增大，可用堆弹出当前最小并只扩展 $j+1$。 先把 $(nums1[i]+nums2[0], i, 0)$ 对 $i<k$ 入堆。每次弹出一对，若 $j+1$ 合法则压入同 $i$ 的下一列。至多 $k$ 次弹出。
     * 令 h=min(k,m)，m 为第一个数组长度。维护 h 个候选，输出至多 k 对，时间 O((h+k) log(h+1))，辅助 O(h)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0373.Find%20K%20Pairs%20with%20Smallest%20Sums/README.md
     */
    public static class Method1 {
        public static class Solution {
            public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
                PriorityQueue<int[]> q = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
                for (int i = 0; i < Math.min(nums1.length, k); ++i) {
                    q.offer(new int[] {nums1[i] + nums2[0], i, 0});
                }
                List<List<Integer>> ans = new ArrayList<>();
                while (!q.isEmpty() && k > 0) {
                    int[] e = q.poll();
                    // 样例 1 中，观察本行执行后 ans 的变化（节选）  [[1,2]] → [[1,2],[1,4]] → [[1,2],[1,4],[1,6]]。
                    ans.add(Arrays.asList(nums1[e[1]], nums2[e[2]]));
                    --k;
                    if (e[2] + 1 < nums2.length) {
                        q.offer(new int[] {nums1[e[1]] + nums2[e[2] + 1], e[1], e[2] + 1});
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 堆
     * 时间 O(klog k)，空间 O(k)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/373.%20Find%20K%20Pairs%20with%20Smallest%20Sums
     */
    public static class Method2 {
        public static class Solution {
          public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
            record T(int i, int j, int sum) {}
            List<List<Integer>> ans = new ArrayList<>();
            Queue<T> minHeap = new PriorityQueue<>(Comparator.comparingInt(T::sum));

            for (int i = 0; i < Math.min(k, nums1.length); ++i)
              minHeap.offer(new T(i, 0, nums1[i] + nums2[0]));

            while (!minHeap.isEmpty() && ans.size() < k) {
              final int i = minHeap.peek().i;
              final int j = minHeap.poll().j;
              // 样例 1 中，观察本行执行后 ans 的变化（节选）  [[1,2]] → [[1,2],[1,4]] → [[1,2],[1,4],[1,6]]。
              ans.add(Arrays.asList(nums1[i], nums2[j]));
              if (j + 1 < nums2.length)
                minHeap.offer(new T(i, j + 1, nums1[i] + nums2[j + 1]));
            }

            return ans;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(373, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":373,\"name\":\"kSmallestPairs\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,7,11],[2,4,6],3],\"expected\":[[1,2],[1,4],[1,6]]},{\"inputs\":[[1,1,2],[1,2,3],2],\"expected\":[[1,1],[1,1]]}]}";
}

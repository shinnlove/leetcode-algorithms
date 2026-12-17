package com.shinnlove.springall.algorithm.leetcode.heap_09.greedy;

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
 * LeetCode 502 · IPO / IPO · Hard
 * 配套笔记  ../LT_0502_堆与TopK_IPO.md
 * 按资本解锁项目，再贪心选最大利润。
 * 手算样例 1（参数列表 → 参考结果）  [2,0,[1,2,3],[0,1,1]] → 4
 * 自测  加入一个新候选后，若资源限制被打破，应当舍弃哪一个？用两个优先级相反的候选检验。
 * 09_堆与TopK / 04_堆辅助贪心 · 全局 #257
 * https://leetcode.cn/problems/ipo/
 * 贪心 + 优先队列（双堆）
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0502.IPO/README.md
 */
public class LT0502IPO {
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
        return new Method1.Solution().findMaximizedCapital(k, w, profits, capital);
    }

    /**
     * 解法 1 · 贪心 + 优先队列（双堆）
     * 每次在资本允许的项目中选利润最大者，共做 $k$ 次。若每次扫描全部项目， $O(kn)$ 在 $n,k ≤ 10^5$ 下偏慢。 资本门槛只升不降，因此可先按启动资本建小根堆；当前资本够格的项目再进入按利润排序的大根堆。每次从大根堆取出最大利润并更新资本。两个堆保证「刚解锁」与「最优可选」都是堆顶操作，总复杂度受排序与堆操作支配。 将每个项目放入优先队列 $q_1$ 中，按照启动资本从小到大排序。如果堆顶元素启动资本不超过当前已有的资金，则循环弹出，放入另一个优先队列 $q_2$ 中，按照纯利润从大到小排序。取出当前利润最大的项目，将其纯利润加入到当前资金中，重复上述操作 $k$ 次。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为项目数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0502.IPO/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
                // 每次在资本允许的项目中选利润最大者，共做 k 次。若每次扫描全部项目， O(kn) 在 n,k \le 10^5 下偏慢。 资本门槛只升不降，因此可先按启动资本建小根堆；当前资本够格的项目再进入按利润排序的大根堆。每次从大根堆取出最大利润并更新资本。两个堆保证「刚解锁」与「最优可选」都是堆顶操作，总复杂度受排序与堆操作支配。
                int n = capital.length;
                PriorityQueue<int[]> q1 = new PriorityQueue<>((a, b) -> a[0] - b[0]);
                for (int i = 0; i < n; ++i) {
                    q1.offer(new int[] {capital[i], profits[i]});
                }
                PriorityQueue<Integer> q2 = new PriorityQueue<>((a, b) -> b - a);
                while (k-- > 0) {
                    while (!q1.isEmpty() && q1.peek()[0] <= w) {
                        q2.offer(q1.poll()[1]);
                    }
                    if (q2.isEmpty()) {
                        break;
                    }
                    w += q2.poll();
                }
                return w;
            }
        }
    }


    /**
     * 解法 2 · 排序 + Max-堆
     * Instead of using a min-heap for capital, we can simply sort the projects by their capital requirements upfront. A pointer then tracks which projects have become affordable. As capital grows, we advance this pointer and push newly affordable project profits into a max-heap. This avoids repeated heap operations on the capital side and is often faster in practice due to better cache performance from the sorted array traversal.
     * 时间: O(n log n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/ipo.md
     */
    public static class Method2 {
        public static class Solution {
            public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
                int n = profits.length;
                Integer[] indices = new Integer[n];
                for (int i = 0; i < n; i++) {
                    indices[i] = i;
                }
                Arrays.sort(indices, (a, b) -> Integer.compare(capital[a], capital[b]));

                PriorityQueue<Integer> maxProfit = new PriorityQueue<>(Collections.reverseOrder());
                int idx = 0;
                for (int i = 0; i < k; i++) {
                    while (idx < n && capital[indices[idx]] <= w) {
                        // 样例 1 中，观察本行执行后 maxProfit 的变化（节选）  [1] → [2] → [3,2]。
                        maxProfit.add(profits[indices[idx]]);
                        idx++;
                    }
                    if (maxProfit.isEmpty()) {
                        break;
                    }
                    w += maxProfit.poll();
                }

                return w;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(502, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":502,\"name\":\"findMaximizedCapital\",\"systemdesign\":false,\"examples\":[{\"inputs\":[2,0,[1,2,3],[0,1,1]],\"expected\":4},{\"inputs\":[3,0,[1,2,3],[0,1,2]],\"expected\":6}]}";
}

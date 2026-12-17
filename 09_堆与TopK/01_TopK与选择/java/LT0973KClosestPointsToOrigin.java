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
 * LeetCode 973 · 最接近原点的 K 个点 / K Closest Points to Origin · Medium
 * 配套笔记  ../LT_0973_堆与TopK_最接近原点的_K_个点.md
 * 按平方距离选 K 个点，不必开根号。
 * 手算样例 1（参数列表 → 参考结果）  [[[1,3],[-2,2]],1] → [[-2,2]]
 * 自测  检查 k 恰好为 1 以及两个候选优先级相同的情况，确认留下的是题目要求的候选。
 * 09_堆与TopK / 01_TopK与选择 · 全局 #363
 * https://leetcode.cn/problems/k-closest-points-to-origin/
 * 自定义排序、优先队列（大根堆）、二分查找
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0973.K%20Closest%20Points%20to%20Origin/README.md
 */
public class LT0973KClosestPointsToOrigin {
    public int[][] kClosest(int[][] points, int k) {
        return new Method1.Solution().kClosest(points, k);
    }

    public int[][] kClosestV2(int[][] points, int k) {
        return new Method2.Solution().kClosest(points, k);
    }

    public int[][] kClosestV3(int[][] points, int k) {
        return new Method3.Solution().kClosest(points, k);
    }

    /**
     * 解法 1 · 自定义排序
     * 求距原点最近的 $k$ 个点。按欧氏距离排序后取前 $k$ 个即可， $n≤ 10^4$ 时 $O(n log n)$ 可接受。 我们将所有点按照与原点的距离从小到大排序，然后取前 $k$ 个点即可。
     * 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组 points 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0973.K%20Closest%20Points%20to%20Origin/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[][] kClosest(int[][] points, int k) {
                // 求距原点最近的 k 个点。按欧氏距离排序后取前 k 个即可， n\le 10^4 时 O(n \log n) 可接受。
                Arrays.sort(
                    points, (p1, p2) -> Double.compare(Math.hypot(p1[0], p1[1]), Math.hypot(p2[0], p2[1])));
                return Arrays.copyOfRange(points, 0, k);
            }
        }
    }

    /**
     * 解法 2 · 优先队列（大根堆）
     * 全排序多做了后面 $n-k$ 个点的顺序。用大小为 $k$ 的大根堆只保留当前最近的 $k$ 个，时间 $O(n log k)$。 我们可以使用一个优先队列（大根堆）来维护距离原点最近的 $k$ 个点。
     * 时间复杂度 O(n log k)，空间复杂度 O(k)。其中 n 为数组 points 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0973.K%20Closest%20Points%20to%20Origin/README.md
     */
    public static class Method2 {
        public static class Solution {
            public int[][] kClosest(int[][] points, int k) {
                // 全排序多做了后面 n-k 个点的顺序。用大小为 k 的大根堆只保留当前最近的 k 个，时间 O(n \log k)。
                PriorityQueue<int[]> maxQ = new PriorityQueue<>((a, b) -> b[0] - a[0]);
                for (int i = 0; i < points.length; ++i) {
                    int x = points[i][0], y = points[i][1];
                    maxQ.offer(new int[] {x * x + y * y, i});
                    // 边界自测  令 maxQ.size() 恰好等于 k，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (maxQ.size() > k) {
                        maxQ.poll();
                    }
                }
                int[][] ans = new int[k][2];
                for (int i = 0; i < k; ++i) {
                    ans[i] = points[maxQ.poll()[1]];
                }
                return ans;
            }
        }
    }

    /**
     * 解法 3 · 二分查找
     * 堆仍有对数因子。距离越大则点数单调不减，可二分距离阈值，统计不超过该距离的点数是否达到 $k$，再收集所有距离 $≤$ 临界值的点。 我们注意到，随着距离的增大，点的数量是递增的。这存在一个临界值，使得在这个值之前的点的数量小于等于 $k$，而在这个值之后的点的数量大于 $k$。 因此，我们可以使用二分查找，枚举距离。每一次二分查找，我们统计出距离小于等于当前距离的点的数量，如果数量大于等于 $k$，则说明临界值在左侧，我们令右边界等于当前距离；否则，临界值在右侧，我们令左边界等于当前距禽加一。 二分查找结束后，我们只需要返回距离小于等于左边界的点即可。
     * 时间复杂度 O(n log M)，空间复杂度 O(n)。其中 n 为数组 points 的长度，而 M 为距离的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0973.K%20Closest%20Points%20to%20Origin/README.md
     */
    public static class Method3 {
        public static class Solution {
            public int[][] kClosest(int[][] points, int k) {
                // 堆仍有对数因子。距离越大则点数单调不减，可二分距离阈值，统计不超过该距离的点数是否达到 k，再收集所有距离 \le 临界值的点。
                int n = points.length;
                int[] dist = new int[n];
                int r = 0;
                for (int i = 0; i < n; ++i) {
                    int x = points[i][0], y = points[i][1];
                    dist[i] = x * x + y * y;
                    // 1. r 是滚动维护的历史最大值。新候选 dist[i] 不能改进时保留原值。
                    r = Math.max(r, dist[i]);
                }
                int l = 0;
                while (l < r) {
                    // 2. 样例 1 中，观察本行执行后 mid 的变化（节选）  5 → 8 → 7。
                    int mid = (l + r) >> 1;
                    int cnt = 0;
                    for (int d : dist) {
                        if (d <= mid) {
                            ++cnt;
                        }
                    }
                    if (cnt >= k) {
                        r = mid;
                    } else {
                        l = mid + 1;
                    }
                }
                int[][] ans = new int[k][0];
                for (int i = 0, j = 0; i < n; ++i) {
                    if (dist[i] <= l) {
                        ans[j++] = points[i];
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(973, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":973,\"name\":\"kClosest\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,3],[-2,2]],1],\"expected\":[[-2,2]]},{\"inputs\":[[[3,3],[5,-1],[-2,4]],2],\"expected\":[[3,3],[-2,4]]}]}";
}

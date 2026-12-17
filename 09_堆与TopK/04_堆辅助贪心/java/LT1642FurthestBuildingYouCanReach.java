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
 * LeetCode 1642 · 可以到达的最远建筑 / Furthest Building You Can Reach · Medium
 * 配套笔记  ../LT_1642_堆与TopK_可以到达的最远建筑.md
 * 梯子留给最大的高度差，用堆重新分配。
 * 手算样例 1（参数列表 → 参考结果）  [[4,2,7,6,9,14,12],5,1] → 4
 * 自测  加入一个新候选后，若资源限制被打破，应当舍弃哪一个？用两个优先级相反的候选检验。
 * 09_堆与TopK / 04_堆辅助贪心 · 全局 #387
 * https://leetcode.cn/problems/furthest-building-you-can-reach/
 * 贪心 + 优先队列（小根堆）、二分查找 On Buildings、二分查找 On Buildings (优化)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1642.Furthest%20Building%20You%20Can%20Reach/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/furthest-building-you-can-reach.md
 */
public class LT1642FurthestBuildingYouCanReach {
    public int furthestBuilding(int[] heights, int bricks, int ladders) {
        return new Method1.Solution().furthestBuilding(heights, bricks, ladders);
    }

    public int furthestBuildingV2(int[] heights, int bricks, int ladders) {
        return new Method2.Solution().furthestBuilding(heights, bricks, ladders);
    }

    public int furthestBuildingV3(int[] heights, int bricks, int ladders) {
        return new Method3.Solution().furthestBuilding(heights, bricks, ladders);
    }

    /**
     * 解法 1 · 贪心 + 优先队列（小根堆）
     * 只有上坡消耗砖或梯，梯子应留给最大的若干次爬升。 $n$ 与资源均可达较大规模，需要在线决定。 用小根堆保存已经用梯子覆盖的爬升；堆大小超过梯数时，把最小的一次改用砖。砖不够则停在当前位置。 若全程砖都够，则到达最后一栋。 梯子最好用在高度差较大的地方，因此我们可以将所有的高度差存入优先队列中，每次取出最小的高度差，如果梯子不够用，则用砖块填补，如果砖块不够用，则返回当前位置。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 heights 的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1642.Furthest%20Building%20You%20Can%20Reach/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int furthestBuilding(int[] heights, int bricks, int ladders) {
                // 只有上坡消耗砖或梯，梯子应留给最大的若干次爬升。 n 与资源均可达较大规模，需要在线决定。 用小根堆保存已经用梯子覆盖的爬升；堆大小超过梯数时，把最小的一次改用砖。砖不够则停在当前位置。 若全程砖都够，则到达最后一栋。
                PriorityQueue<Integer> q = new PriorityQueue<>();
                int n = heights.length;
                for (int i = 0; i < n - 1; ++i) {
                    int a = heights[i], b = heights[i + 1];
                    int d = b - a;
                    // 边界自测  令 d 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (d > 0) {
                        q.offer(d);
                        if (q.size() > ladders) {
                            bricks -= q.poll();
                            if (bricks < 0) {
                                return i;
                            }
                        }
                    }
                }
                return n - 1;
            }
        }
    }

    /**
     * 解法 2 · 二分查找 On Buildings
     * Instead of checking each building sequentially, we can use binary search to find the furthest reachable building. The key insight is that reachability is monotonic: if we can reach building `i`, we can also reach all buildings before it. This lets us binary search on the answer.
     * 时间: O(n log ^ 2 n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/furthest-building-you-can-reach.md
     */
    public static class Method2 {
        public static class Solution {
            public int furthestBuilding(int[] heights, int bricks, int ladders) {
                // 1. r 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
                int l = ladders - 1, r = heights.length - 1;

                while (l <= r) {
                    // 2. 样例 1 中，观察本行执行后 mid 的变化（节选）  3 → 5 → 4。
                    int mid = (l + r) / 2;
                    if (canReach(heights, mid, bricks, ladders)) {
                        l = mid + 1;
                    } else {
                        r = mid - 1;
                    }
                }

                return l - 1;
            }

            private boolean canReach(int[] heights, int mid, int bricks, int ladders) {
                List<Integer> diffs = new ArrayList<>();

                for (int i = 0; i < mid; i++) {
                    if (heights[i + 1] > heights[i]) {
                        diffs.add(heights[i + 1] - heights[i]);
                    }
                }

                Collections.sort(diffs);
                int brickSum = 0;

                for (int j = 0; j < diffs.size() - ladders; j++) {
                    brickSum += diffs.get(j);
                    if (brickSum > bricks) {
                        return false;
                    }
                }

                return true;
            }
        }
    }

    /**
     * 解法 3 · 二分查找 On Buildings (优化)
     * We can optimize the previous approach by pre-sorting all height differences once instead of sorting repeatedly for each binary search check. By storing differences with their indices and sorting them in descending order, we can efficiently determine for any target building which jumps to cover with ladders (the largest ones) and which to cover with bricks.
     * 时间: O(n log n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/furthest-building-you-can-reach.md
     */
    public static class Method3 {
        public static class Solution {
            public int furthestBuilding(int[] heights, int bricks, int ladders) {
                List<int[]> diffs = new ArrayList<>();
                for (int i = 1; i < heights.length; i++) {
                    if (heights[i] > heights[i - 1]) {
                        diffs.add(new int[]{heights[i] - heights[i - 1], i});
                    }
                }

                diffs.sort((a, b) -> Integer.compare(b[0], a[0]));

                // 1. r 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
                int l = 1, r = heights.length - 1;
                while (l <= r) {
                    // 2. 样例 1 中，观察本行执行后 mid 的变化（节选）  3 → 5 → 4。
                    int mid = (l + r) >> 1;
                    if (canReach(diffs, mid, bricks, ladders)) {
                        l = mid + 1;
                    } else {
                        r = mid - 1;
                    }
                }

                return l - 1;
            }

            private boolean canReach(List<int[]> diffs, int index, int bricks, int ladders) {
                int useLadders = 0;
                long useBricks = 0;
                for (int[] diff : diffs) {
                    int jump = diff[0], i = diff[1];

                    if (i > index) continue;

                    if (useLadders < ladders) {
                        useLadders++;
                    } else {
                        useBricks += jump;
                        if (useBricks > bricks) {
                            return false;
                        }
                    }
                }
                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1642, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1642,\"name\":\"furthestBuilding\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[4,2,7,6,9,14,12],5,1],\"expected\":4},{\"inputs\":[[4,12,2,7,3,18,20,3,19],10,2],\"expected\":7},{\"inputs\":[[14,3,19,3],17,0],\"expected\":3}]}";
}

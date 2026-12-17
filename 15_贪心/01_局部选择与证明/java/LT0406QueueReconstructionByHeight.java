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
 * LeetCode 406 · 根据身高重建队列 / Queue Reconstruction by Height · Medium
 * 配套笔记  ../LT_0406_贪心_根据身高重建队列.md
 * 手算样例 1（参数列表 → 参考结果）  [[[7,0],[4,4],[7,1],[5,0],[6,1],[5,2]]] → [[5,0],[7,0],[5,2],[6,1],[4,4],[7,1]]
 * 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
 * 15_贪心 / 01_局部选择与证明 · 全局 #609
 * https://leetcode.cn/problems/queue-reconstruction-by-height/
 * 题解实现、二分查找 + 线段树、二分查找 + Binary Indexed Tree (Fenwick Tree)
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0406.Queue%20Reconstruction%20by%20Height/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/queue-reconstruction-by-height.md
 */
public class LT0406QueueReconstructionByHeight {
    public int[][] reconstructQueue(int[][] people) {
        return new Method1.Solution().reconstructQueue(people);
    }

    public int[][] reconstructQueueV2(int[][] people) {
        return new Method2.Solution().reconstructQueue(people);
    }

    public int[][] reconstructQueueV3(int[][] people) {
        return new Method3.Solution().reconstructQueue(people);
    }

    /**
     * 解法 1 · 排序后按前方人数插入
     * $people[i]=[h,k]$ 表示前面恰有 $k$ 个身高不小于 $h$ 的人。若先排矮的，后插入的高的人会改变已在队列中的人的 $k$。 按身高降序、 $k$ 升序插入：队列里已有的人都更高或等高，把新人插到下标 $k$，恰好满足「前面有 $k$ 个更高或等身高的人」，且不会破坏已放置者的相对计数。 高的人先就位，矮的人插入时对更高者不可见，这是操作顺序成立的原因。
     * 排序 O(n log n)，数组内按位置插入累计 O(n²)，存储 O(n)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0406.Queue%20Reconstruction%20by%20Height/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[][] reconstructQueue(int[][] people) {
                Arrays.sort(people, (a, b) -> a[0] == b[0] ? a[1] - b[1] : b[0] - a[0]);
                List<int[]> ans = new ArrayList<>(people.length);
                for (int[] p : people) {
                    // 样例 1 中，观察本行执行后 ans 的变化（节选）  [[7,0]] → [[7,0],[7,1]] → [[7,0],[6,1],[7,1]] → [[5,0],[7,0],[6,1],[7,1]]。
                    ans.add(p[1], p);
                }
                return ans.toArray(new int[ans.size()][]);
            }
        }
    }

    /**
     * 解法 2 · 二分查找 + 线段树
     * The ascending-order approach requires finding the `(k + 1)`th empty slot, which takes `O(n)` time per person. We can speed this up using a segment tree that tracks the count of empty slots in ranges. Binary search combined with range queries lets us find the target slot in `O(log n)` time.
     * 时间: O(nlog ^ 2 n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/queue-reconstruction-by-height.md
     */
    public static class Method2 {
        public static class SegmentTree {
            int n;
            int[] tree;

            SegmentTree(int N) {
                this.n = N;
                while (Integer.bitCount(n) != 1) {
                    n++;
                }
                build(N);
            }

            void build(int N) {
                tree = new int[2 * n];
                for (int i = 0; i < N; i++) {
                    tree[n + i] = 1;
                }
                for (int i = n - 1; i > 0; --i) {
                    tree[i] = tree[i << 1] + tree[i << 1 | 1];
                }
            }

            void update(int i, int val) {
                tree[n + i] = val;
                for (int j = (n + i) >> 1; j >= 1; j >>= 1) {
                    tree[j] = tree[j << 1] + tree[j << 1 | 1];
                }
            }

            int query(int l, int r) {
                int res = 0;
                for (l += n, r += n + 1; l < r; l >>= 1, r >>= 1) {
                    if ((l & 1) == 1) res += tree[l++];
                    if ((r & 1) == 1) res += tree[--r];
                }
                return res;
            }
        }

        public static class Solution {
            public int[][] reconstructQueue(int[][] people) {
                int n = people.length;
                Arrays.sort(people, (a, b) -> a[0] == b[0] ? b[1] - a[1] : a[0] - b[0]);
                int[][] res = new int[n][2];

                SegmentTree segTree = new SegmentTree(n);
                for (int[] p : people) {
                    int l = 0, r = n - 1, idx = 0;
                    // 1. 当 l 和 r 指向同一位置，仍要处理这个位置。
                    while (l <= r) {
                        int mid = (l + r) >> 1;
                        // 2. 样例 1 中，观察本行执行后 cnt 的变化（节选）  3 → 5 → 4 → 3。
                        int cnt = segTree.query(0, mid);
                        if (cnt > p[1]) {
                            idx = mid;
                            r = mid - 1;
                        } else {
                            l = mid + 1;
                        }
                    }

                    res[idx] = p;
                    segTree.update(idx, 0);
                }

                return res;
            }
        }
    }

    /**
     * 解法 3 · 二分查找 + Binary Indexed Tree (Fenwick Tree)
     * Similar to the segment tree approach, but using a Binary Indexed Tree (Fenwick Tree) for prefix sum queries. The BIT supports efficient point updates and prefix queries, making it well-suited for tracking empty slot counts. We still use binary search to find the target position.
     * 时间: O(nlog ^ 2 n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/queue-reconstruction-by-height.md
     */
    public static class Method3 {
        public static class BIT {
            private int[] tree;
            private int n;

            public BIT(int N) {
                this.n = N + 1;
                this.tree = new int[n];
                for (int i = 0; i < n - 1; i++) {
                    update(i, 1);
                }
            }

            public void update(int index, int val) {
                index++;
                // 1. 边界自测  令 index 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？
                while (index < n) {
                    tree[index] += val;
                    // 2. 样例 1 中，观察本行执行后 index 的变化（节选）  2 → 4 → 8 → 4。
                    index += index & -index;
                }
            }

            public int prefixSum(int index) {
                int totalSum = 0;
                while (index > 0) {
                    totalSum += tree[index];
                    index -= index & -index;
                }
                return totalSum;
            }

            public int query(int left, int right) {
                return prefixSum(right + 1) - prefixSum(left);
            }
        }

        public static class Solution {
            public int[][] reconstructQueue(int[][] people) {
                int n = people.length;
                Arrays.sort(people, (a, b) -> a[0] == b[0] ? b[1] - a[1] : a[0] - b[0]);
                int[][] res = new int[n][2];

                BIT bit = new BIT(n);
                for (int[] p : people) {
                    int l = 0, r = n - 1, idx = 0;
                    while (l <= r) {
                        int mid = (l + r) >> 1;
                        int cnt = bit.query(0, mid);
                        if (cnt > p[1]) {
                            idx = mid;
                            r = mid - 1;
                        } else {
                            l = mid + 1;
                        }
                    }

                    res[idx] = p;
                    bit.update(idx, -1);
                }

                return res;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(406, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":406,\"name\":\"reconstructQueue\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[7,0],[4,4],[7,1],[5,0],[6,1],[5,2]]],\"expected\":[[5,0],[7,0],[5,2],[6,1],[4,4],[7,1]]},{\"inputs\":[[[6,0],[5,0],[4,0],[3,2],[2,2],[1,4]]],\"expected\":[[4,0],[5,0],[2,2],[3,2],[1,4],[6,0]]}]}";
}

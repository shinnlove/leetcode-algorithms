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
 * LeetCode 703 · 数据流中的第 K 大元素 / Kth Largest Element in a Stream · Easy
 * 配套笔记  ../LT_0703_堆与TopK_数据流中的第_K_大元素.md
 * 数据流持续到来，固定大小 K 的堆。
 * 手算样例 2（参数列表 → 参考结果）  [["KthLargest","add","add","add","add"],[[4,[7,7,7,7,8,3]],[2],[10],[9],[9]]] → [null,7,7,7,8]
 * 自测  检查 k 恰好为 1 以及两个候选优先级相同的情况，确认留下的是题目要求的候选。
 * 09_堆与TopK / 01_TopK与选择 · 全局 #348
 * https://leetcode.cn/problems/kth-largest-element-in-a-stream/
 * 优先队列（小根堆）
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0703.Kth%20Largest%20Element%20in%20a%20Stream/README.md
 */
public class LT0703KthLargestElementInAStream {
    /**
     * 解法 1 · 优先队列（小根堆）
     * 数据流中持续插入，并随时询问第 $k$ 大。若每次排序或扫描全部历史， $n$ 与询问次数均可到 $10^4$，总代价偏高。 第 $k$ 大只取决于当前最大的 $k$ 个数，更小的元素永远不会成为答案，不必长期保存。维护大小为 $k$ 的集合时，堆顶恰好是其中的最小值，也就是全体中的第 $k$ 大。 因此用小根堆保存这 $k$ 个数：新元素入堆，超过 $k$ 个则弹出堆顶。初始化把 $nums$ 依次加入即可，单次 $add$ 为 $O(log k)$。 我们维护一个优先队列（小根堆） $minQ$。 这样， $minQ$ 中的元素就是数组 $nums$ 中最大的 $k$ 个元素，堆顶元素就是第 $k$ 大的元素。
     * 初始化时，我们将数组 nums 中的元素依次加入 minQ，并保持 minQ 的大小不超过 k。时间复杂度 O(n log k)。 每次加入一个新元素时，如果 minQ 的大小超过了 k，我们就将堆顶元素弹出，保证 minQ 的大小为 k。时间复杂度 O(log k)。 空间复杂度 O(k)。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0703.Kth%20Largest%20Element%20in%20a%20Stream/README.md
     */
    public static class Method1 {
        public static class KthLargest {
            private PriorityQueue<Integer> minQ;
            private int k;

            public KthLargest(int k, int[] nums) {
                this.k = k;
                minQ = new PriorityQueue<>(k);
                for (int x : nums) {
                    add(x);
                }
            }

            public int add(int val) {
                minQ.offer(val);
                // 边界自测  令 minQ.size() 恰好等于 k，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (minQ.size() > k) {
                    minQ.poll();
                }
                return minQ.peek();
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(703, new Class<?>[]{Method1.KthLargest.class}, CASES);
    }

    private static final String CASES = "{\"id\":703,\"name\":\"KthLargest\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[\"KthLargest\",\"add\",\"add\",\"add\",\"add\",\"add\"],[[3,[4,5,8,2]],[3],[5],[10],[9],[4]]],\"expected\":[null,4,5,5,8,8]},{\"inputs\":[[\"KthLargest\",\"add\",\"add\",\"add\",\"add\"],[[4,[7,7,7,7,8,3]],[2],[10],[9],[9]]],\"expected\":[null,7,7,7,8]}]}";
}

package com.shinnlove.springall.algorithm.leetcode.linkedlist_08.relink;
import java.util.Arrays;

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
 * LeetCode 3510 · 移除最小数对使数组有序 II / Minimum Pair Removal to Sort Array II · Hard
 * 配套笔记  ../LT_3510_链表_移除最小数对使数组有序_II.md
 * 手算样例 1（参数列表 → 参考结果）  [[5,2,3,1]] → 2
 * 自测  令操作发生在头节点和尾节点，分别检查外部入口与最后一个节点的后继。
 * 08_链表 / 03_删除复制与其他重连 · 全局 #1537
 * https://leetcode.cn/problems/minimum-pair-removal-to-sort-array-ii/
 * 有序集合
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3510.Minimum%20Pair%20Removal%20to%20Sort%20Array%20II/README.md
 */
public class LT3510MinimumPairRemovalToSortArrayIi {
    public int minimumPairRemoval(int[] nums) {
        return new Method1.Solution().minimumPairRemoval(nums);
    }

    /**
     * 解法 1 · 有序集合
     * 上一题 $O(n^2)$ 模拟在 $n ≤ 10^5$ 下不可行。仍须反复合并相邻和最小的一对，但每次扫描全数组过慢。 用有序集合按 $(sum, i)$ 取最小对，另一有序集合维护存活下标以便 $O(log n)$ 定位左右邻居；再用 $inv$ 统计当前逆序相邻对数，只在受影响的两三处更新。当 $inv=0$ 时停止。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组的长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3510.Minimum%20Pair%20Removal%20to%20Sort%20Array%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            record Pair(long s, int i) implements Comparable<Pair> {
                @Override
                public int compareTo(Pair other) {
                    // 1. 样例 1 中，观察本行执行后 compareS 的变化（节选）  0 → -1 → -1 → -1。
                    int compareS = Long.compare(this.s, other.s);
                    return compareS != 0 ? compareS : Integer.compare(this.i, other.i);
                }
            }

            public int minimumPairRemoval(int[] nums) {
                int n = nums.length;
                int inv = 0;
                TreeSet<Pair> sl = new TreeSet<>();
                for (int i = 0; i < n - 1; ++i) {
                    if (nums[i] > nums[i + 1]) {
                        ++inv;
                    }
                    sl.add(new Pair(nums[i] + nums[i + 1], i));
                }
                TreeSet<Integer> idx = new TreeSet<>();
                long[] arr = new long[n];
                for (int i = 0; i < n; ++i) {
                    idx.add(i);
                    arr[i] = nums[i];
                }

                int ans = 0;
                // 2. 边界自测  令 inv 恰好等于 0，不会进入循环体。若改变比较符号，最小反例是什么？
                while (inv > 0) {
                    ++ans;
                    var p = sl.pollFirst();
                    long s = p.s;
                    int i = p.i;
                    int j = idx.higher(i);
                    if (arr[i] > arr[j]) {
                        --inv;
                    }
                    Integer h = idx.lower(i);
                    if (h != null) {
                        if (arr[h] > arr[i]) {
                            --inv;
                        }
                        sl.remove(new Pair(arr[h] + arr[i], h));
                        if (arr[h] > s) {
                            ++inv;
                        }
                        sl.add(new Pair(arr[h] + s, h));
                    }
                    Integer k = idx.higher(j);
                    if (k != null) {
                        if (arr[j] > arr[k]) {
                            --inv;
                        }
                        sl.remove(new Pair(arr[j] + arr[k], j));
                        if (s > arr[k]) {
                            ++inv;
                        }
                        sl.add(new Pair(s + arr[k], i));
                    }
                    arr[i] = s;
                    idx.remove(j);
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 递归调用实现
     * 画一条只有两个节点的链，在每次改写 next 或移动游标后重新标记入口。
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3501_3600/s3510_minimum_pair_removal_to_sort_array_ii/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int minimumPairRemoval(int[] nums) {
                if (nums.length == 1) {
                    return 0;
                }
                int size = (int) Math.pow(2, Math.ceil(Math.log(nums.length - 1.0) / Math.log(2)));
                long[] segment = new long[size * 2 - 1];
                Arrays.fill(segment, Long.MAX_VALUE);
                int[] lefts = new int[size * 2 - 1];
                int[] rights = new int[size * 2 - 1];
                long[] sums = new long[nums.length];
                Arrays.fill(sums, Long.MAX_VALUE / 2);
                int[][] arrIdxToSegIdx = new int[nums.length][];
                sums[0] = nums[0];
                int count = 0;
                arrIdxToSegIdx[0] = new int[] {-1, size - 1};
                for (int i = 1; i < nums.length; i++) {
                    if (nums[i] < nums[i - 1]) {
                        // 样例 1 中，观察本行执行后 count 的变化（节选）  1 → 2。
                        count++;
                    }
                    lefts[size + i - 2] = i - 1;
                    rights[size + i - 2] = i;
                    segment[size + i - 2] = nums[i - 1] + (long) nums[i];
                    arrIdxToSegIdx[i] = new int[] {size + i - 2, size + i - 1};
                    sums[i] = nums[i];
                }
                arrIdxToSegIdx[nums.length - 1][1] = -1;
                for (int i = size - 2; i >= 0; i--) {
                    int l = 2 * i + 1;
                    int r = 2 * i + 2;
                    segment[i] = Math.min(segment[l], segment[r]);
                }
                return getRes(count, segment, lefts, rights, sums, arrIdxToSegIdx);
            }

            private int getRes(
                    int count,
                    long[] segment,
                    int[] lefts,
                    int[] rights,
                    long[] sums,
                    int[][] arrIdxToSegIdx) {
                int res = 0;
                while (count > 0) {
                    int segIdx = 0;
                    while (2 * segIdx + 1 < segment.length) {
                        int l = 2 * segIdx + 1;
                        int r = 2 * segIdx + 2;
                        if (segment[l] <= segment[r]) {
                            segIdx = l;
                        } else {
                            segIdx = r;
                        }
                    }
                    int arrIdxL = lefts[segIdx];
                    int arrIdxR = rights[segIdx];
                    long numL = sums[arrIdxL];
                    long numR = sums[arrIdxR];
                    if (numL > numR) {
                        count--;
                    }
                    long newSum = sums[arrIdxL] = sums[arrIdxL] + sums[arrIdxR];
                    int[] leftPointer = arrIdxToSegIdx[arrIdxL];
                    int[] rightPointer = arrIdxToSegIdx[arrIdxR];
                    int prvSegIdx = leftPointer[0];
                    int nextSegIdx = rightPointer[1];
                    leftPointer[1] = nextSegIdx;
                    if (prvSegIdx != -1) {
                        int l = lefts[prvSegIdx];
                        if (sums[l] > numL && sums[l] <= newSum) {
                            count--;
                        } else if (sums[l] <= numL && sums[l] > newSum) {
                            count++;
                        }
                        modify(segment, prvSegIdx, sums[l] + newSum);
                    }
                    if (nextSegIdx != -1) {
                        int r = rights[nextSegIdx];
                        if (numR > sums[r] && newSum <= sums[r]) {
                            count--;
                        } else if (numR <= sums[r] && newSum > sums[r]) {
                            count++;
                        }
                        modify(segment, nextSegIdx, newSum + sums[r]);
                        lefts[nextSegIdx] = arrIdxL;
                    }
                    modify(segment, segIdx, Long.MAX_VALUE);
                    res++;
                }
                return res;
            }

            private void modify(long[] segment, int idx, long num) {
                if (segment[idx] == num) {
                    return;
                }
                segment[idx] = num;
                while (idx != 0) {
                    idx = (idx - 1) / 2;
                    int l = 2 * idx + 1;
                    int r = 2 * idx + 2;
                    segment[idx] = Math.min(segment[l], segment[r]);
                }
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3510, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3510,\"name\":\"minimumPairRemoval\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[5,2,3,1]],\"expected\":2},{\"inputs\":[[1,2,2]],\"expected\":0}]}";
}

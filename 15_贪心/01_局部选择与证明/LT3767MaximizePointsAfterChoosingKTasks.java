package com.shinnlove.springall.algorithm.leetcode.greedy_15.choice;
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
 * LeetCode 3767 · 选择 K 个任务的最大总分数 / Maximize Points After Choosing K Tasks · Medium
 * 15_贪心 / 01_局部选择与证明 · 全局 #1725
 * https://leetcode.cn/problems/maximize-points-after-choosing-k-tasks/
 * 贪心 + 排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3767.Maximize%20Points%20After%20Choosing%20K%20Tasks/README.md
 */
public class LT3767MaximizePointsAfterChoosingKTasks {
    public long maxPoints(int[] technique1, int[] technique2, int k) {
        return new Method1.Solution().maxPoints(technique1, technique2, k);
    }

    /**
     * 解法 1 · 贪心 + 排序
     * 至少 $k$ 个任务必须用技巧 $1$，其余可任选。先全部记到技巧 $2$，再按 $technique1-technique2$ 从大到小强制换成技巧 $1$ 共 $k$ 个，之后差额仍为正的也换过去。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是任务的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3767.Maximize%20Points%20After%20Choosing%20K%20Tasks/README.md
     */
    public static class Method1 {
        public static class Solution {
            public long maxPoints(int[] technique1, int[] technique2, int k) {
                int n = technique1.length;
                Integer[] idx = new Integer[n];
                Arrays.setAll(idx, i -> i);
                // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
                Arrays.sort(idx, (i, j) -> technique1[j] - technique2[j] - (technique1[i] - technique2[i]));
                long ans = 0;
                for (int x : technique2) {
                    ans += x;
                }
                for (int i = 0; i < k; i++) {
                    int index = idx[i];
                    ans -= technique2[index];
                    ans += technique1[index];
                }
                for (int i = k; i < n; i++) {
                    int index = idx[i];
                    if (technique1[index] >= technique2[index]) {
                        ans -= technique2[index];
                        ans += technique1[index];
                    }
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 优先队列、队列
     * 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。
     * 按操作计，时间 O(L+H log(M+1))。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3701_3800/s3767_maximize_points_after_choosing_k_tasks/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public long maxPoints(int[] technique1, int[] technique2, int k) {
                int n = technique1.length;
                int use2 = n - k;
                PriorityQueue<Integer> min = new PriorityQueue<>();
                long ans = 0;
                for (int i = 0; i < n; ++i) {
                    int diff = technique2[i] - technique1[i];
                    if (diff > 0) {
                        if (min.size() < use2) {
                            min.offer(diff);
                            ans += diff;
                        } else if (!min.isEmpty() && min.peek() < diff) {
                            // 取出当前优先级最高的候选，后续更新可能产生新的候选。
                            ans -= min.poll();
                            min.offer(diff);
                            ans += diff;
                        }
                    }
                    ans += technique1[i];
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3767, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3767,\"name\":\"maxPoints\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[5,2,10],[10,3,8],2],\"expected\":22},{\"inputs\":[[10,20,30],[5,15,25],2],\"expected\":60},{\"inputs\":[[1,2,3],[4,5,6],0],\"expected\":15}]}";
}

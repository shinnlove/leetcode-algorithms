package com.shinnlove.springall.algorithm.leetcode.heap_09.merge;
import java.util.ArrayList;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Objects;
import java.util.List;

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
 * LeetCode 1424 · 对角线遍历 II / Diagonal Traverse II · Medium
 * 配套笔记  ../LT_1424_堆与TopK_对角线遍历_II.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,2,3],[4,5,6],[7,8,9]]] → [1,4,2,7,5,3,8,6,9]
 * 自测  某一路已经耗尽时，检查下一项应由哪一路补入，空来源是否仍可能被取到。
 * 09_堆与TopK / 02_多路归并与调度 · 全局 #764
 * https://leetcode.cn/problems/diagonal-traverse-ii/
 * 排序
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1424.Diagonal%20Traverse%20II/README.md
 */
public class LT1424DiagonalTraverseII {
    public int[] findDiagonalOrder(List<List<Integer>> nums) {
        return new Method1.Solution().findDiagonalOrder(nums);
    }

    /**
     * 解法 1 · 排序
     * 矩阵行长度不一，总元素达 $10^5$，按对角线模拟指针容易越界。同一对角线上 $i+j$ 相同，对角线按 $i+j$ 递增，同一条内按 $j$ 递增（即从上到下、从右到左的遍历顺序）。 把每个值做成三元组 $(i+j,j,v)$ 排序后取出第三维，即可得到题目要求的顺序。 我们观察到： - 每一条对角线上的 $i + j$ 的值都是相同的； - 下一条对角线的 $i + j$ 的值比前一条对角线的大； - 在同一条对角线中的 $i + j$ 是相同的，而 $j$ 值是从小到大递增。 因此，我们将所有数字以 $(i, j, nums[i][j])$ 的形式存进 $arr$，然后按照前两项排序。最后返回 $arr$ 所有元素下标为 $2$ 的值组成的数组即可。
     * 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 nums 中元素的个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1424.Diagonal%20Traverse%20II/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int[] findDiagonalOrder(List<List<Integer>> nums) {
                // 矩阵行长度不一，总元素达 10^5，按对角线模拟指针容易越界。同一对角线上 i+j 相同，对角线按 i+j 递增，同一条内按 j 递增（即从上到下、从右到左的遍历顺序）。 把每个值做成三元组 (i+j,j,v) 排序后取出第三维，即可得到题目要求的顺序。
                List<int[]> arr = new ArrayList<>();
                for (int i = 0; i < nums.size(); ++i) {
                    for (int j = 0; j < nums.get(i).size(); ++j) {
                        arr.add(new int[] {i + j, j, nums.get(i).get(j)});
                    }
                }
                arr.sort((a, b) -> a[0] == b[0] ? a[1] - b[1] : a[0] - b[0]);
                int[] ans = new int[arr.size()];
                for (int i = 0; i < arr.size(); ++i) {
                    ans[i] = arr.get(i)[2];
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 队列
     * 令 N 为输入格子或存储元素总数。每个状态处理常数个方向，时间 O(N)，辅助队列、DP 表或显式缓冲上界 O(N)，滚动行可更低。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1401_1500/s1424_diagonal_traverse_ii/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int[] findDiagonalOrder(List<List<Integer>> nums) {
                List<Integer> ans = new ArrayList<>();
                ArrayDeque<Iterator<Integer>> queue = new ArrayDeque<>();
                int pos = 0;
                do {
                    // 1. 边界自测  令 pos 恰好等于 nums.size()，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if (pos < nums.size()) {
                        queue.offerFirst(nums.get(pos).iterator());
                    }
                    // 2. 样例 1 中，观察本行执行后 sz 的变化（节选）  1 → 2 → 3 → 2。
                    int sz = queue.size();
                    while (--sz >= 0) {
                        Iterator<Integer> cur = queue.poll();
                        ans.add(Objects.requireNonNull(cur).next());
                        if (cur.hasNext()) {
                            queue.offer(cur);
                        }
                    }
                    pos++;
                } while (!queue.isEmpty() || pos < nums.size());
                return ans.stream().mapToInt(o -> o).toArray();
            }
        }
    }

    /**
     * 解法 3 · 哈希表
     * 令 N 为输入格子或存储元素总数。每个状态处理常数个方向，时间 O(N)，辅助队列、DP 表或显式缓冲上界 O(N)，滚动行可更低。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/secondthousand/_1424.java
     */
    public static class Method3 {
        public static class Solution {
        /*
         * One key note:
         * For all elements on the same diagonal, the sums of their row index and column index are equal.
         * This is widely applicable to all matrix problems.
         */
        public int[] findDiagonalOrder(List<List<Integer>> nums) {
            TreeMap<Integer, List<Integer>> map = new TreeMap<>();
            for (int i = 0; i < nums.size(); i++) {
                for (int j = 0; j < nums.get(i).size(); j++) {
                    // 样例 1 中，观察本行执行后 index 的变化（节选）  0 → 1 → 2 → 1。
                    int index = i + j;
                    List<Integer> list = map.getOrDefault(index, new ArrayList<>());
                    list.add(0, nums.get(i).get(j));
                    map.put(index, list);
                }
            }
            List<Integer> list = new ArrayList<>();
            for (int index : map.keySet()) {
                list.addAll(map.get(index));
            }
            return list.stream().mapToInt(Integer -> Integer).toArray();
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1424, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1424,\"name\":\"findDiagonalOrder\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,2,3],[4,5,6],[7,8,9]]],\"expected\":[1,4,2,7,5,3,8,6,9]},{\"inputs\":[[[1,2,3,4,5],[6,7],[8],[9,10,11],[12,13,14,15,16]]],\"expected\":[1,6,2,8,7,3,9,4,12,10,5,13,11,14,15,16]}]}";
}

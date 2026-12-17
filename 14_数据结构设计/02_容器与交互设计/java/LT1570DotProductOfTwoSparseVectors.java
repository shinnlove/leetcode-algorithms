package com.shinnlove.springall.algorithm.leetcode.design_14.containers;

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
 * LeetCode 1570 · 两个稀疏向量的点积 / Dot Product of Two Sparse Vectors · Medium
 * 配套笔记  ../LT_1570_数据结构设计_两个稀疏向量的点积.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,0,0,2,3],[0,3,0,4,0]] → 8
 * 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
 * 14_数据结构设计 / 02_容器与交互设计 · 全局 #616
 * https://leetcode.cn/problems/dot-product-of-two-sparse-vectors/
 * 哈希表
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1570.Dot%20Product%20of%20Two%20Sparse%20Vectors/README.md
 */
public class LT1570DotProductOfTwoSparseVectors {
    /**
     * 解法 1 · 哈希表
     * 稀疏向量点积只需对两向量同时非零的下标累加。存下全部 $n$ 个分量再相乘，会在大量零上浪费时间，而 $n≤ 10^5$。 构造时只把非零项写入「下标 $\to$ 值」的哈希表。点积时遍历更短的那张表，用 $get$ 探测另一侧。非零项远少于 $n$ 时明显更快。 我们用哈希表 $d$ 来存储非零元素，其中键为下标，值为对应的值。我们遍历 $nums$，如果 $nums[i]$ 不为 $0$，我们就将 $(i, nums[i])$ 加入到哈希表 $d$ 中。 在计算点积时，我们遍历非零元素较少的哈希表，并判断另一个哈希表中是否存在对应的键，如果存在就将对应的值相乘并累加到答案中。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组长度。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1570.Dot%20Product%20of%20Two%20Sparse%20Vectors/README.md
     */
    public static class Method1 {
        public static class SparseVector {
            public Map<Integer, Integer> d = new HashMap<>(128);

            SparseVector(int[] nums) {
                for (int i = 0; i < nums.length; ++i) {
                    if (nums[i] != 0) {
                        // 1. 样例 1 中，观察本行执行后 d 的变化（节选）  {0:1} → {0:1,3:2} → {0:1,3:2,4:3} → {1:3}。
                        d.put(i, nums[i]);
                    }
                }
            }

            // Return the dotProduct of two sparse vectors
            public int dotProduct(SparseVector vec) {
                // 稀疏向量点积只需对两向量同时非零的下标累加。存下全部 n 个分量再相乘，会在大量零上浪费时间，而 n\le 10^5。 构造时只把非零项写入「下标 \to 值」的哈希表。点积时遍历更短的那张表，用 get 探测另一侧。非零项远少于 n 时明显更快。
                Map<Integer,Integer> a = d;
                Map<Integer,Integer> b = vec.d;
                if (b.size() < a.size()) {
                    Map<Integer,Integer> t = a;
                    a = b;
                    b = t;
                }
                int ans = 0;
                for (Map.Entry<Integer,Integer> e : a.entrySet()) {
                    int i = e.getKey(), v = e.getValue();
                    // 2. 查 b 时，键 i 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    ans += v * b.getOrDefault(i, 0);
                }
                return ans;
            }
        }

        // Your SparseVector object will be instantiated and called as such:
        // SparseVector v1 = new SparseVector(nums1);
        // SparseVector v2 = new SparseVector(nums2);
        // int ans = v1.dotProduct(v2);
    }

    public static void main(String[] args) {
        ExampleRunner.run(1570, new Class<?>[]{Method1.SparseVector.class}, CASES);
    }

    private static final String CASES = "{\"id\":1570,\"name\":\"dotProduct\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[1,0,0,2,3],[0,3,0,4,0]],\"expected\":8},{\"inputs\":[[0,1,0,0,0],[0,0,0,0,2]],\"expected\":0},{\"inputs\":[[0,1,0,0,2,0,0],[1,0,0,0,3,0,4]],\"expected\":6}]}";
}

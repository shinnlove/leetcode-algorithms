package com.shinnlove.springall.algorithm.leetcode.graph_07.unionfind;
import java.util.List;
import java.util.ArrayList;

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
 * LeetCode 3695 · 交换元素后的最大交替和 / Maximize Alternating Sum Using Swaps · Hard
 * 配套笔记  ../LT_3695_图与网格搜索_交换元素后的最大交替和.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3],[[0,2],[1,2]]] → 4
 * 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
 * 07_图与网格搜索 / 04_连通性与并查集 · 全局 #1994
 * https://leetcode.cn/problems/maximize-alternating-sum-using-swaps/
 * 连通分量内分配正负位置
 * https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximize-alternating-sum-using-swaps.cpp
 */
public class LT3695MaximizeAlternatingSumUsingSwaps {
    public long maxAlternatingSum(int[] nums,int[][] swaps) {
        return new Method1.Solution().maxAlternatingSum(nums, swaps);
    }

    /**
     * 解法 1 · 连通分量内分配正负位置
     * 交换图的每个连通分量能实现任意排列。偶数下标拿本分量中最大的相应数量，剩余值落在负号上。Java 排序，Python/C++ 使用选择划分。
     * Java 时间 O(n log n + m)，空间 O(n+m)。Python/C++ 使用线性期望时间划分，期望 O(n+m)，空间 O(n+m)。
     * 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximize-alternating-sum-using-swaps.cpp
     */
    public static class Method1 {
        public static class Solution {
            public long maxAlternatingSum(int[] nums,int[][] swaps){
                int n=nums.length;
                List<List<Integer>> g=new ArrayList<>(); for(int i=0;i<n;i++)g.add(new ArrayList<>());
                for(int[] e:swaps){g.get(e[0]).add(e[1]);g.get(e[1]).add(e[0]);}
                boolean[] seen=new boolean[n];long ans=0;
                for(int start=0;start<n;start++) if(!seen[start]){
                    List<Integer> values=new ArrayList<>();Deque<Integer> todo=new ArrayDeque<>();
                    todo.add(start);seen[start]=true;int plus=0;
                    while(!todo.isEmpty()){
                        int u=todo.remove();values.add(nums[u]);if((u&1)==0)plus++;
                        for(int v:g.get(u))if(!seen[v]){seen[v]=true;todo.add(v);}
                    }
                    Collections.sort(values);int cut=values.size()-plus;
                    for(int i=0;i<values.size();i++)ans+=i<cut?-(long)values.get(i):values.get(i);
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 并查集、排序
     * 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3601_3700/s3695_maximize_alternating_sum_using_swaps/Solution.java
     */
    public static class Method2 {
        @SuppressWarnings("unchecked")
        public static class Solution {
            private int[] root;

            public long maxAlternatingSum(int[] nums, int[][] swaps) {
                int n = nums.length;
                root = new int[n];
                List<Integer>[] list = new ArrayList[n];
                int[] oddCount = new int[n];
                for (int i = 0; i < n; i++) {
                    root[i] = i;
                    list[i] = new ArrayList<>();
                }
                for (int[] s : swaps) {
                    union(s[0], s[1]);
                }
                for (int i = 0; i < n; i++) {
                    int r = findRoot(i);
                    list[r].add(nums[i]);
                    if (i % 2 == 1) {
                        oddCount[r]++;
                    }
                }
                long result = 0;
                for (int i = 0; i < n; i++) {
                    int r = root[i];
                    if (r != i) {
                        continue;
                    }
                    list[i].sort(Integer::compare);
                    for (int j = 0; j < list[i].size(); j++) {
                        // 1. 样例 1 中，观察本行执行后 result 的变化（节选）  -1 → 1 → 4。
                        result += (long) list[i].get(j) * (j < oddCount[r] ? -1 : 1);
                    }
                }
                return result;
            }

            private void union(int a, int b) {
                a = findRoot(a);
                b = findRoot(b);
                if (a == b) {
                    return;
                }
                // 2. 边界自测  令 a 恰好等于 b，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (a < b) {
                    root[b] = a;
                } else {
                    root[a] = b;
                }
            }

            private int findRoot(int a) {
                if (a == root[a]) {
                    return a;
                }
                root[a] = findRoot(root[a]);
                return root[a];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3695, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3695,\"name\":\"maxAlternatingSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3],[[0,2],[1,2]]],\"expected\":4},{\"inputs\":[[1,2,3],[[1,2]]],\"expected\":2},{\"inputs\":[[1,1000000000,1,1000000000,1,1000000000],[]],\"expected\":-2999999997}]}";
}

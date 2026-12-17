package com.shinnlove.springall.algorithm.leetcode.graph_07.unionfind;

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
 * LeetCode 2307 · 检查方程中的矛盾之处 / Check for Contradictions in Equations · Hard
 * 配套笔记  ../LT_2307_图与网格搜索_检查方程中的矛盾之处.md
 * 手算样例 1（参数列表 → 参考结果）  [[["a","b"],["b","c"],["a","c"]],[3,0.5,1.5]] → false
 * 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
 * 07_图与网格搜索 / 04_连通性与并查集 · 全局 #1904
 * https://leetcode.cn/problems/check-for-contradictions-in-equations/
 * 带权并查集
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2307.Check%20for%20Contradictions%20in%20Equations/README.md
 */
public class LT2307CheckForContradictionsInEquations {
    public boolean checkContradictions(List<List<String>> equations, double[] values) {
        return new Method1.Solution().checkContradictions(equations, values);
    }

    /**
     * 解法 1 · 带权并查集
     * 每个等式给出两个变量的比值。若沿不同路径把同一对变量连起来，比值可能冲突。变量至多两百个，等式至多 $100$ 条，适合并查集维护连通关系。 将变量映射为整数后，用权值 $w[x]$ 表示 $x$ 到根的比值。合并时按乘法更新权；若两点已在同一集合，则用路径压缩后的权检验 $v · w[a]$ 是否与 $w[b]$ 在误差内一致。出现偏差即存在矛盾。
     * 时间复杂度 O(n log n) 或 O(n α(n))，空间复杂度 O(n)。其中 n 是等式的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2307.Check%20for%20Contradictions%20in%20Equations/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int[] p;
            private double[] w;

            public boolean checkContradictions(List<List<String>> equations, double[] values) {
                Map<String, Integer> d = new HashMap<>();
                int n = 0;
                for (var e : equations) {
                    for (var s : e) {
                        if (!d.containsKey(s)) {
                            // 样例 1 中，观察本行执行后 d 的变化（节选）  {"a":0} → {"a":0,"b":1} → {"a":0,"b":1,"c":2}。
                            d.put(s, n++);
                        }
                    }
                }
                p = new int[n];
                w = new double[n];
                for (int i = 0; i < n; ++i) {
                    p[i] = i;
                    w[i] = 1.0;
                }
                final double eps = 1e-5;
                for (int i = 0; i < equations.size(); ++i) {
                    int a = d.get(equations.get(i).get(0)), b = d.get(equations.get(i).get(1));
                    int pa = find(a), pb = find(b);
                    double v = values[i];
                    if (pa != pb) {
                        p[pb] = pa;
                        w[pb] = v * w[a] / w[b];
                    } else if (Math.abs(v * w[a] - w[b]) >= eps) {
                        return true;
                    }
                }
                return false;
            }

            private int find(int x) {
                if (p[x] != x) {
                    int root = find(p[x]);
                    w[x] *= w[p[x]];
                    p[x] = root;
                }
                return p[x];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2307, new Class<?>[]{Method1.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2307,\"name\":\"checkContradictions\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[\"a\",\"b\"],[\"b\",\"c\"],[\"a\",\"c\"]],[3,0.5,1.5]],\"expected\":false},{\"inputs\":[[[\"le\",\"et\"],[\"le\",\"code\"],[\"code\",\"et\"]],[2,5,0.5]],\"expected\":true}]}";
}

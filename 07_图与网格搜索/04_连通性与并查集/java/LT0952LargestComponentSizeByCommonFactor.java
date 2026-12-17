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
 * LeetCode 952 · 按公因数计算最大组件大小 / Largest Component Size by Common Factor · Hard
 * 配套笔记  ../LT_0952_图与网格搜索_按公因数计算最大组件大小.md
 * 手算样例 1（参数列表 → 参考结果）  [[4,6,15,35]] → 4
 * 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
 * 07_图与网格搜索 / 04_连通性与并查集 · 全局 #1885
 * https://leetcode.cn/problems/largest-component-size-by-common-factor/
 * 数学 + 并查集
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0952.Largest%20Component%20Size%20by%20Common%20Factor/README.md
 */
public class LT0952LargestComponentSizeByCommonFactor {
    public int largestComponentSize(int[] nums) {
        return new Method1.Solution().largestComponentSize(nums);
    }

    /**
     * 解法 1 · 数学 + 并查集
     * 有公因数大于 $1$ 的数相连，求最大连通块。两两求 $\gcd$ 为平方级， $n≤ 2× 10^4$ 不可行。把每个数与其所有因数在并查集中合并，同一因数的数自然连通。最后统计各数根结点的频数最大值。
     * n 个数、最大值 M。试除分解的保守上界 O(n√M)，随后并查集合并；索引与并查集按具体实现 O(M+n) 空间上界。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0952.Largest%20Component%20Size%20by%20Common%20Factor/README.md
     */
    public static class Method1 {
        public static class UnionFind {
            int[] p;

            UnionFind(int n) {
                p = new int[n];
                for (int i = 0; i < n; ++i) {
                    p[i] = i;
                }
            }

            void union(int a, int b) {
                // 1. 样例 1 中，观察本行执行后 pa 的变化（节选）  4 → 2 → 6 → 2。
                int pa = find(a), pb = find(b);
                if (pa != pb) {
                    p[pa] = pb;
                }
            }

            int find(int x) {
                if (p[x] != x) {
                    // 2. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                    p[x] = find(p[x]);
                }
                return p[x];
            }
        }

        public static class Solution {
            public int largestComponentSize(int[] nums) {
                int m = 0;
                for (int v : nums) {
                    // 3. m 是滚动维护的历史最大值。新候选 v 不能改进时保留原值。
                    m = Math.max(m, v);
                }
                UnionFind uf = new UnionFind(m + 1);
                for (int v : nums) {
                    int i = 2;
                    while (i <= v / i) {
                        if (v % i == 0) {
                            uf.union(v, i);
                            uf.union(v, v / i);
                        }
                        ++i;
                    }
                }
                int[] cnt = new int[m + 1];
                int ans = 0;
                for (int v : nums) {
                    int t = uf.find(v);
                    ++cnt[t];
                    // 4. ans 是滚动维护的历史最大值。新候选 cnt[t] 不能改进时保留原值。
                    ans = Math.max(ans, cnt[t]);
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 并查集、哈希计数
     * n 个数、最大值 M。试除分解的保守上界 O(n√M)，随后并查集合并；索引与并查集按具体实现 O(M+n) 空间上界。
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/952.%20Largest%20Component%20Size%20by%20Common%20Factor
     */
    public static class Method2 {
        public static class UnionFind {
          public UnionFind(int n) {
            id = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; ++i)
              id[i] = i;
          }

          public void unionByRank(int u, int v) {
            final int i = find(u);
            final int j = find(v);
            if (i == j)
              return;
            if (rank[i] < rank[j]) {
              id[i] = j;
            } else if (rank[i] > rank[j]) {
              id[j] = i;
            } else {
              id[i] = j;
              ++rank[j];
            }
          }

          public int find(int u) {
            return id[u] == u ? u : (id[u] = find(id[u]));
          }

          private int[] id;
          private int[] rank;
        }

        public static class Solution {
          public int largestComponentSize(int[] nums) {
            final int n = Arrays.stream(nums).max().getAsInt();
            int ans = 0;
            UnionFind uf = new UnionFind(n + 1);
            Map<Integer, Integer> count = new HashMap<>();

            for (final int num : nums)
              for (int x = 2; x <= (int) Math.sqrt(num); ++x)
                if (num % x == 0) {
                  uf.unionByRank(num, x);
                  uf.unionByRank(num, num / x);
                }

            for (final int num : nums)
              // count 用 uf.find(num) 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
              ans = Math.max(ans, count.merge(uf.find(num), 1, Integer::sum));

            return ans;
          }
        }
    }


    /**
     * 解法 3 · 并查集
     * 与首解相比，省去不相交集。 先把关系映射到代表元，再对代表元做合并或比较。
     * n 个数、最大值 M。试除分解的保守上界 O(n√M)，随后并查集合并；索引与并查集按具体实现 O(M+n) 空间上界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0901_1000/s0952_largest_component_size_by_common_factor/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public int largestComponentSize(int[] nums) {
                int max = 0;
                for (int a : nums) {
                    // 1. max 是滚动维护的历史最大值。新候选 a 不能改进时保留原值。
                    max = Math.max(max, a);
                }
                int[] roots = new int[max + 1];
                int[] sizes = new int[max + 1];
                for (int idx = 1; idx <= max; idx++) {
                    roots[idx] = idx;
                }
                for (int a : nums) {
                    if (a == 1) {
                        sizes[a] = 1;
                        continue;
                    }
                    // 2. 样例 1 中，观察本行执行后 sqrt 的变化（节选）  2 → 2 → 3 → 5。
                    int sqrt = (int) Math.sqrt(a);
                    int thisRoot = getRoot(roots, a);
                    sizes[thisRoot]++;
                    for (int factor = 1; factor <= sqrt; factor++) {
                        if (a % factor == 0) {
                            int otherFactor = a / factor;
                            int otherFactorRoot = getRoot(roots, otherFactor);
                            if (factor != 1) {
                                union(roots, thisRoot, factor, sizes);
                            }
                            union(roots, thisRoot, otherFactorRoot, sizes);
                        }
                    }
                }
                int maxConnection = 0;
                for (int size : sizes) {
                    // 3. maxConnection 是滚动维护的历史最大值。新候选 size 不能改进时保留原值。
                    maxConnection = Math.max(maxConnection, size);
                }
                return maxConnection;
            }

            private void union(int[] roots, int a, int b, int[] sizes) {
                int rootA = getRoot(roots, a);
                int rootB = getRoot(roots, b);
                if (rootA != rootB) {
                    sizes[rootA] += sizes[rootB];
                    roots[rootB] = rootA;
                }
            }

            private int getRoot(int[] roots, int a) {
                if (roots[a] == a) {
                    return a;
                }
                roots[a] = getRoot(roots, roots[a]);
                return roots[a];
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(952, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":952,\"name\":\"largestComponentSize\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[4,6,15,35]],\"expected\":4},{\"inputs\":[[20,50,9,63]],\"expected\":2},{\"inputs\":[[2,3,6,7,4,12,21,39]],\"expected\":8}]}";
}

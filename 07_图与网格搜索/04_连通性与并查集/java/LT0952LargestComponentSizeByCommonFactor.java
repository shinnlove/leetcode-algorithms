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
                int pa = find(a), pb = find(b);
                if (pa != pb) {
                    p[pa] = pb;
                }
            }

            int find(int x) {
                if (p[x] != x) {
                    p[x] = find(p[x]);
                }
                return p[x];
            }
        }

        public static class Solution {
            public int largestComponentSize(int[] nums) {
                int m = 0;
                for (int v : nums) {
                    m = Math.max(m, v);
                }
                UnionFind uf = new UnionFind(m + 1);
                for (int v : nums) {
                    int i = 2;
                    while (i <= v / i) {
                        if (v % i == 0) {
                            // 合并的是两个代表元；连通分量的计数只在它们原先不同时变化。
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
                    ans = Math.max(ans, cnt[t]);
                }
                return ans;
            }
        }
    }


    /**
     * 解法 2 · 并查集、哈希计数
     * 先把关系映射到代表元，再对代表元做合并或比较。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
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
                    int sqrt = (int) Math.sqrt(a);
                    int thisRoot = getRoot(roots, a);
                    sizes[thisRoot]++;
                    for (int factor = 1; factor <= sqrt; factor++) {
                        if (a % factor == 0) {
                            int otherFactor = a / factor;
                            int otherFactorRoot = getRoot(roots, otherFactor);
                            if (factor != 1) {
                                // 合并的是两个代表元；连通分量的计数只在它们原先不同时变化。
                                union(roots, thisRoot, factor, sizes);
                            }
                            union(roots, thisRoot, otherFactorRoot, sizes);
                        }
                    }
                }
                int maxConnection = 0;
                for (int size : sizes) {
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

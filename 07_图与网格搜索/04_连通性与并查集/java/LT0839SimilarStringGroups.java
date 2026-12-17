package com.shinnlove.springall.algorithm.leetcode.graph_07.unionfind;
import java.util.Queue;
import java.util.LinkedList;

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
 * LeetCode 839 · 相似字符串组 / Similar String Groups · Hard
 * 配套笔记  ../LT_0839_图与网格搜索_相似字符串组.md
 * 手算样例 1（参数列表 → 参考结果）  [["tars","rats","arts","star"]] → 2
 * 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
 * 07_图与网格搜索 / 04_连通性与并查集 · 全局 #1074
 * https://leetcode.cn/problems/similar-string-groups/
 * 并查集
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0839.Similar%20String%20Groups/README.md
 */
public class LT0839SimilarStringGroups {
    public int numSimilarGroups(String[] strs) {
        return new Method1.Solution().numSimilarGroups(strs);
    }

    /**
     * 解法 1 · 并查集
     * 相似（至多两个位置不同）具有传递性，组数即连通块个数。 $n≤ 300$，两两比较并查集合并即可。 题目保证互为异位词，故只需数不同位置：不超过 $2$ 则连边。每次成功合并使块数减一，最后剩下的块数即答案。
     * 时间复杂度 O(n^2(m + α(n)))，空间复杂度 O(n)。其中 n 和 m 分别是字符串列表的长度和字符串的长度，而 α(n) 是 Ackermann 函数的反函数，可以看成是一个很小的常数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0839.Similar%20String%20Groups/README.md
     */
    public static class Method1 {
        public static class UnionFind {
            private final int[] p;
            private final int[] size;

            public UnionFind(int n) {
                p = new int[n];
                size = new int[n];
                for (int i = 0; i < n; ++i) {
                    p[i] = i;
                    size[i] = 1;
                }
            }

            public int find(int x) {
                if (p[x] != x) {
                    // 1. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                    p[x] = find(p[x]);
                }
                return p[x];
            }

            public boolean union(int a, int b) {
                // 2. 样例 1 中，观察本行执行后 pa 的变化（节选）  1 → 2。
                int pa = find(a), pb = find(b);
                if (pa == pb) {
                    return false;
                }
                if (size[pa] > size[pb]) {
                    p[pb] = pa;
                    size[pa] += size[pb];
                } else {
                    p[pa] = pb;
                    size[pb] += size[pa];
                }
                return true;
            }
        }

        public static class Solution {
            public int numSimilarGroups(String[] strs) {
                int n = strs.length, m = strs[0].length();
                UnionFind uf = new UnionFind(n);
                int cnt = n;
                for (int i = 0; i < n; ++i) {
                    for (int j = 0; j < i; ++j) {
                        int diff = 0;
                        for (int k = 0; k < m; ++k) {
                            if (strs[i].charAt(k) != strs[j].charAt(k)) {
                                ++diff;
                            }
                        }
                        if (diff <= 2 && uf.union(i, j)) {
                            --cnt;
                        }
                    }
                }
                return cnt;
            }
        }
    }


    /**
     * 解法 2 · 层次、队列
     * 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0801_0900/s0839_similar_string_groups/Solution.java
     */
    public static class Method2 {
        public static class Solution {
            public int numSimilarGroups(String[] strs) {
                boolean[] visited = new boolean[strs.length];
                int res = 0;
                for (int i = 0; i < strs.length; i++) {
                    if (!visited[i]) {
                        // 1. 样例 1 中，观察本行执行后 res 的变化（节选）  1 → 2。
                        res++;
                        bfs(i, visited, strs);
                    }
                }
                return res;
            }

            private void bfs(int i, boolean[] visited, String[] strs) {
                Queue<String> qu = new LinkedList<>();
                qu.add(strs[i]);
                // 2. 记录已访问的位置 i。若其他路径也能到达这里，需要判断标记的有效期。
                visited[i] = true;
                while (!qu.isEmpty()) {
                    String s = qu.poll();
                    for (int j = 0; j < strs.length; j++) {
                        if (visited[j]) {
                            continue;
                        }
                        if (isSimilar(s, strs[j])) {
                            // 3. 记录已访问的位置 j。若其他路径也能到达这里，需要判断标记的有效期。
                            visited[j] = true;
                            qu.add(strs[j]);
                        }
                    }
                }
            }

            private boolean isSimilar(String s1, String s2) {
                Character c1 = null;
                Character c2 = null;
                int mismatchCount = 0;
                for (int i = 0; i < s1.length(); i++) {
                    if (s1.charAt(i) == s2.charAt(i)) {
                        continue;
                    }
                    mismatchCount++;
                    if (c1 == null) {
                        c1 = s1.charAt(i);
                        c2 = s2.charAt(i);
                    } else if (s2.charAt(i) != c1 || s1.charAt(i) != c2) {
                        return false;
                    } else if (mismatchCount > 2) {
                        return false;
                    }
                }
                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(839, new Class<?>[]{Method1.Solution.class, Method2.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":839,\"name\":\"numSimilarGroups\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[\"tars\",\"rats\",\"arts\",\"star\"]],\"expected\":2},{\"inputs\":[[\"omv\",\"ovm\"]],\"expected\":1}]}";
}

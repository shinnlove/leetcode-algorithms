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
 * LeetCode 886 · 可能的二分法 / Possible Bipartition · Medium
 * 配套笔记  ../LT_0886_图与网格搜索_可能的二分法.md
 * 把互相不喜欢关系建成无向图后同样二着色。
 * 手算样例 1（参数列表 → 参考结果）  [4,[[1,2],[1,3],[2,4]]] → true
 * 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
 * 07_图与网格搜索 / 04_连通性与并查集 · 全局 #435
 * https://leetcode.cn/problems/possible-bipartition/
 * 染色法、并查集、显式栈染色
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0886.Possible%20Bipartition/README.md
 */
public class LT0886PossibleBipartition {
    public boolean possibleBipartition(int n, int[][] dislikes) {
        return new Method1.Solution().possibleBipartition(n, dislikes);
    }

    public boolean possibleBipartitionV2(int n, int[][] dislikes) {
        return new Method2.Solution().possibleBipartition(n, dislikes);
    }

    public boolean possibleBipartitionV3(int n, int[][] dislikes) {
        return new Method3.Solution().possibleBipartition(n, dislikes);
    }

    /**
     * 解法 1 · 染色法
     * 以 dfs(i, 1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 互讨厌的人不能同组，即嫌恶图是否二分。 $n≤ 2000$，染色 DFS 即可：相邻必须异色，遇同色则失败。 对每个未染色点染成 $1$，沿边染成 $3-c$。全部连通块都成功则可以划分。 我们用两种颜色对图进行染色，如果可以完成染色，那么就说明可以将所有人分进两组。 具体的染色方法如下： - 初始化所有人的颜色为 $0$，表示还没有染色。 - 遍历所有人，如果当前人没有染色，那么就用颜色 $1$ 对其进行染色，然后将其所有不喜欢的人用颜色 $2$ 进行染色。如果染色过程中出现了冲突，那么就说明无法将所有人分进两组，返回 `false`。 - 如果所有人都染色成功，那么就说明可以将所有人分进两组，返回 `true`。
     * 时间复杂度 O(n + m)。其中 n, m 分别是人数和不喜欢的关系数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0886.Possible%20Bipartition/README.md
     */
    public static class Method1 {
        public static class Solution {
            private List<Integer>[] g;
            private int[] color;

            public boolean possibleBipartition(int n, int[][] dislikes) {
                // 互讨厌的人不能同组，即嫌恶图是否二分。 n\le 2000，染色 DFS 即可：相邻必须异色，遇同色则失败。 对每个未染色点染成 1，沿边染成 3-c。全部连通块都成功则可以划分。
                g = new List[n];
                color = new int[n];
                Arrays.setAll(g, k -> new ArrayList<>());
                for (int[] e : dislikes) {
                    int a = e[0] - 1, b = e[1] - 1;
                    g[a].add(b);
                    g[b].add(a);
                }
                for (int i = 0; i < n; ++i) {
                    if (color[i] == 0) {
                        if (!dfs(i, 1)) {
                            return false;
                        }
                    }
                }
                return true;
            }

            private boolean dfs(int i, int c) {
                color[i] = c;
                for (int j : g[i]) {
                    if (color[j] == c) {
                        return false;
                    }
                    if (color[j] == 0 && !dfs(j, 3 - c)) {
                        return false;
                    }
                }
                return true;
            }
        }
    }

    /**
     * 解法 2 · 并查集
     * 方法一用递归完成染色。讨厌关系连成一条链时，调用深度等于人数。并查集不保存颜色，而是把必须同组的人合并：一个人讨厌的所有对象应当彼此同组，并且不能和这个人自己同组。若发现自己与某个讨厌对象已经在同一集合则失败，否则把这些讨厌对象合并到同一代表下。 并查集是一种树形的数据结构，顾名思义，它用于处理一些不交集的合并及查询问题。 它支持两种操作： 其中 $\alpha$ 为阿克曼函数的反函数，其增长极其缓慢，也就是说其单次操作的平均运行时间可以认为是一个很小的常数。 以下是并查集的常用模板，需要熟练掌握。其中： - `n` 表示节点数 - `p` 存储每个点的父节点，初始时每个点的父节点都是自己 - `size` 只有当节点是祖宗节点时才有意义，表示祖宗节点所在集合中，点的数量 - `find(x)` 函数用于查找 $x$ 所在集合的祖宗节点 - `union(a, b)` 函数用于合并 $a$ 和 $b$ 所在的集合
     * 1. 查找（Find）：确定某个元素处于哪个子集，单次操作时间复杂度 O(α(n)) 1. 合并（Union）：将两个子集合并成一个集合，单次操作时间复杂度 O(α(n)) 时间复杂度 O(n + m α(n))。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0886.Possible%20Bipartition/README.md
     */
    public static class Method2 {
        public static class Solution {
            private int[] p;

            public boolean possibleBipartition(int n, int[][] dislikes) {
                // 方法一用递归完成染色。讨厌关系连成一条链时，调用深度等于人数。并查集不保存颜色，而是把必须同组的人合并：一个人讨厌的所有对象应当彼此同组，并且不能和这个人自己同组。若发现自己与某个讨厌对象已经在同一集合则失败，否则把这些讨厌对象合并到同一代表下。
                p = new int[n];
                List<Integer>[] g = new List[n];
                Arrays.setAll(g, k -> new ArrayList<>());
                for (int i = 0; i < n; ++i) {
                    p[i] = i;
                }
                for (int[] e : dislikes) {
                    int a = e[0] - 1, b = e[1] - 1;
                    g[a].add(b);
                    g[b].add(a);
                }
                for (int i = 0; i < n; ++i) {
                    for (int j : g[i]) {
                        if (find(i) == find(j)) {
                            return false;
                        }
                        p[find(j)] = find(g[i].get(0));
                    }
                }
                return true;
            }

            private int find(int x) {
                if (p[x] != x) {
                    // 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                    p[x] = find(p[x]);
                }
                return p[x];
            }
        }
    }

    /**
     * 解法 3 · 显式栈染色
     * 互不喜欢的人不能同组，嫌恶关系构成无向图，问它是否二分。 $n≤ 2000$，沿一条嫌恶链递归时，调用深度等于人数，链长达到 $1000$ 就会超出 Python 的递归上限。二分图等价于能用两种颜色染色且每条边两端异色。因此用栈扩展连通块：未染色的人染成 $1$ 后入栈，弹出时若邻居已是同色则失败，若尚未染色就染成 $3$ 减去当前颜色再入栈。每个连通块都染完则可以分组。 用颜色 $0$、 $1$、 $2$ 表示未染色和两组。输入编号先减 $1$，图按下标 $0$ 存放。对每个颜色仍为 $0$ 的人，染成 $1$ 并压入栈。弹出 $i$ 时检查每个邻居 $j$：若 $j$ 与 $i$ 同色，返回 `false`；若 $j$ 还没染色，染成 $3$ 减去 $i$ 的颜色并压入栈。所有人都处理完则返回 `true`。
     * 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别是人数和不喜欢的关系数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0886.Possible%20Bipartition/README.md
     */
    public static class Method3 {
        public static class Solution {
            public boolean possibleBipartition(int n, int[][] dislikes) {
                // 互不喜欢的人不能同组，嫌恶关系构成无向图，问它是否二分。 n\le 2000，沿一条嫌恶链递归时，调用深度等于人数，链长达到 1000 就会超出 Python 的递归上限。二分图等价于能用两种颜色染色且每条边两端异色。因此用栈扩展连通块：未染色的人染成 1 后入栈，弹出时若邻居已是同色则失败，若尚未染色就染成 3 减去当前颜色再入栈。每个连通块都染完则可以分组。
                List<Integer>[] g = new List[n];
                Arrays.setAll(g, k -> new ArrayList<>());
                for (int[] e : dislikes) {
                    int a = e[0] - 1, b = e[1] - 1;
                    g[a].add(b);
                    g[b].add(a);
                }
                int[] color = new int[n];
                for (int start = 0; start < n; ++start) {
                    if (color[start] != 0) {
                        continue;
                    }
                    color[start] = 1;
                    Deque<Integer> stk = new ArrayDeque<>();
                    stk.push(start);
                    while (!stk.isEmpty()) {
                        int i = stk.pop();
                        for (int j : g[i]) {
                            if (color[j] == color[i]) {
                                return false;
                            }
                            if (color[j] == 0) {
                                color[j] = 3 - color[i];
                                // 样例 1 中，观察本行执行后 stk 的变化（节选）  [1] → [2,1] → [3]。
                                stk.push(j);
                            }
                        }
                    }
                }
                return true;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(886, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":886,\"name\":\"possibleBipartition\",\"systemdesign\":false,\"examples\":[{\"inputs\":[4,[[1,2],[1,3],[2,4]]],\"expected\":true},{\"inputs\":[3,[[1,2],[1,3],[2,3]]],\"expected\":false}]}";
}

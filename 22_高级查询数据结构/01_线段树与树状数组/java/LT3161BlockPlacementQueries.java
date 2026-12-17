package com.shinnlove.springall.algorithm.leetcode.advanced_22.segment;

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
 * LeetCode 3161 · 物块放置查询 / Block Placement Queries · Hard
 * 配套笔记  ../LT_3161_高级查询数据结构_物块放置查询.md
 * 手算样例 1（参数列表 → 参考结果）  [[[1,2],[2,3,3],[2,3,1],[2,2,2]]] → [false,true,true]
 * 自测  将查询缩为一个点，再扩展到整个范围，分别验证边界的包含关系和下标偏移。
 * 22_高级查询数据结构 / 01_线段树与树状数组 · 全局 #559
 * https://leetcode.cn/problems/block-placement-queries/
 * 树状数组 + 有序集合、倒序回答询问+并查集+树状数组
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3161.Block%20Placement%20Queries/README.md
 * https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/131/d/README.md
 */
public class LT3161BlockPlacementQueries {
    public List<Boolean> getResults(int[][] queries) {
        return new Method1.Solution().getResults(queries);
    }

    public List<Boolean> getResultsV2(int[][] queries) {
        return new Method2.Solution().getResults(queries);
    }

    /**
     * 解法 1 · 树状数组 + 有序集合
     * 障碍只增不减，询问某前缀内能否放下长 $sz$ 的块。在线对每个询问扫空隙是 $O(q^2)$。 倒序处理可把「插入障碍」变成「删除障碍」，删除只会使空隙变大。树状数组维护「以某坐标为右端的空隙」的前缀最大值。 先把全部障碍（加哨兵）放进有序集合并写入空隙，再倒序：询问时看 $x$ 左侧最大空隙与尾巴 $x-pre$；删除时把后继空隙更新为 $nxt-pre$。答案再反转回原序。 障碍物只会增加，因此可以离线倒序处理询问，将「加入障碍物」转化为「删除障碍物」。删除后相邻空隙只会变大，而树状数组可以高效维护前缀最大值。 我们先将所有障碍物放入有序集合，并在两端加入哨兵 $0$ 和 $m+1$（ $m$ 为出现过的最大坐标）。对每一对相邻障碍物 $x_1, x_2$，在树状数组的 $x_2$ 位置更新空隙长度 $x_2 - x_1$。 然后倒序遍历询问： - 类型 $2$：找到不超过 $x$ 的最后一个障碍物 $pre$。
     * 时间复杂度 O(q log m)，空间复杂度 O(m)。其中 q 是询问数， m 是坐标的最大值。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3161.Block%20Placement%20Queries/README.md
     */
    public static class Method1 {
        public static class BinaryIndexedTree {
            private int n;
            private int[] c;

            public BinaryIndexedTree(int n) {
                this.n = n;
                c = new int[n + 1];
            }

            public void update(int x, int v) {
                // 障碍只增不减，询问某前缀内能否放下长 sz 的块。在线对每个询问扫空隙是 O(q^2)。 倒序处理可把「插入障碍」变成「删除障碍」，删除只会使空隙变大。树状数组维护「以某坐标为右端的空隙」的前缀最大值。 先把全部障碍（加哨兵）放进有序集合并写入空隙，再倒序：询问时看 x 左侧最大空隙与尾巴 x-pre；删除时把后继空隙更新为 nxt-pre。答案再反转回原序。
                while (x <= n) {
                    c[x] = Math.max(c[x], v);
                    // 1. 最低有效位代表当前节点覆盖的段长，也决定跳往下一个节点的距离。
                    x += x & -x;
                }
            }

            public int query(int x) {
                int mx = 0;
                while (x > 0) {
                    // 2. mx 是滚动维护的历史最大值。新候选 c[x] 不能改进时保留原值。
                    mx = Math.max(mx, c[x]);
                    x -= x & -x;
                }
                return mx;
            }
        }

        public static class Solution {
            public List<Boolean> getResults(int[][] queries) {
                int m = 0;
                for (int[] q : queries) {
                    // 3. m 是滚动维护的历史最大值。新候选 q[1] 不能改进时保留原值。
                    m = Math.max(m, q[1]);
                }
                TreeSet<Integer> ts = new TreeSet<>();
                ts.add(0);
                ts.add(m + 1);
                for (int[] q : queries) {
                    if (q[0] == 1) {
                        ts.add(q[1]);
                    }
                }
                BinaryIndexedTree tree = new BinaryIndexedTree(m + 1);
                int pre = 0;
                for (int x : ts) {
                    if (x > 0) {
                        tree.update(x, x - pre);
                    }
                    // 4. 样例 1 中，观察本行执行后 pre 的变化（节选）  0 → 2 → 4。
                    pre = x;
                }
                List<Boolean> ans = new ArrayList<>();
                for (int i = queries.length - 1; i >= 0; --i) {
                    int[] q = queries[i];
                    int x = q[1];
                    if (q[0] == 1) {
                        int nxt = ts.higher(x);
                        tree.update(nxt, nxt - ts.lower(x));
                        ts.remove(x);
                    } else {
                        int p = ts.floor(x);
                        ans.add(tree.query(p) >= q[2] || x - p >= q[2]);
                    }
                }
                Collections.reverse(ans);
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 倒序回答询问+并查集+树状数组
     * - 时间复杂度：$O(U + qlog U)$，其中 $q$ 是 $queries$ 的长度，$U$ 是 $x$ 的最大值。注意题目保证 $U≤ 3q$。 - 空间复杂度：$O(U)$。 用并查集实现方法二中有序集合的删除、查找前驱和查找后继。 需要维护两个并查集，分别记作 $left$ 和 $right$。 - 删除 $x$：把 $left$ 中的 $x$ 指向 $x-1$，把 $right$ 中的 $x$ 指向 $x+1$。如果要批量删除开区间 $(p,q)$ 中的元素 $x$，可以把 $left$ 中的 $x$ 指向 $p$，把 $right$ 中的 $x$ 指向 $q$。 - 查找 $x$ 的前驱：$x-1$ 在 $left$ 中的代表元。 - 查找 $x$ 的后继：$x+1$ 在 $right$ 中的代表元。如果 $x$ 已经删除，也可以查询 $x$ 在 $right$ 中的代表元。
     * Q 次询问、U 个离散位置。倒序处理并更新树状数组，时间 O((Q+U) log(U+1))，辅助 O(Q+U)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/131/d/README.md
     */
    public static class Method2 {
        public static class Fenwick {
            private final int[] tree;

            public Fenwick(int size) {
                tree = new int[size];
            }

            public void update(int i, int val) {
                // 1. 最低有效位代表当前节点覆盖的段长，也决定跳往下一个节点的距离。
                for (; i < tree.length; i += i & -i) {
                    tree[i] = Math.max(tree[i], val);
                }
            }

            public int preMax(int i) {
                int res = 0;
                // 2. 减一会翻转最低的 1 及它右边的所有位，再做按位与就只清除了这个 1。
                for (; i > 0; i &= i - 1) {
                    res = Math.max(res, tree[i]);
                }
                return res;
            }
        }

        public static class UnionFind {
            public final int[] fa;

            public UnionFind(int size) {
                fa = new int[size];
                for (int i = 1; i < size; i++) {
                    fa[i] = i;
                }
            }

            public int find(int x) {
                if (fa[x] != x) {
                    // 3. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
                    fa[x] = find(fa[x]);
                }
                return fa[x];
            }
        }

        public static class Solution {
            public static List<Boolean> getResults(int[][] queries) {
                int m = 0;
                List<Integer> pos = new ArrayList<>();
                pos.add(0);
                for (int[] q : queries) {
                    m = Math.max(m, q[1]);
                    if (q[0] == 1) {
                        pos.add(q[1]);
                    }
                }
                m++;

                UnionFind left = new UnionFind(m + 1);
                UnionFind right = new UnionFind(m + 1);
                Fenwick t = new Fenwick(m);
                Collections.sort(pos);
                for (int i = 1; i < pos.size(); i++) {
                    int p = pos.get(i - 1);
                    int q = pos.get(i);
                    t.update(q, q - p);
                    for (int j = p + 1; j < q; j++) {
                        left.fa[j] = p; // 删除 j
                        right.fa[j] = q;
                    }
                }
                for (int j = pos.get(pos.size() - 1) + 1; j < m; j++) {
                    left.fa[j] = pos.get(pos.size() - 1); // 删除 j
                    right.fa[j] = m;
                }

                List<Boolean> ans = new ArrayList<>();
                for (int i = queries.length - 1; i >= 0; i--) {
                    int[] q = queries[i];
                    int x = q[1];
                    int pre = left.find(x - 1); // x 左侧最近障碍物的位置
                    if (q[0] == 1) {
                        left.fa[x] = x - 1; // 删除 x
                        right.fa[x] = x + 1;
                        int nxt = right.find(x); // x 右侧最近障碍物的位置
                        t.update(nxt, nxt - pre); // 更新 d[nxt] = nxt - pre
                    } else {
                        // 最大长度要么是 [0,pre] 中的最大 d，要么是 [pre,x] 这一段的长度
                        int maxGap = Math.max(t.preMax(pre), x - pre);
                        // 4. 样例 1 中，观察本行执行后 ans 的变化（节选）  [true] → [true,true] → [true,true,false]。
                        ans.add(maxGap >= q[2]);
                    }
                }
                Collections.reverse(ans);
                return ans;
            }
        }
    }


    /**
     * 解法 3 · 正序回答询问+有序集合+线段树
     * 看示例 2： - 首先，在 $x=7$ 处放置一个障碍物。这会产生一个长度为 $7$ 的没有障碍物的区间 $[0,7]$（边界上的障碍物不计入）。 - 然后，在 $x=2$ 处放置一个障碍物。移除原来的长度 $7$，分裂成两个长度分别为 $2,5$ 的没有障碍物的区间 $[0,2],[2,7]$。 这个过程中的区间长度 $7,2,5$ 应该保存在哪些位置上，从而方便我们查询？ 例如 $x=8$，也就是查询的范围是 $[0,8]$。在上图中，$8$ 左侧最近障碍物的位置为 $7$。我们可以把这个查询分成两个部分： 1. 查询「完整」的没有障碍物的区间，这有 $[0,2],[2,7]$ 两段。问题变成计算这两个区间的最大长度。 2. 查询「不完整」的没有障碍物的区间，也就是 $[7,8]$ 这一段。问题变成计算这个区间的长度，也就是 $x$ 到其左侧最近障碍物的距离。 如果二者的最大值 $≥ sz$，那么可以放入长为 $sz$ 的物块。
     * 时间复杂度：O(U + qlog U)，其中 q 是 queries 的长度，U 是 x 的最大值。注意题目保证 U≤ 3q。 空间复杂度：O(U)。
     * 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/131/d/README.md
     */
    public static class Method3 {
        public static class Solution {
            public List<Boolean> getResults(int[][] queries) {
                int m = 0;
                for (int[] q : queries) {
                    // 1. m 是滚动维护的历史最大值。新候选 q[1] 不能改进时保留原值。
                    m = Math.max(m, q[1]);
                }
                m++;

                TreeSet<Integer> set = new TreeSet<>(List.of(0, m)); // 哨兵
                int[] t = new int[2 << (32 - Integer.numberOfLeadingZeros(m))];

                List<Boolean> ans = new ArrayList<>();
                for (int[] q : queries) {
                    int x = q[1];
                    int pre = set.floor(x - 1); // x 左侧最近障碍物的位置
                    if (q[0] == 1) {
                        int nxt = set.ceiling(x); // x 右侧最近障碍物的位置
                        set.add(x);
                        update(t, 1, 0, m, x, x - pre);   // 更新 d[x] = x - pre
                        update(t, 1, 0, m, nxt, nxt - x); // 更新 d[nxt] = nxt - x
                    } else {
                        // 最大长度要么是 [0,pre] 中的最大 d，要么是 [pre,x] 这一段的长度
                        int maxGap = Math.max(query(t, 1, 0, m, pre), x - pre);
                        // 2. 样例 1 中，观察本行执行后 ans 的变化（节选）  [false] → [false,true] → [false,true,true]。
                        ans.add(maxGap >= q[2]);
                    }
                }
                return ans;
            }

            // 把 i 处的值改成 val
            private void update(int[] t, int o, int l, int r, int i, int val) {
                if (l == r) {
                    t[o] = val;
                    return;
                }
                int m = (l + r) / 2;
                if (i <= m) {
                    update(t, o * 2, l, m, i, val);
                } else {
                    update(t, o * 2 + 1, m + 1, r, i, val);
                }
                t[o] = Math.max(t[o * 2], t[o * 2 + 1]);
            }

            // 查询 [0,R] 中的最大值
            private int query(int[] t, int o, int l, int r, int R) {
                if (r <= R) {
                    return t[o];
                }
                int m = (l + r) / 2;
                if (R <= m) {
                    return query(t, o * 2, l, m, R);
                }
                return Math.max(t[o * 2], query(t, o * 2 + 1, m + 1, r, R));
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(3161, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":3161,\"name\":\"getResults\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[1,2],[2,3,3],[2,3,1],[2,2,2]]],\"expected\":[false,true,true]},{\"inputs\":[[[1,7],[2,7,6],[1,2],[2,7,5],[2,7,6]]],\"expected\":[true,true,false]}]}";
}

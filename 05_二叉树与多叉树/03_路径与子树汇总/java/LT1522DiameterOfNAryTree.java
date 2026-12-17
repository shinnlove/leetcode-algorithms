package com.shinnlove.springall.algorithm.leetcode.tree_05.paths;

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
 * LeetCode 1522 · N 叉树的直径 / Diameter of N-Ary Tree · Medium
 * 配套笔记  ../LT_1522_二叉树与多叉树_N_叉树的直径.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,null,3,2,4,null,5,6]] → 3
 * 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
 * 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #1941
 * https://leetcode.cn/problems/diameter-of-n-ary-tree/
 * DFS（后序求直径）、建图 + 两次 DFS、显式栈（后序求直径）
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1522.Diameter%20of%20N-Ary%20Tree/README.md
 */
public class LT1522DiameterOfNAryTree {
    /**
     * 解法 1 · DFS（后序求直径）
     * 求 $N$ 叉树直径，即最远两点的距离。树的规模可达数千，两次任意遍历若实现不当会重复走边。直径必经过某节点的两条最深子树路径。 后序 DFS 对每个节点收集子节点高度，用最大的两个高度之和更新全局直径，并返回该节点高度。一次遍历同时得到所有候选，无需建额外图。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1522.Diameter%20of%20N-Ary%20Tree/README.md
     */
    public static class Method1 {
        /*
        // Definition for a Node.
        public static class Node {
            public int val;
            public List<Node> children;


            public Node() {
                children = new ArrayList<Node>();
            }

            public Node(int _val) {
                val = _val;
                children = new ArrayList<Node>();
            }

            public Node(int _val,ArrayList<Node> _children) {
                val = _val;
                children = _children;
            }
        };
        */

        public static class Solution {
            private int ans;

            public int diameter(Node root) {
                ans = 0;
                dfs(root);
                return ans;
            }

            private int dfs(Node root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return 0;
                }
                int m1 = 0, m2 = 0;
                for (Node child : root.children) {
                    int t = dfs(child);
                    if (t > m1) {
                        m2 = m1;
                        // 2. 样例 1 中，观察本行执行后 m1 的变化（节选）  1 → 2。
                        m1 = t;
                    } else if (t > m2) {
                        m2 = t;
                    }
                }
                // 3. ans 是滚动维护的历史最大值。新候选 m1 + m2 不能改进时保留原值。
                ans = Math.max(ans, m1 + m2);
                return 1 + m1;
            }
        }
    }

    /**
     * 解法 2 · 建图 + 两次 DFS
     * 方法一把直径计算耦合在树形递归里，若输入只保证邻接关系、或希望复用一般图的直径算法，则不够直接。先把 $N$ 叉树展开为无向图，任选一点找最远点，再从该点找最远点，第二次距离即为直径。两次 DFS 与树形 DP 渐近相同，只是换了一种实现。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1522.Diameter%20of%20N-Ary%20Tree/README.md
     */
    public static class Method2 {
        /*
        // Definition for a Node.
        public static class Node {
            public int val;
            public List<Node> children;


            public Node() {
                children = new ArrayList<Node>();
            }

            public Node(int _val) {
                val = _val;
                children = new ArrayList<Node>();
            }

            public Node(int _val,ArrayList<Node> _children) {
                val = _val;
                children = _children;
            }
        };
        */

        public static class Solution {
            private Map<Node, Set<Node>> g;
            private Set<Node> vis;
            private Node next;
            private int ans;

            public int diameter(Node root) {
                g = new HashMap<>();
                build(root);
                vis = new HashSet<>();
                next = root;
                ans = 0;
                dfs(next, 0);
                vis.clear();
                dfs(next, 0);
                return ans;
            }

            private void dfs(Node u, int t) {
                if (vis.contains(u)) {
                    return;
                }
                vis.add(u);
                if (t > ans) {
                    // 1. 样例 1 中，观察本行执行后 ans 的变化（节选）  1 → 2 → 3。
                    ans = t;
                    next = u;
                }
                if (g.containsKey(u)) {
                    for (Node v : g.get(u)) {
                        dfs(v, t + 1);
                    }
                }
            }

            private void build(Node root) {
                // 2. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return;
                }
                for (Node child : root.children) {
                    // 3. 只有第一次遇到键 root 才创建并写入 g，后续操作都复用同一份值。
                    g.computeIfAbsent(root, k -> new HashSet<>()).add(child);
                    g.computeIfAbsent(child, k -> new HashSet<>()).add(root);
                    build(child);
                }
            }
        }
    }

    /**
     * 解法 3 · 显式栈（后序求直径）
     * 求 $N$ 叉树直径，即任意两点间的最长路径长度。深度可达 $1000$，沿一条单孩子链做后序递归时，调用深度等于节点数，链长达到 $1000$ 就会超出 Python 的递归上限。每个节点只依赖孩子已经算完的高度：用最大的两个孩子高度之和更新直径，自身高度是最深孩子高度加 $1$。因此用栈保存节点和状态。状态 $0$ 先压入结束标记再压入孩子，孩子先完成；状态 $1$ 读取孩子高度，更新直径，并记下当前节点的高度。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1522.Diameter%20of%20N-Ary%20Tree/README.md
     */
    public static class Method3 {
        /*
        // Definition for a Node.
        public static class Node {
            public int val;
            public List<Node> children;


            public Node() {
                children = new ArrayList<Node>();
            }

            public Node(int _val) {
                val = _val;
                children = new ArrayList<Node>();
            }

            public Node(int _val,ArrayList<Node> _children) {
                val = _val;
                children = _children;
            }
        };
        */

        public static class Solution {
            public int diameter(Node root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return 0;
                }
                int ans = 0;
                Map<Node, Integer> height = new HashMap<>();
                Deque<Node> nodes = new ArrayDeque<>();
                Deque<Integer> states = new ArrayDeque<>();
                nodes.push(root);
                states.push(0);
                while (!nodes.isEmpty()) {
                    Node node = nodes.pop();
                    // 2. 样例 1 中，观察本行执行后 state 的变化（节选）  0 → 0 → 0 → 1。
                    int state = states.pop();
                    if (state == 0) {
                        nodes.push(node);
                        states.push(1);
                        List<Node> children = node.children;
                        for (int i = children.size() - 1; i >= 0; --i) {
                            Node child = children.get(i);
                            if (child != null) {
                                nodes.push(child);
                                states.push(0);
                            }
                        }
                    } else {
                        int m1 = 0, m2 = 0;
                        for (Node child : node.children) {
                            // 3. 查 height 时，键 child 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                            int t = height.getOrDefault(child, 0);
                            if (t > m1) {
                                m2 = m1;
                                m1 = t;
                            } else if (t > m2) {
                                m2 = t;
                            }
                        }
                        // 4. ans 是滚动维护的历史最大值。新候选 m1 + m2 不能改进时保留原值。
                        ans = Math.max(ans, m1 + m2);
                        height.put(node, m1 + 1);
                    }
                }
                return ans;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1522, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1522,\"name\":\"diameter\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,null,3,2,4,null,5,6]],\"expected\":3},{\"inputs\":[[1,null,2,null,3,4,null,5,null,6]],\"expected\":4},{\"inputs\":[[1,null,2,3,4,5,null,null,6,7,null,8,null,9,10,null,null,11,null,12,null,13,null,null,14]],\"expected\":7}]}";
}

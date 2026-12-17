package com.shinnlove.springall.algorithm.leetcode.graph_07.traversal;
import java.util.Map;
import java.util.HashMap;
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
 * LeetCode 133 · 克隆图 / Clone Graph · Medium
 * 配套笔记  ../LT_0133_图与网格搜索_克隆图.md
 * 用原节点到新节点映射防止重复克隆及处理环。
 * 手算样例 1（参数列表 → 参考结果）  [[[2,4],[1,3],[2,4],[1,3]]] → [[2,4],[1,3],[2,4],[1,3]]
 * 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
 * 07_图与网格搜索 / 01_DFS与BFS · 全局 #70
 * https://leetcode.cn/problems/clone-graph/
 * 哈希表 + DFS、广度优先搜索
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0133.Clone%20Graph/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/clone-graph.md
 */
public class LT0133CloneGraph {
    /**
     * 解法 1 · 哈希表 + DFS
     * 以 dfs(node) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
     * 深拷贝连通无向图，节点值唯一， $n≤ 100$。只复制值不够，邻居指针必须指向新图中的对应节点，且图中有环，直接递归会转圈。 用哈希表记下「原节点 → 副本」。第一次访问时建好副本再递归邻居，再次遇到同一节点则直接返回已有副本，环被截断。 我们用一个哈希表 $g$ 记录原图中的每个节点和它的拷贝节点之间的对应关系，然后进行深度优先搜索。 我们定义函数 $dfs(node)$，它的功能是返回 $node$ 节点的拷贝节点。 $dfs(node)$ 的过程如下： - 如果 $node$ 是 $null$，那么 $dfs(node)$ 的返回值是 $null$。 - 如果 $node$ 在 $g$ 中，那么 $dfs(node)$ 的返回值是 $g[node]$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是节点的数量。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0133.Clone%20Graph/README.md
     */
    public static class Method1 {
        public static class Solution {
            private Map<Node, Node> g = new HashMap<>();

            public Node cloneGraph(Node node) {
                // 深拷贝连通无向图，节点值唯一， n\le 100。只复制值不够，邻居指针必须指向新图中的对应节点，且图中有环，直接递归会转圈。 用哈希表记下「原节点 → 副本」。第一次访问时建好副本再递归邻居，再次遇到同一节点则直接返回已有副本，环被截断。
                return dfs(node);
            }

            private Node dfs(Node node) {
                if (node == null) {
                    return null;
                }
                Node cloned = g.get(node);
                if (cloned == null) {
                    cloned = new Node(node.val);
                    g.put(node, cloned);
                    for (Node nxt : node.neighbors) {
                        cloned.neighbors.add(dfs(nxt));
                    }
                }
                return cloned;
            }
        }
    }

    /**
     * 解法 2 · 广度优先搜索
     * The graph can have cycles, so while cloning we must avoid creating duplicate nodes or looping forever. Using Breadth First Search (BFS), we explore the graph level by level and keep a map from original nodes to their clones. - When a node is first seen, create its clone and store it in the map. - For every neighbor, ensure its clone exists, then connect the cloned nodes. - The map guarantees each node is cloned only once.
     * 时间: O(V + E) 空间: O(V)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/clone-graph.md
     */
    public static class Method2 {
        /*
        Definition for a Node.
        public static class Node {
            public int val;
            public List<Node> neighbors;
            public Node() {
                val = 0;
                neighbors = new ArrayList<Node>();
            }
            public Node(int _val) {
                val = _val;
                neighbors = new ArrayList<Node>();
            }
            public Node(int _val, ArrayList<Node> _neighbors) {
                val = _val;
                neighbors = _neighbors;
            }
        }
        */

        public static class Solution {
            public Node cloneGraph(Node node) {
                if (node == null) return null;
                Map<Node, Node> oldToNew = new HashMap<>();
                Queue<Node> q = new LinkedList<>();
                oldToNew.put(node, new Node(node.val));
                q.add(node);

                while (!q.isEmpty()) {
                    Node cur = q.poll();
                    for (Node nei : cur.neighbors) {
                        if (!oldToNew.containsKey(nei)) {
                            oldToNew.put(nei, new Node(nei.val));
                            q.add(nei);
                        }
                        oldToNew.get(cur).neighbors.add(oldToNew.get(nei));
                    }
                }
                return oldToNew.get(node);
            }
        }
    }


    /**
     * 解法 3 · 哈希表
     * 遍历每个顶点、每条边常数次，含构图 O(V+E) 时间与 O(V+E) 空间；复制邻居列表与输出也在此界内。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0101_0200/s0133_clone_graph/Solution.java
     */
    public static class Method3 {
        public static class Solution {
            public Node cloneGraph(Node node) {
                return cloneGraph(node, new HashMap<>());
            }

            private Node cloneGraph(Node node, Map<Node, Node> processedNodes) {
                if (node == null) {
                    return null;
                } else if (processedNodes.get(node) != null) {
                    return processedNodes.get(node);
                }
                Node newNode = new Node();
                processedNodes.put(node, newNode);
                newNode.val = node.val;
                newNode.neighbors = new ArrayList<>();
                for (Node neighbor : node.neighbors) {
                    Node clonedNeighbor = cloneGraph(neighbor, processedNodes);
                    if (clonedNeighbor != null) {
                        newNode.neighbors.add(clonedNeighbor);
                    }
                }
                return newNode;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(133, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":133,\"name\":\"cloneGraph\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[[2,4],[1,3],[2,4],[1,3]]],\"expected\":[[2,4],[1,3],[2,4],[1,3]]},{\"inputs\":[[[]]],\"expected\":[[]]},{\"inputs\":[[]],\"expected\":[]}]}";
}

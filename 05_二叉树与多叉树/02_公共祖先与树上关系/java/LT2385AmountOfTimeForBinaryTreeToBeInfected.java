package com.shinnlove.springall.algorithm.leetcode.tree_05.ancestor;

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
 * LeetCode 2385 · 感染二叉树需要的总时间 / Amount of Time for Binary Tree to Be Infected · Medium
 * 配套笔记  ../LT_2385_二叉树与多叉树_感染二叉树需要的总时间.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,5,3,null,4,10,6,9,2],3] → 4
 * 自测  画一棵退化为链的树，检查目标是否可以是起点自身，以及需要区分值相同的节点还是节点对象。
 * 05_二叉树与多叉树 / 02_公共祖先与树上关系 · 全局 #729
 * https://leetcode.cn/problems/amount-of-time-for-binary-tree-to-be-infected/
 * 两次 DFS、显式栈、BFS、哈希计数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2385.Amount%20of%20Time%20for%20Binary%20Tree%20to%20Be%20Infected/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2385.%20Amount%20of%20Time%20for%20Binary%20Tree%20to%20Be%20Infected
 */
public class LT2385AmountOfTimeForBinaryTreeToBeInfected {
    /**
     * 解法 1 · 两次 DFS
     * 感染沿树边向父子扩散，时间为从 $start$ 出发的最远距离。树至多 $10^5$ 结点，需要显式父边。 第一次 DFS 建成无向邻接表，第二次从 $start$ 再 DFS 取最深深度。两次均为线性。 我们先通过一次 $DFS$ 建图，得到一个邻接表 $g$，其中 $g[node]$ 表示与节点 $node$ 相连的所有节点。 然后，我们以 $start$ 作为起点，通过 $DFS$ 搜索整棵树，找到最远距离，即为答案。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2385.Amount%20of%20Time%20for%20Binary%20Tree%20to%20Be%20Infected/README.md
     */
    public static class Method1 {
        public static class Solution {
            private Map<Integer, List<Integer>> g = new HashMap<>();

            public int amountOfTime(TreeNode root, int start) {
                // 感染沿树边向父子扩散，时间为从 start 出发的最远距离。树至多 10^5 结点，需要显式父边。 第一次 DFS 建成无向邻接表，第二次从 start 再 DFS 取最深深度。两次均为线性。
                dfs(root, null);
                return dfs2(start, -1);
            }

            private void dfs(TreeNode node, TreeNode fa) {
                // 1. 处理 node 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (node == null) {
                    return;
                }
                if (fa != null) {
                    g.computeIfAbsent(node.val, k -> new ArrayList<>()).add(fa.val);
                    g.computeIfAbsent(fa.val, k -> new ArrayList<>()).add(node.val);
                }
                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(node.left, node);
                dfs(node.right, node);
            }

            private int dfs2(int node, int fa) {
                int ans = 0;
                for (int nxt : g.getOrDefault(node, Arrays.asList())) {
                    if (nxt != fa) {
                        // 3. ans 是滚动维护的历史最大值。新候选 1 + dfs2(nxt, node) 不能改进时保留原值。
                        ans = Math.max(ans, 1 + dfs2(nxt, node));
                    }
                }
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 显式栈
     * 感染沿父子边扩散，整棵树被感染的时间等于从 $start$ 出发的最远距离。先沿树记下这些边，再从起点求深度，在较短的树上是对的。 结点个数可达 $10^5$。左链使两次遍历都按结点个数递归，调用栈会溢出。 两次遍历都只依赖当前结点和父结点，而一个结点的深度等于其余邻接点深度的最大值再加一。这些量可以放在显式栈旁边，不必占用返回帧。 第一趟栈把每条父子边写入无向邻接表，结点值互不相同，直接作为键。第二趟栈进入结点后压入邻接点，退出时用邻接点的深度更新当前深度。 $start$ 上记下的深度就是答案。 我们用显式栈先序遍历二叉树。遇到一条父子边，就把两端的结点值互相加入邻接表 $g$。结点值互不相同，可以直接作为图的键。 再从 $start$ 做一次显式栈上的后序遍历。进入结点时压入退出标记以及除父结点以外的邻接点；退出时，当前深度取这些邻接点深度的最大值再加一。 $start$ 的深度即为答案。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2385.Amount%20of%20Time%20for%20Binary%20Tree%20to%20Be%20Infected/README.md
     */
    public static class Method2 {
        public static class Solution {
            private static class Frame {
                TreeNode node;
                TreeNode fa;

                Frame(TreeNode node, TreeNode fa) {
                    this.node = node;
                    this.fa = fa;
                }
            }

            public int amountOfTime(TreeNode root, int start) {
                // 感染沿父子边扩散，整棵树被感染的时间等于从 start 出发的最远距离。先沿树记下这些边，再从起点求深度，在较短的树上是对的。 结点个数可达 10^5。左链使两次遍历都按结点个数递归，调用栈会溢出。 两次遍历都只依赖当前结点和父结点，而一个结点的深度等于其余邻接点深度的最大值再加一。这些量可以放在显式栈旁边，不必占用返回帧。 第一趟栈把每条父子边写入无向邻接表，结点值互不相同，直接作为键。第二趟栈进入结点后压入邻接点，退出时用邻接点的深度更新当前深度。 start 上记下的深度就是答案。
                Map<Integer, List<Integer>> g = new HashMap<>();
                Deque<Frame> stk = new ArrayDeque<>();
                if (root != null) {
                    stk.push(new Frame(root, null));
                }
                while (!stk.isEmpty()) {
                    Frame cur = stk.pop();
                    // 1. 样例 1 中，观察本行执行后 node 的变化（节选）  树节点(1) → 树节点(5) → 树节点(4) → 树节点(9)。
                    TreeNode node = cur.node;
                    TreeNode fa = cur.fa;
                    if (fa != null) {
                        g.computeIfAbsent(node.val, k -> new ArrayList<>()).add(fa.val);
                        g.computeIfAbsent(fa.val, k -> new ArrayList<>()).add(node.val);
                    }
                    if (node.right != null) {
                        stk.push(new Frame(node.right, node));
                    }
                    if (node.left != null) {
                        stk.push(new Frame(node.left, node));
                    }
                }
                Map<Integer, Integer> dist = new HashMap<>();
                Deque<int[]> walk = new ArrayDeque<>();
                walk.push(new int[] {start, -1, 0});
                while (!walk.isEmpty()) {
                    int[] cur = walk.pop();
                    int node = cur[0], fa = cur[1], state = cur[2];
                    List<Integer> nxts = g.getOrDefault(node, Arrays.asList());
                    if (state == 0) {
                        walk.push(new int[] {node, fa, 1});
                        for (int i = nxts.size() - 1; i >= 0; --i) {
                            int nxt = nxts.get(i);
                            if (nxt != fa) {
                                walk.push(new int[] {nxt, node, 0});
                            }
                        }
                    } else {
                        int best = 0;
                        for (int nxt : nxts) {
                            if (nxt != fa) {
                                // 2. best 是滚动维护的历史最大值。新候选 1 + dist.get(nxt) 不能改进时保留原值。
                                best = Math.max(best, 1 + dist.get(nxt));
                            }
                        }
                        dist.put(node, best);
                    }
                }
                return dist.get(start);
            }
        }
    }

    /**
     * 解法 3 · BFS、哈希计数
     * 时间 O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2385.%20Amount%20of%20Time%20for%20Binary%20Tree%20to%20Be%20Infected
     */
    public static class Method3 {
        public static class Solution {
          public int amountOfTime(TreeNode root, int start) {
            int ans = -1;
            Map<Integer, List<Integer>> graph = getGraph(root);
            Queue<Integer> q = new ArrayDeque<>(List.of(start));
            Set<Integer> seen = new HashSet<>(Arrays.asList(start));

            for (; !q.isEmpty(); ++ans) {
              // 1. 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
              for (int sz = q.size(); sz > 0; --sz) {
                final int u = q.poll();
                if (!graph.containsKey(u))
                  continue;
                for (final int v : graph.get(u)) {
                  if (seen.contains(v))
                    continue;
                  q.offer(v);
                  seen.add(v);
                }
              }
            }

            return ans;
          }

          private Map<Integer, List<Integer>> getGraph(TreeNode root) {
            Map<Integer, List<Integer>> graph = new HashMap<>();
            // (node, parent)
            Queue<Pair<TreeNode, Integer>> q = new ArrayDeque<>(List.of(new Pair<>(root, -1)));

            while (!q.isEmpty()) {
              Pair<TreeNode, Integer> pair = q.poll();
              // 2. 样例 1 中，观察本行执行后 node 的变化（节选）  树节点(1) → 树节点(5) → 树节点(3) → 树节点(4)。
              TreeNode node = pair.getKey();
              final int parent = pair.getValue();
              if (parent != -1) {
                graph.putIfAbsent(parent, new ArrayList<>());
                graph.putIfAbsent(node.val, new ArrayList<>());
                graph.get(parent).add(node.val);
                graph.get(node.val).add(parent);
              }
              if (node.left != null)
                q.add(new Pair<>(node.left, node.val));
              if (node.right != null)
                q.add(new Pair<>(node.right, node.val));
            }

            return graph;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2385, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2385,\"name\":\"amountOfTime\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,5,3,null,4,10,6,9,2],3],\"expected\":4},{\"inputs\":[[1],1],\"expected\":0}]}";
}

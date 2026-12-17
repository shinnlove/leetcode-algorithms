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
 * LeetCode 2096 · 从二叉树一个节点到另一个节点每一步的方向 / Step-By-Step Directions From a Binary Tree Node to Another · Medium
 * 配套笔记  ../LT_2096_二叉树与多叉树_从二叉树一个节点到另一个节点每一步的方向.md
 * 手算样例 1（参数列表 → 参考结果）  [[5,1,2,3,null,6,4],3,6] → "UURL"
 * 自测  画一棵退化为链的树，检查目标是否可以是起点自身，以及需要区分值相同的节点还是节点对象。
 * 05_二叉树与多叉树 / 02_公共祖先与树上关系 · 全局 #831
 * https://leetcode.cn/problems/step-by-step-directions-from-a-binary-tree-node-to-another/
 * 最近公共祖先 + DFS、最近公共祖先 + DFS（优化）、显式栈求最近公共祖先
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2096.Step-By-Step%20Directions%20From%20a%20Binary%20Tree%20Node%20to%20Another/README.md
 */
public class LT2096StepByStepDirectionsFromABinaryTreeNodeToAnother {
    /**
     * 解法 1 · 最近公共祖先 + DFS
     * 从起点到终点的路径必经过 LCA。向上一律走 `U`，再沿 LCA 到终点的左右孩子走 `L`/`R`。 $n ≤ 10^5$，三次遍历可接受。 先求 LCA，再两次 DFS 记录从 LCA 到两端的方向串，把去程改成等长的 `U` 后拼接。 我们可以先找到节点 $startValue$ 和 $destValue$ 的最近公共祖先，记为 $node$，然后分别从 $node$ 出发，找到 $startValue$ 和 $destValue$ 的路径。那么从 $startValue$ 到 $node$ 的路径就是 $U$ 的个数，从 $node$ 到 $destValue$ 的路径就是 $path$ 的路径，最后将这两个路径拼接起来即可。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2096.Step-By-Step%20Directions%20From%20a%20Binary%20Tree%20Node%20to%20Another/README.md
     */
    public static class Method1 {
        public static class Solution {
            public String getDirections(TreeNode root, int startValue, int destValue) {
                // 从起点到终点的路径必经过 LCA。向上一律走 U，再沿 LCA 到终点的左右孩子走 L/R。 n \le 10^5，三次遍历可接受。 先求 LCA，再两次 DFS 记录从 LCA 到两端的方向串，把去程改成等长的 U 后拼接。
                TreeNode node = lca(root, startValue, destValue);
                StringBuilder pathToStart = new StringBuilder();
                StringBuilder pathToDest = new StringBuilder();
                dfs(node, startValue, pathToStart);
                dfs(node, destValue, pathToDest);
                return String.join("", Collections.nCopies(pathToStart.length(), "U")) + pathToDest.toString();
            }

            private TreeNode lca(TreeNode node, int p, int q) {
                // 1. 处理 node 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (node == null || node.val == p || node.val == q) {
                    return node;
                }
                // 2. 样例 1 中，观察本行执行后 left 的变化（节选）  树节点(3) → 树节点(3) → 树节点(6) → null。
                TreeNode left = lca(node.left, p, q);
                TreeNode right = lca(node.right, p, q);
                if (left != null && right != null) {
                    return node;
                }
                return left != null ? left : right;
            }

            private boolean dfs(TreeNode node, int x, StringBuilder path) {
                if (node == null) {
                    return false;
                }
                if (node.val == x) {
                    return true;
                }
                path.append('L');
                // 3. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                if (dfs(node.left, x, path)) {
                    return true;
                }
                path.setCharAt(path.length() - 1, 'R');
                // 4. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                if (dfs(node.right, x, path)) {
                    return true;
                }
                path.deleteCharAt(path.length() - 1);
                return false;
            }
        }
    }

    /**
     * 解法 2 · 最近公共祖先 + DFS（优化）
     * 方法一先找 LCA 再走两遍。从根到两端的路径共享一段前缀，去掉该前缀后剩余即「回到 LCA 再下去」。少一次 LCA 专用搜索。 两次 DFS 得到方向串，对齐公共前缀长度 $i$，答案为 $(|start|-i)$ 个 `U` 加终点后缀。 我们可以从 $root$ 出发，找到 $startValue$ 和 $destValue$ 的路径，记为 $pathToStart$ 和 $pathToDest$，然后去除 $pathToStart$ 和 $pathToDest$ 的最长公共前缀，此时 $pathToStart$ 的路径长度就是答案中 $U$ 的个数，而 $pathToDest$ 的路径就是答案中的路径，我们只需要将这两个路径拼接起来即可。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2096.Step-By-Step%20Directions%20From%20a%20Binary%20Tree%20Node%20to%20Another/README.md
     */
    public static class Method2 {
        public static class Solution {
            public String getDirections(TreeNode root, int startValue, int destValue) {
                // 方法一先找 LCA 再走两遍。从根到两端的路径共享一段前缀，去掉该前缀后剩余即「回到 LCA 再下去」。少一次 LCA 专用搜索。 两次 DFS 得到方向串，对齐公共前缀长度 i，答案为 (|start|-i) 个 U 加终点后缀。
                StringBuilder pathToStart = new StringBuilder();
                StringBuilder pathToDest = new StringBuilder();
                dfs(root, startValue, pathToStart);
                dfs(root, destValue, pathToDest);
                int i = 0;
                while (i < pathToStart.length() && i < pathToDest.length()
                    && pathToStart.charAt(i) == pathToDest.charAt(i)) {
                    ++i;
                }
                return String.join("", Collections.nCopies(pathToStart.length() - i, "U")) + pathToDest.substring(i);
            }

            private boolean dfs(TreeNode node, int x, StringBuilder path) {
                // 1. 处理 node 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (node == null) {
                    return false;
                }
                if (node.val == x) {
                    return true;
                }
                path.append('L');
                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                if (dfs(node.left, x, path)) {
                    return true;
                }
                path.setCharAt(path.length() - 1, 'R');
                // 3. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                if (dfs(node.right, x, path)) {
                    return true;
                }
                path.deleteCharAt(path.length() - 1);
                return false;
            }
        }
    }

    /**
     * 解法 3 · 显式栈求最近公共祖先
     * 从起点到终点的最短路径一定经过二者的最近公共祖先。祖先之上的每一步都是 `U`，从祖先到终点再按左右孩子记 `L` 或 `R`。 $n$ 可以到 $10^5$，三次线性遍历都在时限内。 求祖先和记录方向都先走进左孩子。一条左链的长度可以到 $n$，递归会在方向串写完之前溢出。 最近公共祖先要等左右子树都返回后才能决定：两边都找到目标时当前结点就是祖先，否则把非空的一侧传上去。显式栈用状态把“先展开左右孩子”和“孩子都已返回”分开，弹出完成标记时再做这个选择。方向搜索同样先压入回退标记，再压左孩子；左子树失败后把路径末尾改成 `R` 并搜索右孩子，找到目标就停。 起点到祖先的方向串长度就是 `U` 的个数，拼上祖先到终点的方向串。 我们用显式栈找到节点 $startValue$ 和 $destValue$ 的最近公共祖先，记为 $node$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2096.Step-By-Step%20Directions%20From%20a%20Binary%20Tree%20Node%20to%20Another/README.md
     */
    public static class Method3 {
        public static class Solution {
            private static class Frame {
                TreeNode node;
                int state;

                Frame(TreeNode node, int state) {
                    this.node = node;
                    this.state = state;
                }
            }

            public String getDirections(TreeNode root, int startValue, int destValue) {
                // 从起点到终点的最短路径一定经过二者的最近公共祖先。祖先之上的每一步都是 U，从祖先到终点再按左右孩子记 L 或 R。 n 可以到 10^5，三次线性遍历都在时限内。 求祖先和记录方向都先走进左孩子。一条左链的长度可以到 n，递归会在方向串写完之前溢出。 最近公共祖先要等左右子树都返回后才能决定：两边都找到目标时当前结点就是祖先，否则把非空的一侧传上去。显式栈用状态把“先展开左右孩子”和“孩子都已返回”分开，弹出完成标记时再做这个选择。方向搜索同样先压入回退标记，再压左孩子；左子树失败后把路径末尾改成 R 并搜索右孩子，找到目标就停。 起点到祖先的方向串长度就是 U 的个数，拼上祖先到终点的方向串。
                TreeNode node = lca(root, startValue, destValue);
                StringBuilder pathToStart = new StringBuilder();
                StringBuilder pathToDest = new StringBuilder();
                dfs(node, startValue, pathToStart);
                dfs(node, destValue, pathToDest);
                return String.join("", Collections.nCopies(pathToStart.length(), "U")) + pathToDest.toString();
            }

            private TreeNode lca(TreeNode root, int p, int q) {
                Map<TreeNode, TreeNode> ret = new IdentityHashMap<>();
                Deque<Frame> stk = new ArrayDeque<>();
                stk.push(new Frame(root, 0));
                while (!stk.isEmpty()) {
                    Frame cur = stk.pop();
                    // 1. 样例 1 中，观察本行执行后 node 的变化（节选）  树节点(5) → 树节点(1) → 树节点(3) → null。
                    TreeNode node = cur.node;
                    if (cur.state == 0) {
                        // 2. 处理 node 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                        if (node == null) {
                            continue;
                        }
                        if (node.val == p || node.val == q) {
                            ret.put(node, node);
                            continue;
                        }
                        stk.push(new Frame(node, 1));
                        stk.push(new Frame(node.right, 0));
                        stk.push(new Frame(node.left, 0));
                    } else {
                        TreeNode left = node.left == null ? null : ret.get(node.left);
                        TreeNode right = node.right == null ? null : ret.get(node.right);
                        if (left != null && right != null) {
                            ret.put(node, node);
                        } else {
                            ret.put(node, left != null ? left : right);
                        }
                    }
                }
                return ret.get(root);
            }

            private boolean dfs(TreeNode start, int x, StringBuilder path) {
                Deque<Frame> stk = new ArrayDeque<>();
                stk.push(new Frame(start, 0));
                while (!stk.isEmpty()) {
                    Frame cur = stk.pop();
                    TreeNode node = cur.node;
                    if (cur.state == 0) {
                        if (node == null) {
                            continue;
                        }
                        if (node.val == x) {
                            return true;
                        }
                        path.append('L');
                        stk.push(new Frame(node, 1));
                        stk.push(new Frame(node.left, 0));
                    } else if (cur.state == 1) {
                        path.setCharAt(path.length() - 1, 'R');
                        stk.push(new Frame(node, 2));
                        stk.push(new Frame(node.right, 0));
                    } else {
                        path.deleteCharAt(path.length() - 1);
                    }
                }
                return false;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(2096, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":2096,\"name\":\"getDirections\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[5,1,2,3,null,6,4],3,6],\"expected\":\"UURL\"},{\"inputs\":[[2,1],2,1],\"expected\":\"L\"}]}";
}

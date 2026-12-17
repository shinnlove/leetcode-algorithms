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
 * LeetCode 968 · 监控二叉树 / Binary Tree Cameras · Hard
 * 配套笔记  ../LT_0968_二叉树与多叉树_监控二叉树.md
 * 摄像头覆盖用后序状态区分未覆盖、有摄像头、已覆盖。
 * 手算样例 1（参数列表 → 参考结果）  [[0,0,null,0,0]] → 1
 * 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
 * 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #396
 * https://leetcode.cn/problems/binary-tree-cameras/
 * 动态规划（树形 DP）、显式栈上的树形 DP
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0968.Binary%20Tree%20Cameras/README.md
 */
public class LT0968BinaryTreeCameras {
    /**
     * 解法 1 · 动态规划（树形 DP）
     * 摄像头覆盖自身、父与子，求最少个数。每个结点的最优依赖于子树状态，需区分“本结点有摄像头 / 被子覆盖 / 未被覆盖”。树形 DP 自底向上返回三种最小值，根不能处于未被覆盖状态。 对于每个节点，我们定义三种状态： - `a`：当前节点有摄像头 - `b`：当前节点无摄像头，但被子节点监控 - `c`：当前节点无摄像头，也没被子节点监控 接下来，我们设计一个函数 $dfs(root)$，它将返回一个长度为 3 的数组，表示以 $root$ 为根的子树中，三种状态下的最小摄像头数量。那么答案就是 $min(dfs(root)[0], dfs(root)[1])$。 函数 $dfs(root)$ 的计算过程如下： 如果 $root$ 为空，则返回 $[inf, 0, 0]$，其中 $inf$ 表示一个很大的数，它用于表示不可能的情况。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0968.Binary%20Tree%20Cameras/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int minCameraCover(TreeNode root) {
                // 摄像头覆盖自身、父与子，求最少个数。每个结点的最优依赖于子树状态，需区分“本结点有摄像头 / 被子覆盖 / 未被覆盖”。树形 DP 自底向上返回三种最小值，根不能处于未被覆盖状态。
                int[] ans = dfs(root);
                return Math.min(ans[0], ans[1]);
            }

            private int[] dfs(TreeNode root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return new int[] {1 << 29, 0, 0};
                }
                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                int[] l = dfs(root.left);
                int[] r = dfs(root.right);
                int a = 1 + Math.min(Math.min(l[0], l[1]), l[2]) + Math.min(Math.min(r[0], r[1]), r[2]);
                int b = Math.min(Math.min(l[0] + r[1], l[1] + r[0]), l[0] + r[0]);
                int c = l[1] + r[1];
                return new int[] {a, b, c};
            }
        }
    }

    /**
     * 解法 2 · 显式栈上的树形 DP
     * 摄像头覆盖自身、父结点与子结点，最少个数取决于每个结点怎么放置。自底向上区分三种状态：本结点有摄像头、被子结点覆盖、未被覆盖。在较短的树上，递归返回这三种最小值，根不能停在未被覆盖的状态。 结点个数可达 $1000$。左链使这次后序遍历按结点个数递归，调用栈会溢出。 每个结点的三种状态只由左右子树的三种状态决定，所以必须先处理孩子，再处理父亲。 因此用显式栈做后序遍历。进入结点时压入退出标记和左右孩子，退出时按原来的三个式子写入该结点的状态。根的答案取前两个状态的较小值。 对于每个节点，我们定义三种状态： - `a`：当前节点有摄像头 - `b`：当前节点无摄像头，但被子节点监控 - `c`：当前节点无摄像头，也没被子节点监控 空结点对应 $(inf, 0, 0)$，其中 $inf$ 是一个很大的数，表示不可能的情况。 我们用显式栈对二叉树做后序遍历。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0968.Binary%20Tree%20Cameras/README.md
     */
    public static class Method2 {
        public static class Solution {
            private static final int INF = 1 << 29;

            private static class Frame {
                TreeNode node;
                int state;

                Frame(TreeNode node, int state) {
                    this.node = node;
                    this.state = state;
                }
            }

            public int minCameraCover(TreeNode root) {
                // 摄像头覆盖自身、父结点与子结点，最少个数取决于每个结点怎么放置。自底向上区分三种状态：本结点有摄像头、被子结点覆盖、未被覆盖。在较短的树上，递归返回这三种最小值，根不能停在未被覆盖的状态。 结点个数可达 1000。左链使这次后序遍历按结点个数递归，调用栈会溢出。 每个结点的三种状态只由左右子树的三种状态决定，所以必须先处理孩子，再处理父亲。 因此用显式栈做后序遍历。进入结点时压入退出标记和左右孩子，退出时按原来的三个式子写入该结点的状态。根的答案取前两个状态的较小值。
                if (root == null) {
                    return 0;
                }
                Map<TreeNode, int[]> sub = new IdentityHashMap<>();
                Deque<Frame> stk = new ArrayDeque<>();
                stk.push(new Frame(root, 0));
                while (!stk.isEmpty()) {
                    Frame cur = stk.pop();
                    TreeNode node = cur.node;
                    if (cur.state == 0) {
                        stk.push(new Frame(node, 1));
                        if (node.right != null) {
                            stk.push(new Frame(node.right, 0));
                        }
                        if (node.left != null) {
                            stk.push(new Frame(node.left, 0));
                        }
                        continue;
                    }
                    int[] l = node.left == null ? new int[] {INF, 0, 0} : sub.get(node.left);
                    int[] r = node.right == null ? new int[] {INF, 0, 0} : sub.get(node.right);
                    int a = 1 + Math.min(Math.min(l[0], l[1]), l[2]) + Math.min(Math.min(r[0], r[1]), r[2]);
                    int b = Math.min(Math.min(l[0] + r[1], l[1] + r[0]), l[0] + r[0]);
                    int c = l[1] + r[1];
                    sub.put(node, new int[] {a, b, c});
                }
                int[] ans = sub.get(root);
                return Math.min(ans[0], ans[1]);
            }
        }
    }


    /**
     * 解法 3 · 状态递推
     * 树有 n 个节点。遍历、建父映射或逐层处理的时间 O(n)，显式存储或递归栈保守上界 O(n)；只沿祖先链维护状态时为 O(h)。
     * 参考 https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0901_1000/s0968_binary_tree_cameras/Solution.java
     */
    public static class Method3 {
        /*
         * Definition for a binary tree node.
         * public class TreeNode {
         *     int val;
         *     TreeNode left;
         *     TreeNode right;
         *     TreeNode() {}
         *     TreeNode(int val) { this.val = val; }
         *     TreeNode(int val, TreeNode left, TreeNode right) {
         *         this.val = val;
         *         this.left = left;
         *         this.right = right;
         *     }
         * }
         */
        public static class Solution {
            private int cameras;

            public int minCameraCover(TreeNode root) {
                cameras = 0;
                if (minCameras(root) == -1) {
                    // root needs a camera
                    cameras++;
                }
                return cameras;
            }

            //  States =>
            // -1 : Node needs a camera
            //  0 : Node has a camera placed
            //  1 : Node is covered somehow
            private int minCameras(TreeNode root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return 1;
                }
                // 2. 样例 1 中，观察本行执行后 leftChildState 的变化（节选）  1 → -1 → 1 → 0。
                int leftChildState = minCameras(root.left);
                int rightChildState = minCameras(root.right);
                // One of the two or both children need a camera
                if (leftChildState == -1 || rightChildState == -1) {
                    // installed
                    cameras++;
                    return 0;
                }
                // One of the two or both children have a camera placed
                if (leftChildState == 0 || rightChildState == 0) {
                    // gets covered by the children
                    return 1;
                }
                // needs a camera
                return -1;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(968, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":968,\"name\":\"minCameraCover\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[0,0,null,0,0]],\"expected\":1},{\"inputs\":[[0,0,null,0,null,0,null,null,0]],\"expected\":2}]}";
}

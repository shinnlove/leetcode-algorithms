package com.shinnlove.springall.algorithm.leetcode.tree_05.traversal;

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
 * LeetCode 116 · 填充每个节点的下一个右侧节点指针 / Populating Next Right Pointers in Each Node · Medium
 * 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #301
 * https://leetcode.cn/problems/populating-next-right-pointers-in-each-node/
 * BFS、DFS、递归
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0116.Populating%20Next%20Right%20Pointers%20in%20Each%20Node/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/116.%20Populating%20Next%20Right%20Pointers%20in%20Each%20Node
 */
public class LT0116PopulatingNextRightPointersInEachNode {
    /**
     * 解法 1 · BFS
     * 完美二叉树的每一层都是满的，层序时把同一层相邻节点用 $next$ 串起来即可。 $n < 2^{12}$，队列空间与一层宽度同阶。进阶要求常数额外空间，方法一先给出正确的层序连法。 使用队列进行层序遍历，每次遍历一层时，将当前层的节点按顺序连接起来。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0116.Populating%20Next%20Right%20Pointers%20in%20Each%20Node/README.md
     */
    public static class Method1 {
        public static class Solution {
            public Node connect(Node root) {
                // 完美二叉树的每一层都是满的，层序时把同一层相邻节点用 next 串起来即可。 n < 2^{12}，队列空间与一层宽度同阶。进阶要求常数额外空间，方法一先给出正确的层序连法。
                if (root == null) {
                    return root;
                }
                Deque<Node> q = new ArrayDeque<>();
                q.offer(root);
                while (!q.isEmpty()) {
                    Node p = null;
                    // 固定本层节点数量，新入队的节点留到下一层处理。
                    for (int n = q.size(); n > 0; --n) {
                        // 从队首取出待扩展状态；新发现的状态从队尾加入。
                        Node node = q.poll();
                        if (p != null) {
                            p.next = node;
                        }
                        p = node;
                        if (node.left != null) {
                            q.offer(node.left);
                        }
                        if (node.right != null) {
                            q.offer(node.right);
                        }
                    }
                }
                return root;
            }
        }
    }

    /**
     * 解法 2 · DFS
     * 方法一要用队列保存整层。完美二叉树中，一个节点的左右孩子相邻，右孩子的下一个是兄弟的左孩子。父层的 $next$ 已经连好，可以当作遍历下一层的线索，递归把相邻指针接上，不再需要队列。 使用递归进行前序遍历，每次遍历到一个节点时，将其左右子节点按顺序连接起来。 具体地，我们设计一个函数 $dfs(left, right)$，表示将 $left$ 节点的 $next$ 指针指向 $right$ 节点。在函数中，我们首先判断 $left$ 和 $right$ 是否为空，若都不为空，则将 $left.next$ 指向 $right$，然后递归地调用 $dfs(left.left, left.right)$, $dfs(left.right, right.left)$, $dfs(right.left, right.right)$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0116.Populating%20Next%20Right%20Pointers%20in%20Each%20Node/README.md
     */
    public static class Method2 {
        public static class Solution {
            public Node connect(Node root) {
                // 方法一要用队列保存整层。完美二叉树中，一个节点的左右孩子相邻，右孩子的下一个是兄弟的左孩子。父层的 next 已经连好，可以当作遍历下一层的线索，递归把相邻指针接上，不再需要队列。
                if (root != null) {
                    dfs(root.left, root.right);
                }
                return root;
            }

            private void dfs(Node left, Node right) {
                if (left == null || right == null) {
                    return;
                }
                left.next = right;
                dfs(left.left, left.right);
                dfs(left.right, right.left);
                dfs(right.left, right.right);
            }
        }
    }

    /**
     * 解法 3 · 递归
     * 完整实现位于本题的 Java 文件。返回处 `return root` 给出了这一版最终取值的位置。
     * 时间 O(n)，空间 O(h)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/116.%20Populating%20Next%20Right%20Pointers%20in%20Each%20Node
     */
    public static class Method3 {
        public static class Solution {
          public Node connect(Node root) {
            Node node = root; // the node that is above the current needling

            while (node != null && node.left != null) {
              Node dummy = new Node(); // a dummy node before needling
              // Needle the children of the node.
              for (Node needle = dummy; node != null; node = node.next) {
                needle.next = node.left;
                needle = needle.next;
                needle.next = node.right;
                needle = needle.next;
              }
              node = dummy.next; // Move the node to the next level.
            }

            return root;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(116, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":116,\"name\":\"connect\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3,4,5,6,7]],\"expected\":{\"unparsed\":\"[1,#,2,3,#,4,5,6,7,#]\"}},{\"inputs\":[[]],\"expected\":[]}]}";
}

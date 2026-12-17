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
 * LeetCode 1650 · 二叉树的最近公共祖先 III / Lowest Common Ancestor of a Binary Tree III · Medium
 * 配套笔记  ../LT_1650_二叉树与多叉树_二叉树的最近公共祖先_III.md
 * 有 parent 后转为两条祖先链求交点。
 * 手算样例 1（参数列表 → 参考结果）  [[3,5,1,6,2,0,8,null,null,7,4],5,1] → 3
 * 自测  画一棵退化为链的树，检查目标是否可以是起点自身，以及需要区分值相同的节点还是节点对象。
 * 05_二叉树与多叉树 / 02_公共祖先与树上关系 · 全局 #333
 * https://leetcode.cn/problems/lowest-common-ancestor-of-a-binary-tree-iii/
 * 哈希表、双指针、Iteration - I
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1650.Lowest%20Common%20Ancestor%20of%20a%20Binary%20Tree%20III/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/lowest-common-ancestor-of-a-binary-tree-iii.md
 */
public class LT1650LowestCommonAncestorOfABinaryTreeIII {
    /**
     * 解法 1 · 哈希表
     * 结点带有父指针，不必从根向下搜索。从 $p$ 走到根的链上所有点都是 $p$ 的祖先，再从 $q$ 上走，第一个落在该集合中的点即 LCA。 哈希表 $vis$ 记录 $p$ 到根的路径，随后沿 $q$ 的父链查找。空间与深度同阶。 我们用一个哈希表 $vis$ 记录从节点 $p$ 开始到根节点的路径上的所有节点，接下来从节点 $q$ 开始往根节点方向遍历，如果遇到一个节点存在于哈希表 $vis$ 中，那么该节点就是 $p$ 和 $q$ 的最近公共祖先节点，直接返回即可。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1650.Lowest%20Common%20Ancestor%20of%20a%20Binary%20Tree%20III/README.md
     */
    public static class Method1 {
        public static class Solution {
            public Node lowestCommonAncestor(Node p, Node q) {
                // 结点带有父指针，不必从根向下搜索。从 p 走到根的链上所有点都是 p 的祖先，再从 q 上走，第一个落在该集合中的点即 LCA。 哈希表 vis 记录 p 到根的路径，随后沿 q 的父链查找。空间与深度同阶。
                Set<Node> vis = new HashSet<>();
                for (Node node = p; node != null; node = node.parent) {
                    vis.add(node);
                }
                for (Node node = q;; node = node.parent) {
                    if (!vis.add(node)) {
                        return node;
                    }
                }
            }
        }
    }

    /**
     * 解法 2 · 双指针
     * 方法一额外存整条链。两指针分别从 $p,q$ 向上，走尽则跳到对方起点，相遇点就是 LCA，与链表相交同一思路，空间 $O(1)$。 我们可以用两个指针 $a$ 和 $b$ 分别指向节点 $p$ 和 $q$，然后分别往根节点方向遍历，当 $a$ 和 $b$ 相遇时，就是 $p$ 和 $q$ 的最近公共祖先节点。否则，如果指针 $a$ 遍历到了根节点，那么我们就让它指向节点 $q$，指针 $b$ 同理。这样，当两个指针相遇时，就是 $p$ 和 $q$ 的最近公共祖先节点。
     * 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是二叉树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1650.Lowest%20Common%20Ancestor%20of%20a%20Binary%20Tree%20III/README.md
     */
    public static class Method2 {
        public static class Solution {
            public Node lowestCommonAncestor(Node p, Node q) {
                // 方法一额外存整条链。两指针分别从 p,q 向上，走尽则跳到对方起点，相遇点就是 LCA，与链表相交同一思路，空间 O(1)。
                Node a = p, b = q;
                while (a != b) {
                    a = a.parent == null ? q : a.parent;
                    b = b.parent == null ? p : b.parent;
                }
                return a;
            }
        }
    }

    /**
     * 解法 3 · 迭代推进 - I
     * If we know the depth of both nodes, we can align them first. We move the deeper node upward until both nodes are at the same depth. Then we move both nodes upward in lockstep until they meet. The meeting point is the LCA. This avoids using extra space for a hash set.
     * 时间: O(n) 空间: O(1)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/lowest-common-ancestor-of-a-binary-tree-iii.md
     */
    public static class Method3 {
        /*
        // Definition for a Node.
        public static class Node {
            public int val;
            public Node left;
            public Node right;
            public Node parent;
        };
        */

        public static class Solution {
            public Node lowestCommonAncestor(Node p, Node q) {
                int h1 = height(p), h2 = height(q);
                // 1. 边界自测  令 h2 恰好等于 h1，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (h2 < h1) {
                    Node tmp = p; p = q; q = tmp;
                    int th = h1; h1 = h2; h2 = th;
                }

                int diff = h2 - h1;
                while (diff-- > 0) {
                    q = q.parent;
                }

                while (p != q) {
                    p = p.parent;
                    q = q.parent;
                }
                return p;
            }

            private int height(Node node) {
                int h = 0;
                while (node != null) {
                    // 2. 样例 1 中，观察本行执行后 h 的变化（节选）  1 → 2 → 1 → 2。
                    h++;
                    node = node.parent;
                }
                return h;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(1650, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":1650,\"name\":\"lowestCommonAncestor\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,5,1,6,2,0,8,null,null,7,4],5,1],\"expected\":3},{\"inputs\":[[3,5,1,6,2,0,8,null,null,7,4],5,4],\"expected\":5},{\"inputs\":[[1,2],1,2],\"expected\":1}]}";
}

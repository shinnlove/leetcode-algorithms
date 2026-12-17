package com.shinnlove.springall.algorithm.leetcode.tree_05.paths;

import com.shinnlove.springall.algorithm.leetcode.support.*;
import java.math.*;
import java.text.*;
import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.*;
import java.util.regex.*;
import java.util.stream.*;

/**
 * LeetCode 104 · 二叉树的最大深度 / Maximum Depth of Binary Tree · Easy
 * 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #91
 * https://leetcode.cn/problems/maximum-depth-of-binary-tree/
 * 递归、逐层 BFS 计数、显式 DFS 栈携带路径深度
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0104.Maximum%20Depth%20of%20Binary%20Tree/README.md
 * 本版依据题面独立实现
 */
public class LT0104MaximumDepthOfBinaryTree {
    /**
     * 解法 1 · 递归
     * 树的深度是根到最远叶子的边数加一。层序统计层数可行， $n ≤ 10^4$ 时间足够。树本身按递归定义，当前树的深度等于左右子树深度的较大值再加一，空树深度为 $0$。为此对左右子树递归求深度后取最大即可。 递归遍历左右子树，求左右子树的最大深度，然后取最大值加 $1$ 即可。
     * 时间复杂度 O(n)。其中 n 是二叉树的节点数。每个节点在递归中只被遍历一次。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0104.Maximum%20Depth%20of%20Binary%20Tree/README.md
     */
    public static class Method1 {
        public static class Solution {
            public int maxDepth(TreeNode root) {
                if (root == null) {
                    return 0;
                }
                int l = maxDepth(root.left);
                int r = maxDepth(root.right);
                return 1 + Math.max(l, r);
            }
        }
    }

    /**
     * 解法 2 · 逐层 BFS 计数
     * 队列的当前长度确定一层的边界。处理完所有当前节点才把深度加一。
     * 时间 O(n)，辅助 O(w)，w 为最大层宽。
     * 本版依据题面独立实现
     */
    public static class Method2 {
        public static class Solution {
            public int maxDepth(TreeNode root){
                if(root==null)return 0;Deque<TreeNode> q=new ArrayDeque<>();q.add(root);int depth=0;
                while(!q.isEmpty()){depth++;for(int n=q.size();n>0;n--){TreeNode u=q.remove();if(u.left!=null)q.add(u.left);if(u.right!=null)q.add(u.right);}}
                return depth;
            }
        }
    }

    /**
     * 解法 3 · 显式 DFS 栈携带路径深度
     * 入栈时记录到根的节点数。遇到深度更大的节点就更新最大值，处理偏斜树时避开语言递归限制。
     * 时间 O(n)，辅助 O(h)，h 为树高。
     * 本版依据题面独立实现
     */
    public static class Method3 {
        public static class Solution {
            public int maxDepth(TreeNode root){
                record Visit(TreeNode node,int depth){}
                Deque<Visit> work=new ArrayDeque<>();if(root!=null)work.push(new Visit(root,1));int best=0;
                while(!work.isEmpty()){Visit a=work.pop();best=Math.max(best,a.depth());
                    if(a.node().left!=null)work.push(new Visit(a.node().left,a.depth()+1));
                    if(a.node().right!=null)work.push(new Visit(a.node().right,a.depth()+1));}
                return best;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(104, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":104,\"name\":\"maxDepth\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[3,9,20,null,null,15,7]],\"expected\":3},{\"inputs\":[[1,null,2]],\"expected\":2},{\"inputs\":[[]],\"expected\":0},{\"inputs\":[[1]],\"expected\":1},{\"inputs\":[[1,2,null,3]],\"expected\":3},{\"inputs\":[[1,2,3]],\"expected\":2}]}";
}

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
 * LeetCode 124 · 二叉树中的最大路径和 / Binary Tree Maximum Path Sum · Hard
 * 配套笔记  ../LT_0124_二叉树与多叉树_二叉树中的最大路径和.md
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3]] → 6
 * 自测  向父节点延伸的路径至多选择一条子链，经过当前节点的完整路径却可以同时取两侧。
 * 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #43
 * https://leetcode.cn/problems/binary-tree-maximum-path-sum/
 * 后序递归维护向下单臂与全局路径、显式后序栈与单臂贡献表、逐个选最高节点，分别计算两侧单臂
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0124.Binary%20Tree%20Maximum%20Path%20Sum/README.md
 * 本版依据题面独立实现
 */
public class LT0124BinaryTreeMaximumPathSum {
    /**
     * 解法 1 · 后序递归维护向下单臂与全局路径
     * 路径可以经过任意节点，不必过根，也可以在某节点「拐弯」同时走左右子树。枚举所有路径在 $n ≤ 3× 10^4$ 下不可行。 对每个节点，能向上贡献的只是「节点值加上左右中较大的一条非负链」；左右都接上的和只用于更新全局答案，不能再往上传。负贡献应丢弃，因此递归返回前对子树结果与 $0$ 取最大。 我们思考二叉树递归问题的经典套路： 1. 终止条件（何时终止递归） 2. 递归处理左右子树 3. 合并左右子树的计算结果 对于本题，我们设计一个函数 $dfs(root)$，它返回以 $root$ 为根节点的二叉树的最大路径和。 函数 $dfs(root)$ 的执行逻辑如下： 如果 $root$ 不存在，那么 $dfs(root)$ 返回 $0$； 否则，我们递归计算 $root$ 的左子树和右子树的最大路径和，分别记为 $left$ 和 $right$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0124.Binary%20Tree%20Maximum%20Path%20Sum/README.md
     */
    public static class Method1 {
        public static class Solution {
            private int ans = -1001;

            public int maxPathSum(TreeNode root) {
                // 路径可以经过任意节点，不必过根，也可以在某节点「拐弯」同时走左右子树。枚举所有路径在 n \le 3\times 10^4 下不可行。 对每个节点，能向上贡献的只是「节点值加上左右中较大的一条非负链」；左右都接上的和只用于更新全局答案，不能再往上传。负贡献应丢弃，因此递归返回前对子树结果与 0 取最大。
                dfs(root);
                return ans;
            }

            private int dfs(TreeNode root) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return 0;
                }
                // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                int left = Math.max(0, dfs(root.left));
                int right = Math.max(0, dfs(root.right));
                // 3. ans 是滚动维护的历史最大值。新候选 root.val + left + right 不能改进时保留原值。
                ans = Math.max(ans, root.val + left + right);
                return root.val + Math.max(left, right);
            }
        }
    }

    /**
     * 解法 2 · 显式后序栈与单臂贡献表
     * 入栈时先安排一次退出事件。退出时左右孩子的单臂贡献已经确定；穿过当前节点的完整路径可取两边，传给父节点的量只能取一边。
     * 时间 O(n)，辅助 O(n)，可处理深链。
     * 本版依据题面独立实现
     */
    public static class Method2 {
        public static class Solution {
            public int maxPathSum(TreeNode root){
                record Frame(TreeNode u,boolean done){}
                Deque<Frame> work=new ArrayDeque<>();work.push(new Frame(root,false));
                Map<TreeNode,Integer> gain=new IdentityHashMap<>();int best=Integer.MIN_VALUE;
                while(!work.isEmpty()){Frame f=work.pop();TreeNode u=f.u();if(u==null)continue;
                    // 查 gain 时，键 u.left 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    if(f.done()){int a=Math.max(0,gain.getOrDefault(u.left,0)),b=Math.max(0,gain.getOrDefault(u.right,0));
                        best=Math.max(best,u.val+a+b);gain.put(u,u.val+Math.max(a,b));}
                    else{work.push(new Frame(u,true));work.push(new Frame(u.right,false));work.push(new Frame(u.left,false));}}
                return best;
            }
        }
    }

    /**
     * 解法 3 · 逐个选最高节点，分别计算两侧单臂
     * 每条非空简单路径有唯一的最高节点。把每个节点都当最高点，重新计算其两侧向下的最佳收益，用于验证单次后序为何能去掉重复计算。
     * 时间 O(nh)，偏斜树最坏 O(n²)，递归栈 O(h)。
     * 本版依据题面独立实现
     */
    public static class Method3 {
        public static class Solution {
            private int arm(TreeNode u){return u==null?0:Math.max(0,u.val+Math.max(arm(u.left),arm(u.right)));}
            public int maxPathSum(TreeNode root){
                int best=Integer.MIN_VALUE;Deque<TreeNode> work=new ArrayDeque<>();work.push(root);
                // best 是滚动维护的历史最大值。新候选 u.val+arm(u.left)+arm(u.right) 不能改进时保留原值。
                while(!work.isEmpty()){TreeNode u=work.pop();best=Math.max(best,u.val+arm(u.left)+arm(u.right));
                    if(u.left!=null)work.push(u.left);if(u.right!=null)work.push(u.right);}return best;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(124, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":124,\"name\":\"maxPathSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[1,2,3]],\"expected\":6},{\"inputs\":[[-10,9,20,null,null,15,7]],\"expected\":42}]}";
}

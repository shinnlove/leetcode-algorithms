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
 * LeetCode 437 · 路径总和 III / Path Sum III · Medium
 * 配套笔记  ../LT_0437_二叉树与多叉树_路径总和_III.md
 * 路径可从任意节点开始，前缀和频次必须回溯撤销。
 * 手算样例 1（参数列表 → 参考结果）  [[10,5,-3,3,2,null,11,3,-2,null,1],8] → 3
 * 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
 * 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #95
 * https://leetcode.cn/problems/path-sum-iii/
 * 递归维护当前祖先路径的前缀频数、枚举起点，从起点向下累加、显式入栈与退出事件维护前缀频数
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0437.Path%20Sum%20III/README.md
 * 本版依据题面独立实现
 */
public class LT0437PathSumIII {
    /**
     * 解法 1 · 递归维护当前祖先路径的前缀频数
     * 路径必须向下，枚举每个祖先再向下扫描是 $O(n^2)$。路径和等于 $targetSum$ 可改写成「当前前缀和减去某个祖先前缀和」。 先序累加前缀和 $s$，用哈希表统计根到当前结点的前缀出现次数， $cnt[s-targetSum]$ 即以此为终点的合法路径数。回溯时撤销 $s$，避免把另一条分支算进来。 初始 $cnt[0]=1$，对应从根出发整段刚好等于目标。先查询再插入，路径不含「当前结点用两次」。 我们可以运用前缀和的思想，对二叉树进行递归遍历，同时用哈希表 $cnt$ 统计从根节点到当前节点的路径上各个前缀和出现的次数。 我们设计一个递归函数 $dfs(node, s)$，表示当前遍历到的节点为 $node$，从根节点到当前节点的路径上的前缀和为 $s$。函数的返回值是统计以 $node$ 节点及其子树节点作为路径终点且路径和为 $targetSum$ 的路径数目。那么答案就是 $dfs(root, 0)$。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0437.Path%20Sum%20III/README.md
     */
    public static class Method1 {
        public static class Solution {
            private Map<Long, Integer> cnt = new HashMap<>();
            private int targetSum;

            public int pathSum(TreeNode root, int targetSum) {
                // 路径必须向下，枚举每个祖先再向下扫描是 O(n^2)。路径和等于 targetSum 可改写成「当前前缀和减去某个祖先前缀和」。 先序累加前缀和 s，用哈希表统计根到当前结点的前缀出现次数， cnt[s-targetSum] 即以此为终点的合法路径数。回溯时撤销 s，避免把另一条分支算进来。 初始 cnt[0]=1，对应从根出发整段刚好等于目标。先查询再插入，路径不含「当前结点用两次」。
                cnt.put(0L, 1);
                this.targetSum = targetSum;
                return dfs(root, 0);
            }

            private int dfs(TreeNode node, long s) {
                // 1. 处理 node 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (node == null) {
                    return 0;
                }
                // 2. 本轮对 s 的贡献是 node.val。手推时保留累加前后的两个值，检查是否多算了一次。
                s += node.val;
                int ans = cnt.getOrDefault(s - targetSum, 0);
                // 3. cnt 用 s 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                cnt.merge(s, 1, Integer::sum);
                ans += dfs(node.left, s);
                // 4. 样例 1 中，观察本行执行后 ans 的变化（节选）  0 → 0 → 1 → 1。
                ans += dfs(node.right, s);
                cnt.merge(s, -1, Integer::sum);
                return ans;
            }
        }
    }

    /**
     * 解法 2 · 枚举起点，从起点向下累加
     * 每条路径有唯一的起始节点。外层枚举树节点，内层沿所有向下分支累加并统计。节点值可能为负，不能在当前和超过目标时提前终止。
     * 时间 O(nh)，偏斜树最坏 O(n²)，辅助 O(h)。
     * 本版依据题面独立实现
     */
    public static class Method2 {
        public static class Solution {
            private int down(TreeNode u,long remain){
                // 处理 u 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if(u==null)return 0;long r=remain-u.val;return (r==0?1:0)+down(u.left,r)+down(u.right,r);
            }
            public int pathSum(TreeNode u,int target){
                if(u==null)return 0;return down(u,target)+pathSum(u.left,target)+pathSum(u.right,target);
            }
        }
    }

    /**
     * 解法 3 · 显式入栈与退出事件维护前缀频数
     * 进入节点时先查询 sum−target 的已有次数，再登记本节点。退出事件负责撤销登记，使左子树的前缀不会泄漏到右子树。Java 和 C++ 的累计前缀用 64 位。
     * 期望时间 O(n)，辅助 O(h)，h 为树高。
     * 本版依据题面独立实现
     */
    public static class Method3 {
        public static class Solution {
            public int pathSum(TreeNode root,int target){
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if(root==null)return 0;record Frame(TreeNode u,long sum,boolean leave){}
                Deque<Frame> work=new ArrayDeque<>();work.push(new Frame(root,0,false));Map<Long,Integer> freq=new HashMap<>();freq.put(0L,1);int answer=0;
                while(!work.isEmpty()){Frame f=work.pop();long s=f.sum();
                    if(f.leave()){if(freq.merge(s,-1,Integer::sum)==0)freq.remove(s);continue;}
                    // 2. 查 freq 时，键 s-target 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                    TreeNode u=f.u();s+=u.val;answer+=freq.getOrDefault(s-target,0);freq.merge(s,1,Integer::sum);work.push(new Frame(u,s,true));
                    if(u.right!=null)work.push(new Frame(u.right,s,false));if(u.left!=null)work.push(new Frame(u.left,s,false));}
                return answer;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(437, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":437,\"name\":\"pathSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[10,5,-3,3,2,null,11,3,-2,null,1],8],\"expected\":3},{\"inputs\":[[5,4,8,11,null,13,4,7,2,null,null,5,1],22],\"expected\":3}]}";
}

package com.shinnlove.springall.algorithm.leetcode.tree_05.paths;
import java.util.LinkedList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Collections;
import java.util.List;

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
 * LeetCode 508 · 出现次数最多的子树元素和 / Most Frequent Subtree Sum · Medium
 * 配套笔记  ../LT_0508_二叉树与多叉树_出现次数最多的子树元素和.md
 * 手算样例 1（参数列表 → 参考结果）  [[5,2,-3]] → [2,-3,4]
 * 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
 * 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #1580
 * https://leetcode.cn/problems/most-frequent-subtree-sum/
 * 哈希表 + DFS、哈希表 + 显式栈
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0508.Most%20Frequent%20Subtree%20Sum/README.md
 */
public class LT0508MostFrequentSubtreeSum {
    /**
     * 解法 1 · 哈希表 + DFS
     * 子树和 = 左子树和 + 右子树和 + 根值，必须先得到两棵子树的和。若对每个节点再扫一遍子树，会重复累加。 后序 DFS 在回溯时算出当前子树和，并用哈希表统计每个和出现的次数。全部节点处理完后，取出现次数最大的那些和。一次遍历同时完成求和与计数。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0508.Most%20Frequent%20Subtree%20Sum/README.md
     */
    public static class Method1 {
        /**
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
            private Map<Integer, Integer> cnt = new HashMap<>();
            private int mx;

            public int[] findFrequentTreeSum(TreeNode root) {
                dfs(root);
                List<Integer> ans = new ArrayList<>();
                for (var e : cnt.entrySet()) {
                    if (e.getValue() == mx) {
                        // 1. 样例 1 中，观察本行执行后 ans 的变化（节选）  [-3] → [-3,2] → [-3,2,4]。
                        ans.add(e.getKey());
                    }
                }
                return ans.stream().mapToInt(i -> i).toArray();
            }

            private int dfs(TreeNode root) {
                // 2. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return 0;
                }
                // 3. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                int s = root.val + dfs(root.left) + dfs(root.right);
                mx = Math.max(mx, cnt.merge(s, 1, Integer::sum));
                return s;
            }
        }
    }

    /**
     * 解法 2 · 哈希表 + 显式栈
     * 子树和等于左子树和、右子树和与根值之和，必须先得到两棵子树的和。若对每个结点再扫一遍子树，会重复累加。后序递归在回溯时计算当前和，在较短的树上是对的。 结点个数可达 $10^4$。左链使这次后序按结点个数递归，调用栈会溢出。 每个结点的和只由左右子树的和决定，所以必须先处理孩子，再处理父亲。出现次数可以边走边记在哈希表里。 因此用显式栈做后序遍历。进入结点时压入退出标记和左右孩子；退出时用左右子树和算出当前和，写入哈希表。全部结点处理完后，取出出现次数最大的那些和。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0508.Most%20Frequent%20Subtree%20Sum/README.md
     */
    public static class Method2 {
        /**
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
            private static class Frame {
                TreeNode node;
                int state;

                Frame(TreeNode node, int state) {
                    this.node = node;
                    this.state = state;
                }
            }

            public int[] findFrequentTreeSum(TreeNode root) {
                Map<Integer, Integer> cnt = new HashMap<>();
                Map<TreeNode, Integer> sub = new IdentityHashMap<>();
                int mx = 0;
                if (root != null) {
                    Deque<Frame> stk = new ArrayDeque<>();
                    stk.push(new Frame(root, 0));
                    while (!stk.isEmpty()) {
                        Frame cur = stk.pop();
                        // 1. 样例 1 中，观察本行执行后 node 的变化（节选）  树节点(5) → 树节点(2) → 树节点(2) → 树节点(-3)。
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
                        int l = node.left == null ? 0 : sub.get(node.left);
                        int r = node.right == null ? 0 : sub.get(node.right);
                        int s = node.val + l + r;
                        // 2. cnt 用 s 作键，初次记录为 1，重复出现时累加，不能直接覆盖。
                        mx = Math.max(mx, cnt.merge(s, 1, Integer::sum));
                        sub.put(node, s);
                    }
                }
                List<Integer> ans = new ArrayList<>();
                for (var e : cnt.entrySet()) {
                    if (e.getValue() == mx) {
                        ans.add(e.getKey());
                    }
                }
                return ans.stream().mapToInt(i -> i).toArray();
            }
        }
    }


    /**
     * 解法 3 · 哈希表、排序
     * 树有 n 个节点。遍历、建父映射或逐层处理的时间 O(n)，显式存储或递归栈保守上界 O(n)；只沿祖先链维护状态时为 O(h)。
     * 参考 https://github.com/fishercoder1534/Leetcode/blob/2f4222c1daa9cd58d2a8d4074d9637f52e240e9f/src/main/java/com/fishercoder/solutions/firstthousand/_508.java
     */
    public static class Method3 {
        public static class Solution {
        // my purely original but verbose solution
        public int[] findFrequentTreeSum(TreeNode root) {
            // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if (root == null) {
                return new int[] {};
            }

            Map<TreeNode, Integer> map = new HashMap();
            postOrder(root, map);

            Map<Integer, Integer> frequencyMap = new HashMap<>();
            for (Map.Entry entry : map.entrySet()) {
                frequencyMap.put(
                        (Integer) entry.getValue(),
                        // 2. 查 frequencyMap 时，键 entry.getValue() 不存在就按 0 处理。仅读取默认值不会向表里插入新键。
                        frequencyMap.getOrDefault(entry.getValue(), 0) + 1);
            }

            List<Map.Entry<Integer, Integer>> list = new LinkedList<>(frequencyMap.entrySet());
            Collections.sort(list, (o1, o2) -> (o2.getValue()).compareTo(o1.getValue()));

            int mostFrequency = list.get(0).getValue();
            List<Integer> topFrequencyList = new ArrayList<>();
            topFrequencyList.add(list.get(0).getKey());
            int i = 1;
            while (i < list.size() && list.get(i).getValue() == mostFrequency) {
                topFrequencyList.add(list.get(i).getKey());
                i++;
            }

            int[] result = new int[topFrequencyList.size()];
            for (int j = 0; j < topFrequencyList.size(); j++) {
                result[j] = topFrequencyList.get(j);
            }

            return result;
        }

        private int postOrder(TreeNode root, Map<TreeNode, Integer> map) {
            int left = 0;
            int right = 0;
            if (root.left != null) {
                left = postOrder(root.left, map);
            }
            if (root.right != null) {
                right = postOrder(root.right, map);
            }
            if (root.left == null && root.right == null) {
                // 3. 样例 1 中，观察本行执行后 map 的变化（节选）  {树节点(2):2} → {树节点(-3):-3,树节点(2):2}。
                map.put(root, root.val);
                return root.val;
            }
            int sum = left + right + root.val;
            map.put(root, sum);
            return sum;
        }

        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(508, new Class<?>[]{Method1.Solution.class, Method2.Solution.class, Method3.Solution.class}, CASES);
    }

    private static final String CASES = "{\"id\":508,\"name\":\"findFrequentTreeSum\",\"systemdesign\":false,\"examples\":[{\"inputs\":[[5,2,-3]],\"expected\":[2,-3,4]},{\"inputs\":[[5,2,-5]],\"expected\":[2]}]}";
}

package com.shinnlove.springall.algorithm.leetcode.tree_05.construct;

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
 * LeetCode 297 · 二叉树的序列化与反序列化 / Serialize and Deserialize Binary Tree · Hard
 * 配套笔记  ../LT_0297_二叉树与多叉树_二叉树的序列化与反序列化.md
 * 序列化必须保留空节点或可恢复结构的信息。
 * 手算样例 1（参数列表 → 参考结果）  [[1,2,3,null,null,4,5]] → [1,2,3,null,null,4,5]
 * 自测  用只有右孩子的树试推。缺失的左孩子和已经读完输入是两种不同情况。
 * 05_二叉树与多叉树 / 04_构造序列化与重建 · 全局 #230
 * https://leetcode.cn/problems/serialize-and-deserialize-binary-tree/
 * 层序遍历、深度优先搜索
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0297.Serialize%20and%20Deserialize%20Binary%20Tree/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/serialize-and-deserialize-binary-tree.md
 */
public class LT0297SerializeAndDeserializeBinaryTree {
    /**
     * 解法 1 · 层序遍历
     * 任意二叉树需能还原空孩子，仅存非空值会丢失结构。层序把空结点写成 $\#$，即可按父子位置重建。 序列化时队列扩展左右孩子；反序列化按同样顺序给队头结点挂左右子。 我们可以采用层序遍历的方式对二叉树进行序列化，即从根节点开始，依次将二叉树的节点按照从上到下、从左到右的顺序加入队列中，然后将队列中的节点依次出队。如果节点不为空，则将其值加入序列化字符串中，否则加入特殊字符 `#`。最后将序列化字符串返回即可。 反序列化时，我们将序列化字符串按照分隔符进行切分，得到一个字符串数组，然后依次将字符串数组中的元素加入队列中。队列中的元素即为二叉树的节点，我们从队列中依次取出元素，如果元素不为 `#`，则将其转换为整数后作为节点的值，然后将该节点加入队列中，否则将其置为 `null`。最后返回根节点即可。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0297.Serialize%20and%20Deserialize%20Binary%20Tree/README.md
     */
    public static class Method1 {
        public static class Codec {

            // Encodes a tree to a single string.
            public String serialize(TreeNode root) {
                // 任意二叉树需能还原空孩子，仅存非空值会丢失结构。层序把空结点写成 \#，即可按父子位置重建。 序列化时队列扩展左右孩子；反序列化按同样顺序给队头结点挂左右子。
                if (root == null) {
                    return null;
                }
                List<String> ans = new ArrayList<>();
                Deque<TreeNode> q = new LinkedList<>();
                q.offer(root);
                while (!q.isEmpty()) {
                    TreeNode node = q.poll();
                    if (node != null) {
                        // 1. 样例 1 中，观察本行执行后 ans 的变化（节选）  ["1"] → ["1","2"] → ["1","2","3"] → ["1","2","3","#","#","4"]。
                        ans.add(node.val + "");
                        q.offer(node.left);
                        q.offer(node.right);
                    } else {
                        ans.add("#");
                    }
                }
                return String.join(",", ans);
            }

            // Decodes your encoded data to tree.
            public TreeNode deserialize(String data) {
                // 2. 处理 data 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (data == null) {
                    return null;
                }
                String[] vals = data.split(",");
                int i = 0;
                TreeNode root = new TreeNode(Integer.valueOf(vals[i++]));
                Deque<TreeNode> q = new ArrayDeque<>();
                q.offer(root);
                while (!q.isEmpty()) {
                    TreeNode node = q.poll();
                    if (!"#".equals(vals[i])) {
                        node.left = new TreeNode(Integer.valueOf(vals[i]));
                        q.offer(node.left);
                    }
                    ++i;
                    if (!"#".equals(vals[i])) {
                        node.right = new TreeNode(Integer.valueOf(vals[i]));
                        q.offer(node.right);
                    }
                    ++i;
                }
                return root;
            }
        }

        // Your Codec object will be instantiated and called as such:
        // Codec codec = new Codec();
        // codec.deserialize(codec.serialize(root));
    }

    /**
     * 解法 2 · 深度优先搜索
     * We want to turn a tree into a string (serialize) and then rebuild the same tree from that string (deserialize). We use preorder DFS (root → left → right) because it naturally records a node before its children. - When a node exists → record its value. - When a child is missing → record `"N"` so we know where `null` pointers are. Example: `1,2,N,N,3,N,N` uniquely represents a tree. During deserialization, we read the list in…
     * 时间: O(n) 空间: O(n)
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/serialize-and-deserialize-binary-tree.md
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

        public static class Codec {

            // Encodes a tree to a single string.
            public String serialize(TreeNode root) {
                List<String> res = new ArrayList<>();
                dfsSerialize(root, res);
                return String.join(",", res);
            }

            private void dfsSerialize(TreeNode node, List<String> res) {
                // 1. 处理 node 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (node == null) {
                    res.add("N");
                    return;
                }
                // 2. 样例 1 中，观察本行执行后 res 的变化（节选）  ["1"] → ["1","2"] → ["1","2","N","N","3"] → ["1","2","N","N","3","4"]。
                res.add(String.valueOf(node.val));
                dfsSerialize(node.left, res);
                dfsSerialize(node.right, res);
            }

            // Decodes your encoded data to tree.
            public TreeNode deserialize(String data) {
                String[] vals = data.split(",");
                int[] i = {0};
                return dfsDeserialize(vals, i);
            }

            private TreeNode dfsDeserialize(String[] vals, int[] i) {
                if (vals[i[0]].equals("N")) {
                    i[0]++;
                    return null;
                }
                TreeNode node = new TreeNode(Integer.parseInt(vals[i[0]]));
                i[0]++;
                node.left = dfsDeserialize(vals, i);
                node.right = dfsDeserialize(vals, i);
                return node;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(297, new Class<?>[]{Method1.Codec.class, Method2.Codec.class}, CASES);
    }

    private static final String CASES = "{\"id\":297,\"name\":\"Codec\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[1,2,3,null,null,4,5]],\"expected\":[1,2,3,null,null,4,5]},{\"inputs\":[[]],\"expected\":[]}]}";
}

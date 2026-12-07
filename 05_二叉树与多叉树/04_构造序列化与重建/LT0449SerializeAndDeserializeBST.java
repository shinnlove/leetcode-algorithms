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
 * LeetCode 449 · 序列化和反序列化二叉搜索树 / Serialize and Deserialize BST · Medium
 * 05_二叉树与多叉树 / 04_构造序列化与重建 · 全局 #1052
 * https://leetcode.cn/problems/serialize-and-deserialize-bst/
 * 先序遍历、BFS
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0449.Serialize%20and%20Deserialize%20BST/README.md
 * https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/449.%20Serialize%20and%20Deserialize%20BST
 */
public class LT0449SerializeAndDeserializeBST {
    /**
     * 解法 1 · 先序遍历
     * 普通二叉树序列化需要空结点占位。BST 的中序已知有序，先序遍历加上值域即可唯一还原，不必存空标记。 序列化只写先序值。反序列化维护区间 $[mi,mx]$：下一个值落在区间内才建结点，并分别对左子树 $(mi,x)$、右子树 $(x,mx)$ 递归。 先序保证下一个合法值一定是当前子树的根；越界则该子树为空，指针不前进。 题目给定的是二叉搜索树，我们知道二叉搜索树的中序遍历是有序的，而通过“先序遍历”和“中序遍历”可以唯一确定一棵二叉树，所以我们可以通过先序遍历的结果和中序遍历的结果来唯一确定一棵二叉搜索树。 在 `serialize` 方法中，我们使用先序遍历的方式将二叉搜索树序列化为空格分隔的字符串，然后在 `deserialize` 方法中，我们将字符串按空格分割为数组，然后使用递归的方式来构建二叉搜索树。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉搜索树的节点数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0449.Serialize%20and%20Deserialize%20BST/README.md
     */
    public static class Method1 {
        public static class Codec {
            private int i;
            private List<String> nums;
            private final int inf = 1 << 30;

            // Encodes a tree to a single string.
            public String serialize(TreeNode root) {
                // 普通二叉树序列化需要空结点占位。BST 的中序已知有序，先序遍历加上值域即可唯一还原，不必存空标记。 序列化只写先序值。反序列化维护区间 [mi,mx]：下一个值落在区间内才建结点，并分别对左子树 (mi,x)、右子树 (x,mx) 递归。 先序保证下一个合法值一定是当前子树的根；越界则该子树为空，指针不前进。
                nums = new ArrayList<>();
                dfs(root);
                return String.join(" ", nums);
            }

            // Decodes your encoded data to tree.
            public TreeNode deserialize(String data) {
                if (data == null || "".equals(data)) {
                    return null;
                }
                i = 0;
                nums = Arrays.asList(data.split(" "));
                return dfs(-inf, inf);
            }

            private void dfs(TreeNode root) {
                if (root == null) {
                    return;
                }
                nums.add(String.valueOf(root.val));
                dfs(root.left);
                dfs(root.right);
            }

            private TreeNode dfs(int mi, int mx) {
                if (i == nums.size()) {
                    return null;
                }
                int x = Integer.parseInt(nums.get(i));
                if (x < mi || x > mx) {
                    return null;
                }
                TreeNode root = new TreeNode(x);
                ++i;
                root.left = dfs(mi, x);
                root.right = dfs(x, mx);
                return root;
            }
        }

        // Your Codec object will be instantiated and called as such:
        // Codec ser = new Codec();
        // Codec deser = new Codec();
        // String tree = ser.serialize(root);
        // TreeNode ans = deser.deserialize(tree);
        // return ans;
    }

    /**
     * 解法 2 · BFS
     * 用队列保存当前待处理的节点或状态，出队后再扩展下一批。
     * 时间 Constructor: O(1) serialize(root: TreeNode): O(n) deserialize(data: str): O(n)，空间 O(n)
     * 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/449.%20Serialize%20and%20Deserialize%20BST
     */
    public static class Method2 {
        public static class Codec {
          // Encodes a tree to a single string.
          public String serialize(TreeNode root) {
            if (root == null)
              return "";
            StringBuilder sb = new StringBuilder();
            serialize(root, sb);
            return sb.toString();
          }

          // Decodes your encoded data to tree.
          public TreeNode deserialize(String data) {
            if (data.isEmpty())
              return null;

            final String[] vals = data.split(" ");
            Queue<Integer> q = new ArrayDeque<>();

            for (final String val : vals)
              q.offer(Integer.parseInt(val));

            return deserialize(Integer.MIN_VALUE, Integer.MAX_VALUE, q);
          }

          private void serialize(TreeNode root, StringBuilder sb) {
            if (root == null)
              return;
            sb.append(root.val).append(" ");
            serialize(root.left, sb);
            serialize(root.right, sb);
          }

          private TreeNode deserialize(int mn, int mx, Queue<Integer> q) {
            if (q.isEmpty())
              return null;

            final int val = q.peek();
            if (val < mn || val > mx)
              return null;

            // 从队首取出待扩展状态；新发现的状态从队尾加入。
            q.poll();
            TreeNode root = new TreeNode(val);
            root.left = deserialize(mn, val, q);
            root.right = deserialize(val, mx, q);
            return root;
          }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(449, new Class<?>[]{Method1.Codec.class, Method2.Codec.class}, CASES);
    }

    private static final String CASES = "{\"id\":449,\"name\":\"CodecDriver\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[2,1,3]],\"expected\":[2,1,3]},{\"inputs\":[[]],\"expected\":[]}]}";
}

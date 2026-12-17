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
 * LeetCode 428 · 序列化和反序列化 N 叉树 / Serialize and Deserialize N-ary Tree · Hard
 * 配套笔记  ../LT_0428_二叉树与多叉树_序列化和反序列化_N_叉树.md
 * 手算样例 2（参数列表 → 参考结果）  [[1,null,3,2,4,null,5,6]] → [1,null,3,2,4,null,5,6]
 * 自测  用只有右孩子的树试推。缺失的左孩子和已经读完输入是两种不同情况。
 * 05_二叉树与多叉树 / 04_构造序列化与重建 · 全局 #874
 * https://leetcode.cn/problems/serialize-and-deserialize-n-ary-tree/
 * 层序遍历、Parent Child relationships、深度优先搜索 with Children Sizes
 * https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0428.Serialize%20and%20Deserialize%20N-ary%20Tree/README.md
 * https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/serialize-and-deserialize-n-ary-tree.md
 */
public class LT0428SerializeAndDeserializeNAryTree {
    /**
     * 解法 1 · 层序遍历
     * N 叉树孩子个数不定，前序若只写值无法知道一棵子树在何处结束。需要在每个节点的孩子列表后加入结束标记。 层序遍历：写出根值，弹出节点时依次写出孩子并入队，再写 $\#$。反序列化按同一顺序：队列中的节点不断领取后续值作为孩子，直到遇到 $\#$。 结束符与出队顺序一一对应，保证多叉列表可以还原，且空树写成空串。 我们可以采用层序遍历对 N 叉树进行序列化。从根节点开始，将其值加入结果，再将根节点入队。每次弹出一个节点时，依次将其所有孩子的值加入结果并入队，然后加入特殊字符 `#` 表示该节点的孩子列表结束。最后用逗号拼接成字符串返回。 反序列化时，将序列化字符串按分隔符切分。先根据第一个值创建根节点并入队，然后对队列中的每个节点，不断取出后续元素作为孩子，直到遇到 `#`。
     * 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是 N 叉树的节点个数。
     * 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0428.Serialize%20and%20Deserialize%20N-ary%20Tree/README.md
     */
    public static class Method1 {
        public static class Codec {
            public String serialize(Node root) {
                // N 叉树孩子个数不定，前序若只写值无法知道一棵子树在何处结束。需要在每个节点的孩子列表后加入结束标记。 层序遍历：写出根值，弹出节点时依次写出孩子并入队，再写 \#。反序列化按同一顺序：队列中的节点不断领取后续值作为孩子，直到遇到 \#。 结束符与出队顺序一一对应，保证多叉列表可以还原，且空树写成空串。
                if (root == null) {
                    return "";
                }
                List<String> ans = new ArrayList<>();
                Deque<Node> q = new ArrayDeque<>();
                ans.add(String.valueOf(root.val));
                q.offer(root);
                while (!q.isEmpty()) {
                    Node node = q.poll();
                    if (node.children != null) {
                        for (Node child : node.children) {
                            // 样例 1 中，观察本行执行后 ans 的变化（节选）  ["1","2"] → ["1","2","3"] → ["1","2","3","4"] → ["1","2","3","4","5"]。
                            ans.add(String.valueOf(child.val));
                            q.offer(child);
                        }
                    }
                    ans.add("#");
                }
                return String.join(",", ans);
            }

            public Node deserialize(String data) {
                if ("".equals(data)) {
                    return null;
                }
                String[] vals = data.split(",");
                Node root = new Node(Integer.parseInt(vals[0]), new ArrayList<>());
                Deque<Node> q = new ArrayDeque<>();
                q.offer(root);
                int i = 1;
                while (!q.isEmpty()) {
                    Node node = q.poll();
                    while (!"#".equals(vals[i])) {
                        Node child = new Node(Integer.parseInt(vals[i++]), new ArrayList<>());
                        node.children.add(child);
                        q.offer(child);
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
     * 解法 2 · 记录父子映射
     * One way to serialize an n-ary tree is to record each node along with a unique identifier and its parent's identifier. During serialization, we assign each node an `ID`, store its value, and record its parent's `ID`. During deserialization, we first create all nodes, then link children to their parents using the stored parent `ID`s. This approach explicitly encodes the tree structure through parent references.
     * n 个 N 叉树节点、序列化长度 L。逐节点编码或解析 O(n+L) 时间，存储缓冲和栈最坏 O(L+n)。
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/serialize-and-deserialize-n-ary-tree.md
     */
    public static class Method2 {
        public static class Codec {

            class WrappableInt {
                private int value;
                public WrappableInt(int x) {
                    this.value = x;
                }
                public int getValue() {
                    return this.value;
                }
                public void increment() {
                    this.value++;
                }
            }

            public String serialize(Node root) {
                StringBuilder sb = new StringBuilder();
                serializeHelper(root, sb, new WrappableInt(1), null);
                return sb.toString();
            }

            private void serializeHelper(Node root, StringBuilder sb, WrappableInt identity, Integer parentId) {
                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return;
                }

                sb.append((char) (identity.getValue() + '0'));
                sb.append((char) (root.val + '0'));
                sb.append(parentId != null ? (char) (parentId + '0') : 'N');

                // 2. 样例 1 中，观察本行执行后 currentId 的变化（节选）  1 → 2 → 3 → 4。
                int currentId = identity.getValue();
                for (Node child : root.children) {
                    identity.increment();
                    serializeHelper(child, sb, identity, currentId);
                }
            }

            public Node deserialize(String data) {
                // 3. 处理 data 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (data == null || data.isEmpty()) {
                    return null;
                }

                Map<Integer, int[]> nodesAndParents = new HashMap<>();
                Map<Integer, Node> nodes = new HashMap<>();

                for (int i = 0; i < data.length(); i += 3) {
                    int identity = data.charAt(i) - '0';
                    int orgValue = data.charAt(i + 1) - '0';
                    int parentId = data.charAt(i + 2) - '0';
                    nodesAndParents.put(identity, new int[]{parentId, orgValue});
                    nodes.put(identity, new Node(orgValue, new ArrayList<>()));
                }

                for (int i = 3; i < data.length(); i += 3) {
                    int identity = data.charAt(i) - '0';
                    int parentId = data.charAt(i + 2) - '0';
                    nodes.get(parentId).children.add(nodes.get(identity));
                }

                return nodes.get(data.charAt(0) - '0');
            }
        }
    }

    /**
     * 解法 3 · DFS 记录节点和子节点数
     * Instead of storing parent IDs, we can store each node's value followed by its number of children. This gives us enough information to reconstruct the tree during DFS deserialization. When we encounter a node, we know exactly how many children to expect, so we can recursively build each subtree. This approach is more space-efficient since we only need 2 characters per node.
     * n 个 N 叉树节点、序列化长度 L。逐节点编码或解析 O(n+L) 时间，存储缓冲和栈最坏 O(L+n)。
     * 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/serialize-and-deserialize-n-ary-tree.md
     */
    public static class Method3 {
        public static class Codec {

            class WrappableInt {
                private int value;
                public WrappableInt(int x) {
                    this.value = x;
                }
                public int getValue() {
                    return this.value;
                }
                public void increment() {
                    this.value++;
                }
            }

            public String serialize(Node root) {

                StringBuilder sb = new StringBuilder();
                this._serializeHelper(root, sb);
                return sb.toString();
            }

            private void _serializeHelper(Node root, StringBuilder sb) {

                // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
                if (root == null) {
                    return;
                }

                // Add the value of the node
                sb.append((char) (root.val + '0'));

                // Add the number of children
                sb.append((char) (root.children.size() + '0'));

                // Recurse on the subtrees and build the
                // string accordingly
                for (Node child : root.children) {
                    this._serializeHelper(child, sb);
                }
            }

            public Node deserialize(String data) {
                if(data.isEmpty())
                    return null;

                return this._deserializeHelper(data, new WrappableInt(0));
            }

            private Node _deserializeHelper(String data, WrappableInt index) {

                if (index.getValue() == data.length()) {
                    return null;
                }

                // The invariant here is that the "index" always
                // points to a node and the value next to it
                // represents the number of children it has.
                Node node = new Node(data.charAt(index.getValue()) - '0', new ArrayList<Node>());
                index.increment();
                // 2. 样例 1 中，观察本行执行后 numChildren 的变化（节选）  4 → 0 → 2 → 0。
                int numChildren = data.charAt(index.getValue()) - '0';
                for (int i = 0; i < numChildren; i++) {
                    index.increment();
                    node.children.add(this._deserializeHelper(data, index));
                }

                return node;
            }
        }
    }

    public static void main(String[] args) {
        ExampleRunner.run(428, new Class<?>[]{Method1.Codec.class, Method2.Codec.class, Method3.Codec.class}, CASES);
    }

    private static final String CASES = "{\"id\":428,\"name\":\"CodecDriver\",\"systemdesign\":true,\"examples\":[{\"inputs\":[[1,null,2,3,4,5,null,null,6,7,null,8,null,9,10,null,null,11,null,12,null,13,null,null,14]],\"expected\":[1,null,2,3,4,5,null,null,6,7,null,8,null,9,10,null,null,11,null,12,null,13,null,null,14]},{\"inputs\":[[1,null,3,2,4,null,5,6]],\"expected\":[1,null,3,2,4,null,5,6]},{\"inputs\":[[]],\"expected\":[]}]}";
}

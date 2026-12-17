// LeetCode 428 · 序列化和反序列化 N 叉树 / Serialize and Deserialize N-ary Tree · Hard
// 配套笔记  ../LT_0428_二叉树与多叉树_序列化和反序列化_N_叉树.md
// 手算样例 2（参数列表 → 参考结果）  [[1,null,3,2,4,null,5,6]] → [1,null,3,2,4,null,5,6]
// 自测  用只有右孩子的树试推。缺失的左孩子和已经读完输入是两种不同情况。
// 05_二叉树与多叉树 / 04_构造序列化与重建 · 全局 #874
// https://leetcode.cn/problems/serialize-and-deserialize-n-ary-tree/
// 层序遍历、Parent Child relationships、深度优先搜索 with Children Sizes
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0428.Serialize%20and%20Deserialize%20N-ary%20Tree/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/serialize-and-deserialize-n-ary-tree.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 层序遍历
// N 叉树孩子个数不定，前序若只写值无法知道一棵子树在何处结束。需要在每个节点的孩子列表后加入结束标记。 层序遍历：写出根值，弹出节点时依次写出孩子并入队，再写 $\#$。反序列化按同一顺序：队列中的节点不断领取后续值作为孩子，直到遇到 $\#$。 结束符与出队顺序一一对应，保证多叉列表可以还原，且空树写成空串。 我们可以采用层序遍历对 N 叉树进行序列化。从根节点开始，将其值加入结果，再将根节点入队。每次弹出一个节点时，依次将其所有孩子的值加入结果并入队，然后加入特殊字符 `#` 表示该节点的孩子列表结束。最后用逗号拼接成字符串返回。 反序列化时，将序列化字符串按分隔符切分。先根据第一个值创建根节点并入队，然后对队列中的每个节点，不断取出后续元素作为孩子，直到遇到 `#`。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是 N 叉树的节点个数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0428.Serialize%20and%20Deserialize%20N-ary%20Tree/README.md
namespace method1 {
/*
// Definition for a Node.
class Node {
public:
    int val;
    vector<Node*> children;

    Node() {}

    Node(int _val) {
        val = _val;
    }

    Node(int _val, vector<Node*> _children) {
        val = _val;
        children = _children;
    }
};
*/

class Codec {
public:
    string serialize(Node* root) {
        if (!root) {
            return "";
        }
        queue<Node*> q{{root}};
        string ans = to_string(root->val);
        while (!q.empty()) {
            auto node = q.front();
            q.pop();
            for (auto child : node->children) {
                ans += "," + to_string(child->val);
                q.push(child);
            }
            ans += ",#";
        }
        return ans;
    }

    Node* deserialize(string data) {
        if (data.empty()) {
            return nullptr;
        }
        stringstream ss(data);
        string t;
        getline(ss, t, ',');
        Node* root = new Node(stoi(t), vector<Node*>{});
        queue<Node*> q{{root}};
        while (!q.empty()) {
            auto node = q.front();
            q.pop();
            while (getline(ss, t, ',') && t != "#") {
                Node* child = new Node(stoi(t), vector<Node*>{});
                node->children.push_back(child);
                q.push(child);
            }
        }
        return root;
    }
};

// Your Codec object will be instantiated and called as such:
// Codec codec;
// codec.deserialize(codec.serialize(root));
}

// 解法 2 · 记录父子映射
// One way to serialize an n-ary tree is to record each node along with a unique identifier and its parent's identifier. During serialization, we assign each node an `ID`, store its value, and record its parent's `ID`. During deserialization, we first create all nodes, then link children to their parents using the stored parent `ID`s. This approach explicitly encodes the tree structure through parent references.
// n 个 N 叉树节点、序列化长度 L。逐节点编码或解析 O(n+L) 时间，存储缓冲和栈最坏 O(L+n)。
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/serialize-and-deserialize-n-ary-tree.md
namespace method2 {
class Codec {
public:
    // Each number is stored in two chars (16 bits), since values and ids can exceed one char.
    void putNum(string& s, int x) {
        s += (char)(x >> 8);
        s += (char)(x & 255);
    }

    int getNum(const string& s, int i) {
        return ((unsigned char)s[i] << 8) | (unsigned char)s[i + 1];
    }

    string serialize(Node* root) {
        string result;
        int identity = 1;
        serializeHelper(root, result, identity, 0);
        return result;
    }

    void serializeHelper(Node* root, string& result, int& identity, int parentId) {
        if (!root) return;

        // Own identity, actual value, parent's identity (0 means no parent)
        putNum(result, identity);
        putNum(result, root->val);
        putNum(result, parentId);

        int currentId = identity;
        for (Node* child : root->children) {
            identity++;
            serializeHelper(child, result, identity, currentId);
        }
    }

    Node* deserialize(string data) {
        if (data.empty()) return nullptr;

        unordered_map<int, Node*> nodes;

        for (int i = 0; i < data.size(); i += 6) {
            int identity = getNum(data, i);
            int orgValue = getNum(data, i + 2);
            nodes[identity] = new Node(orgValue, vector<Node*>());
        }

        for (int i = 6; i < data.size(); i += 6) {
            int identity = getNum(data, i);
            int parentId = getNum(data, i + 4);
            nodes[parentId]->children.push_back(nodes[identity]);
        }

        return nodes[getNum(data, 0)];
    }
};
}

// 解法 3 · DFS 记录节点和子节点数
// Instead of storing parent IDs, we can store each node's value followed by its number of children. This gives us enough information to reconstruct the tree during DFS deserialization. When we encounter a node, we know exactly how many children to expect, so we can recursively build each subtree. This approach is more space-efficient since we only need 2 characters per node.
// n 个 N 叉树节点、序列化长度 L。逐节点编码或解析 O(n+L) 时间，存储缓冲和栈最坏 O(L+n)。
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/serialize-and-deserialize-n-ary-tree.md
namespace method3 {
class Codec {
public:
    // Each number is stored in two chars (16 bits), since values can exceed one char.
    void putNum(string& s, int x) {
        s += (char)(x >> 8);
        s += (char)(x & 255);
    }

    int getNum(const string& s, int i) {
        return ((unsigned char)s[i] << 8) | (unsigned char)s[i + 1];
    }

    string serialize(Node* root) {
        string result;
        serializeHelper(root, result);
        return result;
    }

    void serializeHelper(Node* root, string& result) {
        if (!root) return;

        putNum(result, root->val);
        putNum(result, root->children.size());

        for (Node* child : root->children) {
            serializeHelper(child, result);
        }
    }

    Node* deserialize(string data) {
        if (data.empty()) return nullptr;
        int index = 0;
        return deserializeHelper(data, index);
    }

    Node* deserializeHelper(string& data, int& index) {
        if (index == data.size()) return nullptr;

        Node* node = new Node(getNum(data, index), vector<Node*>());
        int numChildren = getNum(data, index + 2);
        index += 4;
        for (int i = 0; i < numChildren; i++) {
            node->children.push_back(deserializeHelper(data, index));
        }

        return node;
    }
};
}

using Codec = method1::Codec;

// LeetCode 2196 · 根据描述创建二叉树 / Create Binary Tree From Descriptions · Medium
// 配套笔记  ../LT_2196_二叉树与多叉树_根据描述创建二叉树.md
// 手算样例 1（参数列表 → 参考结果）  [[[20,15,1],[20,17,0],[50,20,1],[50,80,0],[80,19,1]]] → [50,20,80,15,17,19]
// 自测  用只有右孩子的树试推。缺失的左孩子和已经读完输入是两种不同情况。
// 05_二叉树与多叉树 / 04_构造序列化与重建 · 全局 #628
// https://leetcode.cn/problems/create-binary-tree-from-descriptions/
// 哈希表、哈希集合、优化前
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2196.Create%20Binary%20Tree%20From%20Descriptions/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2196.%20Create%20Binary%20Tree%20From%20Descriptions
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/283/c/2196.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表
// 描述给出每条父—子边及左右，需还原二叉树。结点值唯一，父结点可能尚未出现，需按需创建。根是唯一没有作为孩子出现的结点。 哈希表按值存结点，集合记录所有孩子。扫一遍描述连边，再用结点键集减去孩子集得到根。 时间和空间均为描述条数的线性。 我们可以用一个哈希表 $nodes$ 来存储所有节点，其中键为节点的值，值为节点本身，用一个集合 $children$ 来存储所有的子节点。 遍历 $descriptions$，对于每个描述 $[parent, child, isLeft]$，如果 $parent$ 不在 $nodes$ 中，我们就将 $parent$ 加入 $nodes$，并初始化一个值为 $parent$ 的节点。如果 $child$ 不在 $nodes$ 中，我们就将 $child$ 加入 $nodes$，并初始化一个值为 $child$ 的节点。然后我们将 $child$ 加入 $children$。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是 descriptions 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2196.Create%20Binary%20Tree%20From%20Descriptions/README.md
namespace method1 {
/**
 * Definition for a binary tree node.
 * struct TreeNode {
 *     int val;
 *     TreeNode *left;
 *     TreeNode *right;
 *     TreeNode() : val(0), left(nullptr), right(nullptr) {}
 *     TreeNode(int x) : val(x), left(nullptr), right(nullptr) {}
 *     TreeNode(int x, TreeNode *left, TreeNode *right) : val(x), left(left), right(right) {}
 * };
 */
class Solution {
public:
    TreeNode* createBinaryTree(vector<vector<int>>& descriptions) {
        unordered_map<int, TreeNode*> nodes;
        unordered_set<int> children;
        for (const auto& d : descriptions) {
            int parent = d[0], child = d[1], isLeft = d[2];
            if (!nodes.contains(parent)) {
                nodes[parent] = new TreeNode(parent);
            }
            if (!nodes.contains(child)) {
                nodes[child] = new TreeNode(child);
            }
            if (isLeft) {
                nodes[parent]->left = nodes[child];
            } else {
                nodes[parent]->right = nodes[child];
            }
            children.insert(child);
        }
        for (const auto& [k, v] : nodes) {
            if (!children.contains(k)) {
                return v;
            }
        }
        return nullptr;
    }
};
}

// 解法 2 · 哈希集合
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2196.%20Create%20Binary%20Tree%20From%20Descriptions
namespace method2 {
class Solution {
 public:
  TreeNode* createBinaryTree(vector<vector<int>>& descriptions) {
    unordered_map<TreeNode*, TreeNode*> childToParent;
    unordered_map<int, TreeNode*> valToNode;

    for (const vector<int>& d : descriptions) {
      const int p = d[0];
      const int c = d[1];
      const bool isLeft = d[2];
      TreeNode* parent = valToNode.contains(p)
                             ? valToNode[p]
                             : (valToNode[p] = new TreeNode(p));
      TreeNode* child = valToNode.contains(c)
                            ? valToNode[c]
                            : (valToNode[c] = new TreeNode(c));
      childToParent[child] = parent;
      if (isLeft)
        parent->left = child;
      else
        parent->right = child;
    }

    // Pick a random node and traverse upwardly.
    TreeNode* root = childToParent.begin()->second;
    while (childToParent.contains(root))
      root = childToParent[root];
    return root;
  }
};
}

// 解法 3 · 优化前
// 把树上每个值异或一遍，再把所有儿子 $child_i$ 异或一遍。由于同一个值异或两次等于 $0$，所以最终异或和恰好等于根节点的值。 这个技巧来自 136. 只出现一次的数字，请看 我的题解。
// 处理 n 条父子描述，哈希建节点和确定根的期望时间 O(n)，空间 O(n)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/283/c/2196.md
namespace method3 {
class Solution {
public:
    TreeNode* createBinaryTree(vector<vector<int>>& descriptions) {
        unordered_map<int, TreeNode*> nodes;
        nodes.reserve(descriptions.size() + 1); // 预分配空间
        int root = 0;

        for (auto& d : descriptions) {
            int x = d[0], y = d[1];
            if (!nodes.contains(x)) {
                nodes[x] = new TreeNode(x);
                root ^= x;
            }
            if (!nodes.contains(y)) {
                nodes[y] = new TreeNode(y);
                root ^= y;
            }
            if (d[2]) {
                nodes[x]->left = nodes[y];
            } else {
                nodes[x]->right = nodes[y];
            }
            root ^= y;
        }

        return nodes[root];
    }
};
}

using Solution = method1::Solution;

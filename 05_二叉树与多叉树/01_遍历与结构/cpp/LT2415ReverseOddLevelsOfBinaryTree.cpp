// LeetCode 2415 · 反转二叉树的奇数层 / Reverse Odd Levels of Binary Tree · Medium
// 配套笔记  ../LT_2415_二叉树与多叉树_反转二叉树的奇数层.md
// 手算样例 1（参数列表 → 参考结果）  [[2,3,5,8,13,21,34]] → [2,5,3,8,13,21,34]
// 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
// 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1897
// https://leetcode.cn/problems/reverse-odd-levels-of-binary-tree/
// BFS、DFS
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2415.Reverse%20Odd%20Levels%20of%20Binary%20Tree/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2415.%20Reverse%20Odd%20Levels%20of%20Binary%20Tree
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · BFS
// 完美二叉树层内节点连续，反转奇数层只需交换该层从两端向中间的节点值。层序遍历自然按层给出节点序列，不必改指针。 用队列 BFS：层号为奇数时在队列两端交换 $val$，再把下一层子女入队。时间与节点数线性。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2415.Reverse%20Odd%20Levels%20of%20Binary%20Tree/README.md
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
    TreeNode* reverseOddLevels(TreeNode* root) {
        queue<TreeNode*> q{{root}};
        for (int i = 0; q.size(); ++i) {
            vector<TreeNode*> t;
            // 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
            for (int k = q.size(); k; --k) {
                TreeNode* node = q.front();
                q.pop();
                if (i & 1) {
                    t.push_back(node);
                }
                if (node->left) {
                    q.push(node->left);
                    q.push(node->right);
                }
            }
            for (int l = 0, r = t.size() - 1; l < r; ++l, --r) {
                swap(t[l]->val, t[r]->val);
            }
        }
        return root;
    }
};
}

// 解法 2 · DFS
// 时间 O(n)，空间 O(h)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2415.%20Reverse%20Odd%20Levels%20of%20Binary%20Tree
namespace method2 {
class Solution {
 public:
  TreeNode* reverseOddLevels(TreeNode* root) {
    // 1. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
    dfs(root->left, root->right, true);
    return root;
  }

 private:
  void dfs(TreeNode* left, TreeNode* right, bool isOddLevel) {
    // 2. 处理 left 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
    if (left == nullptr)
      return;
    if (isOddLevel)
      swap(left->val, right->val);
    dfs(left->left, right->right, !isOddLevel);
    dfs(left->right, right->left, !isOddLevel);
  }
};
}

// 解法 3 · 广度优先搜索
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/reverse-odd-levels-of-binary-tree.cpp
namespace method3 {
// Time:  O(n)
// Space: O(n)

// bfs
class Solution {
public:
    TreeNode* reverseOddLevels(TreeNode* root) {
        vector<TreeNode*> q = {root};
        for (int parity = 0; !empty(q); parity ^= 1) {
            if (parity) {
                for (int left = 0, right = size(q) - 1; left < right; ++left, --right) {
                    swap(q[left]->val, q[right]->val);
                }
            }
            if (!q[0]->left) {
                break;
            }
            vector<TreeNode*> new_q;
            for (const auto& node : q) {
                new_q.emplace_back(node->left);
                new_q.emplace_back(node->right);
            }
            q = move(new_q);
        }
        return root;
    }
};
}

using Solution = method1::Solution;

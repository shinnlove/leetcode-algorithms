// LeetCode 1660 · 纠正二叉树 / Correct a Binary Tree · Medium
// 配套笔记  ../LT_1660_二叉树与多叉树_纠正二叉树.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3],2,3] → [1,null,3]
// 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
// 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1795
// https://leetcode.cn/problems/correct-a-binary-tree/
// DFS、哈希集合
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1660.Correct%20a%20Binary%20Tree/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1660.%20Correct%20a%20Binary%20Tree
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS
// 以 dfs(root) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 恰好有一个结点的右指针误指向了同层右侧某结点，删掉该错误结点及其整棵子树。先访问右子树再访问左子树，同层右侧的终点就会先被看到。 先序且先右后左：若当前右孩子已在访问集合中，说明当前结点是错误点，返回空以切断。 集合 $vis$ 记录已访问结点，递归写回左右孩子。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树节点个数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1660.Correct%20a%20Binary%20Tree/README.md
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
    TreeNode* correctBinaryTree(TreeNode* root) {
        unordered_set<TreeNode*> vis;
        function<TreeNode*(TreeNode*)> dfs = [&](TreeNode* root) -> TreeNode* {
            if (!root || vis.count(root->right)) {
                return nullptr;
            }
            vis.insert(root);
            // 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            root->right = dfs(root->right);
            root->left = dfs(root->left);
            return root;
        };
        return dfs(root);
    }
};
}

// 解法 2 · 哈希集合
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1660.%20Correct%20a%20Binary%20Tree
namespace method2 {
class Solution {
 public:
  TreeNode* correctBinaryTree(TreeNode* root) {
    // 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
    if (root == nullptr)
      return nullptr;
    if (root->right != nullptr && seen.contains(root->right->val))
      return nullptr;
    seen.insert(root->val);
    root->right = correctBinaryTree(root->right);
    root->left = correctBinaryTree(root->left);
    return root;
  }

 private:
  unordered_set<int> seen;
};
}

// 解法 3 · 哈希计数
// 时间 O(n)，空间 O(w)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/correct-a-binary-tree.cpp
namespace method3 {
// Time:  O(n)
// Space: O(w)

class Solution {
public:
    TreeNode* correctBinaryTree(TreeNode* root) {
        unordered_map<TreeNode*, TreeNode*> q = {{root, nullptr}};
        while (!empty(q)) {
            unordered_map<TreeNode*, TreeNode*> new_q;
            for (const auto& [node, parent] : q) {
                if (q.count(node->right)) {
                    if (parent->left == node) {
                        parent->left = nullptr;
                    } else {
                        parent->right = nullptr;
                    }
                    return root;
                }
                if (node->left) {
                    new_q[node->left] = node;
                }
                if (node->right) {
                    new_q[node->right] = node;
                }
            }
            q = move(new_q);
        }
        return nullptr;
    }
};
}

using Solution = method1::Solution;

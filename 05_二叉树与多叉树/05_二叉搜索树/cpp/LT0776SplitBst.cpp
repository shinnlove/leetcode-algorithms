// LeetCode 776 · 拆分二叉搜索树 / Split BST · Medium
// 配套笔记  ../LT_0776_二叉树与多叉树_拆分二叉搜索树.md
// 手算样例 1（参数列表 → 参考结果）  [[4,2,6,1,3,5,7],2] → [[2,1],[4,3,6,null,null,5,7]]
// 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
// 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #1545
// https://leetcode.cn/problems/split-bst/
// 递归、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0776.Split%20BST/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/776.%20Split%20BST
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 递归
// 按阈值把 BST 拆成 $≤ target$ 与 $>target$ 两棵，仍保持 BST。节点很少，递归按根与阈值的关系切开即可。 根 $≤ target$ 则整棵左子树都在较小那棵，只需拆右子树，把较小的右半接回根。根较大则对称拆左子树。 返回一对根指针。空树返回两个空。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉搜索树的节点个数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0776.Split%20BST/README.md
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
    int t;

    vector<TreeNode*> splitBST(TreeNode* root, int target) {
        t = target;
        return dfs(root);
    }

    vector<TreeNode*> dfs(TreeNode* root) {
        if (!root) return {nullptr, nullptr};
        if (root->val <= t) {
            // 1. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            auto ans = dfs(root->right);
            root->right = ans[0];
            ans[0] = root;
            return ans;
        } else {
            // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            auto ans = dfs(root->left);
            root->left = ans[1];
            ans[1] = root;
            return ans;
        }
    }
};
}

// 解法 2 · 逐项维护状态
// 时间 O(h)，空间 O(h)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/776.%20Split%20BST
namespace method2 {
class Solution {
 public:
  vector<TreeNode*> splitBST(TreeNode* root, int target) {
    // 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
    if (root == nullptr)
      return {nullptr, nullptr};
    if (root->val > target) {
      const vector<TreeNode*> res = splitBST(root->left, target);
      root->left = res[1];
      return {res[0], root};
    } else {  // root->val <= target
      const vector<TreeNode*> res = splitBST(root->right, target);
      root->right = res[0];
      return {root, res[1]};
    }
  }
};
}

using Solution = method1::Solution;

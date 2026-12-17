// LeetCode 285 · 二叉搜索树中的中序后继 / Inorder Successor in BST · Medium
// 配套笔记  ../LT_0285_二叉树与多叉树_二叉搜索树中的中序后继.md
// 手算样例 1（参数列表 → 参考结果）  [[2,1,3],1] → 2
// 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
// 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #1204
// https://leetcode.cn/problems/inorder-successor-in-bst/
// 二分搜索
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0285.Inorder%20Successor%20in%20BST/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 二分搜索
// 中序后继是值大于 $p$ 的最小结点。BST 上可像二分一样走：当前值大于 $p$ 则它是候选并转向左，否则转向右。 走完整条路径后记下的候选即为后继，高度时间内完成。
// 时间复杂度 O(h)，空间复杂度 O(1)。其中 h 为二叉搜索树的高度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0285.Inorder%20Successor%20in%20BST/README.md
namespace method1 {
/**
 * Definition for a binary tree node.
 * struct TreeNode {
 *     int val;
 *     TreeNode *left;
 *     TreeNode *right;
 *     TreeNode(int x) : val(x), left(NULL), right(NULL) {}
 * };
 */
class Solution {
public:
    TreeNode* inorderSuccessor(TreeNode* root, TreeNode* p) {
        TreeNode* ans = nullptr;
        while (root) {
            if (root->val > p->val) {
                ans = root;
                root = root->left;
            } else {
                root = root->right;
            }
        }
        return ans;
    }
};
}

// 解法 2 · 递归调用实现
// 时间 O(n)，空间 O(h)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/285.%20Inorder%20Successor%20in%20BST
namespace method2 {
class Solution {
 public:
  TreeNode* inorderSuccessor(TreeNode* root, TreeNode* p) {
    // 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
    if (root == nullptr)
      return nullptr;
    if (root->val <= p->val)
      return inorderSuccessor(root->right, p);

    TreeNode* left = inorderSuccessor(root->left, p);
    return left ? left : root;
  }
};
}

using Solution = method1::Solution;

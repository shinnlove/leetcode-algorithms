// LeetCode 450 · 删除二叉搜索树中的节点 / Delete Node in a BST · Medium
// 配套笔记  ../LT_0450_二叉树与多叉树_删除二叉搜索树中的节点.md
// 删除双子节点时用前驱或后继替代。
// 手算样例 1（参数列表 → 参考结果）  [[5,3,6,2,4,null,7],3] → [5,4,6,2,null,null,7]
// 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
// 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #165
// https://leetcode.cn/problems/delete-node-in-a-bst/
// 递归
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0450.Delete%20Node%20in%20a%20BST/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 递归
// BST 删除要保持中序有序。找到目标后，若只有一侧孩子则提升该孩子；两侧都在时，需选一个后继或前驱顶替。 按大小关系递归进入左或右。命中后：无左返右、无右返左；否则把整棵左子树挂到右子树最左结点的左侧，再返回右子树。 右子树的最左结点是中序后继，其左孩子为空，挂上原左子树后中序仍然有序，且只需一次下行。 二叉搜索树有以下性质： 1. 若任意节点的左子树不空，则左子树上所有节点的值均小于它的根节点的值； 1. 若任意节点的右子树不空，则右子树上所有节点的值均大于它的根节点的值； 1. 任意节点的左、右子树也分别为二叉搜索树。
// 时间复杂度 O(H)。其中 H 是树的高度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0450.Delete%20Node%20in%20a%20BST/README.md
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
    TreeNode* deleteNode(TreeNode* root, int key) {
        if (!root) return root;
        if (root->val > key) {
            root->left = deleteNode(root->left, key);
            return root;
        }
        if (root->val < key) {
            root->right = deleteNode(root->right, key);
            return root;
        }
        if (!root->left) return root->right;
        if (!root->right) return root->left;
        TreeNode* node = root->right;
        while (node->left) node = node->left;
        node->left = root->left;
        root = root->right;
        return root;
    }
};
}

using Solution = method1::Solution;

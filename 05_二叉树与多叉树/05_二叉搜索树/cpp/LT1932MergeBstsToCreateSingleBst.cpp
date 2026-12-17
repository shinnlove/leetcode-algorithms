// LeetCode 1932 · 合并多棵二叉搜索树 / Merge BSTs to Create Single BST · Hard
// 配套笔记  ../LT_1932_二叉树与多叉树_合并多棵二叉搜索树.md
// 手算样例 1（参数列表 → 参考结果）  [[[2,1],[3,2,5],[5,4]]] → [3,2,5,1,null,4]
// 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
// 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #1636
// https://leetcode.cn/problems/merge-bsts-to-create-single-bst/
// 哈希计数
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1932.%20Merge%20BSTs%20to%20Create%20Single%20BST
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希计数
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1932.%20Merge%20BSTs%20to%20Create%20Single%20BST
namespace method1 {
class Solution {
 public:
  TreeNode* canMerge(vector<TreeNode*>& trees) {
    unordered_map<int, TreeNode*> valToNode;  // {val: node}
    unordered_map<int, int> count;            // {val: freq}

    for (TreeNode* tree : trees) {
      valToNode[tree->val] = tree;
      ++count[tree->val];
      if (tree->left)
        ++count[tree->left->val];
      if (tree->right)
        ++count[tree->right->val];
    }

    for (TreeNode* tree : trees)
      if (count[tree->val] == 1) {
        if (isValidBST(tree, nullptr, nullptr, valToNode) &&
            valToNode.size() <= 1)
          return tree;
        return nullptr;
      }

    return nullptr;
  }

 private:
  bool isValidBST(TreeNode* tree, TreeNode* minNode, TreeNode* maxNode,
                  unordered_map<int, TreeNode*>& valToNode) {
    // 处理 tree 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
    if (tree == nullptr)
      return true;
    if (minNode && tree->val <= minNode->val)
      return false;
    if (maxNode && tree->val >= maxNode->val)
      return false;
    if (!tree->left && !tree->right && valToNode.contains(tree->val)) {
      const int val = tree->val;
      tree->left = valToNode[val]->left;
      tree->right = valToNode[val]->right;
      valToNode.erase(val);
    }

    return isValidBST(tree->left, minNode, tree, valToNode) &&
           isValidBST(tree->right, tree, maxNode, valToNode);
  }
};
}

// 解法 2 · 哈希集合
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/merge-bsts-to-create-single-bst.cpp
namespace method2 {
// Time:  O(n)
// Space: O(n)

class Solution {
public:
    TreeNode* canMerge(vector<TreeNode*>& trees) {
        unordered_set<int> leaf_vals_set;
        unordered_map<int, TreeNode*> val_to_root;
        find_leaves_and_roots(trees, &leaf_vals_set, &val_to_root);    
        const auto& root = find_root(trees, leaf_vals_set, val_to_root);
        return merge_bsts(root, leaf_vals_set, &val_to_root);
    }

private:
    void find_leaves_and_roots(
        const vector<TreeNode*>& trees,
        unordered_set<int> *leaf_vals_set,
        unordered_map<int, TreeNode*> *val_to_root) {

        for (const auto& root : trees) {
            (*val_to_root)[root->val] = root;
            vector<TreeNode*> q = {root};
            while (!empty(q)) {
                vector<TreeNode*> new_q;
                for (const auto& node : q) {
                    if (!node->left && !node->right) {
                        if (node != root) {
                            leaf_vals_set->emplace(node->val);
                        }
                        continue;
                    }
                    if (node->left) {
                        new_q.emplace_back(node->left);
                    }
                    if (node->right) {
                        new_q.emplace_back(node->right);
                    }
                }
                q = move(new_q);
            }
        }
    }

    TreeNode* find_root(
        const vector<TreeNode*>& trees,
        const unordered_set<int>& leaf_vals_set,
        const unordered_map<int, TreeNode*>& val_to_root) {

        TreeNode *root = nullptr;
        for (const auto& node : trees) {
            if (leaf_vals_set.count(node->val)) {
                continue;
            }
            if (root) {  // multiple roots
                return nullptr;
            }
            root = node;
        }
        return root;
    }

    TreeNode* merge_bsts(
        TreeNode *root,
        const unordered_set<int>& leaf_vals_set,
        unordered_map<int, TreeNode*> *val_to_root) {

        if (!root) {
            return nullptr;
        }
        val_to_root->erase(root->val);
        vector<tuple<TreeNode*, int, int>> q = {{root, numeric_limits<int>::min(), numeric_limits<int>::max()}};
        while (!empty(q)) {
            vector<tuple<TreeNode*, int, int>> new_q;
            for (const auto& [node, left, right] : q) {
                if (!(left < node->val && node->val < right)) {
                    return nullptr;
                }
                if (node->left) {
                    if (leaf_vals_set.count(node->left->val) && val_to_root->count(node->left->val)) {
                        node->left = (*val_to_root)[node->left->val];
                        val_to_root->erase(node->left->val);
                    }
                    new_q.emplace_back(node->left, left, node->val);
                }
                if (node->right) {
                    if (leaf_vals_set.count(node->right->val) && val_to_root->count(node->right->val)) {
                        node->right = (*val_to_root)[node->right->val];
                        val_to_root->erase(node->right->val);
                    }
                    new_q.emplace_back(node->right, node->val, right);
                }
            }
            q = move(new_q);
        }
        return empty(*val_to_root) ? root : nullptr;
    }
};
}

using Solution = method1::Solution;

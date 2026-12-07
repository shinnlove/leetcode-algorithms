// LeetCode 652 · 寻找重复的子树 / Find Duplicate Subtrees · Medium
// 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #607
// https://leetcode.cn/problems/find-duplicate-subtrees/
// 后序遍历、枚举所有候选 (DFS)、哈希计数
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0652.Find%20Duplicate%20Subtrees/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-duplicate-subtrees.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/652.%20Find%20Duplicate%20Subtrees
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 后序遍历
// 两棵子树相同当结构与值都相同。两两比较子树是平方级，且同构判定本身不便。 后序把子树序列化成字符串，用计数表记录；某序列第一次变成 $2$ 时把根加入答案，避免同一形态重复输出。
// 序列化子树时链状树可能累计 O(n²) 个字符。时间与存储上界 O(n²)；使用整数签名归并时均可降至期望 O(n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0652.Find%20Duplicate%20Subtrees/README.md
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
    unordered_map<string, int> counter;
    vector<TreeNode*> ans;

    vector<TreeNode*> findDuplicateSubtrees(TreeNode* root) {
        dfs(root);
        return ans;
    }

    string dfs(TreeNode* root) {
        if (!root) return "#";
        string v = to_string(root->val) + "," + dfs(root->left) + "," + dfs(root->right);
        ++counter[v];
        if (counter[v] == 2) ans.push_back(root);
        return v;
    }
};
}

// 解法 2 · 枚举所有候选 (DFS)
// The most straightforward way to find duplicate subtrees is to compare every subtree with every other subtree. We first collect all nodes using DFS, then for each pair of nodes, we check if their subtrees are structurally identical with matching values. When we find a match, we add one representative to the result and mark both as seen to avoid duplicates.
// 时间: O(n ^ 3) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-duplicate-subtrees.md
namespace method2 {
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
    vector<TreeNode*> findDuplicateSubtrees(TreeNode* root) {
        vector<TreeNode*> res;
        unordered_set<TreeNode*> seen;
        vector<TreeNode*> subTree;
        dfs(root, subTree);

        for (int i = 0; i < subTree.size(); i++) {
            if (seen.count(subTree[i])) continue;
            for (int j = i + 1; j < subTree.size(); j++) {
                if (seen.count(subTree[j])) continue;

                if (same(subTree[i], subTree[j])) {
                    if (!seen.count(subTree[i])) {
                        res.push_back(subTree[i]);
                        seen.insert(subTree[i]);
                    }
                    seen.insert(subTree[j]);
                }
            }
        }
        return res;
    }

private:
    bool same(TreeNode* node1, TreeNode* node2) {
        if (!node1 && !node2) return true;
        if (!node1 || !node2) return false;
        return node1->val == node2->val &&
               same(node1->left, node2->left) &&
               same(node1->right, node2->right);
    }

    void dfs(TreeNode* root, vector<TreeNode*>& subTree) {
        if (!root) return;
        subTree.push_back(root);
        dfs(root->left, subTree);
        dfs(root->right, subTree);
    }
};
}

// 解法 3 · 哈希计数
// 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/652.%20Find%20Duplicate%20Subtrees
namespace method3 {
class Solution {
 public:
  vector<TreeNode*> findDuplicateSubtrees(TreeNode* root) {
    vector<TreeNode*> ans;
    unordered_map<string, int> count;
    encode(root, count, ans);
    return ans;
  }

 private:
  string encode(TreeNode* root, unordered_map<string, int>& count,
                vector<TreeNode*>& ans) {
    if (root == nullptr)
      return "";

    const string encoded = to_string(root->val) + "#" +
                           encode(root->left, count, ans) + "#" +
                           encode(root->right, count, ans);
    if (++count[encoded] == 2)
      ans.push_back(root);
    return encoded;
  }
};
}

using Solution = method1::Solution;

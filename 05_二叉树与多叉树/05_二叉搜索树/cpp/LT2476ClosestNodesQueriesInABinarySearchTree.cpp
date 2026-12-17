// LeetCode 2476 · 二叉搜索树最近节点查询 / Closest Nodes Queries in a Binary Search Tree · Medium
// 配套笔记  ../LT_2476_二叉树与多叉树_二叉搜索树最近节点查询.md
// 手算样例 1（参数列表 → 参考结果）  [[6,2,13,1,4,9,15,null,null,null,null,null,null,14],[2,5,16]] → [[2,2],[4,6],[15,-1]]
// 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
// 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #1645
// https://leetcode.cn/problems/closest-nodes-queries-in-a-binary-search-tree/
// 中序遍历 + 二分查找、显式栈深搜, 二分查找
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2476.Closest%20Nodes%20Queries%20in%20a%20Binary%20Search%20Tree/README.md
// https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/closest-nodes-queries-in-a-binary-search-tree.cpp
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 中序遍历 + 二分查找
// BST 中序即为有序数组。 $n,q ≤ 10^5$，对每个查询在有序数组上二分：不超过 $x$ 的最大者与不小于 $x$ 的最小者，越界填 $-1$。
// 时间复杂度 O(n + m log n)，空间复杂度 O(n)。其中 n 和 m 分别是二叉搜索树中的节点数和查询数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2476.Closest%20Nodes%20Queries%20in%20a%20Binary%20Search%20Tree/README.md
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
    vector<vector<int>> closestNodes(TreeNode* root, vector<int>& queries) {
        vector<int> nums;
        function<void(TreeNode*)> dfs = [&](TreeNode* root) {
            if (!root) {
                return;
            }
            // 1. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            dfs(root->left);
            nums.push_back(root->val);
            // 2. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            dfs(root->right);
        };
        dfs(root);
        vector<vector<int>> ans;
        int n = nums.size();
        for (int& x : queries) {
            // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            int i = lower_bound(nums.begin(), nums.end(), x + 1) - nums.begin() - 1;
            // 3. 左侧只允许严格小于查找值的项。若全部偏小，得到的是区间末尾之后的插入位置。
            int j = lower_bound(nums.begin(), nums.end(), x) - nums.begin();
            int mi = i >= 0 && i < n ? nums[i] : -1;
            int mx = j >= 0 && j < n ? nums[j] : -1;
            ans.push_back({mi, mx});
        }
        return ans;
    }
};
}

// 解法 2 · 显式栈深搜, 二分查找
// 时间 O(n + qlogn)，空间 O(n)；时间 O(n + qlog n)，空间 O(n + q)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/closest-nodes-queries-in-a-binary-search-tree.cpp
namespace method2 {
// Time:  O(n + qlogn)
// Space: O(n)

// iterative dfs, binary search
class Solution {
public:
    vector<vector<int>> closestNodes(TreeNode* root, vector<int>& queries) {
        const auto& iter_dfs = [&]() {
            vector<int> inorder;
            vector<pair<int, TreeNode *>> stk = {{1, root}};
            while (!empty(stk)) {
                const auto [step, node] = stk.back(); stk.pop_back();
                if (step == 1) {
                    if (!node) {
                        continue;
                    }
                    stk.emplace_back(1, node->right);
                    stk.emplace_back(2, node);
                    stk.emplace_back(1, node->left);
                } else if (step == 2) {
                    inorder.emplace_back(node->val);
                }
            }
            return inorder;
        };

        const auto& inorder = iter_dfs();
        vector<vector<int>> result;
        for (const auto& q : queries) {
            // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            const auto cit = lower_bound(cbegin(inorder), cend(inorder), q);
            if (cit == cend(inorder)) {
                result.push_back({*prev(cit), -1});
            } else if (*cit == q) {
                result.push_back({*cit, *cit});
            } else if (cit == cbegin(inorder)) {
                result.push_back({-1, *cit});
            } else {
                result.push_back({*prev(cit), *cit});
            }
        }
        return result;
    }
};
}

// 解法 3 · 二分查找
// 时间 O(n + qlog n)，空间 O(n + q)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2476.%20Closest%20Nodes%20Queries%20in%20a%20Binary%20Search%20Tree
namespace method3 {
class Solution {
 public:
  vector<vector<int>> closestNodes(TreeNode* root, vector<int>& queries) {
    vector<vector<int>> ans;
    vector<int> sortedVals;

    inorder(root, sortedVals);

    for (const int query : queries) {
      // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
      const auto it = ranges::lower_bound(sortedVals, query);
      // query is presented in the tree, so just use {query, query}.
      if (it != sortedVals.cend() && *it == query)
        ans.push_back({query, query});
      // query isn't presented in the tree, so find the cloest one if possible.
      else
        ans.push_back({it == sortedVals.cbegin() ? -1 : *prev(it),
                       it == sortedVals.cend() ? -1 : *it});
    }

    return ans;
  }

 private:
  // Walks the BST to collect the sorted numbers.
  void inorder(TreeNode* root, vector<int>& sortedVals) {
    // 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
    if (root == nullptr)
      return;
    inorder(root->left, sortedVals);
    sortedVals.push_back(root->val);
    inorder(root->right, sortedVals);
  }
};
}

using Solution = method1::Solution;

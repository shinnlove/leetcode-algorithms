// LeetCode 1008 · 前序遍历构造二叉搜索树 / Construct Binary Search Tree from Preorder Traversal · Medium
// 配套笔记  ../LT_1008_二叉树与多叉树_前序遍历构造二叉搜索树.md
// 手算样例 1（参数列表 → 参考结果）  [[8,5,1,7,10,12]] → [8,5,10,1,7,null,12]
// 自测  用只有右孩子的树试推。缺失的左孩子和已经读完输入是两种不同情况。
// 05_二叉树与多叉树 / 04_构造序列化与重建 · 全局 #515
// https://leetcode.cn/problems/construct-binary-search-tree-from-preorder-traversal/
// DFS + 二分查找、栈
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1008.Construct%20Binary%20Search%20Tree%20from%20Preorder%20Traversal/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1008.%20Construct%20Binary%20Search%20Tree%20from%20Preorder%20Traversal
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS + 二分查找
// 以 dfs(i + 1, l - 1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 先序首元素为根，其后线性扫描找到第一个更大的值即可划分左右子树， $n≤ 100$ 时 $O(n^2)$ 可过，但每次划分都重复走过多段。 先序在 BST 上的片段仍保持「左子树键均小于根、右子树键均大于根」，且左段之后的元素单调地大于根，因此第一个大于根的下标可以用二分找到。 递归 $dfs(i,j)$ 以 $preorder[i]$ 为根，二分得到右子树起点后再构造两侧，总时间 $O(n log n)$。 我们设计一个函数 $dfs(i, j)$，表示构造出从 $preorder[i]$ 到 $preorder[j]$ 这些节点构成的二叉搜索树。那么答案就是 $dfs(0, n - 1)$。 在 $dfs(i, j)$ 中，我们首先构造根节点，即 $preorder[i]$。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 preorder 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1008.Construct%20Binary%20Search%20Tree%20from%20Preorder%20Traversal/README.md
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
    TreeNode* bstFromPreorder(vector<int>& preorder) {
        auto dfs = [&](this auto&& dfs, int i, int j) -> TreeNode* {
            if (i > j) {
                return nullptr;
            }
            TreeNode* root = new TreeNode(preorder[i]);
            int l = i + 1, r = j + 1;
            while (l < r) {
                int mid = (l + r) >> 1;
                if (preorder[mid] > preorder[i]) {
                    r = mid;
                } else {
                    l = mid + 1;
                }
            }
            // 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            root->left = dfs(i + 1, l - 1);
            root->right = dfs(l, j);
            return root;
        };
        return dfs(0, preorder.size() - 1);
    }
};
}

// 解法 2 · 栈
// 时间 O(n)，空间 O(h)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1008.%20Construct%20Binary%20Search%20Tree%20from%20Preorder%20Traversal
namespace method2 {
class Solution {
 public:
  TreeNode* bstFromPreorder(vector<int>& preorder) {
    TreeNode* root = new TreeNode(preorder[0]);
    stack<TreeNode*> stack{{root}};

    for (int i = 1; i < preorder.size(); ++i) {
      TreeNode* parent = stack.top();
      TreeNode* child = new TreeNode(preorder[i]);
      // Adjust the parent.
      while (!stack.empty() && stack.top()->val < child->val)
        parent = stack.top(), stack.pop();
      // Create parent-child link according to BST property.
      if (parent->val > child->val)
        parent->left = child;
      else
        parent->right = child;
      stack.push(child);
    }

    return root;
  }
};
}

// 解法 3 · 递归调用实现
// 时间 O(n)，辅助 O(h)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/construct-binary-search-tree-from-preorder-traversal.cpp
namespace method3 {
// Time:  O(n)
// Space: O(h)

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
    TreeNode* bstFromPreorder(vector<int>& preorder) {
        int index = 0;
        return bstFromPreorderHelper(preorder,
                                     numeric_limits<int>::min(),
                                     numeric_limits<int>::max(),
                                     &index);
    }
    
private:
    TreeNode* bstFromPreorderHelper(const vector<int>& preorder,
                                    int left,
                                    int right,
                                    int *index) {

        if (*index == preorder.size() ||
            preorder[*index] < left ||
            preorder[*index] > right) {
            return nullptr;
        }
        
        auto root = new TreeNode(preorder[(*index)++]);
        root->left = bstFromPreorderHelper(preorder, left, root->val, index);
        root->right = bstFromPreorderHelper(preorder, root->val, right, index);
        return root;
    }
};
}

using Solution = method1::Solution;

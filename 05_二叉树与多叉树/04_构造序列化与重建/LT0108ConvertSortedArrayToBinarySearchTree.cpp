// LeetCode 108 · 将有序数组转换为二叉搜索树 / Convert Sorted Array to Binary Search Tree · Easy
// 05_二叉树与多叉树 / 04_构造序列化与重建 · 全局 #83
// https://leetcode.cn/problems/convert-sorted-array-to-binary-search-tree/
// 二分 + 递归、迭代 DFS、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0108.Convert%20Sorted%20Array%20to%20Binary%20Search%20Tree/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/convert-sorted-array-to-binary-search-tree.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/108.%20Convert%20Sorted%20Array%20to%20Binary%20Search%20Tree
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 二分 + 递归
// 有序数组本身就是一棵 BST 的中序序列。若总取左端或右端为根，树会退化成链，高度为 $n$，不满足高度平衡。 $n ≤ 10^4$。 区间中点作为根时，左右两侧元素个数至多相差 $1$，子树高度自然平衡。为此在 $[l,r]$ 上取中点建根，再递归左右半段。 我们设计一个递归函数 $dfs(l, r)$，表示当前待构造的二叉搜索树的节点值都在数组 $nums$ 的下标范围 $[l, r]$ 内。该函数返回构造出的二叉搜索树的根节点。 函数 $dfs(l, r)$ 的执行流程如下： 1. 如果 $l > r$，说明当前数组为空，返回 `null`。 2. 如果 $l ≤ r$，取数组中下标为 $mid = ⌊ \frac{l + r}{2} ⌋$ 的元素作为当前二叉搜索树的根节点，其中 $⌊ x ⌋$ 表示对 $x$ 向下取整。
// 时间复杂度 O(n)，空间复杂度 O(log n)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0108.Convert%20Sorted%20Array%20to%20Binary%20Search%20Tree/README.md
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
    TreeNode* sortedArrayToBST(vector<int>& nums) {
        auto dfs = [&](this auto&& dfs, int l, int r) -> TreeNode* {
            if (l > r) {
                return nullptr;
            }
            int mid = (l + r) >> 1;
            return new TreeNode(nums[mid], dfs(l, mid - 1), dfs(mid + 1, r));
        };
        return dfs(0, nums.size() - 1);
    }
};
}

// 解法 2 · 迭代 DFS
// The recursive approach can be converted to an iterative one using an explicit stack. We store pending work items on the stack, where each item contains a node to be filled and the array bounds it should use. This simulates the recursive call stack and processes each subtree systematically without recursion.
// 时间: O(n) 空间:
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/convert-sorted-array-to-binary-search-tree.md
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
    TreeNode* sortedArrayToBST(vector<int>& nums) {
        if (nums.empty()) return nullptr;

        TreeNode* root = new TreeNode(0);
        stack<tuple<TreeNode*, int, int>> stack;
        stack.push({root, 0, (int)nums.size() - 1});

        while (!stack.empty()) {
            auto [node, l, r] = stack.top();
            stack.pop();
            int m = (l + r) / 2;
            node->val = nums[m];

            if (l <= m - 1) {
                node->left = new TreeNode(0);
                stack.push({node->left, l, m - 1});
            }
            if (m + 1 <= r) {
                node->right = new TreeNode(0);
                stack.push({node->right, m + 1, r});
            }
        }

        return root;
    }
};
}

// 解法 3 · 逐项维护状态
// 完整实现位于本题的 C++ 文件。返回处 `return new TreeNode(nums[m], build(nums, l, m - 1), build(nums, m + 1, r))` 给出了这一版最终取值的位置。
// 时间 O(n)，空间 O(log n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/108.%20Convert%20Sorted%20Array%20to%20Binary%20Search%20Tree
namespace method3 {
class Solution {
 public:
  TreeNode* sortedArrayToBST(vector<int>& nums) {
    return build(nums, 0, nums.size() - 1);
  }

 private:
  TreeNode* build(const vector<int>& nums, int l, int r) {
    if (l > r)
      return nullptr;
    const int m = (l + r) / 2;
    return new TreeNode(nums[m], build(nums, l, m - 1), build(nums, m + 1, r));
  }
};
}

using Solution = method1::Solution;

// LeetCode 687 · 最长同值路径 / Longest Univalue Path · Medium
// 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #1326
// https://leetcode.cn/problems/longest-univalue-path/
// DFS、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0687.Longest%20Univalue%20Path/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/687.%20Longest%20Univalue%20Path
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS
// 同值路径可以在某节点拐弯，长度按边计。只做根到叶会漏掉「左右拼起来」的路径。 DFS 返回向下延伸的最长同值边数：孩子同值才加一，否则置 $0$。用 $l+r$ 更新全局答案，向上只传 $max(l,r)$。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树的节点个数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0687.Longest%20Univalue%20Path/README.md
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
    int longestUnivaluePath(TreeNode* root) {
        int ans = 0;
        auto dfs = [&](this auto&& dfs, TreeNode* root) -> int {
            if (!root) {
                return 0;
            }
            int l = dfs(root->left);
            int r = dfs(root->right);
            l = root->left && root->left->val == root->val ? l + 1 : 0;
            r = root->right && root->right->val == root->val ? r + 1 : 0;
            ans = max(ans, l + r);
            return max(l, r);
        };
        dfs(root);
        return ans;
    }
};
}

// 解法 2 · 逐项维护状态
// 完整实现位于本题的 C++ 文件。返回处 `return max(arrowLeft, arrowRight)` 给出了这一版最终取值的位置。
// 时间 O(n)，空间 O(h)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/687.%20Longest%20Univalue%20Path
namespace method2 {
class Solution {
 public:
  int longestUnivaluePath(TreeNode* root) {
    int ans = 0;
    longestUnivaluePathDownFrom(root, ans);
    return ans;
  }

 private:
  int longestUnivaluePathDownFrom(TreeNode* root, int& ans) {
    if (root == nullptr)
      return 0;

    const int l = longestUnivaluePathDownFrom(root->left, ans);
    const int r = longestUnivaluePathDownFrom(root->right, ans);
    const int arrowLeft =
        root->left && root->left->val == root->val ? l + 1 : 0;
    const int arrowRight =
        root->right && root->right->val == root->val ? r + 1 : 0;
    ans = max(ans, arrowLeft + arrowRight);
    return max(arrowLeft, arrowRight);
  }
};
}

using Solution = method1::Solution;

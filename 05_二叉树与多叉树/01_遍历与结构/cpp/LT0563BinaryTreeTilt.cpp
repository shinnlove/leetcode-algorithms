// LeetCode 563 · 二叉树的坡度 / Binary Tree Tilt · Easy
// 配套笔记  ../LT_0563_二叉树与多叉树_二叉树的坡度.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3]] → 1
// 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
// 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1396
// https://leetcode.cn/problems/binary-tree-tilt/
// 递归、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0563.Binary%20Tree%20Tilt/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/563.%20Binary%20Tree%20Tilt
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 递归
// 以 dfs(root) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 坡度是左右子树节点和之差的绝对值，整棵树的坡度是各节点坡度之和。每个节点都需要两棵子树的和，适合后序。 DFS 返回子树节点和，回溯时把 $|l-r|$ 加进答案，并向上返回 $l+r+val$。一次遍历同时求出所有坡度。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0563.Binary%20Tree%20Tilt/README.md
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
    int findTilt(TreeNode* root) {
        int ans = 0;
        auto dfs = [&](this auto&& dfs, TreeNode* root) -> int {
            if (!root) {
                return 0;
            }
            // 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            int l = dfs(root->left), r = dfs(root->right);
            ans += abs(l - r);
            return l + r + root->val;
        };
        dfs(root);
        return ans;
    }
};
}

// 解法 2 · 逐项维护状态
// 时间 O(n)，空间 O(log n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/563.%20Binary%20Tree%20Tilt
namespace method2 {
class Solution {
 public:
  int findTilt(TreeNode* root) {
    int ans = 0;
    sum(root, ans);
    return ans;
  }

 private:
  int sum(TreeNode* root, int& ans) {
    // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
    if (root == nullptr)
      return 0;

    const int l = sum(root->left, ans);
    const int r = sum(root->right, ans);
    // 2. 本轮对 ans 的贡献是 abs(l - r)。手推时保留累加前后的两个值，检查是否多算了一次。
    ans += abs(l - r);
    return root->val + l + r;
  }
};
}

using Solution = method1::Solution;

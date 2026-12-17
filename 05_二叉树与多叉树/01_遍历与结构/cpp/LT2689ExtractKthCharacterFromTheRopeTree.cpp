// LeetCode 2689 · 从 Rope 树中提取第 K 个字符 / Extract Kth Character From The Rope Tree · Easy
// 配套笔记  ../LT_2689_二叉树与多叉树_从_Rope_树中提取第_K_个字符.md
// 手算样例 1（参数列表 → 参考结果）  [[10,4,"abcpoe","g","rta"],6] → "b"
// 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
// 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1660
// https://leetcode.cn/problems/extract-kth-character-from-the-rope-tree/
// DFS、迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2689.Extract%20Kth%20Character%20From%20The%20Rope%20Tree/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2689.%20Extract%20Kth%20Character%20From%20The%20Rope%20Tree
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS
// 绳子树把字符串存在叶上，内部节点用长度描述拼接。要第 $k$ 个字符。树规模允许先还原整串再下标访问，尽管理论上可按长度走单条路径。 DFS：叶返回 $val$，内部返回左右串拼接，最后取 $[k-1]$。
// 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 是树中节点的个数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2600-2699/2689.Extract%20Kth%20Character%20From%20The%20Rope%20Tree/README.md
namespace method1 {
/**
 * Definition for a rope tree node.
 * struct RopeTreeNode {
 *     int len;
 *     string val;
 *     RopeTreeNode *left;
 *     RopeTreeNode *right;
 *     RopeTreeNode() : len(0), val(""), left(nullptr), right(nullptr) {}
 *     RopeTreeNode(string s) : len(0), val(std::move(s)), left(nullptr), right(nullptr) {}
 *     RopeTreeNode(int x) : len(x), val(""), left(nullptr), right(nullptr) {}
 *     RopeTreeNode(int x, RopeTreeNode *left, RopeTreeNode *right) : len(x), val(""), left(left), right(right) {}
 * };
 */
class Solution {
public:
    char getKthCharacter(RopeTreeNode* root, int k) {
        function<string(RopeTreeNode * root)> dfs = [&](RopeTreeNode* root) -> string {
            // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if (root == nullptr) {
                return "";
            }
            if (root->len == 0) {
                return root->val;
            }
            // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            string left = dfs(root->left);
            string right = dfs(root->right);
            return left + right;
        };
        return dfs(root)[k - 1];
    }
};
}

// 解法 2 · 迭代
// 时间 O(n)，空间 O(log n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2689.%20Extract%20Kth%20Character%20From%20The%20Rope%20Tree
namespace method2 {
class Solution {
 public:
  char getKthCharacter(RopeTreeNode* root, int k) {
    if (root->len == 0)
      return root->val[k - 1];
    const int leftLen =
        root->left == nullptr
            ? 0
            : max(root->left->len, static_cast<int>(root->left->val.length()));
    return leftLen >= k ? getKthCharacter(root->left, k)
                        : getKthCharacter(root->right, k - leftLen);
  }
};
}

using Solution = method1::Solution;

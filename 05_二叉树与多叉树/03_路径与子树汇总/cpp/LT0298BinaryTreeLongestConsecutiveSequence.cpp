// LeetCode 298 · 二叉树最长连续序列 / Binary Tree Longest Consecutive Sequence · Medium
// 配套笔记  ../LT_0298_二叉树与多叉树_二叉树最长连续序列.md
// 手算样例 1（参数列表 → 参考结果）  [[1,null,3,2,4,null,null,null,5]] → 3
// 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
// 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #583
// https://leetcode.cn/problems/binary-tree-longest-consecutive-sequence/
// DFS
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0298.Binary%20Tree%20Longest%20Consecutive%20Sequence/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS
// 连续路径是父到子相差 $1$ 的下行链。后序得到左右连续长度，仅当孩子值恰好比根大 $1$ 时才能接上，否则从本结点重新计 $1$。 $dfs$ 返回以当前结点开头的最长连续长度，并全局更新答案。 我们设计一个函数 $dfs(root)$，表示以 $root$ 为连续序列的第一个节点的最长连续序列路径长度。 函数 $dfs(root)$ 的执行过程如下： 如果 $root$ 为空，那么返回 $0$。 否则，我们递归计算 $root$ 的左右子节点，分别得到 $l$ 和 $r$，如果 $root$ 的左子节点和 $root$ 连续，那么 $l$ 的值加 $1$，否则置 $l$ 为 $1$；如果 $root$ 的右子节点和 $root$ 连续，那么 $r$ 的值加 $1$，否则置 $r$ 为 $1$。 然后我们更新答案为 $ans = max(ans, l, r)$，并返回 $max(l, r)$。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0298.Binary%20Tree%20Longest%20Consecutive%20Sequence/README.md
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
    int longestConsecutive(TreeNode* root) {
        int ans = 0;
        function<int(TreeNode*)> dfs = [&](TreeNode* root) {
            if (!root) {
                return 0;
            }
            // 1. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            int l = dfs(root->left) + 1;
            int r = dfs(root->right) + 1;
            if (root->left && root->left->val - root->val != 1) {
                l = 1;
            }
            if (root->right && root->right->val - root->val != 1) {
                r = 1;
            }
            int t = max(l, r);
            // 2. ans 是滚动维护的历史最大值。新候选 t 不能改进时保留原值。
            ans = max(ans, t);
            return t;
        };
        dfs(root);
        return ans;
    }
};
}

// 解法 2 · 逐项维护状态
// 时间 O(n)，辅助 O(h)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/binary-tree-longest-consecutive-sequence.cpp
namespace method2 {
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
    int longestConsecutive(TreeNode* root) {
        int max_len = 0;
        longestConsecutiveHelper(root, &max_len);
        return max_len;
    }

    int longestConsecutiveHelper(TreeNode *root, int *max_len) {
        if (!root) {
            return 0;
        }

        const int left_len = longestConsecutiveHelper(root->left, max_len);
        const int right_len = longestConsecutiveHelper(root->right, max_len);

        int cur_len = 1;
        if (root->left && root->left->val == root->val + 1) {
            // 1. cur_len 是滚动维护的历史最大值。新候选 left_len + 1 不能改进时保留原值。
            cur_len = max(cur_len, left_len + 1);
        }
        if (root->right && root->right->val == root->val + 1) {
            // 2. cur_len 是滚动维护的历史最大值。新候选 right_len + 1 不能改进时保留原值。
            cur_len = max(cur_len, right_len + 1);
        }
        *max_len = max(*max_len, max(cur_len, max(left_len, right_len)));
        return cur_len;
    }
};
}

using Solution = method1::Solution;

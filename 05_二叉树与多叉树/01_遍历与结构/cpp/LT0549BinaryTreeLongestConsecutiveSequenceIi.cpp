// LeetCode 549 · 二叉树最长连续序列 II / Binary Tree Longest Consecutive Sequence II · Medium
// 配套笔记  ../LT_0549_二叉树与多叉树_二叉树最长连续序列_II.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3]] → 2
// 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
// 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1187
// https://leetcode.cn/problems/binary-tree-longest-consecutive-sequence-ii/
// 题解实现、Single traversal
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0549.Binary%20Tree%20Longest%20Consecutive%20Sequence%20II/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/binary-tree-longest-consecutive-sequence-ii.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS
// 路径可以在节点处拐弯，既可递增也可递减，因此不是单向的「父到子」链。对每个节点若再搜索整条路径会重复。 DFS 返回「以该节点为端点、向父方向能延伸的最长递增 / 递减长度」。根据子节点值与当前值的差 $1$ 更新两段长度，答案取 $incr+decr-1$（节点本身计了两次）。向上只回传单侧长度，供父节点拼接。
// n 个树节点，每条边常数次处理，时间 O(n)，辅助 O(n) 上界，递归 DFS 另有 O(树高) 栈。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0549.Binary%20Tree%20Longest%20Consecutive%20Sequence%20II/README.md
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
    int ans;

    int longestConsecutive(TreeNode* root) {
        ans = 0;
        dfs(root);
        return ans;
    }

    vector<int> dfs(TreeNode* root) {
        if (!root) return {0, 0};
        int incr = 1, decr = 1;
        // 1. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
        auto left = dfs(root->left);
        auto right = dfs(root->right);
        if (root->left) {
            if (root->left->val + 1 == root->val) incr = left[0] + 1;
            if (root->left->val - 1 == root->val) decr = left[1] + 1;
        }
        if (root->right) {
            // 2. incr 是滚动维护的历史最大值。新候选 right[0] + 1 不能改进时保留原值。
            if (root->right->val + 1 == root->val) incr = max(incr, right[0] + 1);
            if (root->right->val - 1 == root->val) decr = max(decr, right[1] + 1);
        }
        // 3. ans 是滚动维护的历史最大值。新候选 incr + decr - 1 不能改进时保留原值。
        ans = max(ans, incr + decr - 1);
        return {incr, decr};
    }
};
}

// 解法 2 · Single traversal
// We can find the longest consecutive path in a single traversal by tracking two values at each node: the length of the longest increasing path going down and the length of the longest decreasing path going down. A node can potentially be the turning point where an increasing path from one subtree meets a decreasing path from the other, forming a complete consecutive sequence. By combining these two lengths at each node, we f…
// 时间: O(n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/binary-tree-longest-consecutive-sequence-ii.md
namespace method2 {
class Solution {
private:
    int maxval = 0;

    vector<int> longestPath(TreeNode* root) {
        // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
        if (root == nullptr) {
            return {0, 0};
        }

        int inr = 1, dcr = 1;

        if (root->left != nullptr) {
            vector<int> left = longestPath(root->left);
            if (root->val == root->left->val + 1) {
                dcr = left[1] + 1;
            } else if (root->val == root->left->val - 1) {
                inr = left[0] + 1;
            }
        }

        if (root->right != nullptr) {
            vector<int> right = longestPath(root->right);
            if (root->val == root->right->val + 1) {
                // 2. dcr 是滚动维护的历史最大值。新候选 right[1] + 1 不能改进时保留原值。
                dcr = max(dcr, right[1] + 1);
            } else if (root->val == root->right->val - 1) {
                // 3. inr 是滚动维护的历史最大值。新候选 right[0] + 1 不能改进时保留原值。
                inr = max(inr, right[0] + 1);
            }
        }

        maxval = max(maxval, dcr + inr - 1);

        return {inr, dcr};
    }

public:
    int longestConsecutive(TreeNode* root) {
        longestPath(root);
        return maxval;
    }
};
}

using Solution = method1::Solution;

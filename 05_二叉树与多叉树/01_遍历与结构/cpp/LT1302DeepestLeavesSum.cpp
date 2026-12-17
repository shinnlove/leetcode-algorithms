// LeetCode 1302 · 层数最深叶子节点的和 / Deepest Leaves Sum · Medium
// 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1195
// https://leetcode.cn/problems/deepest-leaves-sum/
// BFS、DFS
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1302.Deepest%20Leaves%20Sum/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · BFS
// 最深一层叶子的和，可以先求树高再扫一遍累加，但两次遍历并无必要。层序遍历按深度推进，每一层的节点值和都可以在出队时当场求出。 队列为空时所记录的那一层，恰为最深一层。为此用队列存放当前层，逐层覆盖 $ans$，遍历结束时 $ans$ 即为最深叶子之和。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是树中节点的数目。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1302.Deepest%20Leaves%20Sum/README.md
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
    int deepestLeavesSum(TreeNode* root) {
        int ans = 0;
        queue<TreeNode*> q{{root}};
        while (!q.empty()) {
            ans = 0;
            for (int k = q.size(); k; --k) {
                // 从队首取出待扩展状态；新发现的状态从队尾加入。
                TreeNode* node = q.front();
                q.pop();
                ans += node->val;
                if (node->left) {
                    q.push(node->left);
                }
                if (node->right) {
                    q.push(node->right);
                }
            }
        }
        return ans;
    }
};
}

// 解法 2 · DFS
// 广度优先需要与最宽一层成正比的额外空间。若改为递归，只需在下降时携带深度：等于当前最大深度则累加，超过则重置和与最大深度。一次遍历即可同时维护最深叶子之和。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是树中节点的数目。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1302.Deepest%20Leaves%20Sum/README.md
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
    int deepestLeavesSum(TreeNode* root) {
        int mx = 0, ans = 0;
        auto dfs = [&](this auto&& dfs, TreeNode* root, int i) {
            if (!root) {
                return;
            }
            if (i == mx) {
                ans += root->val;
            } else if (i > mx) {
                mx = i;
                ans = root->val;
            }
            dfs(root->left, i + 1);
            dfs(root->right, i + 1);
        };
        dfs(root, 1);
        return ans;
    }
};
}

// 解法 3 · 前缀和
// 完整实现位于本题的 C++ 文件。返回处 `return x + y->val` 给出了这一版最终取值的位置。
// 时间 O(n)，辅助 O(w)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/deepest-leaves-sum.cpp
namespace method3 {
// Time:  O(n)
// Space: O(w)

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
    int deepestLeavesSum(TreeNode* root) {
        vector<TreeNode *> curr = {root}, prev;
        while (!curr.empty()) {
            prev = move(curr);
            for (const auto& p : prev) {
                for (const auto& child : {p->left, p->right}) {
                    if (child) {
                        curr.emplace_back(child);
                    }
                }
            }
        }
        return accumulate(prev.cbegin(), prev.cend(), 0,
                          [](const auto& x, const auto& y) {
                              return x + y->val;
                          });
    }
};
}

using Solution = method1::Solution;

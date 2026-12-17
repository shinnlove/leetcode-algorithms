// LeetCode 1339 · 分裂二叉树的最大乘积 / Maximum Product of Splitted Binary Tree · Medium
// 配套笔记  ../LT_1339_二叉树与多叉树_分裂二叉树的最大乘积.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5,6]] → 110
// 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
// 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #629
// https://leetcode.cn/problems/maximum-product-of-splitted-binary-tree/
// 两次 DFS、状态遍历
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1339.Maximum%20Product%20of%20Splitted%20Binary%20Tree/README.md
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/174/c/1339.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 两次 DFS
// 删一条边把树分成两棵，最大化子树和之积。枚举边时若每次重算两棵和，会到平方级。整树和 $s$ 固定后，一条边对应的乘积就是 $t × (s-t)$，其中 $t$ 是一侧子树和。先 DFS 求 $s$，再 DFS 枚举每个子树和并更新乘积。 我们可以用两次 DFS 来解决这个问题。 第一次，我们用一个 $sum(root)$ 函数递归求出整棵树所有节点的和，记为 $s$。 第二次，我们用一个 $dfs(root)$ 函数递归遍历每个节点，求出以当前节点为根的子树的节点和 $t$，那么当前节点与其父节点分裂后两棵子树的节点和分别为 $t$ 和 $s - t$，它们的乘积为 $t × (s - t)$，我们遍历所有节点，求出乘积的最大值，即为答案。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1339.Maximum%20Product%20of%20Splitted%20Binary%20Tree/README.md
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
    int maxProduct(TreeNode* root) {
        using ll = long long;
        ll ans = 0;
        const int mod = 1e9 + 7;

        auto sum = [&](this auto&& sum, TreeNode* root) -> ll {
            if (!root) {
                return 0;
            }
            return root->val + sum(root->left) + sum(root->right);
        };

        ll s = sum(root);

        auto dfs = [&](this auto&& dfs, TreeNode* root) -> ll {
            if (!root) {
                return 0;
            }
            // 1. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            ll t = root->val + dfs(root->left) + dfs(root->right);
            if (t < s) {
                // 2. ans 是滚动维护的历史最大值。新候选 t * (s - t) 不能改进时保留原值。
                ans = max(ans, t * (s - t));
            }
            return t;
        };

        dfs(root);
        return ans % mod;
    }
};
}

// 解法 2 · 逐项维护状态
// n 个节点各处理常数次。时间 O(n)，显式路径或调用栈最坏 O(n)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/174/c/1339.md
namespace method2 {
class Solution {
public:
    int maxProduct(TreeNode* root) {
        auto dfs1 = [&](this auto&& dfs1, TreeNode* node) -> int {
            // 1. 处理 node 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
            if (node == nullptr) {
                return 0;
            }
            return node->val + dfs1(node->left) + dfs1(node->right);
        };
        long long total = dfs1(root);

        long long ans = 0;
        auto dfs2 = [&](this auto&& dfs2, TreeNode* node) -> int {
            if (node == nullptr) {
                return 0;
            }
            int s = node->val + dfs2(node->left) + dfs2(node->right);
            // 2. ans 是滚动维护的历史最大值。新候选 s * (total - s) 不能改进时保留原值。
            ans = max(ans, s * (total - s));
            return s;
        };
        dfs2(root);

        return ans % 1'000'000'007;
    }
};
}

using Solution = method1::Solution;

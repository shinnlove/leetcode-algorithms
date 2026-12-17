// LeetCode 1457 · 二叉树中的伪回文路径 / Pseudo-Palindromic Paths in a Binary Tree · Medium
// 配套笔记  ../LT_1457_二叉树与多叉树_二叉树中的伪回文路径.md
// 手算样例 1（参数列表 → 参考结果）  [[2,3,1,3,1,null,1]] → 2
// 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
// 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #1713
// https://leetcode.cn/problems/pseudo-palindromic-paths-in-a-binary-tree/
// DFS + 位运算、显式栈 + 位运算、深度优先搜索
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1457.Pseudo-Palindromic%20Paths%20in%20a%20Binary%20Tree/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/pseudo-palindromic-paths-in-a-binary-tree.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS + 位运算
// 以 dfs(root, 0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 路径可重排成回文，当且仅当奇数次字符至多一个。节点值在 $1$～ $9$， $n≤ 10^5$，用 $10$ 位掩码的异或记录奇偶。 走到叶子时若 $mask$ 至多一位为 $1$（即 $mask\&(mask-1)=0$）则计一条。DFS 下传掩码，左右子树方案相加。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1457.Pseudo-Palindromic%20Paths%20in%20a%20Binary%20Tree/README.md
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
    int pseudoPalindromicPaths(TreeNode* root) {
        function<int(TreeNode*, int)> dfs = [&](TreeNode* root, int mask) {
            if (!root) {
                return 0;
            }
            mask ^= 1 << root->val;
            if (!root->left && !root->right) {
                return (mask & (mask - 1)) == 0 ? 1 : 0;
            }
            // 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            return dfs(root->left, mask) + dfs(root->right, mask);
        };
        return dfs(root, 0);
    }
};
}

// 解法 2 · 显式栈 + 位运算
// 一条从根到叶子的路径能重排成回文，当且仅当奇数次出现的数字至多一个。结点值只在 $1$ 到 $9$， $n$ 可以到 $10^5$，用一个 $10$ 位掩码的异或记下每个数字出现次数的奇偶。 走到叶子时检查掩码，再把左右子树的方案数相加，递归就能数完。搜索先进入左孩子，一条左链的长度可以到 $n$，调用栈会在叶子判定之前溢出。掩码只依赖从根到当前结点的路径，左右孩子互不影响。 因此把结点和到达它之前的掩码放进显式栈。弹出后把当前值异或进掩码；叶子上若 $mask \& (mask-1) = 0$ 就计一条，否则先压右孩子再压左孩子，都带上更新后的掩码。 每个结点入栈一次，叶子上的计数之和就是伪回文路径的条数。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1457.Pseudo-Palindromic%20Paths%20in%20a%20Binary%20Tree/README.md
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
    int pseudoPalindromicPaths(TreeNode* root) {
        int ans = 0;
        vector<pair<TreeNode*, int>> stk;
        stk.emplace_back(root, 0);
        while (!stk.empty()) {
            auto [node, mask] = stk.back();
            stk.pop_back();
            if (!node) {
                continue;
            }
            mask ^= 1 << node->val;
            if (!node->left && !node->right) {
                ans += (mask & (mask - 1)) == 0;
            } else {
                stk.emplace_back(node->right, mask);
                stk.emplace_back(node->left, mask);
            }
        }
        return ans;
    }
};
}

// 解法 3 · 深度优先搜索
// 以 dfs(root, count, odd) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// A path can form a palindrome if at most one digit has an odd count (that digit would go in the middle). As we traverse from root to leaf, we track the count of each digit and maintain a running count of how many digits have odd frequency. At each leaf, we check if the odd count is at most `1`.
// 时间: O(n) 空间: O(h) for recursion stack.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/pseudo-palindromic-paths-in-a-binary-tree.md
namespace method3 {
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
    int pseudoPalindromicPaths(TreeNode* root) {
        unordered_map<int, int> count;
        int odd = 0;
        return dfs(root, count, odd);
    }

private:
    int dfs(TreeNode* cur, unordered_map<int, int>& count, int& odd) {
        if (!cur) return 0;

        count[cur->val]++;
        int odd_change = (count[cur->val] % 2 == 1) ? 1 : -1;
        odd += odd_change;

        int res;
        if (!cur->left && !cur->right) {
            res = (odd <= 1) ? 1 : 0;
        } else {
            res = dfs(cur->left, count, odd) + dfs(cur->right, count, odd);
        }

        odd -= odd_change;
        count[cur->val]--;
        return res;
    }
};
}

using Solution = method1::Solution;

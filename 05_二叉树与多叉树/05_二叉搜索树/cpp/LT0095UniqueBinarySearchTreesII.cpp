// LeetCode 95 · 不同的二叉搜索树 II / Unique Binary Search Trees II · Medium
// 配套笔记  ../LT_0095_二叉树与多叉树_不同的二叉搜索树_II.md
// 手算样例 1（参数列表 → 参考结果）  [3] → [[1,null,2,null,3],[1,null,3,2],[2,1,3],[3,1,null,null,2],[3,2,null,1]]
// 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
// 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #551
// https://leetcode.cn/problems/unique-binary-search-trees-ii/
// DFS、递归、动态规划 (自顶向下)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0095.Unique%20Binary%20Search%20Trees%20II/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/unique-binary-search-trees-ii.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS
// 以 dfs(i, v - 1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 要枚举 $1..n$ 能构成的全部二叉搜索树。一旦选定根 $v$，左子树只能用 $[1, v-1]$，右子树只能用 $[v+1, n]$，左右彼此独立。因此可以按区间切分：枚举根，递归生成左右所有形态，再做笛卡尔积；空区间对应一棵空树。 $n ≤ 8$，卡特兰数不大，直接搜索即可。 我们设计一个函数 $dfs(i, j)$，返回由 $[i, j]$ 组成的所有可行的二叉搜索树，那么答案就是 $dfs(1, n)$。 函数 $dfs(i, j)$ 的执行步骤如下： 1. 如果 $i > j$，那么说明此时没有数字可以构成二叉搜索树，返回由一个空节点组成的列表。
// 时间复杂度 O(n × G(n))，空间复杂度 O(n × G(n))。其中 G(n) 是卡特兰数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0095.Unique%20Binary%20Search%20Trees%20II/README.md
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
    vector<TreeNode*> generateTrees(int n) {
        function<vector<TreeNode*>(int, int)> dfs = [&](int i, int j) {
            if (i > j) {
                return vector<TreeNode*>{nullptr};
            }
            vector<TreeNode*> ans;
            for (int v = i; v <= j; ++v) {
                auto left = dfs(i, v - 1);
                auto right = dfs(v + 1, j);
                for (auto l : left) {
                    for (auto r : right) {
                        ans.push_back(new TreeNode(v, l, r));
                    }
                }
            }
            return ans;
        };
        return dfs(1, n);
    }
};
}

// 解法 2 · 递归
// To generate all unique BSTs with values from `1` to `n`, we pick each value as the root and recursively generate all possible left and right subtrees. When `val` is the root, values `1` to `val-1` form the left subtree and values `val+1` to `n` form the right subtree. We combine every `leftTree` with every `rightTree` to create all unique trees with that root.
// 时间: O(\frac {4 ^ n}{√ {n}}) 空间:
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/unique-binary-search-trees-ii.md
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
    vector<TreeNode*> generateTrees(int n) {
        return generate(1, n);
    }

private:
    vector<TreeNode*> generate(int left, int right) {
        if (left > right) return {nullptr};

        vector<TreeNode*> res;
        for (int val = left; val <= right; val++) {
            vector<TreeNode*> leftTrees = generate(left, val - 1);
            vector<TreeNode*> rightTrees = generate(val + 1, right);

            for (auto& leftTree : leftTrees) {
                for (auto& rightTree : rightTrees) {
                    res.push_back(new TreeNode(val, leftTree, rightTree));
                }
            }
        }
        return res;
    }
};
}

// 解法 3 · 动态规划 (自顶向下)
// The recursive solution recomputes the same ranges multiple times. For example, `generate(2, 4)` might be called from different parent recursions. We can cache results for each `(left, right)` pair to avoid regenerating the same subtrees.
// 时间: O(\frac {4 ^ n}{√ {n}}) 空间:
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/unique-binary-search-trees-ii.md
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
    vector<vector<vector<TreeNode*>>> dp;

    vector<TreeNode*> generateTrees(int n) {
        dp.resize(n + 1, vector<vector<TreeNode*>>(n + 1));
        return generate(1, n);
    }

private:
    vector<TreeNode*> generate(int left, int right) {
        if (left > right) return {nullptr};
        if (!dp[left][right].empty()) return dp[left][right];

        vector<TreeNode*> res;
        for (int val = left; val <= right; val++) {
            for (auto& leftTree : generate(left, val - 1)) {
                for (auto& rightTree : generate(val + 1, right)) {
                    res.push_back(new TreeNode(val, leftTree, rightTree));
                }
            }
        }
        return dp[left][right] = res;
    }
};
}

using Solution = method1::Solution;

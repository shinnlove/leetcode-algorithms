// LeetCode 894 · 所有可能的真二叉树 / All Possible Full Binary Trees · Medium
// 配套笔记  ../LT_0894_二叉树与多叉树_所有可能的真二叉树.md
// 手算样例 2（参数列表 → 参考结果）  [3] → [[0,0,0]]
// 自测  用只有右孩子的树试推。缺失的左孩子和已经读完输入是两种不同情况。
// 05_二叉树与多叉树 / 04_构造序列化与重建 · 全局 #893
// https://leetcode.cn/problems/all-possible-full-binary-trees/
// 记忆化搜索、递归、递归 (优化)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0894.All%20Possible%20Full%20Binary%20Trees/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/all-possible-full-binary-trees.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 记忆化搜索
// 以 dfs(i) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 满二叉树每个结点有 $0$ 或 $2$ 个孩子，结点数 $n≤ 20$。偶数个结点无法构成，奇数时可枚举左子结点个数。 记忆化 $dfs(n)$：根占一个，剩余 $n-1$ 分给左右。对每对左右子树的笛卡尔积挂到新根上。 $n=1$ 只有单结点。 如果 $n=1$，直接返回单个节点的列表。 如果 $n \gt 1$，我们可以枚举左子树的节点数量 $i$，那么右子树的节点数量为 $n-1-i$。对于每种情况，我们递归地构造左子树和右子树的所有可能的真二叉树。然后将左子树和右子树两两组合，得到所有可能的真二叉树。 此过程可以用记忆化搜索，避免重复计算。
// 时间复杂度 O(\frac{2^n}{√{n}})，空间复杂度 O(\frac{2^n}{√{n}})。其中 n 是节点数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0894.All%20Possible%20Full%20Binary%20Trees/README.md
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
    vector<TreeNode*> allPossibleFBT(int n) {
        vector<vector<TreeNode*>> f(n + 1);
        function<vector<TreeNode*>(int)> dfs = [&](int n) -> vector<TreeNode*> {
            if (f[n].size()) {
                return f[n];
            }
            if (n == 1) {
                return vector<TreeNode*>{new TreeNode()};
            }
            vector<TreeNode*> ans;
            for (int i = 0; i < n - 1; ++i) {
                int j = n - 1 - i;
                for (auto left : dfs(i)) {
                    for (auto right : dfs(j)) {
                        ans.push_back(new TreeNode(0, left, right));
                    }
                }
            }
            return f[n] = ans;
        };
        return dfs(n);
    }
};
}

// 解法 2 · 递归
// A full binary tree has every node with either 0 or 2 children. If we have `n` nodes, one becomes the root, and we split the remaining `n-1` nodes between the left and right subtrees. Each subtree must also be a full binary tree. We try all possible ways to distribute `n-1` nodes between left and right. For each valid split, we recursively generate all possible left subtrees and all possible right subtrees, then combine each…
// 时间: O(2 ^ n) 空间: O(n * 2 ^ n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/all-possible-full-binary-trees.md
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
    vector<TreeNode*> allPossibleFBT(int n) {
        return backtrack(n);
    }

private:
    vector<TreeNode*> backtrack(int n) {
        if (n == 0) {
            return {};
        }
        if (n == 1) {
            return {new TreeNode(0)};
        }

        vector<TreeNode*> res;
        for (int l = 0; l < n; l++) {
            int r = n - 1 - l;
            vector<TreeNode*> leftTrees = backtrack(l);
            vector<TreeNode*> rightTrees = backtrack(r);

            for (auto& t1 : leftTrees) {
                for (auto& t2 : rightTrees) {
                    res.push_back(new TreeNode(0, t1, t2));
                }
            }
        }
        return res;
    }
};
}

// 解法 3 · 递归 (优化)
// A full binary tree with `n` nodes only exists when `n` is odd. Every full binary tree has one root plus pairs of nodes in the subtrees, so the total must be odd. This lets us prune impossible cases immediately. Additionally, we only need to try odd values for the `left` subtree size since each subtree must also form a valid full binary tree (requiring an odd count). This cuts the search space roughly in half.
// 时间: O(2 ^ n) 空间: O(n * 2 ^ n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/all-possible-full-binary-trees.md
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
    vector<TreeNode*> allPossibleFBT(int n) {
        if (n % 2 == 0) {
            return {};
        }
        if (n == 1) {
            return {new TreeNode(0)};
        }

        vector<TreeNode*> res;
        for (int left = 1; left < n; left += 2) {
            vector<TreeNode*> leftSubTree = allPossibleFBT(left);
            vector<TreeNode*> rightSubTree = allPossibleFBT(n - 1 - left);
            for (auto& l : leftSubTree) {
                for (auto& r : rightSubTree) {
                    TreeNode* root = new TreeNode(0, l, r);
                    res.push_back(root);
                }
            }
        }
        return res;
    }
};
}

using Solution = method1::Solution;

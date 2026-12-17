// LeetCode 1123 · 最深叶节点的最近公共祖先 / Lowest Common Ancestor of Deepest Leaves · Medium
// 配套笔记  ../LT_1123_二叉树与多叉树_最深叶节点的最近公共祖先.md
// 手算样例 1（参数列表 → 参考结果）  [[3,5,1,6,2,0,8,null,null,7,4]] → [2,7,4]
// 自测  画一棵退化为链的树，检查目标是否可以是起点自身，以及需要区分值相同的节点还是节点对象。
// 05_二叉树与多叉树 / 02_公共祖先与树上关系 · 全局 #667
// https://leetcode.cn/problems/lowest-common-ancestor-of-deepest-leaves/
// DFS
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1123.Lowest%20Common%20Ancestor%20of%20Deepest%20Leaves/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS
// 以 dfs(root) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 最深叶的 LCA 由左右子树的深度关系决定：较深一侧的答案仍在该侧；两侧深度相同则当前结点即为 LCA。一次后序 DFS 同时返回「该子树最深叶的 LCA」与「深度」，比较左右深度即可上推，无需先找齐最深叶再另求 LCA。 我们设计一个函数 $dfs(root)$，它将返回一个二元组 $(l, d)$，其中 $l$ 是节点 $root$ 的最深公共祖先，而 $d$ 是节点 $root$ 的深度。函数 $dfs(root)$ 的执行逻辑如下： - 如果 $root$ 为空，则返回二元组 $(None, 0)$； - 否则，我们递归调用 $dfs(root.left)$ 和 $dfs(root.right)$，得到二元组 $(l, d_1)$ 和 $(r, d_2)$。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1123.Lowest%20Common%20Ancestor%20of%20Deepest%20Leaves/README.md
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
    TreeNode* lcaDeepestLeaves(TreeNode* root) {
        auto dfs = [&](this auto&& dfs, TreeNode* root) -> pair<TreeNode*, int> {
            if (!root) {
                return {nullptr, 0};
            }
            // 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            auto [l, d1] = dfs(root->left);
            auto [r, d2] = dfs(root->right);
            if (d1 > d2) {
                return {l, d1 + 1};
            }
            if (d1 < d2) {
                return {r, d2 + 1};
            }
            return {root, d1 + 1};
        };
        return dfs(root).first;
    }
};
}

// 解法 2 · 逐项维护状态
// 时间 O(n)，辅助 O(h)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/lowest-common-ancestor-of-deepest-leaves.cpp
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
    TreeNode* lcaDeepestLeaves(TreeNode* root) {
        return lcaDeepestLeavesHelper(root).second;
    }

private:
    pair<int, TreeNode*> lcaDeepestLeavesHelper(TreeNode *root) {
        if (!root) {
            return {0, nullptr};
        }
        const auto& [d1, lca1] = lcaDeepestLeavesHelper(root->left);
        const auto& [d2, lca2] = lcaDeepestLeavesHelper(root->right);
        // 边界自测  令 d1 恰好等于 d2，不会进入这一分支。若改变比较符号，最小反例是什么？
        if (d1 > d2) {
            return {d1 + 1, lca1};
        }
        if (d1 < d2) {
            return {d2 + 1, lca2};
        }
        return {d1 + 1, root};
    }
};
}

using Solution = method1::Solution;

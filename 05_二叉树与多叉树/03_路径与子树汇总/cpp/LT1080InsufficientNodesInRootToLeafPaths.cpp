// LeetCode 1080 · 根到叶路径上的不足节点 / Insufficient Nodes in Root to Leaf Paths · Medium
// 配套笔记  ../LT_1080_二叉树与多叉树_根到叶路径上的不足节点.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,-99,-99,7,8,9,-99,-99,12,13,-99,14],1] → [1,2,3,4,null,null,7,8,9,null,14]
// 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
// 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #1273
// https://leetcode.cn/problems/insufficient-nodes-in-root-to-leaf-paths/
// 递归
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1080.Insufficient%20Nodes%20in%20Root%20to%20Leaf%20Paths/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 递归
// 要删掉所有根到叶路径和小于 $limit$ 的节点。从叶往上：一条路径的合法性在叶子才能判定，父节点仅当左右都删光时才失去存在意义。 $n≤ 5000$，一次后序即可。 下行时把 $limit$ 减去当前值。叶子在剩余 $limit>0$ 时删除。内部节点先处理左右孩子，若两边都空则自身也删。 返回新的子树根，可能为空。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点个数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1080.Insufficient%20Nodes%20in%20Root%20to%20Leaf%20Paths/README.md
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
    TreeNode* sufficientSubset(TreeNode* root, int limit) {
        if (!root) {
            return nullptr;
        }
        limit -= root->val;
        if (!root->left && !root->right) {
            return limit > 0 ? nullptr : root;
        }
        root->left = sufficientSubset(root->left, limit);
        root->right = sufficientSubset(root->right, limit);
        return !root->left && !root->right ? nullptr : root;
    }
};
}

using Solution = method1::Solution;

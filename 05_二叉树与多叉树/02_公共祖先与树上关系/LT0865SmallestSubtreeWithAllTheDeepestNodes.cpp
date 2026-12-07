// LeetCode 865 · 具有所有最深节点的最小子树 / Smallest Subtree with all the Deepest Nodes · Medium
// 05_二叉树与多叉树 / 02_公共祖先与树上关系 · 全局 #872
// https://leetcode.cn/problems/smallest-subtree-with-all-the-deepest-nodes/
// 递归
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0865.Smallest%20Subtree%20with%20all%20the%20Deepest%20Nodes/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 递归
// 要包含全部最深叶的最小子树，即这些叶的最近公共祖先。先求深度再找 LCA 需要两遍；一次后序即可同时返回「候选根」与深度。 左右深度不等则答案在更深一侧；相等则当前结点正好盖住两侧最深叶。空结点深度为 $0$。 我们设计一个函数 $dfs(root)$，返回以 $root$ 为根的子树中，包含所有最深节点的最小子树，以及以 $root$ 为根的子树的深度。 函数 $dfs(root)$ 的执行过程如下： - 如果 $root$ 为空，返回 $null$ 和 $0$。 - 否则，递归计算 $root$ 的左子树和右子树的最小子树以及深度，分别为 $l$ 和 $l_d$ 以及 $r$ 和 $r_d$。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树的节点个数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0865.Smallest%20Subtree%20with%20all%20the%20Deepest%20Nodes/README.md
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
    TreeNode* subtreeWithAllDeepest(TreeNode* root) {
        using pti = pair<TreeNode*, int>;
        auto dfs = [&](this auto&& dfs, TreeNode* root) -> pti {
            if (!root) {
                return {nullptr, 0};
            }
            auto [l, ld] = dfs(root->left);
            auto [r, rd] = dfs(root->right);
            if (ld > rd) {
                return {l, ld + 1};
            }
            if (ld < rd) {
                return {r, rd + 1};
            }
            return {root, ld + 1};
        };
        return dfs(root).first;
    }
};
}

// 解法 2 · 逐项维护状态
// 完整实现位于本题的 C++ 文件。返回处 `return {max(l.first, r.first) + 1, (l.first == r.first) ? root : ((l.first > r.first) ? l.second : r.second)}` 给出了这一版最终取值的位置。
// 树有 n 个节点。遍历、建父映射或逐层处理的时间 O(n)，显式存储或递归栈保守上界 O(n)；只沿祖先链维护状态时为 O(h)。
// 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/800-899/865.%20Smallest%20Subtree%20with%20all%20the%20Deepest%20Nodes%20%E5%85%B7%E6%9C%89%E6%89%80%E6%9C%89%E6%9C%80%E6%B7%B1%E8%8A%82%E7%82%B9%E7%9A%84%E6%9C%80%E5%B0%8F%E5%AD%90%E6%A0%91.md
namespace method2 {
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
    TreeNode* subtreeWithAllDeepest(TreeNode* root) {
        return getDepth(root).second;
    }
private:
    //return <max depth, max depth's node>
    pair<int, TreeNode*> getDepth(TreeNode* root) { 
        if (!root) return {-1, nullptr};
        auto l = getDepth(root->left);
        auto r = getDepth(root->right);
        return {max(l.first, r.first) + 1, (l.first == r.first) ? root : ((l.first > r.first) ? l.second : r.second)};
    }
};
}

using Solution = method1::Solution;

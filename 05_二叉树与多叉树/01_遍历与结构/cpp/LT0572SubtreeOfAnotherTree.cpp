// LeetCode 572 · 另一棵树的子树 / Subtree of Another Tree · Easy
// 配套笔记  ../LT_0572_二叉树与多叉树_另一棵树的子树.md
// 在每个候选根做同树判断。
// 手算样例 1（参数列表 → 参考结果）  [[3,4,5,1,2],[4,1,2]] → true
// 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
// 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #316
// https://leetcode.cn/problems/subtree-of-another-tree/
// DFS
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0572.Subtree%20of%20Another%20Tree/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS
// 判断 $subRoot$ 是否等于 $root$ 的某一棵子树。对每个节点做一次树相等比较，最坏 $O(mn)$，在本题规模下可接受。 $same$ 同时走两棵树比较结构与值。外层 DFS 在每个节点调用 $same$，命中即返回真。先比根再比左右，短路失败分支。 我们定义一个辅助函数 $same(p, q)$，用于判断以 $p$ 为根节点的树和以 $q$ 为根节点的树是否相等。如果两棵树的根节点的值相等，并且它们的左子树和右子树也分别相等，那么这两棵树是相等的。 在 $isSubtree(root, subRoot)$ 函数中，我们首先判断 $root$ 是否为空，如果为空，则返回 $false$。否则，我们判断 $root$ 和 $subRoot$ 是否相等，如果相等，则返回 $true$。否则，我们递归地判断 $root$ 的左子树和右子树是否包含 $subRoot$。
// 时间复杂度 O(nm)，空间复杂度 O(n)。其中 n 和 m 分别是树 root 和树 subRoot 的节点个数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0572.Subtree%20of%20Another%20Tree/README.md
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
    bool isSubtree(TreeNode* root, TreeNode* subRoot) {
        if (!root) {
            return false;
        }
        return same(root, subRoot) || isSubtree(root->left, subRoot) || isSubtree(root->right, subRoot);
    }

    bool same(TreeNode* p, TreeNode* q) {
        if (!p || !q) {
            return p == q;
        }
        return p->val == q->val && same(p->left, q->left) && same(p->right, q->right);
    }
};
}

using Solution = method1::Solution;

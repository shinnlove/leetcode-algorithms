// LeetCode 1022 · 从根到叶的二进制数之和 / Sum of Root To Leaf Binary Numbers · Easy
// 配套笔记  ../LT_1022_二叉树与多叉树_从根到叶的二进制数之和.md
// 手算样例 1（参数列表 → 参考结果）  [[1,0,1,0,1,0,1]] → 22
// 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
// 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #604
// https://leetcode.cn/problems/sum-of-root-to-leaf-binary-numbers/
// 递归
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1022.Sum%20of%20Root%20To%20Leaf%20Binary%20Numbers/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 递归
// 以 dfs(root, 0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 先列出根到叶的每条路径再把二进制转成整数相加， $n≤ 1000$ 可行，但路径要额外存储。从根走下时，路径值满足 $t≤ftarrow 2t+val$，到达叶子即可结算。 空节点贡献 $0$；左右皆空视为叶子，返回当前 $t$；否则把同一 $t$ 交给左右子树相加。 深度优先带着路径值下行，每个节点访问一次。 我们设计一个递归函数 $dfs(root, t)$，它接收两个参数：当前节点 $root$ 和当前节点的父节点对应的二进制数 $t$。函数的返回值是从当前节点到叶子节点的路径所表示的二进制数之和。答案即为 $dfs(root, 0)$。 递归函数的逻辑如下： - 如果当前节点 $root$ 为空，则返回 $0$，否则计算当前节点对应的二进制数 $t$，即 $t = t \ll 1 | root.val$。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。对每个节点访问一次；递归栈需要 O(n) 的空间。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1022.Sum%20of%20Root%20To%20Leaf%20Binary%20Numbers/README.md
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
    int sumRootToLeaf(TreeNode* root) {
        auto dfs = [&](this auto&& dfs, TreeNode* root, int x) -> int {
            if (!root) {
                return 0;
            }
            x = x << 1 | root->val;
            if (root->left == root->right) {
                return x;
            }
            // 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            return dfs(root->left, x) + dfs(root->right, x);
        };
        return dfs(root, 0);
    }
};
}

// 解法 2 · 逐项维护状态
// 时间 O(n)，辅助 O(h)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/sum-of-root-to-leaf-binary-numbers.cpp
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
    int sumRootToLeaf(TreeNode* root) {
        return sumRootToLeafHelper(root, 0);
    }

private:
    int sumRootToLeafHelper(TreeNode* root, int val) {
        static const int M = 1e9 + 7;
        if (!root) {
            return 0;
        }
        val = (val * 2 + root->val) % M;
        if (!root->left && !root->right) {
            return val;
        }
        return (sumRootToLeafHelper(root->left, val) +
                sumRootToLeafHelper(root->right, val)) % M;
    }
};
}

using Solution = method1::Solution;

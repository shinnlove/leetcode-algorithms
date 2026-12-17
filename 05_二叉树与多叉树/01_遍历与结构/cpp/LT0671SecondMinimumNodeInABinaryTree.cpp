// LeetCode 671 · 二叉树中第二小的节点 / Second Minimum Node In a Binary Tree · Easy
// 配套笔记  ../LT_0671_二叉树与多叉树_二叉树中第二小的节点.md
// 手算样例 1（参数列表 → 参考结果）  [[2,2,5,null,null,5,7]] → 5
// 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
// 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1277
// https://leetcode.cn/problems/second-minimum-node-in-a-binary-tree/
// DFS
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0671.Second%20Minimum%20Node%20In%20a%20Binary%20Tree/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS
// 特殊二叉树中每个内点等于两子之一的较小者，求严格次小值。不必排序整树。 根值即全局最小。DFS 收集所有大于根的节点，取其中最小者；没有则返回 $-1$。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0671.Second%20Minimum%20Node%20In%20a%20Binary%20Tree/README.md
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
    int ans = -1;

    int findSecondMinimumValue(TreeNode* root) {
        dfs(root, root->val);
        return ans;
    }

    void dfs(TreeNode* root, int val) {
        if (!root) return;
        // 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
        dfs(root->left, val);
        dfs(root->right, val);
        if (root->val > val) ans = ans == -1 ? root->val : min(ans, root->val);
    }
};
}

// 解法 2 · 堆、哈希集合
// 时间 O(n)，辅助 O(h)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/second-minimum-node-in-a-binary-tree.cpp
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
    int findSecondMinimumValue(TreeNode* root) {
        set<int> bst;
        findSecondMinimumValueHelper(root, &bst);
        if (bst.size() < 2) {
            return -1;
        } 
        return *bst.rbegin();
    }

private:
    void findSecondMinimumValueHelper(TreeNode* root, set<int> *bst) {
        if (!root) {
            return;
        }
        bst->emplace(root->val);
        if (bst->size() > 2) {
            bst->erase(prev(bst->end()));
        }
        findSecondMinimumValueHelper(root->left, bst);
        findSecondMinimumValueHelper(root->right, bst);
    }
};
}

using Solution = method1::Solution;

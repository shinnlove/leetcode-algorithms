// LeetCode 98 · 验证二叉搜索树 / Validate Binary Search Tree · Medium
// 配套笔记  ../LT_0098_二叉树与多叉树_验证二叉搜索树.md
// 验证整个子树范围，不能只比较直接子节点。
// 手算样例 1（参数列表 → 参考结果）  [[2,1,3]] → true
// 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
// 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #103
// https://leetcode.cn/problems/validate-binary-search-tree/
// 递归、广度优先搜索、枚举所有候选
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0098.Validate%20Binary%20Search%20Tree/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/valid-binary-search-tree.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 递归
// 仅检查「左孩子小于根、右孩子大于根」并不充分：左子树里的最大值也必须小于根。可以给每棵子树传入允许取值的区间，也可以利用 BST 的定义——中序序列必须严格递增。 中序时记下上一个值，当前值必须更大。递归左、比较、再递归右，一遍即可发现违规。空树合法。 我们可以对二叉树进行递归中序遍历，如果遍历到的结果是严格升序的，那么这棵树就是一个二叉搜索树。 因此，我们使用一个变量 $prev$ 来保存上一个遍历到的节点，初始时 $prev = -\infty$，然后我们递归遍历左子树，如果左子树不是二叉搜索树，直接返回 $False$，否则判断当前节点的值是否大于 $prev$，如果不是，返回 $False$，否则更新 $prev$ 为当前节点的值，然后递归遍历右子树。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点个数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0098.Validate%20Binary%20Search%20Tree/README.md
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
    bool isValidBST(TreeNode* root) {
        TreeNode* prev = nullptr;
        function<bool(TreeNode*)> dfs = [&](TreeNode* root) {
            if (!root) {
                return true;
            }
            // 1. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            if (!dfs(root->left)) {
                return false;
            }
            if (prev && prev->val >= root->val) {
                return false;
            }
            prev = root;
            // 2. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            return dfs(root->right);
        };
        return dfs(root);
    }
};
}

// 解法 2 · 广度优先搜索
// A tree is a valid BST only if every node lies within a valid range defined by its ancestors. Instead of using recursion, we can use a queue (BFS) to check this level by level. - Start with the root, whose valid range is `(-∞, +∞)`. - When moving to the left child, its maximum allowed value becomes the current node’s value. - When moving to the right child, its minimum allowed value becomes the current node’s value. - If any…
// 时间: O(n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/valid-binary-search-tree.md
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
    bool isValidBST(TreeNode* root) {
        if (!root) {
            return true;
        }

        queue<tuple<TreeNode*, long, long>> queue;
        queue.push(make_tuple(root, LONG_MIN, LONG_MAX));

        while (!queue.empty()) {
            auto [node, left, right] = queue.front();
            queue.pop();

            if (!(left < node->val && node->val < right)) {
                return false;
            }
            if (node->left) {
                queue.push(make_tuple(node->left, left, node->val));
            }
            if (node->right) {
                queue.push(make_tuple(node->right, node->val, right));
            }
        }

        return true;
    }
};
}

// 解法 3 · 枚举所有候选
// To check if a tree is a valid Binary Search Tree (BST), every node must satisfy: - All values in its left subtree are strictly less than the node’s value. - All values in its right subtree are strictly greater than the node’s value. In this brute force idea, for each node we: 1. Check all nodes in its left subtree to confirm they are `< node.val`. 2. Check all nodes in its right subtree to confirm they are `> node.val`. 3. …
// 时间: O(n ^ 2) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/valid-binary-search-tree.md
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
    static bool left_check(int val, int limit) {
        return val < limit;
    }

    static bool right_check(int val, int limit) {
        return val > limit;
    }

    bool isValidBST(TreeNode* root) {
        if (!root) {
            return true;
        }

        if (!isValid(root->left, root->val, left_check) ||
            !isValid(root->right, root->val, right_check)) {
            return false;
        }

        return isValidBST(root->left) && isValidBST(root->right);
    }

    bool isValid(TreeNode* root, int limit, bool (*check)(int, int)) {
        if (!root) {
            return true;
        }
        if (!check(root->val, limit)) {
            return false;
        }
        return isValid(root->left, limit, check) &&
               isValid(root->right, limit, check);
    }
};
}

using Solution = method1::Solution;

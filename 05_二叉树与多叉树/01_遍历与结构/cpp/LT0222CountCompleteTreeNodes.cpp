// LeetCode 222 · 完全二叉树的节点个数 / Count Complete Tree Nodes · Medium
// 配套笔记  ../LT_0222_二叉树与多叉树_完全二叉树的节点个数.md
// 利用完全二叉树特性跳过满子树。
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5,6]] → 6
// 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
// 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #189
// https://leetcode.cn/problems/count-complete-tree-nodes/
// 递归、二分查找
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0222.Count%20Complete%20Tree%20Nodes/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 递归
// 完全二叉树仍可用普通递归统计左右子树规模。结点总数为 $1$ 加上两棵子树的结点数，遍历每个结点一次即可。 递归遍历整棵树，统计结点个数。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为树的结点个数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0222.Count%20Complete%20Tree%20Nodes/README.md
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
    int countNodes(TreeNode* root) {
        if (!root) {
            return 0;
        }
        return 1 + countNodes(root->left) + countNodes(root->right);
    }
};
}

// 解法 2 · 二分查找
// 方法一未利用“最后一层靠左填满”的结构，仍是线性扫描。左右子树高度相等则左子树为满二叉树，结点数可直接写成 $2^{left}$，只需递归右子树；否则右子树为满，递归左子树。 每次沿最左链求高为 $O(log n)$，递归层数亦为 $O(log n)$，总时间为 $O(log^2 n)$。 对于此题，我们还可以利用完全二叉树的特点，设计一个更快的算法。 完全二叉树的特点：叶子结点只能出现在最下层和次下层，且最下层的叶子结点集中在树的左部。需要注意的是，满二叉树肯定是完全二叉树，而完全二叉树不一定是满二叉树。 若满二叉树的层数为 $h$，则总结点数为 $2^h - 1$。 我们可以先对 $root$ 的左右子树进行高度统计，分别记为 $left$ 和 $right$。
// 时间复杂度 O(log^2 n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0222.Count%20Complete%20Tree%20Nodes/README.md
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
    int countNodes(TreeNode* root) {
        if (!root) {
            return 0;
        }
        int left = depth(root->left);
        int right = depth(root->right);
        if (left == right) {
            return (1 << left) + countNodes(root->right);
        }
        return (1 << right) + countNodes(root->left);
    }

    int depth(TreeNode* root) {
        int d = 0;
        for (; root; root = root->left) {
            ++d;
        }
        return d;
    }
};
}

// 解法 3 · 二分查找、位运算
// 时间 O(h * logn) = O((logn)^2)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/count-complete-tree-nodes.cpp
namespace method3 {
class Solution {
public:
    int countNodes(TreeNode* root) {
        // 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
        if (root == nullptr) {
            return 0;
        }

        TreeNode *node = root;
        int level = 0;
        while (node->left != nullptr) {
            node = node->left;
            ++level;
        }
        int left = pow(2, level), right = pow(2, level + 1) - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (!check(root, mid)) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return right;  // find the the first node from right exists
    }

private:
    // Check if the nth node exist.
    bool check(TreeNode *root, int n) {
        //       1(1)
        //     /      \
        //   2(0)     3(1)   ↑
        //  /  \      /      d
        // 4(0) 5(1) 6(0)    ↓
        int base = 1;
        while (base <= n) {
            base <<= 1;
        }
        base >>= 2;  // base = 2^d
        TreeNode *node = root;
        while (base) {
            if ((n & base) == 0) {
                node = node->left;
            } else {
                node = node->right;
            }
            base >>= 1;
        }
        return node != nullptr;
    }
};
}

using Solution = method1::Solution;

// LeetCode 1145 · 二叉树着色游戏 / Binary Tree Coloring Game · Medium
// 配套笔记  ../LT_1145_二叉树与多叉树_二叉树着色游戏.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5,6,7,8,9,10,11],11,3] → true
// 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
// 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1327
// https://leetcode.cn/problems/binary-tree-coloring-game/
// DFS
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1145.Binary%20Tree%20Coloring%20Game/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS
// 以 dfs(root, x) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 先手占据 $x$ 后，树被分成左子树、右子树与父方向三块。后手只需选三块中最大一块的根着色，即可独占该块。若这块结点数超过 $n/2$，后手必胜。找到 $x$ 后统计左右子树大小即可得到三块人数。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是节点总数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1145.Binary%20Tree%20Coloring%20Game/README.md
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
    bool btreeGameWinningMove(TreeNode* root, int n, int x) {
        auto node = dfs(root, x);
        int l = count(node->left), r = count(node->right);
        return max({l, r, n - l - r - 1}) > n / 2;
    }

    TreeNode* dfs(TreeNode* root, int x) {
        if (!root || root->val == x) {
            return root;
        }
        // 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
        auto node = dfs(root->left, x);
        return node ? node : dfs(root->right, x);
    }

    int count(TreeNode* root) {
        if (!root) {
            return 0;
        }
        return 1 + count(root->left) + count(root->right);
    }
};
}

// 解法 2 · 逐项维护状态
// 时间 O(n)，辅助 O(h)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/binary-tree-coloring-game.cpp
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
    bool btreeGameWinningMove(TreeNode* root, int n, int x) {
        pair<int, int> left_right;
        count(root, x, &left_right);
        const auto& [left, right] = left_right;
        const auto blue = max(max(left, right),
                              n - (left + right + 1));
        return blue > n - blue;
    }

private:
    int count(TreeNode *root, int x, pair<int, int> *left_right) {
        if (!root) {
            return 0;
        }
        const auto& left = count(root->left, x, left_right);
        const auto& right = count(root->right, x, left_right);
        if (root->val == x) {
            *left_right = make_pair(left, right);
        }
        return left + right + 1;
    }
};
}

using Solution = method1::Solution;

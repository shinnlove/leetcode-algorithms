// LeetCode 1609 · 奇偶树 / Even Odd Tree · Medium
// 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1233
// https://leetcode.cn/problems/even-odd-tree/
// BFS、DFS
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1609.Even%20Odd%20Tree/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · BFS
// 偶数层须为严格递增的奇数，奇数层须为严格递减的偶数，判断依赖「同一层从左到右的相邻值」。层序遍历恰好按层提供这一顺序。 结点可达 $10^5$，一次 BFS 即可，不必按层物化数组。 用队列分层，层内维护前驱 $prev$ 与奇偶标志 $even$，不满足奇偶或单调性则立即返回。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1609.Even%20Odd%20Tree/README.md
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
    bool isEvenOddTree(TreeNode* root) {
        int even = 1;
        queue<TreeNode*> q{{root}};
        while (!q.empty()) {
            int prev = even ? 0 : 1e7;
            for (int n = q.size(); n; --n) {
                // 从队首取出待扩展状态；新发现的状态从队尾加入。
                root = q.front();
                q.pop();
                if (even && (root->val % 2 == 0 || prev >= root->val)) {
                    return false;
                }
                if (!even && (root->val % 2 == 1 || prev <= root->val)) {
                    return false;
                }
                prev = root->val;
                if (root->left) {
                    q.push(root->left);
                }
                if (root->right) {
                    q.push(root->right);
                }
            }
            even ^= 1;
        }
        return true;
    }
};
}

// 解法 2 · DFS
// 方法一用队列保存一层。先序 DFS 同样按从左到右访问同层结点，只需记住每层最近一次见到的值。 哈希表 $d$ 以深度为键记录前驱，递归时同步检查奇偶与单调，空间转为递归栈而非显式队列。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1609.Even%20Odd%20Tree/README.md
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
    unordered_map<int, int> d;

    bool isEvenOddTree(TreeNode* root) {
        return dfs(root, 0);
    }

    bool dfs(TreeNode* root, int i) {
        if (!root) {
            return true;
        }
        int even = i % 2 == 0;
        int prev = d.count(i) ? d[i] : (even ? 0 : 1e7);
        if (even && (root->val % 2 == 0 || prev >= root->val)) {
            return false;
        }
        if (!even && (root->val % 2 == 1 || prev <= root->val)) {
            return false;
        }
        d[i] = root->val;
        return dfs(root->left, i + 1) && dfs(root->right, i + 1);
    }
};
}

// 解法 3 · 迭代 深度优先搜索
// This approach mimics recursive DFS using an explicit stack, which can help avoid stack overflow for very deep trees. We store `(node, level)` pairs on the stack and process nodes in a similar order to recursive DFS. The same `levels` array tracks the last seen value at each depth. By pushing the `right` child before the `left` child, we ensure left-to-right traversal order when popping.
// 时间: O(n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/even-odd-tree.md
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
    bool isEvenOddTree(TreeNode* root) {
        stack<pair<TreeNode*, int>> stack;
        stack.push({root, 0});
        vector<int> levels;

        while (!stack.empty()) {
            auto [node, level] = stack.top();
            stack.pop();

            bool even = level % 2 == 0;
            if ((even && node->val % 2 == 0) ||
                (!even && node->val % 2 == 1))
                return false;

            if (levels.size() == level) {
                levels.push_back(node->val);
            } else {
                if ((even && node->val <= levels[level]) ||
                    (!even && node->val >= levels[level]))
                    return false;
                levels[level] = node->val;
            }

            if (node->right) stack.push({node->right, level + 1});
            if (node->left) stack.push({node->left, level + 1});
        }

        return true;
    }
};
}

using Solution = method1::Solution;

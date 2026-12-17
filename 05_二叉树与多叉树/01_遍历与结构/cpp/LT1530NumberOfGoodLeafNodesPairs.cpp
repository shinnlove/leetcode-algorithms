// LeetCode 1530 · 好叶子节点对的数量 / Number of Good Leaf Nodes Pairs · Medium
// 配套笔记  ../LT_1530_二叉树与多叉树_好叶子节点对的数量.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,null,4],3] → 1
// 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
// 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1169
// https://leetcode.cn/problems/number-of-good-leaf-nodes-pairs/
// 递归
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1530.Number%20of%20Good%20Leaf%20Nodes%20Pairs/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 递归
// 统计叶到叶距离不超过 $distance$ 的对数。若对每对叶子求 LCA，叶子数平方再乘树高，在最坏链状树上偏大。一对好叶子要么同在一侧子树，要么分属左右子树。 答案拆成左子树内部、右子树内部、以及跨越根的三部分。跨越部分只需左右两侧「到当前根距离为 $d$」的叶子计数，对距离之和不超过限制的桶做乘积。 $distance≤ 10$，桶很小，递归统计即可。
// 时间复杂度 O(nd^2h)，空间复杂度 O(h)。其中 n 是二叉树的节点数，而 h 和 d 分别是二叉树的高度和距离限制。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1530.Number%20of%20Good%20Leaf%20Nodes%20Pairs/README.md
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
    int countPairs(TreeNode* root, int distance) {
        if (!root) return 0;
        int ans = countPairs(root->left, distance) + countPairs(root->right, distance);
        vector<int> cnt1(distance);
        vector<int> cnt2(distance);
        // 1. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
        dfs(root->left, cnt1, 1);
        dfs(root->right, cnt2, 1);
        for (int i = 0; i < distance; ++i) {
            for (int j = 0; j < distance; ++j) {
                if (i + j <= distance) {
                    ans += cnt1[i] * cnt2[j];
                }
            }
        }
        return ans;
    }

    void dfs(TreeNode* root, vector<int>& cnt, int i) {
        if (!root || i >= cnt.size()) return;
        if (!root->left && !root->right) {
            ++cnt[i];
            return;
        }
        dfs(root->left, cnt, i + 1);
        // 2. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
        dfs(root->right, cnt, i + 1);
    }
};
}

// 解法 2 · 哈希计数、栈
// 时间 O(n)，空间 O(h)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/number-of-good-leaf-nodes-pairs.cpp
namespace method2 {
// Time:  O(n)
// Space: O(h)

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

// Time:  O(n)
// Space: O(h)
class Solution {
public:
    int countPairs(TreeNode* root, int distance) {
        return iter_dfs(distance, root);
    }

private:
    int iter_dfs(int distance, TreeNode *root) {
        using RET = unordered_map<int, int>;
        int result = 0;
        RET ret;
        vector<tuple<int, TreeNode *, shared_ptr<RET>, shared_ptr<RET>, RET *>> stk = {{1, root, nullptr, nullptr, &ret}};
        while (!stk.empty()) {
            const auto [step, node, left, right, ret] = stk.back(); stk.pop_back();
            if (step == 1) {
                if (!node) {
                    continue;
                }
                if (!node->left && !node->right) {
                    (*ret)[0] = 1;
                    continue;
                }
                const auto& left = make_shared<RET>(), &right = make_shared<RET>();
                stk.emplace_back(2, nullptr, left, right, ret);
                stk.emplace_back(1, node->right, nullptr, nullptr, right.get());
                stk.emplace_back(1, node->left, nullptr, nullptr, left.get());
            } else {
                for (const auto& [left_d, left_c] : *left) {
                    for (const auto& [right_d, right_c] : *right) {
                        if (left_d + right_d + 2 <= distance) {
                            result += left_c * right_c;
                        }
                    }
                }
                for (const auto& [left_d, left_c] : *left) {
                    (*ret)[left_d + 1] += left_c;
                }
                for (const auto& [right_d, right_c] : *right) {
                    (*ret)[right_d + 1] += right_c;
                }
            }
        }
        return result;
    }
};
}

// 解法 3 · 深度优先搜索、哈希计数
// 以 dfs(distance, root) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 时间 O(n)，空间 O(h)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/number-of-good-leaf-nodes-pairs.cpp
namespace method3 {
class Solution {
public:
    int countPairs(TreeNode* root, int distance) {
        return dfs(distance, root).first;
    }

private:
    pair<int, unordered_map<int, int>> dfs(int distance, TreeNode *node) {
        if (!node) {
            return {0, {}};
        }
        if (!node->left && !node->right) {
            return {0, {{0, 1}}};
        }
        // 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
        const auto& left = dfs(distance, node->left);
        const auto& right = dfs(distance, node->right);
        int result = left.first + right.first;
        for (const auto& [left_d, left_c] : left.second) {
            for (const auto& [right_d, right_c] : right.second) {
                if (left_d + right_d + 2 <= distance) {
                    result += left_c * right_c;
                }
            }
        }
        unordered_map<int, int> count;
        for (const auto& [left_d, left_c] : left.second) {
            count[left_d + 1] += left_c;
        }
        for (const auto& [right_d, right_c] : right.second) {
            count[right_d + 1] += right_c;
        }
        return {result, count};
    }
};
}

using Solution = method1::Solution;

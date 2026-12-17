// LeetCode 1373 · 二叉搜索子树的最大键值和 / Maximum Sum BST in Binary Tree · Hard
// 配套笔记  ../LT_1373_二叉树与多叉树_二叉搜索子树的最大键值和.md
// 手算样例 1（参数列表 → 参考结果）  [[1,4,3,2,4,2,5,null,null,null,null,null,null,4,6]] → 20
// 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
// 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #637
// https://leetcode.cn/problems/maximum-sum-bst-in-binary-tree/
// DFS
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1373.Maximum%20Sum%20BST%20in%20Binary%20Tree/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS
// 求任意子树中，本身为 BST 的那些子树的最大节点和。自顶向下验证 BST 会对同一子树重复判断。后序返回四元组：是否为 BST、最小、最大、子树和。左右都是 BST 且 $l_{mx}<root.val<r_{mi}$ 时，当前树合法，用其和更新答案。空树视为合法，最小为正无穷、最大为负无穷。 判断一棵树是否是二叉搜索树，需要满足以下四个条件： - 左子树是二叉搜索树； - 右子树是二叉搜索树； - 左子树的最大值小于根节点的值； - 右子树的最小值大于根节点的值。 因此，我们设计一个函数 $dfs(root)$，函数的返回值是一个四元组 $(bst, mi, mx, s)$，其中： - 数字 $bst$ 表示以 $root$ 为根的树是否是二叉搜索树。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1373.Maximum%20Sum%20BST%20in%20Binary%20Tree/README.md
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
    int maxSumBST(TreeNode* root) {
        int ans = 0;
        const int inf = 1 << 30;
        auto dfs = [&](this auto&& dfs, TreeNode* root) -> array<int, 4> {
            if (!root) {
                return {1, inf, -inf, 0};
            }
            // 1. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            auto l = dfs(root->left);
            auto r = dfs(root->right);
            int v = root->val;
            if (l[0] && r[0] && l[2] < v && v < r[1]) {
                int s = l[3] + r[3] + v;
                // 2. ans 是滚动维护的历史最大值。新候选 s 不能改进时保留原值。
                ans = max(ans, s);
                return {1, min(l[1], v), max(r[2], v), s};
            }
            return {0};
        };
        dfs(root);
        return ans;
    }
};
}

// 解法 2 · 深度优先搜索 solution with 栈
// 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-sum-bst-in-binary-tree.cpp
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

// dfs solution with stack
class Solution {
public:
    int maxSumBST(TreeNode* root) {
        using RET = tuple<bool, int, int, int>;
        int result = 0;
        RET ret;
        vector<tuple<TreeNode*, shared_ptr<vector<RET>>, RET *>> stk = {{root, nullptr, &ret}};
        while (!stk.empty()) {
            const auto [node, tmp, ret] = stk.back(); stk.pop_back();
            if (tmp) {
                const auto& [lvalid, lsum, lmin, lmax] = (*tmp)[0];
                const auto& [rvalid, rsum, rmin, rmax] = (*tmp)[1];
                if (lvalid && rvalid && lmax < node->val && node->val < rmin) {
                    const auto& total = lsum + node->val + rsum;
                    // result 是滚动维护的历史最大值。新候选 total 不能改进时保留原值。
                    result = max(result, total);
                    *ret = {true, total, min(lmin, node->val), max(node->val, rmax)};
                    continue;
                }
                *ret = {false, 0, 0, 0};
                continue;
            }
            if (!node) {
                *ret = {true, 0,
                        numeric_limits<int>::max(),
                        numeric_limits<int>::min()};
                continue;
            }
            const auto& new_tmp = make_shared<vector<RET>>(2);
            stk.emplace_back(node, new_tmp, ret);
            stk.emplace_back(node->right, nullptr, &((*new_tmp)[1]));
            stk.emplace_back(node->left, nullptr, &((*new_tmp)[0]));
        }
        return result;
    }
};
}

// 解法 3 · 深度优先搜索 solution with 递归
// 以 dfs(root, &result) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 时间 O(n)，空间 O(h)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-sum-bst-in-binary-tree.cpp
namespace method3 {
class Solution {
public:
    int maxSumBST(TreeNode* root) {
        int result = 0;
        dfs(root, &result);
        return result;
    }

private:
    tuple<bool, int, int, int> dfs(TreeNode *node, int *result) {
        if (!node) {
            return {true, 0,
                    numeric_limits<int>::max(),
                    numeric_limits<int>::min()};
        }
        // 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
        const auto& [lvalid, lsum, lmin, lmax] = dfs(node->left, result);
        const auto& [rvalid, rsum, rmin, rmax] = dfs(node->right, result);
        if (lvalid && rvalid && lmax < node->val && node->val < rmin) {
            const auto& total = lsum + node->val + rsum;
            *result = max(*result, total);
            return {true, total, min(lmin, node->val), max(node->val, rmax)};
        }
        return {false, 0, 0, 0};
    }
};
}

using Solution = method1::Solution;

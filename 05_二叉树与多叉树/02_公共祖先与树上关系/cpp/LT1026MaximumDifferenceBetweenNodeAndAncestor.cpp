// LeetCode 1026 · 节点与其祖先之间的最大差值 / Maximum Difference Between Node and Ancestor · Medium
// 配套笔记  ../LT_1026_二叉树与多叉树_节点与其祖先之间的最大差值.md
// 手算样例 1（参数列表 → 参考结果）  [[8,3,10,1,6,null,14,null,null,4,7,13]] → 7
// 自测  画一棵退化为链的树，检查目标是否可以是起点自身，以及需要区分值相同的节点还是节点对象。
// 05_二叉树与多叉树 / 02_公共祖先与树上关系 · 全局 #1139
// https://leetcode.cn/problems/maximum-difference-between-node-and-ancestor/
// DFS
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1026.Maximum%20Difference%20Between%20Node%20and%20Ancestor/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS
// 对每个节点向上收集全部祖先再求最大差， $n≤ 5000$ 时路径重复、时间偏大。路径上真正用到的只有祖先的最小值与最大值。 下行时把当前路径的 $mi,mx$ 传给子节点，在每个节点用 $|val-mi|$ 与 $|val-mx|$ 更新全局答案，再把本节点纳入区间后继续。 一次 DFS 遍历整棵树即可。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树节点个数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1026.Maximum%20Difference%20Between%20Node%20and%20Ancestor/README.md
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
    int maxAncestorDiff(TreeNode* root) {
        int ans = 0;
        function<void(TreeNode*, int, int)> dfs = [&](TreeNode* root, int mi, int mx) {
            if (!root) {
                return;
            }
            ans = max({ans, abs(mi - root->val), abs(mx - root->val)});
            // 1. mi 是滚动维护的历史最小值。新候选 root->val 不能改进时保留原值。
            mi = min(mi, root->val);
            mx = max(mx, root->val);
            // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            dfs(root->left, mi, mx);
            dfs(root->right, mi, mx);
        };
        dfs(root, root->val, root->val);
        return ans;
    }
};
}

// 解法 2 · 迭代 栈 solution
// 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-difference-between-node-and-ancestor.cpp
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

// iterative stack solution
class Solution {
public:
    int maxAncestorDiff(TreeNode* root) {
        using NODE = tuple<TreeNode*, int, int>;
        int result = 0;
        vector<NODE> stack{{root, 0, numeric_limits<int>::max()}};
        while (!stack.empty()) {
            TreeNode *node; int mx, mn;
            tie(node, mx, mn) = stack.back(); stack.pop_back();
            if (!node) {
                continue;
            }
            result = max(result, max(mx - node->val, node->val - mn));
            // mx 是滚动维护的历史最大值。新候选 node->val 不能改进时保留原值。
            mx = max(mx, node->val);
            mn = min(mn, node->val);
            stack.emplace_back(node->left, mx, mn);
            stack.emplace_back(node->right, mx, mn);
        }
        return result;
    }
};
}

using Solution = method1::Solution;

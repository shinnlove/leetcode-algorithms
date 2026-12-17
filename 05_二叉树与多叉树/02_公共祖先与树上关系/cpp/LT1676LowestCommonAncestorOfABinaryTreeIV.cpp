// LeetCode 1676 · 二叉树的最近公共祖先 IV / Lowest Common Ancestor of a Binary Tree IV · Medium
// 配套笔记  ../LT_1676_二叉树与多叉树_二叉树的最近公共祖先_IV.md
// 手算样例 1（参数列表 → 参考结果）  [[3,5,1,6,2,0,8,null,null,7,4],[4,7]] → 2
// 自测  画一棵退化为链的树，检查目标是否可以是起点自身，以及需要区分值相同的节点还是节点对象。
// 05_二叉树与多叉树 / 02_公共祖先与树上关系 · 全局 #885
// https://leetcode.cn/problems/lowest-common-ancestor-of-a-binary-tree-iv/
// 哈希表 + DFS、哈希集合
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1676.Lowest%20Common%20Ancestor%20of%20a%20Binary%20Tree%20IV/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1676.%20Lowest%20Common%20Ancestor%20of%20a%20Binary%20Tree%20IV
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + DFS
// 以 dfs(root) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 求一组结点的 LCA，结点保证都在树中。把目标放进集合后，标准树 LCA 递归仍然成立：子树返回命中的目标或已算出的祖先。 当前结点本身是目标则直接返回；左右都非空则当前为祖先，否则传递非空一侧。 我们用一个哈希表 $s$ 记录数组 $nodes$ 中所有节点的值，然后使用深度优先搜索，当遍历到的节点为空或者节点的值在哈希表 $s$ 中时，返回当前节点。否则，递归遍历左右子树，如果左右子树的返回值都不为空，说明当前节点就是最近公共祖先，否则返回不为空的那个子树的返回值。
// 时间复杂度 O(n + m)，空间复杂度 O(n + m)。其中 n 和 m 分别是二叉树的节点数和数组 nodes 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1676.Lowest%20Common%20Ancestor%20of%20a%20Binary%20Tree%20IV/README.md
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
    TreeNode* lowestCommonAncestor(TreeNode* root, vector<TreeNode*>& nodes) {
        unordered_set<int> s;
        for (auto node : nodes) {
            s.insert(node->val);
        }
        auto dfs = [&](this auto&& dfs, TreeNode* root) -> TreeNode* {
            if (!root || s.contains(root->val)) {
                return root;
            }
            // 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            auto left = dfs(root->left);
            auto right = dfs(root->right);
            if (!left) {
                return right;
            }
            if (!right) {
                return left;
            }
            return root;
        };
        return dfs(root);
    }
};
}

// 解法 2 · 哈希集合
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1676.%20Lowest%20Common%20Ancestor%20of%20a%20Binary%20Tree%20IV
namespace method2 {
class Solution {
 public:
  TreeNode* lowestCommonAncestor(TreeNode* root, vector<TreeNode*>& nodes) {
    unordered_set<TreeNode*> nodesSet{nodes.begin(), nodes.end()};
    return lca(root, nodesSet);
  }

 private:
  TreeNode* lca(TreeNode* root, unordered_set<TreeNode*>& nodesSet) {
    // 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
    if (root == nullptr)
      return nullptr;
    if (nodesSet.contains(root))
      return root;
    TreeNode* left = lca(root->left, nodesSet);
    TreeNode* right = lca(root->right, nodesSet);
    if (left != nullptr && right != nullptr)
      return root;
    return left == nullptr ? right : left;
  }
};
}

// 解法 3 · 哈希集合、栈
// 树有 n 个节点。遍历、建父映射或逐层处理的时间 O(n)，显式存储或递归栈保守上界 O(n)；只沿祖先链维护状态时为 O(h)。
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/lowest-common-ancestor-of-a-binary-tree-iv.cpp
namespace method3 {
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
class Solution {
public:
    TreeNode* lowestCommonAncestor(TreeNode* root, vector<TreeNode*> &nodes) {
        return iter_dfs(root, unordered_set<TreeNode*>(cbegin(nodes), cend(nodes)));
    }

private:
    TreeNode* iter_dfs(TreeNode* node, const unordered_set<TreeNode*>& lookup) {
        TreeNode *result = nullptr;
        vector<tuple<int, TreeNode *, unique_ptr<TreeNode *>, unique_ptr<TreeNode *>, TreeNode **>> stk;
        stk.emplace_back(1, node, nullptr,  nullptr, &result);
        while (!empty(stk)) {
            const auto [step, node, ret1, ret2, ret] = move(stk.back()); stk.pop_back();
            if (step == 1) {
                if (!node || lookup.count(node)) {
                    *ret = node;
                    continue;
                }
                auto ret1 = make_unique<TreeNode *>(), ret2 = make_unique<TreeNode *>();
                auto p1 = ret1.get(), p2 = ret2.get();
                stk.emplace_back(2, node, move(ret1), move(ret2), ret);
                stk.emplace_back(1, node->right, nullptr, nullptr, p2);
                stk.emplace_back(1, node->left, nullptr, nullptr, p1);
            } else if (step == 2) {
                if (*ret1 && *ret2) {
                    *ret = node;
                } else {
                    *ret = *ret1 ? *ret1 : *ret2;
                }
            }
        }
        return result;
    }
};
}

using Solution = method1::Solution;

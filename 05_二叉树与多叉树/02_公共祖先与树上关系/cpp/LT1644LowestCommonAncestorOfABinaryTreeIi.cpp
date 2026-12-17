// LeetCode 1644 · 二叉树的最近公共祖先 II / Lowest Common Ancestor of a Binary Tree II · Medium
// 配套笔记  ../LT_1644_二叉树与多叉树_二叉树的最近公共祖先_II.md
// 手算样例 1（参数列表 → 参考结果）  [[3,5,1,6,2,0,8,null,null,7,4],5,1] → 3
// 自测  画一棵退化为链的树，检查目标是否可以是起点自身，以及需要区分值相同的节点还是节点对象。
// 05_二叉树与多叉树 / 02_公共祖先与树上关系 · 全局 #1517
// https://leetcode.cn/problems/lowest-common-ancestor-of-a-binary-tree-ii/
// 递归（后序遍历）、Two variables
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1644.Lowest%20Common%20Ancestor%20of%20a%20Binary%20Tree%20II/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1644.%20Lowest%20Common%20Ancestor%20of%20a%20Binary%20Tree%20II
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 递归（后序遍历）
// 以 dfs(root, p, q) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 与普通 LCA 不同， $p$ 或 $q$ 可能不在树中，必须确认两者都出现才能返回祖先，否则返回空。 后序递归汇报子树是否包含目标：左右都包含，或一侧包含且当前结点本身是另一目标，则当前即为 LCA。 函数返回布尔「子树是否命中」，真正的答案写在外部变量 $ans$，避免把「找到一个点」误当成祖先。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点个数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1644.Lowest%20Common%20Ancestor%20of%20a%20Binary%20Tree%20II/README.md
namespace method1 {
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
    TreeNode* lowestCommonAncestor(TreeNode* root, TreeNode* p, TreeNode* q) {
        dfs(root, p, q);
        return ans;
    }

private:
    TreeNode* ans = nullptr;

    bool dfs(TreeNode* root, TreeNode* p, TreeNode* q) {
        if (!root) {
            return false;
        }
        // 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
        bool l = dfs(root->left, p, q);
        bool r = dfs(root->right, p, q);
        if (l && r) {
            ans = root;
        }
        if ((l || r) && (root->val == p->val || root->val == q->val)) {
            ans = root;
        }
        return l || r || root->val == p->val || root->val == q->val;
    }
};
}

// 解法 2 · Two variables
// 时间 O(n)，空间 O(h)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1644.%20Lowest%20Common%20Ancestor%20of%20a%20Binary%20Tree%20II
namespace method2 {
class Solution {
 public:
  TreeNode* lowestCommonAncestor(TreeNode* root, TreeNode* p, TreeNode* q) {
    TreeNode* ans = getLCA(root, p, q);
    if (ans == p)  // Search q in the subtree rooted at p.
      return getLCA(p, q, q) == nullptr ? nullptr : ans;
    if (ans == q)  // Search p in the subtree rooted at q.
      return getLCA(q, p, p) == nullptr ? nullptr : ans;
    return ans;  // (ans != p && ans != q) || ans == nullptr
  }

 private:
  TreeNode* getLCA(TreeNode* root, TreeNode* p, TreeNode* q) {
    // 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
    if (root == nullptr || root == p || root == q)
      return root;
    TreeNode* left = getLCA(root->left, p, q);
    TreeNode* right = getLCA(root->right, p, q);
    if (left != nullptr && right != nullptr)
      return root;
    return left == nullptr ? right : left;
  }
};
}

// 解法 3 · 栈
// 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/lowest-common-ancestor-of-a-binary-tree-ii.cpp
namespace method3 {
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
    TreeNode* lowestCommonAncestor(TreeNode* root, TreeNode* p, TreeNode* q) {
        return iter_dfs(root, p, q);
    }

private:
    TreeNode *iter_dfs(TreeNode* node, TreeNode* p, TreeNode* q) {
        TreeNode *result = nullptr;
        int ret = 0;
        vector<tuple<int, TreeNode *, unique_ptr<int>, unique_ptr<int>, int*>> stk;
        stk.emplace_back(1, node, nullptr,  nullptr, &ret);
        while (!empty(stk)) {
            const auto [step, node, ret1, ret2, ret] = move(stk.back()); stk.pop_back();
            if (step == 1) {
                if (!node) {
                    continue;
                }
                auto ret1 = make_unique<int>(), ret2 = make_unique<int>();
                auto p1 = ret1.get(), p2 = ret2.get();
                stk.emplace_back(2, node, move(ret1), move(ret2), ret);
                stk.emplace_back(1, node->right, nullptr, nullptr, p2);
                stk.emplace_back(1, node->left, nullptr, nullptr, p1);
            } else if (step == 2) {
                auto curr = int(node == p || node == q);
                if (curr + *ret1 + *ret2 == 2 && !result) {
                    result = node;
                }
                *ret = curr + *ret1 + *ret2;
            }
        }
        return result;
    }
};
}

using Solution = method1::Solution;

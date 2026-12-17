// LeetCode 606 · 根据二叉树创建字符串 / Construct String from Binary Tree · Medium
// 配套笔记  ../LT_0606_二叉树与多叉树_根据二叉树创建字符串.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4]] → "1(2(4))(3)"
// 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
// 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1133
// https://leetcode.cn/problems/construct-string-from-binary-tree/
// 题解实现、显式栈前序遍历
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0606.Construct%20String%20from%20Binary%20Tree/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 逐项维护状态
// 前序遍历加括号可以还原结构，但空括号规则不对称：仅有左子树时要写一对括号，仅有右子树时左侧的空括号不能省。 因此递归按三种情形输出：叶子只写值；无右子树只包左；否则左右都包。这样省略规则与题意一致。
// 树高 h、节点 n。路径或子树字符串复制时保守时间 O(nh)，中间字符串空间保守上界 O(nh)，另计结果。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0606.Construct%20String%20from%20Binary%20Tree/README.md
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
    string tree2str(TreeNode* root) {
        if (!root) return "";
        if (!root->left && !root->right) return to_string(root->val);
        if (!root->right) return to_string(root->val) + "(" + tree2str(root->left) + ")";
        return to_string(root->val) + "(" + tree2str(root->left) + ")(" + tree2str(root->right) + ")";
    }
};
}

// 解法 2 · 显式栈前序遍历
// 把二叉树写成带括号的前序字符串，递归按三种情形输出即可：叶子只写值，没有右孩子时只包左子树，否则左右都包。较短的树上这样是对的。 结点个数可达 $10^4$。左链使这次前序按结点个数递归，调用栈会溢出。先拼出子树字符串再接回父结点，还会把同一段字符复制多次。 写出顺序已经由前序和空括号规则决定，并不需要子树先返回一整段字符串。 因此用一个缓冲区和显式栈。进入结点时写入当前值；不是叶子就写下左括号，压入结束标记和左孩子。左子树结束后补右括号，有右孩子时再包一层。叶子只留下值，只有右孩子时左侧是一对空括号。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树的结点个数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0606.Construct%20String%20from%20Binary%20Tree/README.md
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
    string tree2str(TreeNode* root) {
        string res;
        vector<pair<TreeNode*, int>> stk{{root, 0}};
        while (!stk.empty()) {
            auto [node, state] = stk.back();
            stk.pop_back();
            if (state == 0) {
                if (!node) {
                    continue;
                }
                res += to_string(node->val);
                if (!node->left && !node->right) {
                    continue;
                }
                res.push_back('(');
                stk.emplace_back(node, 1);
                stk.emplace_back(node->left, 0);
                continue;
            }
            if (state == 1) {
                res.push_back(')');
                if (node->right) {
                    res.push_back('(');
                    stk.emplace_back(node, 2);
                    stk.emplace_back(node->right, 0);
                }
                continue;
            }
            res.push_back(')');
        }
        return res;
    }
};
}

// 解法 3 · 深度优先搜索
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/606.%20Construct%20String%20from%20Binary%20Tree
namespace method3 {
class Solution {
 public:
  string tree2str(TreeNode* t) {
    return dfs(t);
  }

 private:
  string dfs(TreeNode* root) {
    // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
    if (root == nullptr)
      return "";

    const string& rootStr = to_string(root->val);
    if (root->right)
      // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
      return rootStr + "(" + dfs(root->left) + ")(" + dfs(root->right) + ")";
    if (root->left)
      return rootStr + "(" + dfs(root->left) + ")";
    return rootStr + "";
  }
};
}

using Solution = method1::Solution;

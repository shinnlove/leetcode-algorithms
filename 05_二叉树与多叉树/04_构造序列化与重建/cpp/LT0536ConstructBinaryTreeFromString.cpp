// LeetCode 536 · 从字符串生成二叉树 / Construct Binary Tree from String · Medium
// 配套笔记  ../LT_0536_二叉树与多叉树_从字符串生成二叉树.md
// 括号计数划分子树：先解析根值，之后用括号深度定位左右子树字符串边界，递归构造。负数和多位数字作为整体解析，空字符串对应空节点。
// 手算样例 1（参数列表 → 参考结果）  ["4(2(3)(1))(6(5))"] → [4,2,6,3,1,5]
// 自测  用只有右孩子的树试推。缺失的左孩子和已经读完输入是两种不同情况。
// 05_二叉树与多叉树 / 04_构造序列化与重建 · 全局 #981
// https://leetcode.cn/problems/construct-binary-tree-from-string/
// 题解实现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0536.Construct%20Binary%20Tree%20from%20String/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 递归解析带括号的子树
// 串由「整数值 + 可选的左子树括号 + 可选的右子树括号」递归构成。线性扫描要同时切出数值和配对的括号段。 找不到 `'('` 则整段是叶子。否则数值在首个括号之前；再用计数匹配括号，第一次配平的是左子树，其后配平的是右子树，分别递归。括号深度保证切分与嵌套结构一致。
// n 个字符。若反复扫描括号或切片，偏斜树的保守时间上界 O(n²)，含子串时空间最多 O(n²)；共享指针版扫描 O(n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0536.Construct%20Binary%20Tree%20from%20String/README.md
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
    TreeNode* str2tree(string s) {
        return dfs(s);
    }

    TreeNode* dfs(string s) {
        if (s == "") return nullptr;
        int p = s.find("(");
        if (p == s.npos) return new TreeNode(stoi(s));
        TreeNode* root = new TreeNode(stoi(s.substr(0, p)));
        int start = p;
        int cnt = 0;
        for (int i = p; i < s.size(); ++i) {
            if (s[i] == '(')
                ++cnt;
            else if (s[i] == ')')
                --cnt;
            if (cnt == 0) {
                if (start == p) {
                    // 1. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                    root->left = dfs(s.substr(start + 1, i - start - 1));
                    start = i + 1;
                } else
                    // 2. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                    root->right = dfs(s.substr(start + 1, i - start - 1));
            }
        }
        return root;
    }
};
}

// 解法 2 · 逐项维护状态
// 时间 O(n)，辅助 O(h)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/construct-binary-tree-from-string.cpp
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
    TreeNode* str2tree(string s) {
        int i = 0;
        return s.empty() ? nullptr : str2treeHelper(s, &i);
    }

private:
    TreeNode* str2treeHelper(const string& s, int *i) {
        auto start = *i;
        if (s[*i] == '-') {
            ++(*i);
        }
        while (*i < s.length() && isdigit(s[*i])) {
            ++(*i);
        }
        
        auto node = new TreeNode(stoi(s.substr(start, *i - start)));
        if (*i < s.length() && s[*i] == '(') {
            ++(*i);
            node->left = str2treeHelper(s, i);
            ++(*i);
        }
        if (*i < s.length() && s[*i] == '(') {
            ++(*i);
            node->right = str2treeHelper(s, i);
            ++(*i);
        }
        return node;
    }
};
}

using Solution = method1::Solution;

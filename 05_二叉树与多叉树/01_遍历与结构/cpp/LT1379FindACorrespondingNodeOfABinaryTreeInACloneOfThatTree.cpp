// LeetCode 1379 · 找出克隆二叉树中的相同节点 / Find a Corresponding Node of a Binary Tree in a Clone of That Tree · Easy
// 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1462
// https://leetcode.cn/problems/find-a-corresponding-node-of-a-binary-tree-in-a-clone-of-that-tree/
// DFS
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1379.Find%20a%20Corresponding%20Node%20of%20a%20Binary%20Tree%20in%20a%20Clone%20of%20That%20Tree/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS
// 在结构相同的克隆树上找到与 $target$ 对应的节点。节点值可以用来对照，但进阶允许重复值，故不能只比数值。两棵树同步 DFS，在原树走到 $target$ 时返回克隆树上的同位节点。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是树中节点的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1379.Find%20a%20Corresponding%20Node%20of%20a%20Binary%20Tree%20in%20a%20Clone%20of%20That%20Tree/README.md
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
    TreeNode* getTargetCopy(TreeNode* original, TreeNode* cloned, TreeNode* target) {
        function<TreeNode*(TreeNode*, TreeNode*)> dfs = [&](TreeNode* root1, TreeNode* root2) -> TreeNode* {
            if (root1 == nullptr) {
                return nullptr;
            }
            if (root1 == target) {
                return root2;
            }
            TreeNode* left = dfs(root1->left, root2->left);
            return left == nullptr ? dfs(root1->right, root2->right) : left;
        };
        return dfs(original, cloned);
    }
};
}

// 解法 2 · 栈
// 完整实现位于本题的 C++ 文件。返回处 `return curr_` 给出了这一版最终取值的位置。
// 时间 O(n)，辅助 O(h)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-a-corresponding-node-of-a-binary-tree-in-a-clone-of-that-tree.cpp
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
    TreeNode* getTargetCopy(TreeNode* original, TreeNode* cloned, TreeNode* target) {
        for (PreorderIterator<TreeNode*> left(original), right(cloned);
             *left && *right;
             ++left, ++right) {
            if ((*left) == target) {
                return (*right);
            }
        }
        return nullptr;
    }

private:
    template<typename T>
    class PreorderIterator {
    public:
        PreorderIterator(T root)
         : stack_{{root}}
         , curr_{} {
             ++(*this);
        }
        
        PreorderIterator& operator++() {
            while (!stack_.empty()) {
                const auto root = stack_.back(); stack_.pop_back();
                if (!root) {
                    continue;
                }
                stack_.emplace_back(root->right);
                stack_.emplace_back(root->left);
                curr_ = root;
                return *this;
            }
            curr_ = T{};
            return *this;
        }
        
        const T& operator*() const {
            return curr_;
        }
        
    private:
        vector<T> stack_;
        T curr_;
    };
};
}

using Solution = method1::Solution;

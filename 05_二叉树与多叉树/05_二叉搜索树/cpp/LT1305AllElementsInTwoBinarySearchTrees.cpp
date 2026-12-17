// LeetCode 1305 · 两棵二叉搜索树中的所有元素 / All Elements in Two Binary Search Trees · Medium
// 配套笔记  ../LT_1305_二叉树与多叉树_两棵二叉搜索树中的所有元素.md
// 手算样例 1（参数列表 → 参考结果）  [[2,1,4],[1,0,3]] → [0,1,1,2,3,4]
// 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
// 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #1118
// https://leetcode.cn/problems/all-elements-in-two-binary-search-trees/
// DFS + 归并
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1305.All%20Elements%20in%20Two%20Binary%20Search%20Trees/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS + 归并
// 两棵 BST 的全部节点值需要排成非递减序列。收集后整体排序为 $O((n+m) log(n+m))$，没有用到有序性。中序遍历一棵 BST 已得到有序序列，因此分别中序得到 $a$、 $b$，再按归并两路有序数组的方式合并，线性即可完成。
// 时间复杂度 O(n+m)，空间复杂度 O(n+m)。其中 n 和 m 分别是两棵树的节点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1305.All%20Elements%20in%20Two%20Binary%20Search%20Trees/README.md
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
    vector<int> getAllElements(TreeNode* root1, TreeNode* root2) {
        vector<int> a, b, ans;
        dfs(root1, a);
        dfs(root2, b);

        int i = 0, j = 0;
        while (i < a.size() && j < b.size()) {
            if (a[i] <= b[j]) {
                ans.push_back(a[i++]);
            } else {
                ans.push_back(b[j++]);
            }
        }
        while (i < a.size()) {
            ans.push_back(a[i++]);
        }
        while (j < b.size()) {
            ans.push_back(b[j++]);
        }
        return ans;
    }

private:
    void dfs(TreeNode* root, vector<int>& nums) {
        // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
        if (root == nullptr) {
            return;
        }
        // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
        dfs(root->left, nums);
        nums.push_back(root->val);
        // 3. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
        dfs(root->right, nums);
    }
};
}

// 解法 2 · 栈
// 时间 O(n)，辅助 O(h)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/all-elements-in-two-binary-search-trees.cpp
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
    vector<int> getAllElements(TreeNode* root1, TreeNode* root2) {
        vector<int> result;
        Iterator<TreeNode*> left(root1), right(root2);
        while (*left || *right) {
            if (!*right || ((*left) && (*left)->val < (*right)->val)) {
                result.emplace_back((*left)->val);
                ++left;
            } else {
                result.emplace_back((*right)->val);
                ++right;
            }
        }
        return result;
    }

private:
    template<typename T>
    class Iterator {
    public:
        Iterator(T root)
         : stack_{{root, false}}
         , curr_{} {
             ++(*this);
        }
        
        Iterator& operator++() {
            while (!stack_.empty()) {
                T root; bool is_visited;
                tie(root, is_visited) = stack_.back(); stack_.pop_back();
                if (!root) {
                    continue;
                }
                if (is_visited) {
                    curr_ = root;
                    return *this;
                }
                stack_.emplace_back(root->right, false);
                stack_.emplace_back(root, true);
                stack_.emplace_back(root->left, false);
            }
            curr_ = T{};
            return *this;
        }
        
        const T& operator*() const {
            return curr_;
        }
        
    private:
        vector<pair<T, bool>> stack_;
        T curr_;
    };
};
}

using Solution = method1::Solution;

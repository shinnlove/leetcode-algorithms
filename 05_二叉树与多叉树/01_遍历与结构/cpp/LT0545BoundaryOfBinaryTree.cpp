// LeetCode 545 · 二叉树的边界 / Boundary of Binary Tree · Medium
// 配套笔记  ../LT_0545_二叉树与多叉树_二叉树的边界.md
// 手算样例 1（参数列表 → 参考结果）  [[1,null,2,3,4]] → [1,3,4,2]
// 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
// 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #535
// https://leetcode.cn/problems/boundary-of-binary-tree/
// DFS、Simple Solution、Using PreOrder Traversal
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0545.Boundary%20of%20Binary%20Tree/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/boundary-of-binary-tree.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS
// 边界由逆时针的左边界、底端叶子、右边界组成，根只计一次，叶子不与左右边界重复。一次遍历难以同时满足三种方向与去重。 分三次 DFS：左链优先走左（无左走右）且不含叶子；叶子单独收集；右链优先走右且事后反转。根若不是叶子则先放入答案，再拼接三段。三种角色用参数 $i$ 区分。 首先，如果树只有一个节点，那么直接返回这个节点的值的列表。 否则，我们可以通过深度优先搜索，找到二叉树的左边界、叶节点和右边界。 具体地，我们可以通过一个递归函数 $dfs$ 来找到这三个部分。在 $dfs$ 函数中，我们需要传入一个列表 $nums$，一个节点 $root$ 和一个整数 $i$，其中 $nums$ 用来存储当前部分的节点值，而 $root$ 和 $i$ 分别表示当前节点和当前部分的类型（左边界, 叶节点或右边界）。 函数的具体实现如下： - 如果 $root$ 为空，那么直接返回。 - 如果 $i = 0$，那么我们需要找到左边界。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0545.Boundary%20of%20Binary%20Tree/README.md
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
    vector<int> boundaryOfBinaryTree(TreeNode* root) {
        auto dfs = [&](this auto&& dfs, vector<int>& nums, TreeNode* root, int i) -> void {
            if (!root) {
                return;
            }
            if (i == 0) {
                if (root->left != root->right) {
                    nums.push_back(root->val);
                    if (root->left) {
                        // 1. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                        dfs(nums, root->left, i);
                    } else {
                        // 2. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                        dfs(nums, root->right, i);
                    }
                }
            } else if (i == 1) {
                if (root->left == root->right) {
                    nums.push_back(root->val);
                } else {
                    dfs(nums, root->left, i);
                    dfs(nums, root->right, i);
                }
            } else {
                if (root->left != root->right) {
                    nums.push_back(root->val);
                    if (root->right) {
                        dfs(nums, root->right, i);
                    } else {
                        dfs(nums, root->left, i);
                    }
                }
            }
        };
        vector<int> ans = {root->val};
        if (root->left == root->right) {
            return ans;
        }
        vector<int> left, right, leaves;
        dfs(left, root->left, 0);
        dfs(leaves, root, 1);
        dfs(right, root->right, 2);
        ans.insert(ans.end(), left.begin(), left.end());
        ans.insert(ans.end(), leaves.begin(), leaves.end());
        ans.insert(ans.end(), right.rbegin(), right.rend());
        return ans;
    }
};
}

// 解法 2 · Simple Solution
// The boundary of a binary tree consists of three parts traversed in order: the left boundary (top to bottom, excluding leaves), all leaf nodes (left to right), and the right boundary (bottom to top, excluding leaves). We handle each part separately: traverse down the left edge, collect all leaves via recursion, and traverse down the right edge while using a stack to reverse the order.
// 时间: O(n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/boundary-of-binary-tree.md
namespace method2 {
class Solution {
public:
    bool isLeaf(TreeNode* t) {
        return t->left == nullptr && t->right == nullptr;
    }

    void addLeaves(vector<int>& res, TreeNode* root) {
        if (isLeaf(root)) {
            res.push_back(root->val);
        } else {
            if (root->left != nullptr) {
                addLeaves(res, root->left);
            }
            if (root->right != nullptr) {
                addLeaves(res, root->right);
            }
        }
    }

    vector<int> boundaryOfBinaryTree(TreeNode* root) {
        vector<int> res;
        // 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
        if (root == nullptr) {
            return res;
        }

        if (!isLeaf(root)) {
            res.push_back(root->val);
        }

        TreeNode* t = root->left;
        while (t != nullptr) {
            if (!isLeaf(t)) {
                res.push_back(t->val);
            }
            if (t->left != nullptr) {
                t = t->left;
            } else {
                t = t->right;
            }
        }

        addLeaves(res, root);

        stack<int> s;
        t = root->right;
        while (t != nullptr) {
            if (!isLeaf(t)) {
                s.push(t->val);
            }
            if (t->right != nullptr) {
                t = t->right;
            } else {
                t = t->left;
            }
        }

        while (!s.empty()) {
            res.push_back(s.top());
            s.pop();
        }

        return res;
    }
};
}

// 解法 3 · Using PreOrder Traversal
// We can collect all boundary nodes in a single preorder traversal by tracking where each node belongs. Using a flag system, we mark nodes as: root (`0`), left boundary (`1`), right boundary (`2`), or internal (`3`). During traversal, we determine each child's flag based on the parent's flag and whether siblings exist. Left boundary nodes go directly to the result, right boundary nodes are collected in reverse order, and leav…
// 时间: O(n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/boundary-of-binary-tree.md
namespace method3 {
class Solution {
public:
    vector<int> boundaryOfBinaryTree(TreeNode* root) {
        vector<int> left_boundary, right_boundary, leaves;
        preorder(root, left_boundary, right_boundary, leaves, 0);
        left_boundary.insert(left_boundary.end(), leaves.begin(), leaves.end());
        left_boundary.insert(left_boundary.end(), right_boundary.begin(), right_boundary.end());
        return left_boundary;
    }

private:
    bool isLeaf(TreeNode* cur) {
        return cur->left == nullptr && cur->right == nullptr;
    }

    bool isRightBoundary(int flag) {
        return flag == 2;
    }

    bool isLeftBoundary(int flag) {
        return flag == 1;
    }

    bool isRoot(int flag) {
        return flag == 0;
    }

    int leftChildFlag(TreeNode* cur, int flag) {
        if (isLeftBoundary(flag) || isRoot(flag)) {
            return 1;
        } else if (isRightBoundary(flag) && cur->right == nullptr) {
            return 2;
        } else {
            return 3;
        }
    }

    int rightChildFlag(TreeNode* cur, int flag) {
        if (isRightBoundary(flag) || isRoot(flag)) {
            return 2;
        } else if (isLeftBoundary(flag) && cur->left == nullptr) {
            return 1;
        } else {
            return 3;
        }
    }

    void preorder(TreeNode* cur, vector<int>& left_boundary, vector<int>& right_boundary, vector<int>& leaves, int flag) {
        // 处理 cur 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
        if (cur == nullptr) {
            return;
        }

        if (isRightBoundary(flag)) {
            right_boundary.insert(right_boundary.begin(), cur->val);
        } else if (isLeftBoundary(flag) || isRoot(flag)) {
            left_boundary.push_back(cur->val);
        } else if (isLeaf(cur)) {
            leaves.push_back(cur->val);
        }

        preorder(cur->left, left_boundary, right_boundary, leaves, leftChildFlag(cur, flag));
        preorder(cur->right, left_boundary, right_boundary, leaves, rightChildFlag(cur, flag));
    }
};
}

using Solution = method1::Solution;

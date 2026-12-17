// LeetCode 145 · 二叉树的后序遍历 / Binary Tree Postorder Traversal · Easy
// 配套笔记  ../LT_0145_二叉树与多叉树_二叉树的后序遍历.md
// 递归：后序是「左、右、根」。递归先走完左右再记录根。 n\le 100，递归栈可以接受。进阶要求迭代。
// 手算样例 1（参数列表 → 参考结果）  [[1,null,2,3]] → [3,2,1]
// 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
// 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #619
// https://leetcode.cn/problems/binary-tree-postorder-traversal/
// 递归、栈实现后序遍历、Morris 实现后序遍历
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0145.Binary%20Tree%20Postorder%20Traversal/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 递归
// 以 dfs(root) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 后序是「左、右、根」。递归先走完左右再记录根。 $n≤ 100$，递归栈可以接受。进阶要求迭代。 我们先递归左右子树，然后再访问根节点。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数，空间复杂度主要取决于递归调用的栈空间。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0145.Binary%20Tree%20Postorder%20Traversal/README.md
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
    vector<int> postorderTraversal(TreeNode* root) {
        vector<int> ans;
        function<void(TreeNode*)> dfs = [&](TreeNode* root) {
            if (!root) {
                return;
            }
            // 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            dfs(root->left);
            dfs(root->right);
            ans.push_back(root->val);
        };
        dfs(root);
        return ans;
    }
};
}

// 解法 2 · 栈实现后序遍历
// 方法一依赖递归。注意到「根、右、左」恰是前序交换左右孩子，再反转即得「左、右、根」。用栈按这个顺序遍历后整体倒序，不必判断节点是否第二次访问。 先序遍历的顺序是：根、左、右，如果我们改变左右孩子的顺序，就能将顺序变成：根、右、左。最后再将结果反转一下，就得到了后序遍历的结果。 因此，栈实现非递归遍历的思路如下： 1. 定义一个栈 $stk$，先将根节点压入栈 1. 若栈不为空，每次从栈中弹出一个节点 1. 处理该节点 1. 先把节点左孩子压入栈，接着把节点右孩子压入栈（如果有孩子节点） 1. 重复 2-4 1. 将结果反转，得到后序遍历的结果
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点数，空间复杂度主要取决于栈空间。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0145.Binary%20Tree%20Postorder%20Traversal/README.md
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
    vector<int> postorderTraversal(TreeNode* root) {
        vector<int> ans;
        if (!root) {
            return ans;
        }
        stack<TreeNode*> stk;
        stk.push(root);
        while (stk.size()) {
            auto node = stk.top();
            stk.pop();
            ans.push_back(node->val);
            if (node->left) {
                stk.push(node->left);
            }
            if (node->right) {
                stk.push(node->right);
            }
        }
        reverse(ans.begin(), ans.end());
        return ans;
    }
};
}

// 解法 3 · Morris 实现后序遍历
// 方法二仍要 $O(n)$ 栈与一次反转。Morris 按「根、右、左」穿针，最后再反转结果，额外空间降为 $O(1)$。 遍历二叉树节点， 1. 若当前节点 `root` 的右子树为空，将当前节点值添加至结果列表 $ans$ 中，并将当前节点更新为 `root.left` 1. 若当前节点 `root` 的右子树不为空，找到右子树的最左节点 `next`（也即是 `root` 节点在中序遍历下的后继节点）： - 若后继节点 `next` 的左子树为空，将当前节点值添加至结果列表 $ans$ 中，然后将后继节点的左子树指向当前节点 `root`，并将当前节点更新为 `root.right`。 - 若后继节点 `next` 的左子树不为空，将后继节点左子树指向空（即解除 `next` 与 `root` 的指向关系），并将当前节点更新为 `root.left`。 1. 循环以上步骤，直至二叉树节点为空，遍历结束。 1. 最后返回结果列表的逆序即可。
// Morris 遍历无需使用栈，空间复杂度为 O(1)。核心思想是： 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是二叉树的节点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0145.Binary%20Tree%20Postorder%20Traversal/README.md
namespace method3 {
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
    vector<int> postorderTraversal(TreeNode* root) {
        vector<int> ans;
        while (root) {
            if (!root->right) {
                ans.push_back(root->val);
                root = root->left;
            } else {
                TreeNode* next = root->right;
                while (next->left && next->left != root) {
                    next = next->left;
                }
                if (next->left != root) {
                    ans.push_back(root->val);
                    next->left = root;
                    root = root->right;
                } else {
                    next->left = nullptr;
                    root = root->left;
                }
            }
        }
        reverse(ans.begin(), ans.end());
        return ans;
    }
};
}

using Solution = method1::Solution;

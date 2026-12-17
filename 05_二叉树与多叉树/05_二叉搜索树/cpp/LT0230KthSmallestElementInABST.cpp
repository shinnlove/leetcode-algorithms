// LeetCode 230 · 二叉搜索树中第 K 小的元素 / Kth Smallest Element in a BST · Medium
// 配套笔记  ../LT_0230_二叉树与多叉树_二叉搜索树中第_K_小的元素.md
// 利用中序第 K 个访问位置。
// 手算样例 1（参数列表 → 参考结果）  [[3,1,4,null,2],1] → 1
// 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
// 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #102
// https://leetcode.cn/problems/kth-smallest-element-in-a-bst/
// 中序遍历、预处理结点数、Inorder Traversal
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0230.Kth%20Smallest%20Element%20in%20a%20BST/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/kth-smallest-integer-in-bst.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 中序遍历
// BST 的中序遍历即为升序。只需走到第 $k$ 个被访问的结点，不必列出整棵树。 用栈模拟一路向左，弹出时将 $k$ 减一，减到 $0$ 即答案。 由于二叉搜索树的性质，中序遍历一定能得到升序序列，因此可以采用中序遍历找出第 k 小的元素。
// 时间 O(h+k)，最坏 O(n)，空间 O(h)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0230.Kth%20Smallest%20Element%20in%20a%20BST/README.md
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
    int kthSmallest(TreeNode* root, int k) {
        stack<TreeNode*> stk;
        while (root || !stk.empty()) {
            if (root) {
                stk.push(root);
                root = root->left;
            } else {
                root = stk.top();
                stk.pop();
                if (--k == 0) return root->val;
                root = root->right;
            }
        }
        return 0;
    }
};
}

// 解法 2 · 预处理结点数
// 单次中序已够，但若反复查询而树不变，每次 $O(h+k)$ 仍重复走左链。预处理每棵子树的结点数后，可比较左子树规模与 $k$ 决定向左或向右。 一次查询变为沿根下行，适合静态树上的多次询问。 预处理每个结点作为根节点的子树的节点数。 这种算法可以用来优化频繁查找第 k 个树、而二叉搜索树本身不被修改的情况。
// 预处理 O(n)，单次查询 O(h)，总 O(n+h)，空间 O(n)；本封装每次调用都会重建计数，重复查询需复用 BST 对象。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0230.Kth%20Smallest%20Element%20in%20a%20BST/README.md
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
class BST {
public:
    BST(TreeNode* root)
        : root(root) {
        count(root);
    }

    int kthSmallest(int k) {
        TreeNode* node = root;
        while (node) {
            int v = !node->left ? 0 : cnt[node->left];
            if (v == k - 1) return node->val;
            if (v < k - 1) {
                node = node->right;
                k -= (v + 1);
            } else
                node = node->left;
        }
        return 0;
    }

private:
    TreeNode* root;
    unordered_map<TreeNode*, int> cnt;

    int count(TreeNode* root) {
        if (!root) return 0;
        int n = 1 + count(root->left) + count(root->right);
        cnt[root] = n;
        return n;
    }
};

class Solution {
public:
    int kthSmallest(TreeNode* root, int k) {
        BST bst(root);
        return bst.kthSmallest(k);
    }
};
}

// 解法 3 · Inorder Traversal
// A Binary Search Tree (BST) has an important property: Inorder Traversal (Left → Node → Right) always gives values in sorted order. So instead of collecting all values and sorting them manually, we can: 1. Do an inorder traversal. 2. This automatically produces values in ascending order. 3. The k-th element in this inorder list is the answer. This makes the solution more efficient and uses the BST’s inherent structure.
// 时间: O(n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/kth-smallest-integer-in-bst.md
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
    int kthSmallest(TreeNode* root, int k) {
        vector<int> arr;
        dfs(root, arr);
        return arr[k - 1];
    }

    void dfs(TreeNode* node, vector<int>& arr) {
        if (!node) return;
        // 1. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
        dfs(node->left, arr);
        arr.push_back(node->val);
        // 2. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
        dfs(node->right, arr);
    }
};
}

using Solution = method1::Solution;

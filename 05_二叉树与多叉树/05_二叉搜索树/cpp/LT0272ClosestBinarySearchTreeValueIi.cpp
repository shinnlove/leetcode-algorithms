// LeetCode 272 · 最接近的二叉搜索树值 II / Closest Binary Search Tree Value II · Hard
// 配套笔记  ../LT_0272_二叉树与多叉树_最接近的二叉搜索树值_II.md
// 手算样例 1（参数列表 → 参考结果）  [[1],0.0,1] → [1]
// 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
// 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #1383
// https://leetcode.cn/problems/closest-binary-search-tree-value-ii/
// 题解实现、排序 With Custom Comparator、Traverse With 堆
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0272.Closest%20Binary%20Search%20Tree%20Value%20II/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/closest-binary-search-tree-value-ii.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · BFS与DFS
// BST 中序为有序序列，与 $target$ 最近的 $k$ 个数在该序列上构成一段窗口。维护长度为 $k$ 的队列，中序填入。 窗口已满且当前值不再更近时，右侧只会更远，可以剪枝返回。
// 中序搜索最多 n 个节点，维护 k 个候选与高 h 的调用栈，时间 O(n)，空间 O(k+h)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0272.Closest%20Binary%20Search%20Tree%20Value%20II/README.md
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
    queue<int> q;
    double target;
    int k;

    vector<int> closestKValues(TreeNode* root, double target, int k) {
        this->target = target;
        this->k = k;
        dfs(root);
        vector<int> ans;
        while (!q.empty()) {
            ans.push_back(q.front());
            q.pop();
        }
        return ans;
    }

    void dfs(TreeNode* root) {
        if (!root) return;
        // 1. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
        dfs(root->left);
        if (q.size() < k)
            q.push(root->val);
        else {
            if (abs(root->val - target) >= abs(q.front() - target)) return;
            q.pop();
            q.push(root->val);
        }
        // 2. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
        dfs(root->right);
    }
};
}

// 解法 2 · 排序 With Custom Comparator
// 以 dfs(root, arr) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// The simplest approach is to collect all node values from the tree and then sort them based on their distance to the target. Once sorted, the first k elements are the closest values. This works because we just need the k values closest to the target, regardless of their original position in the tree.
// 时间: O(n · log n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/closest-binary-search-tree-value-ii.md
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
    vector<int> closestKValues(TreeNode* root, double target, int k) {
        vector<int> arr;
        dfs(root, arr);

        sort(arr.begin(), arr.end(), [&](int a, int b) {
            return abs(a - target) < abs(b - target);
        });

        return vector<int>(arr.begin(), arr.begin() + k);
    }

    void dfs(TreeNode* node, vector<int>& arr) {
        if (!node) return;
        arr.push_back(node->val);
        // 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
        dfs(node->left, arr);
        dfs(node->right, arr);
    }
};
}

// 解法 3 · Traverse With 堆
// 以 dfs(root) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// Instead of sorting all values, we can use a max-heap of size k to track the k closest values seen so far. As we traverse the tree, we compare each node's distance to the target with the farthest element in our heap. If the current node is closer, we replace the farthest element. This avoids sorting the entire array.
// 时间: O(n · log k) 空间: O(n+k)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/closest-binary-search-tree-value-ii.md
namespace method3 {
class Solution {
public:
    vector<int> closestKValues(TreeNode* root, double target, int k) {
        auto cmp = [&](int a, int b) {
            return abs(a - target) < abs(b - target);
        };
        priority_queue<int, vector<int>, decltype(cmp)> heap(cmp);

        function<void(TreeNode*)> dfs = [&](TreeNode* node) {
            if (!node) return;

            heap.push(node->val);
            if (heap.size() > k) {
                heap.pop();
            }

            // 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            dfs(node->left);
            dfs(node->right);
        };

        dfs(root);

        vector<int> res;
        while (!heap.empty()) {
            res.push_back(heap.top());
            heap.pop();
        }
        return res;
    }
};
}

using Solution = method1::Solution;

// LeetCode 2583 · 二叉树中的第 K 大层和 / Kth Largest Sum in a Binary Tree · Medium
// 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1189
// https://leetcode.cn/problems/kth-largest-sum-in-a-binary-tree/
// BFS + 排序、DFS + 排序、排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2583.Kth%20Largest%20Sum%20in%20a%20Binary%20Tree/README.md
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/335/b/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · BFS + 排序
// 求层和中第 $k$ 大的值，层数不足则返回 $-1$。BFS 按层累加结点值，收集后取第 $k$ 大。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为二叉树的节点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2583.Kth%20Largest%20Sum%20in%20a%20Binary%20Tree/README.md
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
    long long kthLargestLevelSum(TreeNode* root, int k) {
        vector<long long> arr;
        queue<TreeNode*> q{{root}};
        while (!q.empty()) {
            long long t = 0;
            for (int n = q.size(); n; --n) {
                // 从队首取出待扩展状态；新发现的状态从队尾加入。
                root = q.front();
                q.pop();
                t += root->val;
                if (root->left) {
                    q.push(root->left);
                }
                if (root->right) {
                    q.push(root->right);
                }
            }
            arr.push_back(t);
        }
        if (arr.size() < k) {
            return -1;
        }
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(arr.rbegin(), arr.rend());
        return arr[k - 1];
    }
};
}

// 解法 2 · DFS + 排序
// 方法一依赖队列。DFS 带深度同样可把值加到对应层，再取第 $k$ 大，层和的收集方式不同，排序步骤相同。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为二叉树的节点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2583.Kth%20Largest%20Sum%20in%20a%20Binary%20Tree/README.md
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
    long long kthLargestLevelSum(TreeNode* root, int k) {
        vector<long long> arr;
        function<void(TreeNode*, int)> dfs = [&](TreeNode* root, int d) {
            if (!root) {
                return;
            }
            if (arr.size() <= d) {
                arr.push_back(0);
            }
            arr[d] += root->val;
            dfs(root->left, d + 1);
            dfs(root->right, d + 1);
        };
        dfs(root, 0);
        if (arr.size() < k) {
            return -1;
        }
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(arr.rbegin(), arr.rend());
        return arr[k - 1];
    }
};
}

// 解法 3 · 排序
// 首先，利用 BFS，可以得到二叉树每一层的节点值之和，具体请看【基础算法精讲 13】，本文用双数组实现。 BFS 的同时，把每一层的节点值之和保存到一个列表 $a$ 中，把 $a$ 排序后就可以得到第 $k$ 大。此外，也可以用快速选择得到第 $k$ 大。 如果 $k$ 大于 $a$ 的长度，返回 $-1$。
// 时间复杂度：排序写法 O(nlog n)，快速选择写法 O(n)，其中 n 为二叉树的节点个数。 空间复杂度：O(n)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/335/b/README.md
namespace method3 {
class Solution {
public:
    long long kthLargestLevelSum(TreeNode *root, int k) {
        vector<long long> a;
        vector<TreeNode*> q = {root};
        while (!q.empty()) {
            long long sum = 0;
            vector<TreeNode*> nxt;
            for (auto node : q) {
                sum += node->val;
                if (node->left)  nxt.push_back(node->left);
                if (node->right) nxt.push_back(node->right);
            }
            a.push_back(sum);
            q = move(nxt);
        }
        int n = a.size();
        if (k > n) {
            return -1;
        }
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        ranges::sort(a);
        return a[n - k];
    }
};
}

using Solution = method1::Solution;

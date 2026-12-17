// LeetCode 637 · 二叉树的层平均值 / Average of Levels in Binary Tree · Easy
// 配套笔记  ../LT_0637_二叉树与多叉树_二叉树的层平均值.md
// 每层求平均，累计用足够宽的类型。
// 手算样例 1（参数列表 → 参考结果）  [[3,9,20,null,null,15,7]] → [3.0,14.5,11.0]
// 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
// 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #271
// https://leetcode.cn/problems/average-of-levels-in-binary-tree/
// BFS、DFS
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0637.Average%20of%20Levels%20in%20Binary%20Tree/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · BFS
// 按层求平均值，自然按层遍历。节点数可达 $10^4$，一次 BFS 即可。 队列每次取出整层，累加后除以层大小，并把孩子入队。 我们可以使用广度优先搜索的方法，遍历每一层的节点，计算每一层的平均值。 具体地，我们定义一个队列 $q$，初始时将根节点加入队列。每次将队列中的所有节点取出，计算这些节点的平均值，加入答案数组中，并将这些节点的子节点加入队列。重复这一过程，直到队列为空。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点个数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0637.Average%20of%20Levels%20in%20Binary%20Tree/README.md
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
    vector<double> averageOfLevels(TreeNode* root) {
        queue<TreeNode*> q{{root}};
        vector<double> ans;
        while (!q.empty()) {
            // 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
            int n = q.size();
            long long s = 0;
            for (int i = 0; i < n; ++i) {
                root = q.front();
                q.pop();
                s += root->val;
                if (root->left) {
                    q.push(root->left);
                }
                if (root->right) {
                    q.push(root->right);
                }
            }
            ans.push_back(s * 1.0 / n);
        }
        return ans;
    }
};
}

// 解法 2 · DFS
// 以 dfs(root, 0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// BFS 需要队列。DFS 按深度累加 $(\text{和}, \text{个数})$，最后再相除，不显式分层，结果相同。 我们也可以使用深度优先搜索的方法，来计算每一层的平均值。 具体地，我们定义一个数组 $s$，其中 $s[i]$ 是一个二元组，表示第 $i$ 层的节点值之和以及节点个数。我们对树进行深度优先搜索，对于每一个节点，我们将节点的值加到对应的 $s[i]$ 中，并将节点个数加一。最后，对于每一个 $s[i]$，我们计算平均值，加入答案数组中。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点个数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0637.Average%20of%20Levels%20in%20Binary%20Tree/README.md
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

using ll = long long;

class Solution {
public:
    vector<ll> s;
    vector<int> cnt;

    vector<double> averageOfLevels(TreeNode* root) {
        dfs(root, 0);
        vector<double> ans(s.size());
        for (int i = 0; i < s.size(); ++i) {
            ans[i] = (s[i] * 1.0 / cnt[i]);
        }
        return ans;
    }

    void dfs(TreeNode* root, int i) {
        if (!root) return;
        if (s.size() == i) {
            s.push_back(root->val);
            cnt.push_back(1);
        } else {
            s[i] += root->val;
            cnt[i]++;
        }
        // 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
        dfs(root->left, i + 1);
        dfs(root->right, i + 1);
    }
};
}

// 解法 3 · 逐项维护状态
// 时间 O(n)，辅助 O(h)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/average-of-levels-in-binary-tree.cpp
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
    vector<double> averageOfLevels(TreeNode* root) {
        vector<double> result;
        vector<TreeNode *> q;
        q.emplace_back(root);
        while (!q.empty()) {
            long long sum = 0, count = 0;
            vector<TreeNode *> next_q;
            for (const auto& n : q) {
                sum += n->val;
                ++count;
                if (n->left) {
                    next_q.emplace_back(n->left);
                }
                if (n->right) {
                    next_q.emplace_back(n->right);
                }
            }
            swap(q, next_q);
            result.emplace_back(sum * 1.0 / count);
        }
        return result;
    }
};
}

using Solution = method1::Solution;

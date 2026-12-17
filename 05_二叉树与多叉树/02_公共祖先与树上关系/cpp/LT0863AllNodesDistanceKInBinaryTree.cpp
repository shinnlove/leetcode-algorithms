// LeetCode 863 · 二叉树中所有距离为 K 的结点 / All Nodes Distance K in Binary Tree · Medium
// 05_二叉树与多叉树 / 02_公共祖先与树上关系 · 全局 #202
// https://leetcode.cn/problems/all-nodes-distance-k-in-binary-tree/
// DFS + 哈希表、DFS、哈希计数、哈希集合
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0863.All%20Nodes%20Distance%20K%20in%20Binary%20Tree/README.md
// https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/all-nodes-distance-k-in-binary-tree.cpp
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS + 哈希表
// 在二叉树中找与 $target$ 距离为 $k$ 的结点。只有向下的孩子指针时，无法走向父结点。结点至多 $500$ 个，可先建父指针再从 $target$ 向外走 $k$ 步。 第一次 DFS 记下每个结点的父亲，第二次从 $target$ 向左、右、父三向扩展，避开来路，深度为 $0$ 时收集结点。 我们先用 DFS 遍历整棵树，将每个节点的父节点保存到哈希表 $g$ 中。 接下来，我们再次用 DFS，从 $target$ 出发，向上向下搜索距离为 $k$ 的节点，添加到结果数组中。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树的节点个数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0863.All%20Nodes%20Distance%20K%20in%20Binary%20Tree/README.md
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
    vector<int> distanceK(TreeNode* root, TreeNode* target, int k) {
        unordered_map<TreeNode*, TreeNode*> g;
        vector<int> ans;

        auto dfs = [&](this auto&& dfs, TreeNode* node, TreeNode* fa) {
            if (!node) return;
            g[node] = fa;
            dfs(node->left, node);
            dfs(node->right, node);
        };

        auto dfs2 = [&](this auto&& dfs2, TreeNode* node, TreeNode* fa, int k) {
            if (!node) return;
            if (k == 0) {
                ans.push_back(node->val);
                return;
            }
            for (auto&& nxt : {node->left, node->right, g[node]}) {
                if (nxt != fa) {
                    dfs2(nxt, node, k - 1);
                }
            }
        };

        dfs(root, nullptr);
        dfs2(target, nullptr, k);
        return ans;
    }
};
}

// 解法 2 · DFS、哈希计数、哈希集合
// 我们先用 DFS 遍历整棵树，将每个节点的父节点保存到哈希表 $g$ 中。 接下来，我们再次用 DFS，从 $target$ 出发，向上向下搜索距离为 $k$ 的节点，添加到结果数组中。
// ；时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树的节点个数。
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/all-nodes-distance-k-in-binary-tree.cpp
namespace method2 {
// Time:  O(n)
// Space: O(n)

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
    vector<int> distanceK(TreeNode* root, TreeNode* target, int K) {
        unordered_map<int, vector<int>> neighbors;
        dfs(nullptr, root, &neighbors);

        vector<int> bfs{target->val};
        unordered_set<int> lookup{target->val};
        for (int i = 0; i < K; ++i) {
            vector<int> curr;
            for (const auto& node : bfs) {
                for (const auto& nei : neighbors[node]) {
                    if (!lookup.count(nei)) {
                        curr.emplace_back(nei);
                        lookup.emplace(nei);
                    }
                }
            }
            swap(bfs, curr);
        }
        return bfs;
    }

private:
    void dfs(TreeNode *parent, TreeNode *child,
             unordered_map<int, vector<int>> *neighbors) {
        if (!child) {
            return;
        }
        if (parent) {
            (*neighbors)[parent->val].emplace_back(child->val);
            (*neighbors)[child->val].emplace_back(parent->val);
        }
        dfs(child, child->left, neighbors);
        dfs(child, child->right, neighbors);
    }
};
}

using Solution = method1::Solution;

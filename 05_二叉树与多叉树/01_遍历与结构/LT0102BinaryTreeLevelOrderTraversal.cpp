// LeetCode 102 · 二叉树的层序遍历 / Binary Tree Level Order Traversal · Medium
// 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #66
// https://leetcode.cn/problems/binary-tree-level-order-traversal/
// BFS、深度优先搜索、按目标深度分别做限深 DFS
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0102.Binary%20Tree%20Level%20Order%20Traversal/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/level-order-traversal-of-binary-tree.md
// 本版依据题面独立实现
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · BFS
// 题目要按层输出节点值。深度优先也能记下深度再分组，但同一层的左右顺序还要额外整理。 $n ≤ 2000$，一层最多 $O(n)$ 个节点。 广度优先天然按层扩张：队列中当前一批节点恰为一层，出队时收集取值并压入孩子，即可得到从左到右的一层结果。 我们可以使用 BFS 的方法来解决这道题。首先将根节点入队，然后不断地进行以下操作，直到队列为空： - 遍历当前队列中的所有节点，将它们的值存储到一个临时数组 $t$ 中，然后将它们的孩子节点入队。 - 将临时数组 $t$ 存储到答案数组中。 最后返回答案数组即可。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点个数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0102.Binary%20Tree%20Level%20Order%20Traversal/README.md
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
    vector<vector<int>> levelOrder(TreeNode* root) {
        vector<vector<int>> ans;
        if (!root) return ans;
        queue<TreeNode*> q{{root}};
        while (!q.empty()) {
            vector<int> t;
            for (int n = q.size(); n; --n) {
                // 从队首取出待扩展状态；新发现的状态从队尾加入。
                auto node = q.front();
                q.pop();
                t.push_back(node->val);
                if (node->left) {
                    q.push(node->left);
                }
                if (node->right) {
                    q.push(node->right);
                }
            }
            ans.push_back(t);
        }
        return ans;
    }
};
}

// 解法 2 · 深度优先搜索
// Level order traversal means visiting the tree level by level, from top to bottom. With DFS, instead of using a queue, we use recursion and pass the current depth. Each time we reach a node: - If this is the first time visiting this depth, create a new list for that level. - Add the node's value to the list for that depth. - Recursively explore left and right children with `depth + 1`.
// 时间: O(n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/level-order-traversal-of-binary-tree.md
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
    vector<vector<int>> res;

    vector<vector<int>> levelOrder(TreeNode* root) {
        dfs(root, 0);
        return res;
    }

    void dfs(TreeNode* node, int depth) {
        if (!node) return;

        if (res.size() == depth) {
            res.push_back(vector<int>());
        }

        res[depth].push_back(node->val);
        dfs(node->left, depth + 1);
        dfs(node->right, depth + 1);
    }
};
}

// 解法 3 · 按目标深度分别做限深 DFS
// 逐次枚举要收集的深度。搜索到目标深度就输出并返回，天然维持同层从左到右的顺序。它用重复扫描换掉了宽度可能很大的 BFS 队列。
// 树高 h，最坏 O(nh) 时间，辅助 O(h)，另计返回列表。
// 本版依据题面独立实现
namespace method3 {
class Solution {
public:
    void collect(TreeNode* u,int depth,vector<int>& layer){
        if(!u)return;if(!depth){layer.push_back(u->val);return;}collect(u->left,depth-1,layer);collect(u->right,depth-1,layer);
    }
    vector<vector<int>> levelOrder(TreeNode* root){
        vector<vector<int>> result;for(int d=0;;d++){vector<int>layer;collect(root,d,layer);if(layer.empty())return result;result.push_back(move(layer));}
    }
};
}

using Solution = method1::Solution;

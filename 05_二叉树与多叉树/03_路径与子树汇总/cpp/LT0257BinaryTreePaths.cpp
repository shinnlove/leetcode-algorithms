// LeetCode 257 · 二叉树的所有路径 / Binary Tree Paths · Easy
// 配套笔记  ../LT_0257_二叉树与多叉树_二叉树的所有路径.md
// 输出所有根到叶路径。
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,null,5]] → ["1->2->5","1->3"]
// 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
// 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #437
// https://leetcode.cn/problems/binary-tree-paths/
// DFS
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0257.Binary%20Tree%20Paths/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS
// 根到叶的路径需在遍历时记下沿途结点。DFS 下行时把当前值加入路径，到达叶子则拼接进答案，返回时弹出以回溯。 我们可以使用深度优先搜索的方法遍历整棵二叉树，每一次我们将当前的节点添加到路径中。如果当前的节点是叶子节点，则我们将整个路径加入到答案中。否则我们继续递归遍历节点的孩子节点。最后当我们递归结束返回到当前节点时，我们需要将当前节点从路径中删除。
// 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 是二叉树的节点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0257.Binary%20Tree%20Paths/README.md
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
    vector<string> binaryTreePaths(TreeNode* root) {
        vector<string> ans;
        vector<string> t;
        function<void(TreeNode*)> dfs = [&](TreeNode* root) {
            if (!root) {
                return;
            }
            t.push_back(to_string(root->val));
            if (!root->left && !root->right) {
                ans.push_back(join(t));
            } else {
                // 1. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
                dfs(root->left);
                dfs(root->right);
            }
            t.pop_back();
        };
        dfs(root);
        return ans;
    }

    string join(vector<string>& t, string sep = "->") {
        string ans;
        for (int i = 0; i < t.size(); ++i) {
            if (i > 0) {
                // 2. 本轮对 ans 的贡献是 sep。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += sep;
            }
            // 3. 本轮对 ans 的贡献是 t[i]。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += t[i];
        }
        return ans;
    }
};
}

// 解法 2 · 逐项维护状态
// 时间 O(n * h)，辅助 O(h)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/binary-tree-paths.cpp
namespace method2 {
// Time:  O(n * h)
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
    vector<string> binaryTreePaths(TreeNode* root) {
        vector<string> result;
        vector<TreeNode *> path;
        binaryTreePathsRecu(root, &path, &result);
        return result;
    }

    void binaryTreePathsRecu(TreeNode *node, vector<TreeNode *> *path, vector<string> *result) {
        if (!node) {
            return;
        }

        if (!node->left && !node->right) {
            string ans = "";
            for (const auto& n : *path) {
                ans.append(to_string(n->val).append("->"));
            }
            result->emplace_back(move(ans.append(to_string(node->val))));
        }
            
        if (node->left) {
            path->emplace_back(node);
            binaryTreePathsRecu(node->left, path, result);
            path->pop_back();
        }

        if (node->right) {
            path->emplace_back(node);
            binaryTreePathsRecu(node->right, path, result);
            path->pop_back();
        }
    }
};
}

using Solution = method1::Solution;

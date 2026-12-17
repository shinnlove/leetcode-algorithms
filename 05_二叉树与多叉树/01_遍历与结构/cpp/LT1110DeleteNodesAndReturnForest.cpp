// LeetCode 1110 · 删点成林 / Delete Nodes And Return Forest · Medium
// 配套笔记  ../LT_1110_二叉树与多叉树_删点成林.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5,6,7],[3,5]] → [[1,2,null,4],[6],[7]]
// 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
// 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #572
// https://leetcode.cn/problems/delete-nodes-and-return-forest/
// DFS、哈希集合
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1110.Delete%20Nodes%20And%20Return%20Forest/README.md
// https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/delete-nodes-and-return-forest.cpp
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS
// 以 dfs(root) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 删除若干结点后，原树裂成森林；新根是「自身未删，且父结点被删（或本为原根）」的结点。后序 DFS 先处理完左右子树，再决定当前结点是否删除：若删除，则仍然存活的孩子各自成为新树的根。 待删集合放入哈希表，判断为期望常数时间。根若未被删除，最后再加入答案。 我们先用哈希表或者一个长度为 $1001$ 的数组 $s$ 记录所有需要删除的节点。 接下来，设计一个函数 $dfs(root)$，它会返回以 $root$ 为根的子树中，删除所有需要删除的节点后的树的根节点。函数 $dfs(root)$ 的执行逻辑如下： - 如果 $root$ 为空，那么我们返回空； - 否则，我们递归执行 $dfs(root.left)$ 和 $dfs(root.right)$，并将返回值分别赋给 $root.left$ 和 $root.right$。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是树的节点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1110.Delete%20Nodes%20And%20Return%20Forest/README.md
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
    vector<TreeNode*> delNodes(TreeNode* root, vector<int>& to_delete) {
        bool s[1001];
        memset(s, 0, sizeof(s));
        for (int x : to_delete) {
            s[x] = true;
        }
        vector<TreeNode*> ans;
        function<TreeNode*(TreeNode*)> dfs = [&](TreeNode* root) -> TreeNode* {
            if (!root) {
                return nullptr;
            }
            // 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
            root->left = dfs(root->left);
            root->right = dfs(root->right);
            if (!s[root->val]) {
                return root;
            }
            if (root->left) {
                ans.push_back(root->left);
            }
            if (root->right) {
                ans.push_back(root->right);
            }
            return nullptr;
        };
        if (dfs(root)) {
            ans.push_back(root);
        }
        return ans;
    }
};
}

// 解法 2 · 哈希集合
// 时间 O(n)，辅助 O(h + d), d is the number of to_delete
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/delete-nodes-and-return-forest.cpp
namespace method2 {
// Time:  O(n)
// Space: O(h + d), d is the number of to_delete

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
    vector<TreeNode*> delNodes(TreeNode* root, vector<int>& to_delete) {
        vector<TreeNode *> result;
        unordered_set<int> to_delete_set(to_delete.cbegin(), to_delete.cend());
        delNodesHelper(to_delete_set, root, true, &result);
        return result;
    }

private:
    TreeNode *delNodesHelper(const unordered_set<int>& to_delete_set,
                             TreeNode *root,
                             bool is_root,
                             vector<TreeNode *> *result) {
        if (!root) {
            return nullptr;
        }
        bool is_deleted = to_delete_set.count(root->val) != 0;
        if (is_root && !is_deleted) {
            result->emplace_back(root);
        }
        root->left = delNodesHelper(to_delete_set, root->left, is_deleted, result);
        root->right = delNodesHelper(to_delete_set, root->right, is_deleted, result);
        return is_deleted ? nullptr : root;
    }
};
}

// 解法 3 · 深度优先搜索、哈希集合
// 时间 O(n)，空间 O(h + ／toDelete／)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1110.%20Delete%20Nodes%20And%20Return%20Forest
namespace method3 {
class Solution {
 public:
  vector<TreeNode*> delNodes(TreeNode* root, vector<int>& to_delete) {
    vector<TreeNode*> ans;
    dfs(root, {to_delete.begin(), to_delete.end()}, true, ans);
    return ans;
  }

 private:
  TreeNode* dfs(TreeNode*& root, const unordered_set<int>&& toDeleteSet,
                bool isRoot, vector<TreeNode*>& ans) {
    // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
    if (root == nullptr)
      return nullptr;

    const bool deleted = toDeleteSet.contains(root->val);
    if (isRoot && !deleted)
      ans.push_back(root);

    // If root is deleted, both children have the possibility to be a new root
    root->left = dfs(root->left, std::move(toDeleteSet), deleted, ans);
    // 2. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
    root->right = dfs(root->right, std::move(toDeleteSet), deleted, ans);
    return deleted ? nullptr : root;
  }
};
}

using Solution = method1::Solution;

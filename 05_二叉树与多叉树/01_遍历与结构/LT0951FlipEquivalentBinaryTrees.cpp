// LeetCode 951 · 翻转等价二叉树 / Flip Equivalent Binary Trees · Medium
// 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1566
// https://leetcode.cn/problems/flip-equivalent-binary-trees/
// 题解实现、广度优先搜索、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0951.Flip%20Equivalent%20Binary%20Trees/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/flip-equivalent-binary-trees.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/951.%20Flip%20Equivalent%20Binary%20Trees
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS
// 判断两棵树能否通过翻转左右孩子变得相同。结点值唯一，规模不超过 $100$。根值必须相同；翻转只发生在某一结点的两个孩子之间，因此递归时允许“不翻”或“对调后再比”，两支有一支成立即可。
// 题面各节点值唯一，对应子树按根值决定是否交换。匹配时间 O(n)，递归深度 O(h)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0951.Flip%20Equivalent%20Binary%20Trees/README.md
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
    bool flipEquiv(TreeNode* root1, TreeNode* root2) {
        return dfs(root1, root2);
    }

    bool dfs(TreeNode* root1, TreeNode* root2) {
        if (root1 == root2 || (!root1 && !root2)) return true;
        if (!root1 || !root2 || root1->val != root2->val) return false;
        return (dfs(root1->left, root2->left) && dfs(root1->right, root2->right)) || (dfs(root1->left, root2->right) && dfs(root1->right, root2->left));
    }
};
}

// 解法 2 · 广度优先搜索
// We can solve this iteratively using a queue to process node pairs level by level. For each pair of nodes, we check if their values match. Then we determine whether to compare children directly or in flipped order by checking which pairing makes the left children's values match.
// 时间: O(n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/flip-equivalent-binary-trees.md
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
    bool flipEquiv(TreeNode* root1, TreeNode* root2) {
        queue<pair<TreeNode*, TreeNode*>> q;
        q.push({root1, root2});

        while (!q.empty()) {
            // 从队首取出待扩展状态；新发现的状态从队尾加入。
            auto [node1, node2] = q.front();
            q.pop();

            if (!node1 || !node2) {
                if (node1 != node2) return false;
                continue;
            }

            if (node1->val != node2->val) return false;

            if ((node1->left && node2->left && node1->left->val == node2->left->val) ||
                (!node1->left && !node2->left)) {
                q.push({node1->left, node2->left});
                q.push({node1->right, node2->right});
            } else {
                q.push({node1->left, node2->right});
                q.push({node1->right, node2->left});
            }
        }

        return true;
    }
};
}

// 解法 3 · 逐项维护状态
// 完整实现位于本题的 C++ 文件。返回处 `return flipEquiv(root1->left, root2->left) &&` 给出了这一版最终取值的位置。
// 时间 O(n)，空间 O(h)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/951.%20Flip%20Equivalent%20Binary%20Trees
namespace method3 {
class Solution {
 public:
  bool flipEquiv(TreeNode* root1, TreeNode* root2) {
    if (root1 == nullptr)
      return root2 == nullptr;
    if (root2 == nullptr)
      return root1 == nullptr;
    if (root1->val != root2->val)
      return false;
    return flipEquiv(root1->left, root2->left) &&
               flipEquiv(root1->right, root2->right) ||
           flipEquiv(root1->left, root2->right) &&
               flipEquiv(root1->right, root2->left);
  }
};
}

using Solution = method1::Solution;

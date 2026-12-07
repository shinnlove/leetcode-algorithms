// LeetCode 111 · 二叉树的最小深度 / Minimum Depth of Binary Tree · Easy
// 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #414
// https://leetcode.cn/problems/minimum-depth-of-binary-tree/
// 递归、BFS、自顶向下 深度优先搜索
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0111.Minimum%20Depth%20of%20Binary%20Tree/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/111.%20Minimum%20Depth%20of%20Binary%20Tree
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 递归
// 最小深度是根到最近叶子的节点数。注意「只有一侧孩子」的节点不是叶子，必须继续走向仅有的那一侧，否则会把缺失的孩子当成深度 $0$。 $n ≤ 10^5$。 递归时：空树为 $0$；缺左则 $1$ 加上右子树最小深度；缺右同理；两侧都在则取较小者加 $1$。 递归的终止条件是当前节点为空，此时返回 $0$；如果当前节点左右子树有一个为空，返回不为空的子树的最小深度加 $1$；如果当前节点左右子树都不为空，返回左右子树最小深度的较小值加 $1$。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点个数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0111.Minimum%20Depth%20of%20Binary%20Tree/README.md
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
    int minDepth(TreeNode* root) {
        if (!root) {
            return 0;
        }
        if (!root->left) {
            return 1 + minDepth(root->right);
        }
        if (!root->right) {
            return 1 + minDepth(root->left);
        }
        return 1 + min(minDepth(root->left), minDepth(root->right));
    }
};
}

// 解法 2 · BFS
// 方法一可能先走完整棵深树才遇到最近叶子。最小深度对应最短路径，BFS 按层扩张，第一次到达叶子即可停止，偏斜树时常数更好。 使用队列实现广度优先搜索，初始时将根节点加入队列。每次从队列中取出一个节点，如果该节点是叶子节点，则直接返回当前深度；如果该节点不是叶子节点，则将该节点的所有非空子节点加入队列。继续搜索下一层节点，直到找到叶子节点。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是二叉树的节点个数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0111.Minimum%20Depth%20of%20Binary%20Tree/README.md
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
    int minDepth(TreeNode* root) {
        if (!root) {
            return 0;
        }
        queue<TreeNode*> q{{root}};
        int ans = 0;
        while (1) {
            ++ans;
            for (int n = q.size(); n; --n) {
                // 从队首取出待扩展状态；新发现的状态从队尾加入。
                auto node = q.front();
                q.pop();
                if (!node->left && !node->right) {
                    return ans;
                }
                if (node->left) {
                    q.push(node->left);
                }
                if (node->right) {
                    q.push(node->right);
                }
            }
        }
    }
};
}

// 解法 3 · 自顶向下 深度优先搜索
// 用队列保存当前待处理的节点或状态，出队后再扩展下一批。
// 时间 O(n)，空间 O(h)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/111.%20Minimum%20Depth%20of%20Binary%20Tree
namespace method3 {
class Solution {
 public:
  int minDepth(TreeNode* root) {
    if (root == nullptr)
      return 0;

    queue<TreeNode*> q{{root}};

    for (int step = 1; !q.empty(); ++step)
      for (int sz = q.size(); sz > 0; --sz) {
        // 从队首取出待扩展状态；新发现的状态从队尾加入。
        TreeNode* node = q.front();
        q.pop();
        if (node->left == nullptr && node->right == nullptr)
          return step;
        if (node->left)
          q.push(node->left);
        if (node->right)
          q.push(node->right);
      }

    throw;
  }
};
}

using Solution = method1::Solution;

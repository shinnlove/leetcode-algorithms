// LeetCode 513 · 找树左下角的值 / Find Bottom Left Tree Value · Medium
// 配套笔记  ../LT_0513_二叉树与多叉树_找树左下角的值.md
// BFS：BFS每层开始记录队首，最后一次就是最深层最左节点。DFS保持先左后右，仅在首次到达更深层时更新答案。
// 手算样例 1（参数列表 → 参考结果）  [[2,1,3]] → 1
// 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
// 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #876
// https://leetcode.cn/problems/find-bottom-left-tree-value/
// BFS、DFS、Morris Traversal
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0513.Find%20Bottom%20Left%20Tree%20Value/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-bottom-left-tree-value.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · BFS
// BFS每层开始记录队首，最后一次就是最深层最左节点。DFS保持先左后右，仅在首次到达更深层时更新答案。 BFS 找最后一层第一个节点。
// 两种解法时间O(n)。BFS队列O(w)，w为最大层宽；DFS栈O(h)，h为树高。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0513.Find%20Bottom%20Left%20Tree%20Value/README.md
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
    int findBottomLeftValue(TreeNode* root) {
        queue<TreeNode*> q{{root}};
        int ans = 0;
        while (!q.empty()) {
            ans = q.front()->val;
            // 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
            for (int i = q.size(); i; --i) {
                TreeNode* node = q.front();
                q.pop();
                if (node->left) q.push(node->left);
                if (node->right) q.push(node->right);
            }
        }
        return ans;
    }
};
}

// 解法 2 · DFS
// 以 dfs(root, 1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// BFS每层开始记录队首，最后一次就是最深层最左节点。DFS保持先左后右，仅在首次到达更深层时更新答案。 DFS 先序遍历，找深度最大的，且第一次被遍历到的节点。
// 两种解法时间O(n)。BFS队列O(w)，w为最大层宽；DFS栈O(h)，h为树高。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0513.Find%20Bottom%20Left%20Tree%20Value/README.md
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
    int ans = 0;
    int mx = 0;
    int findBottomLeftValue(TreeNode* root) {
        dfs(root, 1);
        return ans;
    }

    void dfs(TreeNode* root, int curr) {
        if (!root) return;
        // 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
        dfs(root->left, curr + 1);
        dfs(root->right, curr + 1);
        if (mx < curr) {
            mx = curr;
            ans = root->val;
        }
    }
};
}

// 解法 3 · Morris Traversal
// Morris traversal lets us traverse the tree without using extra space for a stack or recursion. We temporarily modify the tree by threading right pointers of predecessor nodes back to their successors, creating a way to return after visiting the left subtree. We track depth manually by counting steps down and back up, updating our result whenever we reach a new maximum depth.
// 时间: O(n) 空间: O(1) extra space.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-bottom-left-tree-value.md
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
    int findBottomLeftValue(TreeNode* root) {
        int res = root->val, maxDepth = -1, curDepth = 0;
        TreeNode* cur = root;

        while (cur) {
            if (!cur->left) {
                // 边界自测  令 curDepth 恰好等于 maxDepth，不会进入这一分支。若改变比较符号，最小反例是什么？
                if (curDepth > maxDepth) {
                    maxDepth = curDepth;
                    res = cur->val;
                }
                cur = cur->right;
                curDepth++;
            } else {
                TreeNode* prev = cur->left;
                int steps = 1;
                while (prev->right && prev->right != cur) {
                    prev = prev->right;
                    steps++;
                }

                if (!prev->right) {
                    prev->right = cur;
                    cur = cur->left;
                    curDepth++;
                } else {
                    prev->right = nullptr;
                    curDepth -= steps;
                    cur = cur->right;
                }
            }
        }
        return res;
    }
};
}

using Solution = method1::Solution;

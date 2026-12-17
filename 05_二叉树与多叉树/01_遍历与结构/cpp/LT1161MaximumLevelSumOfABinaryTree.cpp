// LeetCode 1161 · 最大层内元素和 / Maximum Level Sum of a Binary Tree · Medium
// 配套笔记  ../LT_1161_二叉树与多叉树_最大层内元素和.md
// 每层求和，保留最早最大层。
// 手算样例 1（参数列表 → 参考结果）  [[1,7,0,7,-8,null,null]] → 2
// 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
// 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #234
// https://leetcode.cn/problems/maximum-level-sum-of-a-binary-tree/
// BFS、DFS
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1161.Maximum%20Level%20Sum%20of%20a%20Binary%20Tree/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · BFS
// 层号与层和天然对应层次遍历。BFS 按层取出当前队列中的全部结点并求和，同时记下更大层和对应的层号；和相等时不更新，从而保留较小层号。整棵树访问一次。 BFS 层次遍历，求每一层的节点和，找出节点和最大的层，若有多个层的节点和最大，则返回最小的层。 具体地，我们使用一个队列 $q$ 来存储当前层的节点。每次遍历时，我们记录当前层的节点和 $s$，然后将当前层的所有节点的子节点加入队列中，准备遍历下一层。我们使用变量 $mx$ 来记录当前最大的节点和，使用变量 $ans$ 来记录对应的层号。每次计算完一层的节点和后，如果 $s$ 大于 $mx$，则更新 $mx$ 和 $ans$。最后返回 $ans$ 即可。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树的节点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1161.Maximum%20Level%20Sum%20of%20a%20Binary%20Tree/README.md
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
    int maxLevelSum(TreeNode* root) {
        queue<TreeNode*> q{{root}};
        // 1. 给 mx 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
        int mx = INT_MIN;
        int ans = 0;
        int i = 0;
        while (!q.empty()) {
            ++i;
            int s = 0;
            // 2. 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
            for (int n = q.size(); n; --n) {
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
            if (mx < s) {
                mx = s;
                ans = i;
            }
        }
        return ans;
    }
};
}

// 解法 2 · DFS
// 方法一需要队列存放整层结点。DFS 用数组 $s[i]$ 累加深度 $i$ 的结点值，递归栈只与树高有关。最后在 $s$ 上取最大和的最小下标，语义与 BFS 相同。 我们也可以使用 DFS 求解。我们用一个数组 $s$ 来存储每一层的节点和，数组的下标表示层数，数组的值表示节点和。我们使用 DFS 遍历二叉树，将每个节点的值加到对应层数的节点和上。最后，我们返回 $s$ 中的最大值对应的下标即可。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为二叉树的节点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1161.Maximum%20Level%20Sum%20of%20a%20Binary%20Tree/README.md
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
    int maxLevelSum(TreeNode* root) {
        vector<int> s;
        dfs(root, 0, s);
        // 1. 给 mx 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
        int mx = INT_MIN;
        int ans = 0;
        for (int i = 0; i < s.size(); ++i)
            if (mx < s[i]) mx = s[i], ans = i + 1;
        return ans;
    }

    void dfs(TreeNode* root, int i, vector<int>& s) {
        if (!root) return;
        if (s.size() == i)
            s.push_back(root->val);
        else
            s[i] += root->val;
        // 2. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
        dfs(root->left, i + 1, s);
        dfs(root->right, i + 1, s);
    }
};
}

using Solution = method1::Solution;

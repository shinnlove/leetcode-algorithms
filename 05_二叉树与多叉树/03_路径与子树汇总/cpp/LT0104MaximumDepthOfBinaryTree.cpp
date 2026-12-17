// LeetCode 104 · 二叉树的最大深度 / Maximum Depth of Binary Tree · Easy
// 配套笔记  ../LT_0104_二叉树与多叉树_二叉树的最大深度.md
// 返回左右子树高度最大值加一。
// 手算样例 1（参数列表 → 参考结果）  [[3,9,20,null,null,15,7]] → 3
// 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
// 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #91
// https://leetcode.cn/problems/maximum-depth-of-binary-tree/
// 递归、逐层 BFS 计数、显式 DFS 栈携带路径深度
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0104.Maximum%20Depth%20of%20Binary%20Tree/README.md
// 本版依据题面独立实现
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 递归
// 树的深度是根到最远叶子的边数加一。层序统计层数可行， $n ≤ 10^4$ 时间足够。树本身按递归定义，当前树的深度等于左右子树深度的较大值再加一，空树深度为 $0$。为此对左右子树递归求深度后取最大即可。 递归遍历左右子树，求左右子树的最大深度，然后取最大值加 $1$ 即可。
// 时间复杂度 O(n)。其中 n 是二叉树的节点数。每个节点在递归中只被遍历一次。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0104.Maximum%20Depth%20of%20Binary%20Tree/README.md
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
    int maxDepth(TreeNode* root) {
        if (!root) return 0;
        int l = maxDepth(root->left), r = maxDepth(root->right);
        return 1 + max(l, r);
    }
};
}

// 解法 2 · 逐层 BFS 计数
// 队列的当前长度确定一层的边界。处理完所有当前节点才把深度加一。
// 时间 O(n)，辅助 O(w)，w 为最大层宽。
// 本版依据题面独立实现
namespace method2 {
class Solution {
public:
    int maxDepth(TreeNode* root){
        if(!root)return 0;queue<TreeNode*> q;q.push(root);int depth=0;
        // 先固定这一层的长度，新加入的节点留给下一轮，避免深度或时间多算一层。
        while(!q.empty()){depth++;for(int n=q.size();n>0;n--){auto*u=q.front();q.pop();if(u->left)q.push(u->left);if(u->right)q.push(u->right);}}
        return depth;
    }
};
}

// 解法 3 · 显式 DFS 栈携带路径深度
// 入栈时记录到根的节点数。遇到深度更大的节点就更新最大值，处理偏斜树时避开语言递归限制。
// 时间 O(n)，辅助 O(h)，h 为树高。
// 本版依据题面独立实现
namespace method3 {
class Solution {
public:
    int maxDepth(TreeNode* root){
        vector<pair<TreeNode*,int>> work;if(root)work.emplace_back(root,1);int best=0;
        // best 是滚动维护的历史最大值。新候选 d 不能改进时保留原值。
        while(!work.empty()){auto[u,d]=work.back();work.pop_back();best=max(best,d);
            if(u->left)work.emplace_back(u->left,d+1);if(u->right)work.emplace_back(u->right,d+1);}
        return best;
    }
};
}

using Solution = method1::Solution;

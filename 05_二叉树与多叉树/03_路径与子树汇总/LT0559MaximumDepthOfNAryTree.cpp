// LeetCode 559 · N 叉树的最大深度 / Maximum Depth of N-ary Tree · Easy
// 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #1732
// https://leetcode.cn/problems/maximum-depth-of-n-ary-tree/
// 递归
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0559.Maximum%20Depth%20of%20N-ary%20Tree/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 递归
// N 叉树深度是根到最深叶子的边数加一。与二叉树相同，取所有孩子深度的最大值再加一。 空节点深度为 $0$。遍历 `children` 递归求深度，维护最大值。每个节点访问一次。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0559.Maximum%20Depth%20of%20N-ary%20Tree/README.md
namespace method1 {
/*
// Definition for a Node.
class Node {
public:
    int val;
    vector<Node*> children;

    Node() {}

    Node(int _val) {
        val = _val;
    }

    Node(int _val, vector<Node*> _children) {
        val = _val;
        children = _children;
    }
};
*/

class Solution {
public:
    int maxDepth(Node* root) {
        if (!root) {
            return 0;
        }
        int mx = 0;
        for (Node* child : root->children) {
            mx = max(mx, maxDepth(child));
        }
        return mx + 1;
    }
};
}

using Solution = method1::Solution;

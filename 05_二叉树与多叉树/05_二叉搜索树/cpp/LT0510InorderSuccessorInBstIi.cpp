// LeetCode 510 · 二叉搜索树中的中序后继 II / Inorder Successor in BST II · Medium
// 配套笔记  ../LT_0510_二叉树与多叉树_二叉搜索树中的中序后继_II.md
// 手算样例 1（参数列表 → 参考结果）  [[2,1,3],1] → 2
// 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
// 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #1497
// https://leetcode.cn/problems/inorder-successor-in-bst-ii/
// 分情况讨论
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0510.Inorder%20Successor%20in%20BST%20II/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 分情况讨论
// 普通 BST 中序后继可中序遍历或从根下行，但本题只有父指针、没有整棵树入口，不能从根重走。 后继只有两类：存在右子树时，是右子树最左节点；否则沿父指针上爬，直到当前节点是其父的左孩子，父节点即为后继。两种情况都沿一条链走，无需额外存储。
// 时间复杂度 O(h)，空间复杂度 O(1)。其中 h 是二叉树的高度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0510.Inorder%20Successor%20in%20BST%20II/README.md
namespace method1 {
/*
// Definition for a Node.
class Node {
public:
    int val;
    Node* left;
    Node* right;
    Node* parent;
};
*/

class Solution {
public:
    Node* inorderSuccessor(Node* node) {
        if (node->right) {
            node = node->right;
            while (node->left) {
                node = node->left;
            }
            return node;
        }
        while (node->parent && node->parent->right == node) {
            node = node->parent;
        }
        return node->parent;
    }
};
}

using Solution = method1::Solution;

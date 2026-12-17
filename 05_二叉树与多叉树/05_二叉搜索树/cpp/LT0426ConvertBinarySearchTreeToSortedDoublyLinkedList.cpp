// LeetCode 426 · 将二叉搜索树转化为排序的双向链表 / Convert Binary Search Tree to Sorted Doubly Linked List · Medium
// 配套笔记  ../LT_0426_二叉树与多叉树_将二叉搜索树转化为排序的双向链表.md
// 手算样例 1（参数列表 → 参考结果）  [[4,2,5,1,3]] → [1,2,3,4,5]
// 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
// 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #657
// https://leetcode.cn/problems/convert-binary-search-tree-to-sorted-doubly-linked-list/
// 题解实现、分治、栈
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0426.Convert%20Binary%20Search%20Tree%20to%20Sorted%20Doubly%20Linked%20List/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/426.%20Convert%20Binary%20Search%20Tree%20to%20Sorted%20Doubly%20Linked%20List
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 中序串联前驱和后继
// BST 的中序遍历即为升序。若先收集节点再连边，需要额外数组。题目要求原地，用 $left/right$ 充当前驱后继。 中序遍历时把 $prev$ 与当前节点互指，并记下第一个节点为 $head$；遍历结束后再把 $head$ 与最后一个节点连成环。 先左后根再右，保证链接顺序与有序序列一致；哑元或空 $prev$ 用来识别链表头。
// n 个节点各处理常数次。时间 O(n)，显式路径或调用栈最坏 O(n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0426.Convert%20Binary%20Search%20Tree%20to%20Sorted%20Doubly%20Linked%20List/README.md
namespace method1 {
/*
// Definition for a Node.
class Node {
public:
    int val;
    Node* left;
    Node* right;

    Node() {}

    Node(int _val) {
        val = _val;
        left = NULL;
        right = NULL;
    }

    Node(int _val, Node* _left, Node* _right) {
        val = _val;
        left = _left;
        right = _right;
    }
};
*/

class Solution {
public:
    Node* prev;
    Node* head;

    Node* treeToDoublyList(Node* root) {
        if (!root) return nullptr;
        prev = nullptr;
        head = nullptr;
        dfs(root);
        prev->right = head;
        head->left = prev;
        return head;
    }

    void dfs(Node* root) {
        if (!root) return;
        // 1. 跟踪左子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
        dfs(root->left);
        if (prev) {
            prev->right = root;
            root->left = prev;
        } else
            head = root;
        prev = root;
        // 2. 跟踪右子树的调用。子节点为空时，递归出口会怎样影响父节点的结果？
        dfs(root->right);
    }
};
}

// 解法 2 · 分治
// 时间 O(n)，空间 O(h)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/426.%20Convert%20Binary%20Search%20Tree%20to%20Sorted%20Doubly%20Linked%20List
namespace method2 {
class Solution {
 public:
  // Similar to 94. Binary Tree Inorder Traversal
  Node* treeToDoublyList(Node* root) {
    // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
    if (root == nullptr)
      return nullptr;

    stack<Node*> stack;
    Node* first = nullptr;
    Node* pred = nullptr;

    while (root != nullptr || !stack.empty()) {
      while (root != nullptr) {
        stack.push(root);
        root = root->left;
      }
      root = stack.top(), stack.pop();
      // 2. 处理 first 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
      if (first == nullptr)
        first = root;
      if (pred != nullptr) {
        pred->right = root;
        root->left = pred;
      }
      pred = root;
      root = root->right;
    }

    pred->right = first;
    first->left = pred;
    return first;
  }
};
}

// 解法 3 · 栈
// 时间 O(n)，空间 O(h)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/426.%20Convert%20Binary%20Search%20Tree%20to%20Sorted%20Doubly%20Linked%20List
namespace method3 {
class Solution {
 public:
  Node* treeToDoublyList(Node* root) {
    // 1. 处理 root 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
    if (root == nullptr)
      return nullptr;
    Node* leftHead = treeToDoublyList(root->left);
    Node* rightHead = treeToDoublyList(root->right);
    root->left = root;
    root->right = root;
    return connect(connect(leftHead, root), rightHead);
  }

 private:
  Node* connect(Node* node1, Node* node2) {
    // 2. 处理 node1 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
    if (node1 == nullptr)
      return node2;
    // 3. 处理 node2 为空的分支。在继续访问节点字段之前，要先确定空输入对应的结果。
    if (node2 == nullptr)
      return node1;

    Node* tail1 = node1->left;
    Node* tail2 = node2->left;

    // Connect node1's tail with node2.
    tail1->right = node2;
    node2->left = tail1;

    // Connect node2's tail with node1.
    tail2->right = node1;
    node1->left = tail2;
    return node1;
  }
};
}

using Solution = method1::Solution;

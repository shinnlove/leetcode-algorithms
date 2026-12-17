// LeetCode 1490 · 克隆 N 叉树 / Clone N-ary Tree · Medium
// 配套笔记  ../LT_1490_二叉树与多叉树_克隆_N_叉树.md
// 手算样例 1（参数列表 → 参考结果）  [[1,null,3,2,4,null,5,6]] → [1,null,3,2,4,null,5,6]
// 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
// 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1714
// https://leetcode.cn/problems/clone-n-ary-tree/
// 递归、DFS with Iteration、BFS
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1490.Clone%20N-ary%20Tree/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/clone-n-ary-tree.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 递归
// N 叉树无随机指针，深拷贝即复制结点值并递归复制全部孩子。结点至多 $10^4$，一次遍历即可。空结点返回空。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为 N 叉树的节点个数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1490.Clone%20N-ary%20Tree/README.md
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
    Node* cloneTree(Node* root) {
        if (!root) {
            return root;
        }
        vector<Node*> children;
        for (Node* child : root->children) {
            children.emplace_back(cloneTree(child));
        }
        return new Node(root->val, children);
    }
};
}

// 解法 2 · DFS with 迭代推进
// We can avoid recursion by using an explicit stack. We maintain pairs of (original node, cloned node) on the stack. When we pop a pair, we iterate through the original node's children, create cloned children, link them to the cloned parent, and push the new pairs onto the stack for further processing.
// 时间: O(M) 空间: O(log_{n}{M})
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/clone-n-ary-tree.md
namespace method2 {
class Solution {
public:
    Node* cloneTree(Node* root) {
        if (!root) {
            return root;
        }

        Node* new_root = new Node(root->val);
        // Starting point to kick off the DFS visits.
        stack<pair<Node*, Node*>> st;
        st.push({root, new_root});

        while (!st.empty()) {
            auto [old_node, new_node] = st.top();
            st.pop();

            for (Node* child_node : old_node->children) {
                Node* new_child_node = new Node(child_node->val);
                // Make a copy for each child node.
                new_node->children.push_back(new_child_node);
                // Schedule a visit to copy the child nodes of each child node.
                st.push({child_node, new_child_node});
            }
        }

        return new_root;
    }
};
}

// 解法 3 · BFS
// Instead of depth-first traversal with a stack, we can use breadth-first traversal with a queue. This processes nodes level by level. The logic is the same as the iterative DFS approach, but we use a queue instead of a stack, removing from the front instead of the back.
// 时间: O(M) 空间: O(M)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/clone-n-ary-tree.md
namespace method3 {
class Solution {
public:
    Node* cloneTree(Node* root) {
        if (!root) {
            return root;
        }

        Node* new_root = new Node(root->val);
        // Starting point to kick off the BFS visits.
        queue<pair<Node*, Node*>> q;
        q.push({root, new_root});

        while (!q.empty()) {
            // Get the element from the head of the queue.
            auto [old_node, new_node] = q.front();
            q.pop();

            for (Node* child_node : old_node->children) {
                Node* new_child_node = new Node(child_node->val);
                // Make a copy for each child node.
                new_node->children.push_back(new_child_node);
                // Schedule a visit to copy the child nodes of each child node.
                q.push({child_node, new_child_node});
            }
        }

        return new_root;
    }
};
}

using Solution = method1::Solution;

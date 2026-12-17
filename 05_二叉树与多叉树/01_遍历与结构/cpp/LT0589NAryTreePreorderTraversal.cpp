// LeetCode 589 · N 叉树的前序遍历 / N-ary Tree Preorder Traversal · Easy
// 配套笔记  ../LT_0589_二叉树与多叉树_N_叉树的前序遍历.md
// 手算样例 1（参数列表 → 参考结果）  [[1,null,3,2,4,null,5,6]] → [1,3,5,6,2,4]
// 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
// 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1399
// https://leetcode.cn/problems/n-ary-tree-preorder-traversal/
// 递归、迭代（栈实现）
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0589.N-ary%20Tree%20Preorder%20Traversal/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 递归
// 以 dfs(child) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// N 叉树前序是根、再从左到右的子树。递归按定义写即可。 先把根值放入答案，再依次递归每个孩子。空树返回空列表。每个节点访问一次。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0589.N-ary%20Tree%20Preorder%20Traversal/README.md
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
    vector<int> preorder(Node* root) {
        vector<int> ans;
        function<void(Node*)> dfs = [&](Node* root) {
            if (!root) {
                return;
            }
            ans.push_back(root->val);
            for (auto& child : root->children) {
                dfs(child);
            }
        };
        dfs(root);
        return ans;
    }
};
}

// 解法 2 · 迭代（栈实现）
// 方法一按定义递归前序，调用深度等于树高，一条右链会先用尽调用栈。显式栈保存尚未访问的结点：先压右孩子、再压左孩子，弹出顺序仍是根、左、右。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0589.N-ary%20Tree%20Preorder%20Traversal/README.md
namespace method2 {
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
    vector<int> preorder(Node* root) {
        if (!root) return {};
        vector<int> ans;
        stack<Node*> stk;
        stk.push(root);
        while (!stk.empty()) {
            Node* node = stk.top();
            ans.push_back(node->val);
            stk.pop();
            auto children = node->children;
            for (int i = children.size() - 1; i >= 0; --i) stk.push(children[i]);
        }
        return ans;
    }
};
}

using Solution = method1::Solution;

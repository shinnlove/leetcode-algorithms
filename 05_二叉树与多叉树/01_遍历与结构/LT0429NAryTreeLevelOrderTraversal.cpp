// LeetCode 429 · N 叉树的层序遍历 / N-ary Tree Level Order Traversal · Medium
// 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1771
// https://leetcode.cn/problems/n-ary-tree-level-order-traversal/
// BFS、DFS
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0429.N-ary%20Tree%20Level%20Order%20Traversal/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · BFS
// 层序结果按层分组。深度优先若不分层，会把不同层的值混在一起。 队列记录当前层：每次先记下队长，弹出这些节点写入本层列表，并把它们的孩子入队。空根返回空列表。 用队长界定一层，保证同一层从左到右，且孩子在下一轮才被处理。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为 N 叉树的节点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0429.N-ary%20Tree%20Level%20Order%20Traversal/README.md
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
    vector<vector<int>> levelOrder(Node* root) {
        vector<vector<int>> ans;
        if (!root) {
            return ans;
        }
        queue<Node*> q{{root}};
        while (!q.empty()) {
            vector<int> t;
            for (int n = q.size(); n; --n) {
                // 从队首取出待扩展状态；新发现的状态从队尾加入。
                root = q.front();
                q.pop();
                t.push_back(root->val);
                for (auto& child : root->children) {
                    q.push(child);
                }
            }
            ans.push_back(t);
        }
        return ans;
    }
};
}

// 解法 2 · DFS
// 方法一依赖队列。若按深度递归，把节点值追加到 $ans[i]$，层数不足时先扩一层，同样能得到层序。 少一个队列，递归栈承担层信息；同一层仍按孩子从左到右的访问顺序写入。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为 N 叉树的节点数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0429.N-ary%20Tree%20Level%20Order%20Traversal/README.md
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
    vector<vector<int>> levelOrder(Node* root) {
        vector<vector<int>> ans;
        function<void(Node*, int i)> dfs = [&](Node* root, int i) {
            if (!root) {
                return;
            }
            if (ans.size() <= i) {
                ans.push_back({});
            }
            ans[i++].push_back(root->val);
            for (auto& child : root->children) {
                dfs(child, i);
            }
        };
        dfs(root, 0);
        return ans;
    }
};
}

// 解法 3 · 位运算
// 完整实现位于本题的 C++ 文件。返回处 `return result` 给出了这一版最终取值的位置。
// 时间 O(n)，辅助 O(w)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/n-ary-tree-level-order-traversal.cpp
namespace method3 {
// Time:  O(n)
// Space: O(w)

/*
// Definition for a Node.
class Node {
public:
    int val = NULL;
    vector<Node*> children;

    Node() {}

    Node(int _val, vector<Node*> _children) {
        val = _val;
        children = _children;
    }
};
*/
class Solution {
public:
    vector<vector<int>> levelOrder(Node* root) {
        if (!root) {
            return {};
        }
        vector<vector<int>> result;
        vector<Node*> q{root};
        while (!q.empty()) {
            vector<int> curr;
            vector<Node*> next_q;
            for (const auto& node : q) {
                for (const auto& child : node->children) {
                    if (child) {
                        next_q.emplace_back(child);
                    }
                }
                curr.emplace_back(node->val);
            }
            result.emplace_back(move(curr));
            q = move(next_q);
        }
        return result;
    }
};
}

using Solution = method1::Solution;

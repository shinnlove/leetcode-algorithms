// LeetCode 1361 · 验证二叉树 / Validate Binary Tree Nodes · Medium
// 配套笔记  ../LT_1361_二叉树与多叉树_验证二叉树.md
// 手算样例 1（参数列表 → 参考结果）  [4,[1,-1,3,-1],[2,-1,-1,-1]] → true
// 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
// 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1224
// https://leetcode.cn/problems/validate-binary-tree-nodes/
// 并查集、入度统计 + BFS、深度优先搜索
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1361.Validate%20Binary%20Tree%20Nodes/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/validate-binary-tree-nodes.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 并查集
// 左右孩子数组描述 $n$ 个节点，判断是否恰为一棵二叉树。非法情形是多父、成环或不止一个连通块。并查集在连边时检测：孩子已有父、或两端已连通（成环）则失败；成功则合并并减少分量。最后分量必须为 $1$。
// 时间复杂度 O(n α(n))，空间复杂度 O(n)。其中 n 为节点个数，而 α(n) 为阿克曼函数的反函数，即反阿克曼函数，其值小于 5。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1361.Validate%20Binary%20Tree%20Nodes/README.md
namespace method1 {
class Solution {
public:
    bool validateBinaryTreeNodes(int n, vector<int>& leftChild, vector<int>& rightChild) {
        int p[n];
        iota(p, p + n, 0);
        bool vis[n];
        memset(vis, 0, sizeof(vis));
        function<int(int)> find = [&](int x) {
            // 1. 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
            return p[x] == x ? x : p[x] = find(p[x]);
        };
        for (int i = 0, m = n; i < m; ++i) {
            for (int j : {leftChild[i], rightChild[i]}) {
                if (j != -1) {
                    if (vis[j] || find(i) == find(j)) {
                        return false;
                    }
                    p[find(i)] = find(j);
                    // 2. 记录已访问的位置 j。若其他路径也能到达这里，需要判断标记的有效期。
                    vis[j] = true;
                    --n;
                }
            }
        }
        return n == 1;
    }
};
}

// 解法 2 · 入度统计 + BFS
// 并查集要维护父标记与分量。改为先数入度：没有入度 $0$ 则无根；有则从该根 BFS，遇已访问孩子说明多父或环，最后访问数须等于 $n$。无需并查数组。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点个数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1361.Validate%20Binary%20Tree%20Nodes/README.md
namespace method2 {
class Solution {
public:
    bool validateBinaryTreeNodes(int n, vector<int>& leftChild, vector<int>& rightChild) {
        vector<int> indeg(n, 0);
        for (int c : leftChild) {
            if (c != -1) {
                indeg[c]++;
            }
        }
        for (int c : rightChild) {
            if (c != -1) {
                indeg[c]++;
            }
        }

        int root = -1;
        for (int i = 0; i < n; i++) {
            if (indeg[i] == 0) {
                root = i;
                break;
            }
        }
        if (root == -1) {
            return false;
        }

        queue<int> q;
        unordered_set<int> vis;

        q.push(root);
        vis.insert(root);

        while (!q.empty()) {
            int i = q.front();
            q.pop();

            int j = leftChild[i];
            if (j != -1) {
                if (vis.count(j)) {
                    return false;
                }
                vis.insert(j);
                q.push(j);
            }

            j = rightChild[i];
            if (j != -1) {
                if (vis.count(j)) {
                    return false;
                }
                vis.insert(j);
                q.push(j);
            }
        }

        return vis.size() == n;
    }
};
}

// 解法 3 · 深度优先搜索
// A valid binary tree must have exactly one root (a node with no parent), every other node must have exactly one parent, and all nodes must be reachable from the root without cycles. The key insight is that we can identify the root as the only node that never appears as a child, then use DFS to verify that we can reach all n nodes without revisiting any node.
// 时间: O(n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/validate-binary-tree-nodes.md
namespace method3 {
class Solution {
public:
    unordered_set<int> visit;

    bool validateBinaryTreeNodes(int n, vector<int>& leftChild, vector<int>& rightChild) {
        unordered_set<int> hasParent;
        for (int c : leftChild) if (c != -1) hasParent.insert(c);
        for (int c : rightChild) if (c != -1) hasParent.insert(c);
        if (hasParent.size() == n) return false;

        int root = -1;
        for (int i = 0; i < n; i++) {
            if (!hasParent.count(i)) {
                root = i;
                break;
            }
        }
        return dfs(root, leftChild, rightChild) && visit.size() == n;
    }

private:
    bool dfs(int i, vector<int>& leftChild, vector<int>& rightChild) {
        if (i == -1) return true;
        if (visit.count(i)) return false;
        visit.insert(i);
        return dfs(leftChild[i], leftChild, rightChild) &&
               dfs(rightChild[i], leftChild, rightChild);
    }
};
}

using Solution = method1::Solution;

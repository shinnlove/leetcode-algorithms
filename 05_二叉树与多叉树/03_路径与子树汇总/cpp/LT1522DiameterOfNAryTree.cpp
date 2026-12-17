// LeetCode 1522 · N 叉树的直径 / Diameter of N-Ary Tree · Medium
// 配套笔记  ../LT_1522_二叉树与多叉树_N_叉树的直径.md
// 手算样例 1（参数列表 → 参考结果）  [[1,null,3,2,4,null,5,6]] → 3
// 自测  先说清楚父节点能从一个子树获得哪些信息，再用只有一个孩子的节点检查空分支的贡献。
// 05_二叉树与多叉树 / 03_路径与子树汇总 · 全局 #1941
// https://leetcode.cn/problems/diameter-of-n-ary-tree/
// DFS（后序求直径）、建图 + 两次 DFS、显式栈（后序求直径）
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1522.Diameter%20of%20N-Ary%20Tree/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS（后序求直径）
// 以 dfs(root) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 求 $N$ 叉树直径，即最远两点的距离。树的规模可达数千，两次任意遍历若实现不当会重复走边。直径必经过某节点的两条最深子树路径。 后序 DFS 对每个节点收集子节点高度，用最大的两个高度之和更新全局直径，并返回该节点高度。一次遍历同时得到所有候选，无需建额外图。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点个数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1522.Diameter%20of%20N-Ary%20Tree/README.md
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
    int ans;

    int diameter(Node* root) {
        ans = 0;
        dfs(root);
        return ans;
    }

    int dfs(Node* root) {
        if (!root) return 0;
        int m1 = 0, m2 = 0;
        for (Node* child : root->children) {
            int t = dfs(child);
            if (t > m1) {
                m2 = m1;
                m1 = t;
            } else if (t > m2)
                m2 = t;
        }
        // ans 是滚动维护的历史最大值。新候选 m1 + m2 不能改进时保留原值。
        ans = max(ans, m1 + m2);
        return 1 + m1;
    }
};
}

// 解法 2 · 建图 + 两次 DFS
// 以 dfs(next, 0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 方法一把直径计算耦合在树形递归里，若输入只保证邻接关系、或希望复用一般图的直径算法，则不够直接。先把 $N$ 叉树展开为无向图，任选一点找最远点，再从该点找最远点，第二次距离即为直径。两次 DFS 与树形 DP 渐近相同，只是换了一种实现。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点个数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1522.Diameter%20of%20N-Ary%20Tree/README.md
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
    unordered_map<Node*, unordered_set<Node*>> g;
    unordered_set<Node*> vis;
    Node* next;
    int ans;

    int diameter(Node* root) {
        build(root);
        next = root;
        ans = 0;
        dfs(next, 0);
        vis.clear();
        dfs(next, 0);
        return ans;
    }

    void dfs(Node* u, int t) {
        if (vis.count(u)) return;
        vis.insert(u);
        if (ans < t) {
            ans = t;
            next = u;
        }
        if (g.count(u))
            for (Node* v : g[u])
                dfs(v, t + 1);
    }

    void build(Node* root) {
        if (!root) return;
        for (Node* child : root->children) {
            g[root].insert(child);
            g[child].insert(root);
            build(child);
        }
    }
};
}

// 解法 3 · 显式栈（后序求直径）
// 求 $N$ 叉树直径，即任意两点间的最长路径长度。深度可达 $1000$，沿一条单孩子链做后序递归时，调用深度等于节点数，链长达到 $1000$ 就会超出 Python 的递归上限。每个节点只依赖孩子已经算完的高度：用最大的两个孩子高度之和更新直径，自身高度是最深孩子高度加 $1$。因此用栈保存节点和状态。状态 $0$ 先压入结束标记再压入孩子，孩子先完成；状态 $1$ 读取孩子高度，更新直径，并记下当前节点的高度。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为节点个数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1522.Diameter%20of%20N-Ary%20Tree/README.md
namespace method3 {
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
    int diameter(Node* root) {
        if (!root) {
            return 0;
        }
        int ans = 0;
        unordered_map<Node*, int> height;
        vector<pair<Node*, int>> stk{{root, 0}};
        while (!stk.empty()) {
            auto [node, state] = stk.back();
            stk.pop_back();
            if (state == 0) {
                stk.push_back({node, 1});
                for (int i = (int) node->children.size() - 1; i >= 0; --i) {
                    Node* child = node->children[i];
                    if (child) {
                        stk.push_back({child, 0});
                    }
                }
            } else {
                int m1 = 0, m2 = 0;
                for (Node* child : node->children) {
                    int t = child ? height[child] : 0;
                    if (t > m1) {
                        m2 = m1;
                        m1 = t;
                    } else if (t > m2) {
                        m2 = t;
                    }
                }
                // ans 是滚动维护的历史最大值。新候选 m1 + m2 不能改进时保留原值。
                ans = max(ans, m1 + m2);
                height[node] = m1 + 1;
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;

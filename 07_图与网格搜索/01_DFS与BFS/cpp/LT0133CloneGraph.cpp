// LeetCode 133 · 克隆图 / Clone Graph · Medium
// 配套笔记  ../LT_0133_图与网格搜索_克隆图.md
// 用原节点到新节点映射防止重复克隆及处理环。
// 手算样例 1（参数列表 → 参考结果）  [[[2,4],[1,3],[2,4],[1,3]]] → [[2,4],[1,3],[2,4],[1,3]]
// 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
// 07_图与网格搜索 / 01_DFS与BFS · 全局 #70
// https://leetcode.cn/problems/clone-graph/
// 哈希表 + DFS、广度优先搜索
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0133.Clone%20Graph/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/clone-graph.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + DFS
// 以 dfs(nxt) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 深拷贝连通无向图，节点值唯一， $n≤ 100$。只复制值不够，邻居指针必须指向新图中的对应节点，且图中有环，直接递归会转圈。 用哈希表记下「原节点 → 副本」。第一次访问时建好副本再递归邻居，再次遇到同一节点则直接返回已有副本，环被截断。 我们用一个哈希表 $g$ 记录原图中的每个节点和它的拷贝节点之间的对应关系，然后进行深度优先搜索。 我们定义函数 $dfs(node)$，它的功能是返回 $node$ 节点的拷贝节点。 $dfs(node)$ 的过程如下： - 如果 $node$ 是 $null$，那么 $dfs(node)$ 的返回值是 $null$。 - 如果 $node$ 在 $g$ 中，那么 $dfs(node)$ 的返回值是 $g[node]$。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是节点的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0133.Clone%20Graph/README.md
namespace method1 {
/*
// Definition for a Node.
class Node {
public:
    int val;
    vector<Node*> neighbors;
    Node() {
        val = 0;
        neighbors = vector<Node*>();
    }
    Node(int _val) {
        val = _val;
        neighbors = vector<Node*>();
    }
    Node(int _val, vector<Node*> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
};
*/

class Solution {
public:
    Node* cloneGraph(Node* node) {
        unordered_map<Node*, Node*> g;
        auto dfs = [&](this auto&& dfs, Node* node) -> Node* {
            if (!node) {
                return nullptr;
            }
            if (g.contains(node)) {
                return g[node];
            }
            Node* cloned = new Node(node->val);
            g[node] = cloned;
            for (auto& nxt : node->neighbors) {
                cloned->neighbors.push_back(dfs(nxt));
            }
            return cloned;
        };
        return dfs(node);
    }
};
}

// 解法 2 · 广度优先搜索
// The graph can have cycles, so while cloning we must avoid creating duplicate nodes or looping forever. Using Breadth First Search (BFS), we explore the graph level by level and keep a map from original nodes to their clones. - When a node is first seen, create its clone and store it in the map. - For every neighbor, ensure its clone exists, then connect the cloned nodes. - The map guarantees each node is cloned only once.
// 时间: O(V + E) 空间: O(V)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/clone-graph.md
namespace method2 {
/*
// Definition for a Node.
class Node {
public:
    int val;
    vector<Node*> neighbors;
    Node() {
        val = 0;
        neighbors = vector<Node*>();
    }
    Node(int _val) {
        val = _val;
        neighbors = vector<Node*>();
    }
    Node(int _val, vector<Node*> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
};
*/

class Solution {
public:
    Node* cloneGraph(Node* node) {
        if (!node) return nullptr;
        unordered_map<Node*, Node*> oldToNew;
        queue<Node*> q;
        oldToNew[node] = new Node(node->val);
        q.push(node);

        while (!q.empty()) {
            Node* cur = q.front();
            q.pop();
            for (Node* nei : cur->neighbors) {
                if (oldToNew.find(nei) == oldToNew.end()) {
                    oldToNew[nei] = new Node(nei->val);
                    q.push(nei);
                }
                oldToNew[cur]->neighbors.push_back(oldToNew[nei]);
            }
        }
        return oldToNew[node];
    }
};
}

// 解法 3 · 哈希计数
// 遍历每个顶点、每条边常数次，含构图 O(V+E) 时间与 O(V+E) 空间；复制邻居列表与输出也在此界内。
// 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/100-199/133.%20Clone%20Graph%20%E5%85%8B%E9%9A%86%E5%9B%BE.md
namespace method3 {
/*
// Definition for a Node.
class Node {
public:
    int val;
    vector<Node*> neighbors;

    Node() {}

    Node(int _val, vector<Node*> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
};
*/
class Solution {
public:
    Node* cloneGraph(Node* node) {
        if (!node) return nullptr;
        if (m_.count(node))
            return m_[node];
        Node* node_copy = new Node(node->val, vector<Node*>{});
        m_[node] = node_copy;
        for (Node* n : node->neighbors) {
            node_copy->neighbors.push_back(cloneGraph(n));
        }
        return node_copy;
    }
private:
    unordered_map<Node*, Node*> m_;
};
}

using Solution = method1::Solution;

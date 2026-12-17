// LeetCode 582 · 杀掉进程 / Kill Process · Medium
// 配套笔记  ../LT_0582_二叉树与多叉树_杀掉进程.md
// 手算样例 1（参数列表 → 参考结果）  [[1,3,10,5],[3,0,5,3],5] → [5,10]
// 自测  用单节点和只有一侧孩子的树手推一轮。空孩子的处理决定了递归返回值或队列的结束条件。
// 05_二叉树与多叉树 / 01_遍历与结构 · 全局 #1926
// https://leetcode.cn/problems/kill-process/
// DFS、显式栈、Tree 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0582.Kill%20Process/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/kill-process.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · DFS
// 以 dfs(j) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 杀掉一个进程会杀掉它的整棵子进程树。父子关系由两个平行数组给出，宜先建成邻接表。 $g[p]$ 存 $p$ 的孩子。从 $kill$ 出发 DFS/BFS，沿子边收集全部节点。每个进程至多进入一次。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是进程的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0582.Kill%20Process/README.md
namespace method1 {
class Solution {
public:
    vector<int> killProcess(vector<int>& pid, vector<int>& ppid, int kill) {
        unordered_map<int, vector<int>> g;
        int n = pid.size();
        for (int i = 0; i < n; ++i) {
            g[ppid[i]].push_back(pid[i]);
        }
        vector<int> ans;
        function<void(int)> dfs = [&](int i) {
            ans.push_back(i);
            for (int j : g[i]) {
                dfs(j);
            }
        };
        dfs(kill);
        return ans;
    }
};
}

// 解法 2 · 显式栈
// 杀掉一个进程会把它的全部后代一起杀掉。父子关系由两个平行数组给出， $n$ 最大为 $5 × 10^4$，先建成每个进程的子进程列表更方便遍历。沿一条父子链递归收集时，调用深度等于进程数，链长达到 $1000$ 就会超出 Python 的递归上限。因此用栈保存待访问的进程：弹出时记入答案，再把子进程按相反顺序压入，收集顺序就与沿子列表的先序遍历相同。树没有环，每个进程只入栈一次。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是进程的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0582.Kill%20Process/README.md
namespace method2 {
class Solution {
public:
    vector<int> killProcess(vector<int>& pid, vector<int>& ppid, int kill) {
        unordered_map<int, vector<int>> g;
        int n = pid.size();
        for (int i = 0; i < n; ++i) {
            g[ppid[i]].push_back(pid[i]);
        }
        vector<int> ans;
        vector<int> stk = {kill};
        while (!stk.empty()) {
            int i = stk.back();
            stk.pop_back();
            ans.push_back(i);
            auto it = g.find(i);
            if (it == g.end()) {
                continue;
            }
            auto& children = it->second;
            for (int k = (int) children.size() - 1; k >= 0; --k) {
                stk.push_back(children[k]);
            }
        }
        return ans;
    }
};
}

// 解法 3 · Tree 模拟
// Instead of repeatedly scanning arrays, we can build an actual tree structure upfront. By creating node objects with parent-child relationships, we transform the implicit tree (represented by parallel arrays) into an explicit one. Once built, collecting all descendants becomes a simple tree traversal.
// 时间: O(n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/kill-process.md
namespace method3 {
class Solution {
    struct Node {
        int val;
        vector<Node*> children;
        Node(int v) : val(v) {}
    };

public:
    vector<int> killProcess(vector<int>& pid, vector<int>& ppid, int kill) {
        unordered_map<int, Node*> mp;
        for (int id : pid) {
            mp[id] = new Node(id);
        }

        for (int i = 0; i < ppid.size(); i++) {
            if (ppid[i] > 0) {
                mp[ppid[i]]->children.push_back(mp[pid[i]]);
            }
        }

        vector<int> result;
        result.push_back(kill);
        getAllChildren(mp[kill], result);
        return result;
    }

private:
    void getAllChildren(Node* node, vector<int>& result) {
        for (Node* child : node->children) {
            result.push_back(child->val);
            getAllChildren(child, result);
        }
    }
};
}

using Solution = method1::Solution;

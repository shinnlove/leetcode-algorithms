// LeetCode 721 · 账户合并 / Accounts Merge · Medium
// 配套笔记  ../LT_0721_图与网格搜索_账户合并.md
// 同邮箱触发账户合并，注意名字相同不代表同一人。
// 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
// 07_图与网格搜索 / 04_连通性与并查集 · 全局 #237
// https://leetcode.cn/problems/accounts-merge/
// 并查集 + 哈希表、深度优先搜索、广度优先搜索
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0721.Accounts%20Merge/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/accounts-merge.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 并查集 + 哈希表
// 同一人的多个账户会通过共享邮箱连通，需要按人合并邮箱并排序。账户数约 $1000$，若两两比较邮箱集合，既慢也难维护姓名。 连通关系发生在「账户」这一层：两个账户只要出现同一个邮箱就应合并。并查集按账户下标连边，邮箱到首次出现账户的映射用来发现这条边。 合并后再按根下标把邮箱收入集合，姓名取该根账户的名字，最后对邮箱排序输出。查找带路径压缩，总代价接近线性对数。 根据题目描述，我们可以使用并查集，将具有相同邮箱地址的账户合并在一起。 我们首先遍历所有的账户，对于第 $i$ 个账户，我们遍历其所有的邮箱地址，如果该邮箱地址在哈希表 $d$ 中出现过，则使用并查集，将该账户的编号 $i$ 与之前出现过的邮箱地址所属的账户编号进行合并；否则，将该邮箱地址与账户的编号 $i$ 进行映射。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为账户的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0721.Accounts%20Merge/README.md
namespace method1 {
class UnionFind {
public:
    UnionFind(int n) {
        p = vector<int>(n);
        size = vector<int>(n, 1);
        iota(p.begin(), p.end(), 0);
    }

    bool unite(int a, int b) {
        int pa = find(a), pb = find(b);
        if (pa == pb) {
            return false;
        }
        if (size[pa] > size[pb]) {
            p[pb] = pa;
            size[pa] += size[pb];
        } else {
            p[pa] = pb;
            size[pb] += size[pa];
        }
        return true;
    }

    int find(int x) {
        if (p[x] != x) {
            // 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
            p[x] = find(p[x]);
        }
        return p[x];
    }

private:
    vector<int> p, size;
};

class Solution {
public:
    vector<vector<string>> accountsMerge(vector<vector<string>>& accounts) {
        int n = accounts.size();
        UnionFind uf(n);
        unordered_map<string, int> d;
        for (int i = 0; i < n; ++i) {
            for (int j = 1; j < accounts[i].size(); ++j) {
                const string& email = accounts[i][j];
                if (d.find(email) != d.end()) {
                    uf.unite(i, d[email]);
                } else {
                    d[email] = i;
                }
            }
        }
        unordered_map<int, set<string>> g;
        for (int i = 0; i < n; ++i) {
            int root = uf.find(i);
            g[root].insert(accounts[i].begin() + 1, accounts[i].end());
        }
        vector<vector<string>> ans;
        for (const auto& [root, s] : g) {
            vector<string> emails(s.begin(), s.end());
            emails.insert(emails.begin(), accounts[root][0]);
            ans.push_back(emails);
        }
        return ans;
    }
};
}

// 解法 2 · 深度优先搜索
// This is a graph connectivity problem in disguise. If two accounts share an email, they belong to the same person and should be merged. We can model this as a graph where emails are nodes, and emails within the same account are connected by edges. Finding all emails belonging to one person becomes finding all nodes in a connected component. `dfs` naturally explores an entire component, collecting all connected emails.
// 时间: O((n * m)log (n * m)) 空间: O(n * m)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/accounts-merge.md
namespace method2 {
class Solution {
    unordered_map<string, int> emailIdx; // email -> id
    vector<string> emails; // set of emails of all accounts
    unordered_map<int, int> emailToAcc; // email_index -> account_Id
    vector<vector<int>> adj;
    unordered_map<int, vector<string>> emailGroup; // index of acc -> list of emails
    vector<bool> visited;

public:
    vector<vector<string>> accountsMerge(vector<vector<string>>& accounts) {
        int n = accounts.size();
        int m = 0;

        // Build email index and mappings
        for (int accId = 0; accId < n; accId++) {
            vector<string>& account = accounts[accId];
            for (int i = 1; i < account.size(); i++) {
                string& email = account[i];
                if (emailIdx.find(email) == emailIdx.end()) {
                    emails.push_back(email);
                    emailIdx[email] = m;
                    emailToAcc[m] = accId;
                    m++;
                }
            }
        }

        // Build adjacency list
        adj.resize(m);
        for (auto& account : accounts) {
            for (int i = 2; i < account.size(); i++) {
                int id1 = emailIdx[account[i]];
                int id2 = emailIdx[account[i - 1]];
                adj[id1].push_back(id2);
                adj[id2].push_back(id1);
            }
        }

        visited.resize(m, false);
        // DFS traversal
        for (int i = 0; i < m; i++) {
            if (!visited[i]) {
                int accId = emailToAcc[i];
                dfs(i, accId);
            }
        }

        // Build result
        vector<vector<string>> res;
        for (auto& [accId, group] : emailGroup) {
            // 1. 直接重排 group 会改变下标对应的元素。后面若需要原下标，必须另行保留。
            sort(group.begin(), group.end());
            vector<string> merged;
            merged.push_back(accounts[accId][0]);
            merged.insert(merged.end(), group.begin(), group.end());
            res.push_back(merged);
        }

        return res;
    }

private:
    void dfs(int node, int& accId) {
        // 2. 记录已访问的位置 node。若其他路径也能到达这里，需要判断标记的有效期。
        visited[node] = true;
        emailGroup[accId].push_back(emails[node]);
        for (int& neighbor : adj[node]) {
            if (!visited[neighbor]) {
                dfs(neighbor, accId);
            }
        }
    }
};
}

// 解法 3 · 广度优先搜索
// `bfs` provides an alternative way to explore connected components. Starting from any unvisited email, we use a queue to visit all reachable emails level by level. Each email we dequeue gets added to the current component, and its unvisited neighbors are enqueued. The result is the same as `dfs`, but `bfs` uses iteration with a queue instead of recursion.
// 时间: O((n * m)log (n * m)) 空间: O(n * m)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/accounts-merge.md
namespace method3 {
class Solution {
    unordered_map<string, int> emailIdx; // email -> id
    vector<string> emails; // set of emails of all accounts
    unordered_map<int, int> emailToAcc; // email_index -> account_Id
    vector<vector<int>> adj;
    unordered_map<int, vector<string>> emailGroup; // index of acc -> list of emails
    vector<bool> visited;

public:
    vector<vector<string>> accountsMerge(vector<vector<string>>& accounts) {
        int n = accounts.size();
        int m = 0;

        // Build email index and mappings
        for (int accId = 0; accId < n; accId++) {
            vector<string>& account = accounts[accId];
            for (int i = 1; i < account.size(); i++) {
                string& email = account[i];
                if (emailIdx.find(email) == emailIdx.end()) {
                    emails.push_back(email);
                    emailIdx[email] = m;
                    emailToAcc[m] = accId;
                    m++;
                }
            }
        }

        // Build adjacency list
        adj.resize(m);
        for (auto& account : accounts) {
            for (int i = 2; i < account.size(); i++) {
                int id1 = emailIdx[account[i]];
                int id2 = emailIdx[account[i - 1]];
                adj[id1].push_back(id2);
                adj[id2].push_back(id1);
            }
        }

        visited.resize(m, false);
        // BFS traversal
        for (int i = 0; i < m; i++) {
            if (!visited[i]) {
                int accId = emailToAcc[i];
                bfs(i, accId);
            }
        }

        // Build result
        vector<vector<string>> res;
        for (auto& [accId, group] : emailGroup) {
            // 1. 直接重排 group 会改变下标对应的元素。后面若需要原下标，必须另行保留。
            sort(group.begin(), group.end());
            vector<string> merged;
            merged.push_back(accounts[accId][0]);
            merged.insert(merged.end(), group.begin(), group.end());
            res.push_back(merged);
        }

        return res;
    }

private:
    void bfs(int start, int accId) {
        queue<int> q;
        q.push(start);
        // 2. 记录已访问的位置 start。若其他路径也能到达这里，需要判断标记的有效期。
        visited[start] = true;

        while (!q.empty()) {
            int node = q.front();
            q.pop();
            emailGroup[accId].push_back(emails[node]);
            for (int& neighbor : adj[node]) {
                if (!visited[neighbor]) {
                    // 3. 记录已访问的位置 neighbor。若其他路径也能到达这里，需要判断标记的有效期。
                    visited[neighbor] = true;
                    q.push(neighbor);
                }
            }
        }
    }
};
}

using Solution = method1::Solution;

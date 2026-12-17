// LeetCode 1722 · 执行交换操作后的最小汉明距离 / Minimize Hamming Distance After Swap Operations · Medium
// 配套笔记  ../LT_1722_图与网格搜索_执行交换操作后的最小汉明距离.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4],[2,1,4,5],[[0,1],[2,3]]] → 1
// 自测  给同一组节点加入一条内部边，观察连通块数量是否改变。区分新增边与合并连通块。
// 07_图与网格搜索 / 04_连通性与并查集 · 全局 #1568
// https://leetcode.cn/problems/minimize-hamming-distance-after-swap-operations/
// 并查集 + 哈希表、DFS、哈希计数
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1722.Minimize%20Hamming%20Distance%20After%20Swap%20Operations/README.md
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/223/c/1722.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 并查集 + 哈希表
// 允许交换的下标对可以复合，同一连通分量内的值任意重排。 $n≤ 10^5$，需按分量处理而不能枚举排列。 并查集把可交换下标连成分量。每个分量内， $source$ 的多重集应尽量覆盖 $target$ 对应位置。 用分量哈希表统计源值频次；扫 $target$ 时若分量中该值已用尽则汉明距离加一。
// 时间复杂度 O(n log n) 或 O(n α(n))，空间复杂度 O(n)。其中 n 是数组的长度，而 α 是阿克曼函数的反函数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1722.Minimize%20Hamming%20Distance%20After%20Swap%20Operations/README.md
namespace method1 {
class Solution {
public:
    int minimumHammingDistance(vector<int>& source, vector<int>& target, vector<vector<int>>& allowedSwaps) {
        int n = source.size();
        vector<int> p(n);
        iota(p.begin(), p.end(), 0);
        function<int(int)> find = [&](int x) {
            // 路径压缩让沿途节点直接指向根，下一次查同一分量时可以跳过中间层。
            return x == p[x] ? x : p[x] = find(p[x]);
        };
        for (auto& a : allowedSwaps) {
            p[find(a[0])] = find(a[1]);
        }
        unordered_map<int, unordered_map<int, int>> cnt;
        for (int i = 0; i < n; ++i) {
            ++cnt[find(i)][source[i]];
        }
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            if (--cnt[find(i)][target[i]] < 0) {
                ++ans;
            }
        }
        return ans;
    }
};
}

// 解法 2 · DFS、哈希计数
// 以 dfs(y) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 在 $a_i$ 和 $b_i$ 之间连边，得到一个无向图 $G$。 $G$ 的同一个连通块中的节点（下标）可以随意交换。 证明（具体交换方案） 例如 $source$ 在某个连通块中的元素为 $1,1,2,3$，$target$ 在这个连通块中的元素为 $2,2,4,1$，二者有一个共同的 $1$ 和一个共同的 $2$。但 $source$ 多了一个 $1$ 和一个 $3$，$target$ 多了一个 $2$ 和一个 $4$，每对多出来的元素，无法匹配，会贡献 $1$ 个汉明距离。所以这个连通块贡献了 $2$ 个汉明距离。 用哈希表（或者数组）统计 $source$ 和 $target$ 各自多出来的元素个数。总个数除以 $2$，即为无法配对的元素对的个数，即汉明距离。
// 时间复杂度：O(n + m)，其中 n 是 source 的长度，m 是 allowedSwaps 的长度。 空间复杂度：O(n + m)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/223/c/1722.md
namespace method2 {
class Solution {
public:
    int minimumHammingDistance(vector<int>& source, vector<int>& target, vector<vector<int>>& allowedSwaps) {
        int n = source.size();
        vector<vector<int>> g(n);
        for (auto& e : allowedSwaps) {
            int i = e[0], j = e[1];
            g[i].push_back(j); // 建图
            g[j].push_back(i);
        }

        vector<int8_t> vis(n);
        unordered_map<int, int> diff;

        auto dfs = [&](this auto&& dfs, int x) -> void {
            vis[x] = true; // 避免重复访问
            // 抵消相同的元素，最终剩下 source 和 target 各自多出来的元素（对称差）
            diff[source[x]]++;
            diff[target[x]]--;
            for (int y : g[x]) {
                if (!vis[y]) {
                    dfs(y);
                }
            }
        };

        int ans = 0;
        for (int x = 0; x < n; x++) {
            if (!vis[x]) {
                diff.clear();
                dfs(x);
                for (auto& [_, c] : diff) {
                    // 本轮对 ans 的贡献是 abs(c)。手推时保留累加前后的两个值，检查是否多算了一次。
                    ans += abs(c);
                }
            }
        }
        return ans / 2; // 有 ans / 2 对多出来的元素
    }
};
}

// 解法 3 · 并查集、哈希计数、哈希集合
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimize-hamming-distance-after-swap-operations.cpp
namespace method3 {
// Time:  O(n)
// Space: O(n)

class Solution {
public:
    int minimumHammingDistance(vector<int>& source, vector<int>& target, vector<vector<int>>& allowedSwaps) {
        vector<unordered_set<int>> adj(size(source));
        for (const auto& swap : allowedSwaps) {
            adj[swap[0]].emplace(swap[1]);
            adj[swap[1]].emplace(swap[0]);
        }
        vector<bool> lookup(size(source));
        int result = 0;
        for (int i = 0; i < size(source); ++i) {
            if (lookup[i]) {
                continue;
            }
            vector<int> idxs;
            iter_flood_fill(adj, i, &lookup, &idxs);
            unordered_map<int, int> source_cnt, target_cnt;
            for (const auto& i : idxs) {
                ++source_cnt[source[i]];
                ++target_cnt[target[i]];
            }
            for (const auto& [v , cnt] : source_cnt) {
                result += max(cnt - target_cnt[v], 0);
            }
        }
        return result;
    }

private:
    void iter_flood_fill(const vector<unordered_set<int>>& adj,
                         int node,
                         vector<bool> *lookup, vector<int> *idxs) {
        vector<int> stk = {node};
        while (!empty(stk)) {
            auto node = stk.back(); stk.pop_back();
            if ((*lookup)[node]) {
                continue;
            }
            (*lookup)[node] = true;
            idxs->emplace_back(node);
            for (const auto& child : adj[node]) {
                stk.emplace_back(child);
            }
        }
    }
};
}

using Solution = method1::Solution;

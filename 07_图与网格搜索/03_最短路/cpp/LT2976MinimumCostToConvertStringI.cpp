// LeetCode 2976 · 转换字符串的最小成本 I / Minimum Cost to Convert String I · Medium
// 配套笔记  ../LT_2976_图与网格搜索_转换字符串的最小成本_I.md
// 手算样例 1（参数列表 → 参考结果）  ["abcd","acbe",["a","b","c","c","e","d"],["b","c","b","e","b","e"],[2,5,5,1,2,20]] → 28
// 自测  同一节点可能先经长路径到达，再由较短路径改写。检查第一次发现和最终确定距离的时机。
// 07_图与网格搜索 / 03_最短路 · 全局 #1696
// https://leetcode.cn/problems/minimum-cost-to-convert-string-i/
// Floyd 算法
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2976.Minimum%20Cost%20to%20Convert%20String%20I/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · Floyd 算法
// 每次把一个字母改成另一个，有代价，求 $source$ 到 $target$ 的最小总价。字母仅 $26$ 个，改写可串联，故需任意字母对的最短路。Floyd 在 $26^3$ 内求出 $g[x][y]$。 逐位累加；若某对不可达则整体无解。重边取最小代价。串长 $10^5$，预处理与扫描分离。
// 时间复杂度 O(m + n + ／\Sigma／^3)，空间复杂度 O(／\Sigma／^2)。其中 m 和 n 分别是数组 original 和 source 的长度；而 ／\Sigma／ 是字母表的大小，即 ／\Sigma／ = 26。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2976.Minimum%20Cost%20to%20Convert%20String%20I/README.md
namespace method1 {
class Solution {
public:
    long long minimumCost(string source, string target, vector<char>& original, vector<char>& changed, vector<int>& cost) {
        const int inf = 1 << 29;
        int g[26][26];
        for (int i = 0; i < 26; ++i) {
            fill(begin(g[i]), end(g[i]), inf);
            g[i][i] = 0;
        }

        for (int i = 0; i < original.size(); ++i) {
            int x = original[i] - 'a';
            int y = changed[i] - 'a';
            int z = cost[i];
            g[x][y] = min(g[x][y], z);
        }

        for (int k = 0; k < 26; ++k) {
            for (int i = 0; i < 26; ++i) {
                for (int j = 0; j < 26; ++j) {
                    g[i][j] = min(g[i][j], g[i][k] + g[k][j]);
                }
            }
        }

        long long ans = 0;
        int n = source.length();
        for (int i = 0; i < n; ++i) {
            int x = source[i] - 'a';
            int y = target[i] - 'a';
            if (x != y) {
                if (g[x][y] >= inf) {
                    return -1;
                }
                // 本轮对 ans 的贡献是 g[x][y]。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += g[x][y];
            }
        }
        return ans;
    }
};
}

// 解法 2 · 位运算
// 时间 O(／original／ + 26^3 + ／source／)，空间 O(26^2 + ／source／)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2976.%20Minimum%20Cost%20to%20Convert%20String%20I
namespace method2 {
class Solution {
 public:
  long long minimumCost(string source, string target, vector<char>& original,
                        vector<char>& changed, vector<int>& cost) {
    long ans = 0;
    // dist[u][v] := the minimum distance to change ('a' + u) to ('a' + v)
    vector<vector<long>> dist(26, vector<long>(26, LONG_MAX));

    for (int i = 0; i < cost.size(); ++i) {
      const int u = original[i] - 'a';
      const int v = changed[i] - 'a';
      dist[u][v] = min(dist[u][v], static_cast<long>(cost[i]));
    }

    for (int k = 0; k < 26; ++k)
      for (int i = 0; i < 26; ++i)
        if (dist[i][k] < LONG_MAX)
          for (int j = 0; j < 26; ++j)
            if (dist[k][j] < LONG_MAX)
              dist[i][j] = min(dist[i][j], dist[i][k] + dist[k][j]);

    for (int i = 0; i < source.length(); ++i) {
      if (source[i] == target[i])
        continue;
      const int u = source[i] - 'a';
      const int v = target[i] - 'a';
      if (dist[u][v] == LONG_MAX)
        return -1;
      // 本轮对 ans 的贡献是 dist[u][v]。手推时保留累加前后的两个值，检查是否多算了一次。
      ans += dist[u][v];
    }

    return ans;
  }
};
}

// 解法 3 · Dijkstra's algorithm, 记忆化
// 时间 O(o + k * eloge + n), k = len(set(original)), e is the number of edges reachable from a given node u，空间 O(o + k * v), v is the number of nodes reachable from a given node u
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-cost-to-convert-string-i.cpp
namespace method3 {
// Time:  O(o + k * eloge + n), k = len(set(original)), e is the number of edges reachable from a given node u
// Space: O(o + k * v), v is the number of nodes reachable from a given node u

// dijkstra's algorithm, memoization
class Solution {
public:
    long long minimumCost(string source, string target, vector<char>& original, vector<char>& changed, vector<int>& cost) {
        static const int INF = numeric_limits<int>::max();

        unordered_map<int, unordered_map<int, int>> dist;
        for (int i = 0; i < size(original); ++i) {
            const int u = original[i] - 'a';
            const int v = changed[i] - 'a';
            if (!dist[u].count(v)) {
                dist[u][v] = INF;
            }
            dist[u][v] = min(dist[u][v], cost[i]);
        }
        const auto& dijkstra = [&](int start) {
            unordered_map<int, int> best = {{start, 0}};
            // greater 使优先队列先取较小项，和 C++ 默认的最大值优先相反。
            priority_queue<pair<int, int>, vector<pair<int, int>>, greater<pair<int, int>>> min_heap;
            min_heap.emplace(0, start);
            while (!empty(min_heap)) {
                const auto [curr, u] = min_heap.top(); min_heap.pop();
                if (curr > best[u]) {
                    continue;
                }
                for (auto [v, w] : dist[u]) {
                    if (best.count(v) && best[v] - curr <= w) {
                        continue;
                    }
                    best[v] = curr + w;
                    min_heap.emplace(best[v], v);
                }
            }
            return best;
        };
        
        unordered_map<int, unordered_map<int, int>> memo;
        const auto& memoization = [&](int u, int v) {            
            if (!memo.count(u)) {
                memo[u] = dijkstra(u);
            }
            return memo[u].count(v) ? memo[u][v] : INF;
        };

        int64_t result = 0;
        for (int i = 0; i < size(source); ++i) {
            const int u = source[i] - 'a';
            const int v = target[i] - 'a';
            const int d = memoization(u, v) ;
            if (d == INF) {
                return -1;
            }
            result += d;
        }
        return result;
    }
};
}

using Solution = method1::Solution;

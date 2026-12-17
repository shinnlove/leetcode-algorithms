// LeetCode 2503 · 矩阵查询可获得的最大分数 / Maximum Number of Points From Grid Queries · Hard
// 配套笔记  ../LT_2503_高级查询数据结构_矩阵查询可获得的最大分数.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,2,3],[2,5,7],[3,5,1]],[5,6,2]] → [5,8,1]
// 自测  两个事件键值相同时，先更新再查询与先查询再更新可能得到不同答案，按题意检查先后顺序。
// 22_高级查询数据结构 / 03_有序集合与离线查询 · 全局 #1213
// https://leetcode.cn/problems/maximum-number-of-points-from-grid-queries/
// 离线查询 + BFS + 优先队列（小根堆）
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2503.Maximum%20Number%20of%20Points%20From%20Grid%20Queries/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 离线查询 + BFS + 优先队列（小根堆）
// 每个查询要求从左上角出发，只能进入值严格小于查询值的格子，统计可达格数。若对每个查询单独做搜索， $k$ 与网格规模同阶时会重复访问大量格子。 查询相互独立且对阈值单调：阈值更大时可达集合只会扩张。将查询离线排序后，用小根堆维护当前边界上最小的格子，阈值升高时弹出所有小于该阈值的格子并扩展四邻。每个格子入堆一次，答案按原下标写回。
// 时间复杂度 O(k log k + mn log(mn))，空间复杂度 O(mn)。其中 m 和 n 分别为网格的行数和列数，而 k 为查询的个数。我们需要对 queries 数组进行排序，时间复杂度为 O(k log k)。矩阵中的每个单元格最多只会被访问一次，每一次入队和出队的时间复杂度为 O(log(mn))。因此，总时间复杂度为 O(k log k + mn log(mn))。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2503.Maximum%20Number%20of%20Points%20From%20Grid%20Queries/README.md
namespace method1 {
class Solution {
public:
    const int dirs[5] = {-1, 0, 1, 0, -1};

    vector<int> maxPoints(vector<vector<int>>& grid, vector<int>& queries) {
        int k = queries.size();
        vector<pair<int, int>> qs(k);
        for (int i = 0; i < k; ++i) qs[i] = {queries[i], i};
        // 1. 直接重排 qs 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(qs.begin(), qs.end());
        vector<int> ans(k);
        int m = grid.size(), n = grid[0].size();
        bool vis[m][n];
        memset(vis, 0, sizeof vis);
        vis[0][0] = true;
        // 2. greater 使优先队列先取较小项，和 C++ 默认的最大值优先相反。
        priority_queue<tuple<int, int, int>, vector<tuple<int, int, int>>, greater<tuple<int, int, int>>> q;
        q.push({grid[0][0], 0, 0});
        int cnt = 0;
        for (auto& e : qs) {
            int v = e.first;
            k = e.second;
            while (!q.empty() && get<0>(q.top()) < v) {
                auto [_, i, j] = q.top();
                q.pop();
                ++cnt;
                for (int h = 0; h < 4; ++h) {
                    int x = i + dirs[h], y = j + dirs[h + 1];
                    if (x >= 0 && x < m && y >= 0 && y < n && !vis[x][y]) {
                        vis[x][y] = true;
                        q.push({grid[x][y], x, y});
                    }
                }
            }
            ans[k] = cnt;
        }
        return ans;
    }
};
}

// 解法 2 · 广度优先搜索, 堆, 前缀和, 二分查找
// 时间 O((m * n + q) * log(m * n))，空间 O(m * n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-number-of-points-from-grid-queries.cpp
namespace method2 {
// Time:  O((m * n + q) * log(m * n))
// Space: O(m * n)

// bfs, heap, prefix sum, binary search
class Solution {
public:
    vector<int> maxPoints(vector<vector<int>>& grid, vector<int>& queries) {
        static const vector<pair<int, int>> directions = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};

        // 1. greater 使优先队列先取较小项，和 C++ 默认的最大值优先相反。
        priority_queue<tuple<int, int, int>, vector<tuple<int, int, int>>, greater<tuple<int, int, int>>> min_heap;
        min_heap.emplace(grid[0][0], 0, 0);
        vector<vector<bool>> lookup(size(grid), vector<bool>(size(grid[0])));
        lookup[0][0] = true;
        unordered_map<int, int> cnt;
        int mx = 0;
        while (!empty(min_heap)) {
            const auto [curr, i, j] = min_heap.top(); min_heap.pop();
            // 2. mx 是滚动维护的历史最大值。新候选 curr 不能改进时保留原值。
            mx = max(mx, curr);
            ++cnt[mx];
            for (const auto& [di, dj] : directions) {
                const int ni = i + di, nj = j + dj;
                if (!(0 <= ni && ni < size(grid) &&
                      0 <= nj && nj < size(grid[0]) &&
                      !lookup[ni][nj])) {
                    continue;
                }
                lookup[ni][nj] = true;
                min_heap.emplace(grid[ni][nj], ni, nj);
            }
        }
        vector<int> vals;
        for (const auto& [k, _] : cnt) {
            vals.emplace_back(k);
        }
        sort(begin(vals), end(vals));
        vector<int> prefix(size(vals) + 1);
        for (int i = 0; i < size(vals); ++i) {
            prefix[i + 1] = prefix[i] + cnt[vals[i]];
        }
        vector<int> result(size(queries));
        for (int i = 0; i < size(queries); ++i) {
            // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            result[i] = prefix[distance(cbegin(vals), lower_bound(cbegin(vals), cend(vals), queries[i]))];
        }
        return result;
    }
};
}

// 解法 3 · 堆、排序
// 时间 O(mnlog mn)，空间 O(mn)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2503.%20Maximum%20Number%20of%20Points%20From%20Grid%20Queries
namespace method3 {
struct IndexedQuery {
  int queryIndex;
  int query;
};

struct T {
  int i;
  int j;
  int val;  // grid[i][j]
};

class Solution {
 public:
  vector<int> maxPoints(vector<vector<int>>& grid, vector<int>& queries) {
    constexpr int kDirs[4][2] = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
    const int m = grid.size();
    const int n = grid[0].size();
    vector<int> ans(queries.size());
    auto compare = [](const T& a, const T& b) { return a.val > b.val; };
    priority_queue<T, vector<T>, decltype(compare)> minHeap(compare);
    vector<vector<bool>> seen(m, vector<bool>(n));

    minHeap.emplace(0, 0, grid[0][0]);
    seen[0][0] = true;
    int accumulate = 0;

    for (const auto& [queryIndex, query] : getIndexedQueries(queries)) {
      while (!minHeap.empty()) {
        const auto [i, j, val] = minHeap.top();
        minHeap.pop();
        // 边界自测  令 val 恰好等于 query，仍会进入这一分支。若改变比较符号，最小反例是什么？
        if (val >= query) {
          // The smallest neighbor is still larger than `query`, so no need to
          // keep exploring. Re-push (i, j, grid[i][j]) back to the `minHeap`.
          minHeap.emplace(i, j, val);
          break;
        }
        ++accumulate;
        for (const auto& [dx, dy] : kDirs) {
          const int x = i + dx;
          const int y = j + dy;
          if (x < 0 || x == m || y < 0 || y == n)
            continue;
          if (seen[x][y])
            continue;
          minHeap.emplace(x, y, grid[x][y]);
          seen[x][y] = true;
        }
      }
      ans[queryIndex] = accumulate;
    }

    return ans;
  }

 private:
  vector<IndexedQuery> getIndexedQueries(const vector<int>& queries) {
    vector<IndexedQuery> indexedQueries;
    for (int i = 0; i < queries.size(); ++i)
      indexedQueries.push_back({i, queries[i]});
    ranges::sort(
        indexedQueries, ranges::less{},
        [](const IndexedQuery& indexedQuery) { return indexedQuery.query; });
    return indexedQueries;
  }
};
}

using Solution = method1::Solution;

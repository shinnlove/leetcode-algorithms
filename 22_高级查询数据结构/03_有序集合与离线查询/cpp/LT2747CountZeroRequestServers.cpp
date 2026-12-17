// LeetCode 2747 · 统计没有收到请求的服务器数目 / Count Zero Request Servers · Medium
// 配套笔记  ../LT_2747_高级查询数据结构_统计没有收到请求的服务器数目.md
// 手算样例 1（参数列表 → 参考结果）  [3,[[1,3],[2,6],[1,5]],5,[10,11]] → [1,2]
// 自测  两个事件键值相同时，先更新再查询与先查询再更新可能得到不同答案，按题意检查先后顺序。
// 22_高级查询数据结构 / 03_有序集合与离线查询 · 全局 #1550
// https://leetcode.cn/problems/count-zero-request-servers/
// 离线查询 + 排序 + 双指针、排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2747.Count%20Zero%20Request%20Servers/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2747.%20Count%20Zero%20Request%20Servers
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 离线查询 + 排序 + 双指针
// 对每个时刻 $q$，统计在 $[q-x,q]$ 内没有日志的服务器数。在线对每个询问扫日志是 $O(qm)$。 询问离线按右端点排序，日志按时间排序。双指针把落入窗口的日志加入计数器、把过期的删去，窗口内出现过的服务器种类数用哈希表维护，答案为 $n$ 减该种类数。
// 时间复杂度 O(l log l + m log m + n)，空间复杂度 O(l + m)。其中 l 和 n 分别是数组 logs 的长度和服务器的数量，而 m 是数组 queries 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2747.Count%20Zero%20Request%20Servers/README.md
namespace method1 {
class Solution {
public:
    vector<int> countServers(int n, vector<vector<int>>& logs, int x, vector<int>& queries) {
        sort(logs.begin(), logs.end(), [](const auto& a, const auto& b) {
            return a[1] < b[1];
        });
        int m = queries.size();
        vector<pair<int, int>> qs(m);
        for (int i = 0; i < m; ++i) {
            qs[i] = {queries[i], i};
        }
        // 先把 qs 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
        sort(qs.begin(), qs.end());
        unordered_map<int, int> cnt;
        vector<int> ans(m);
        int j = 0, k = 0;
        for (auto& [r, i] : qs) {
            int l = r - x;
            while (k < logs.size() && logs[k][1] <= r) {
                ++cnt[logs[k++][0]];
            }
            while (j < logs.size() && logs[j][1] < l) {
                if (--cnt[logs[j][0]] == 0) {
                    cnt.erase(logs[j][0]);
                }
                ++j;
            }
            ans[i] = n - cnt.size();
        }
        return ans;
    }
};
}

// 解法 2 · 排序
// 时间 O(sort(n) + sort(q) + qlog n)，空间 O(n + q)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2747.%20Count%20Zero%20Request%20Servers
namespace method2 {
struct IndexedQuery {
  int queryIndex;
  int query;
};

class Solution {
 public:
  vector<int> countServers(int n, vector<vector<int>>& logs, int x,
                           vector<int>& queries) {
    vector<int> ans(queries.size());
    vector<int> count(n + 1);

    ranges::sort(logs, ranges::less{},
                 [](const vector<int>& log) { return log[1]; });

    int i = 0;
    int j = 0;
    int servers = 0;

    // For each query, we care about logs[i..j].
    for (const auto& [queryIndex, query] : getIndexedQueries(queries)) {
      for (; j < logs.size() && logs[j][1] <= query; ++j)
        if (++count[logs[j][0]] == 1)
          ++servers;
      for (; i < logs.size() && logs[i][1] < query - x; ++i)
        if (--count[logs[i][0]] == 0)
          --servers;
      ans[queryIndex] = n - servers;
    }

    return ans;
  }

 private:
  vector<IndexedQuery> getIndexedQueries(const vector<int>& queries) {
    vector<IndexedQuery> indexedQueries;
    for (int i = 0; i < queries.size(); ++i)
      indexedQueries.push_back({i, queries[i]});
    ranges::sort(indexedQueries,
                 [](const IndexedQuery& a, const IndexedQuery& b) {
      return a.query < b.query;
    });
    return indexedQueries;
  }
};
}

using Solution = method1::Solution;

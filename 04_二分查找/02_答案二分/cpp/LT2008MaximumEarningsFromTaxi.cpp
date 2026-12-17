// LeetCode 2008 · 出租车的最大盈利 / Maximum Earnings From Taxi · Medium
// 配套笔记  ../LT_2008_二分查找_出租车的最大盈利.md
// 手算样例 1（参数列表 → 参考结果）  [5,[[2,5,4],[1,5,1]]] → 7
// 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
// 04_二分查找 / 02_答案二分 · 全局 #1839
// https://leetcode.cn/problems/maximum-earnings-from-taxi/
// 记忆化搜索 + 二分查找、动态规划 + 二分查找、Iterate start
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2008.Maximum%20Earnings%20From%20Taxi/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2008.%20Maximum%20Earnings%20From%20Taxi
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 记忆化搜索 + 二分查找
// 乘客按起点排序后，第 $i$ 单只与「起点 $≥ end_i$」的后续乘客相容。 $m ≤ 3 × 10^4$，枚举子集不可行；状态只需「从第 $i$ 单开始的最大收益」。 不接则转移到 $i+1$，接则二分找到第一个 $start ≥ end_i$ 的下标 $j$，收益为路程加小费再加 $dfs(j)$。 记忆化后每个 $i$ 计算一次，总时间 $O(m log m)$。
// 时间复杂度 O(m log m)，空间复杂度 O(m)。其中 m 为 rides 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2008.Maximum%20Earnings%20From%20Taxi/README.md
namespace method1 {
class Solution {
public:
    long long maxTaxiEarnings(int n, vector<vector<int>>& rides) {
        // 1. 先使 rides 有序，后面的二分才能根据中点判断整侧元素。
        sort(rides.begin(), rides.end());
        int m = rides.size();
        long long f[m];
        memset(f, -1, sizeof(f));
        function<long long(int)> dfs = [&](int i) -> long long {
            if (i >= m) {
                return 0;
            }
            if (f[i] != -1) {
                return f[i];
            }
            auto& r = rides[i];
            int st = r[0], ed = r[1], tip = r[2];
            // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            int j = lower_bound(rides.begin() + i + 1, rides.end(), ed, [](auto& a, int val) { return a[0] < val; }) - rides.begin();
            // 2. 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
            return f[i] = max(dfs(i + 1), dfs(j) + ed - st + tip);
        };
        return dfs(0);
    }
};
}

// 解法 2 · 动态规划 + 二分查找
// 方法一按起点排序，并从末尾填一张后缀表。这里改按终点排序， $f[i]$ 表示考虑前 $i$ 单的最大收益，转移无后效。 不接为 $f[i-1]$；接则二分最后一个终点 $≤ start_i$ 的位置 $j$。
// 时间复杂度 O(m log m)，空间复杂度 O(m)。其中 m 为 rides 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2008.Maximum%20Earnings%20From%20Taxi/README.md
namespace method2 {
class Solution {
public:
    long long maxTaxiEarnings(int n, vector<vector<int>>& rides) {
        sort(rides.begin(), rides.end(), [](const vector<int>& a, const vector<int>& b) { return a[1] < b[1]; });
        int m = rides.size();
        vector<long long> f(m + 1);
        for (int i = 1; i <= m; ++i) {
            auto& r = rides[i - 1];
            int st = r[0], ed = r[1], tip = r[2];
            // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            auto it = lower_bound(rides.begin(), rides.begin() + i, st + 1, [](auto& a, int val) { return a[1] < val; });
            int j = distance(rides.begin(), it);
            // 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
            f[i] = max(f[i - 1], f[j] + ed - st + tip);
        }
        return f.back();
    }
};
}

// 解法 3 · Iterate start
// 时间 O(n + ／rides／)，空间 O(n + ／rides／)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2008.%20Maximum%20Earnings%20From%20Taxi
namespace method3 {
class Solution {
 public:
  long long maxTaxiEarnings(int n, vector<vector<int>>& rides) {
    vector<vector<pair<int, int>>> endToStartAndEarns(n + 1);
    // dp[i] := the maximum dollars you can earn ending in i
    vector<long> dp(n + 1);

    for (const vector<int>& ride : rides) {
      const int start = ride[0];
      const int end = ride[1];
      const int tip = ride[2];
      const int earn = end - start + tip;
      endToStartAndEarns[end].emplace_back(start, earn);
    }

    for (int i = 1; i <= n; ++i) {
      dp[i] = dp[i - 1];
      for (const auto& [start, earn] : endToStartAndEarns[i])
        // 写入 dp[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
        dp[i] = max(dp[i], dp[start] + earn);
    }

    return dp[n];
  }
};
}

using Solution = method1::Solution;

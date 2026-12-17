// LeetCode 3414 · 不重叠区间的最大得分 / Maximum Score of Non-overlapping Intervals · Hard
// 配套笔记  ../LT_3414_动态规划_不重叠区间的最大得分.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,3,2],[4,5,2],[1,5,5],[6,9,3],[6,7,1],[8,9,1]]] → [2,3]
// 自测  在两个相邻候选发生边界相等时，检查上一段能否与下一段拼接，避免重计分界点。
// 11_动态规划 / 08_区间选择与分段 · 全局 #780
// https://leetcode.cn/problems/maximum-score-of-non-overlapping-intervals/
// 排序 + 二分查找 + 动态规划、记忆化、动态规划、二分查找、二分查找、排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3414.Maximum%20Score%20of%20Non-overlapping%20Intervals/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3414.%20Maximum%20Score%20of%20Non-overlapping%20Intervals
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/431/d/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 二分查找 + 动态规划
// 在加权区间中选出至多四个互不重叠的区间，使权重和最大，并在同分时取字典序最小的下标序列。 $n≤ 5× 10^4$，子集枚举不可行。 这是带「最多选 $4$ 个」限制的加权区间调度。按左端点排序后，下一个不冲突区间可用二分找到。 状态 $(i,k)$ 表示从第 $i$ 个区间起还能再选 $k$ 个。转移为「跳过」或「选中并跳到 $nxt[i]$」。同时比较权重与下标序列，保证字典序最小。 我们先把区间复制出来并记下原始下标，再按左端点从小到大排序。对每个区间 $i$，用二分找到第一个左端点严格大于 $i$ 右端点的位置 $nxt[i]$（端点重合视为重叠）。 令 $f[i][k]$ 表示从第 $i$ 个区间起最多再选 $k$ 个区间能得到的最大权重，并用 $g[i][k]$ 保存对应的字典序最小下标序列。从后往前转移：不选第 $i$ 个区间则继承 $f[i+1][k]$；选中则把原始下标插入 $g[nxt[i]][k-1]$，并加上当前权重。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。最多选择 4 个区间，插入与比较下标序列的代价可视为常数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3414.Maximum%20Score%20of%20Non-overlapping%20Intervals/README.md
namespace method1 {
class Solution {
public:
    vector<int> maximumWeight(vector<vector<int>>& intervals) {
        int n = intervals.size();
        vector<array<int, 4>> arr(n);
        for (int i = 0; i < n; ++i) {
            arr[i] = {intervals[i][0], intervals[i][1], intervals[i][2], i};
        }
        // 1. 先使 arr 有序，后面的二分才能根据中点判断整侧元素。
        ranges::sort(arr);
        vector<int> nxt(n);
        for (int i = 0; i < n; ++i) {
            int l = i + 1, r = n;
            while (l < r) {
                int mid = (l + r) >> 1;
                if (arr[mid][0] > arr[i][1]) {
                    r = mid;
                } else {
                    l = mid + 1;
                }
            }
            nxt[i] = l;
        }
        vector<vector<long long>> f(n + 1, vector<long long>(5));
        vector<vector<vector<int>>> g(n + 1, vector<vector<int>>(5));
        for (int i = n - 1; i >= 0; --i) {
            for (int k = 1; k < 5; ++k) {
                long long s1 = f[i + 1][k];
                vector<int> a1 = g[i + 1][k];
                long long s2 = f[nxt[i]][k - 1] + arr[i][2];
                vector<int> a2 = g[nxt[i]][k - 1];
                // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
                a2.insert(ranges::lower_bound(a2, arr[i][3]), arr[i][3]);
                if (s2 > s1 || (s2 == s1 && a2 < a1)) {
                    f[i][k] = s2;
                    g[i][k] = move(a2);
                } else {
                    f[i][k] = s1;
                    g[i][k] = move(a1);
                }
            }
        }
        // 2. 需要交出的状态是 g[0][4]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return g[0][4];
    }
};
}

// 解法 2 · 记忆化、动态规划、二分查找
// 时间 O(nlog n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3414.%20Maximum%20Score%20of%20Non-overlapping%20Intervals
namespace method2 {
struct T {
  long weight;
  vector<int> selected;
};

class Solution {
 public:
  vector<int> maximumWeight(vector<vector<int>>& input) {
    vector<Interval> intervals;
    for (int i = 0; i < input.size(); ++i)
      intervals.emplace_back(input[i][0], input[i][1], input[i][2], i);
    // 1. 先使 intervals 有序，后面的二分才能根据中点判断整侧元素。
    ranges::sort(intervals);
    vector<vector<T>> memo(intervals.size(), vector<T>(5));
    return dp(intervals, memo, 0, 4).selected;
  }

 private:
  using Interval = tuple<int, int, int, int>;

  T dp(const vector<Interval>& intervals, vector<vector<T>>& memo, int i,
       int quota) {
    if (i == intervals.size() || quota == 0)
      return T();
    if (memo[i][quota].weight > 0)
      // 2. 需要交出的状态是 memo[i][quota]。从这一格反推，检查最小输入时是否已经填入了正确初值。
      return memo[i][quota];

    T skip = dp(intervals, memo, i + 1, quota);

    auto [_, r, weight, originalIndex] = intervals[i];
    const int j = findFirstGreater(intervals, i + 1, r);
    T nextRes = dp(intervals, memo, j, quota - 1);

    vector<int> newSelected = nextRes.selected;
    newSelected.push_back(originalIndex);
    // 3. 先使 newSelected 有序，后面的二分才能根据中点判断整侧元素。
    ranges::sort(newSelected);
    T pick(static_cast<long>(weight) + nextRes.weight, newSelected);
    return memo[i][quota] =
               (pick.weight > skip.weight ||
                pick.weight == skip.weight && pick.selected < skip.selected)
                   ? pick
                   : skip;
  }

  // Binary searches the first interval that starts after `rightBoundary`.
  int findFirstGreater(const vector<Interval>& intervals, int startFrom,
                       int rightBoundary) {
    int l = startFrom;
    int r = intervals.size();
    while (l < r) {
      const int m = (l + r) / 2;
      if (get<0>(intervals[m]) > rightBoundary)
        r = m;
      else
        l = m + 1;
    }
    return l;
  }
};
}

// 解法 3 · 二分查找、排序
// 本题是 1235. 规划兼职工作 的带约束版本，请先完成那题，并阅读 我的题解。 本题约束至多选 $4$ 个区间，那么在 1235 题的基础上，额外加个参数（维度）$j$，即定义 $f[i+1][j]$ 表示在下标 $[0,i]$ 中选至多 $j$ 个不重叠区间的最大总和。（这些区间已按照右端点排序） 和 1235 题一样，状态转移方程为 $$ f[i+1][j] = max(f[i][j], f[k+1][j-1]+weight_i) $$ 其中 $k$ 是最大的满足右端点严格小于第 $i$ 个区间左端点的区间下标，不存在时为 $-1$。 初始值 $f[0][j]=0$，答案为 $f[n][4]$。 本题需要额外维护所选区间的字典序最小下标序列。我们可以在 $f$ 中额外维护下标数组，并修改计算 $max$ 的逻辑，具体见代码。
// 时间复杂度：O(n(log n + k^2))，其中 n 是 nums 的长度，k=4。注意下标排序是 O(k) 的，因为最后一个数前面的数都是有序的，而标准库在处理小数组时，用到的排序是插入排序，在这种情况下插入排序是 O(k) 的。 空间复杂度：O(nk^2)。有 O(nk) 个状态，每个状态需要 O(k) 的空间保存下标列表。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/431/d/README.md
namespace method3 {
class Solution {
public:
    vector<int> maximumWeight(vector<vector<int>>& intervals) {
        int n = intervals.size();
        struct tuple { int l, r, weight, i; };
        vector<tuple> a(n);
        for (int i = 0; i < n; i++) {
            a[i] = {intervals[i][0], intervals[i][1], intervals[i][2], i};
        }
        // 1. 先使 a 有序，后面的二分才能根据中点判断整侧元素。
        ranges::sort(a, {}, &tuple::r);

        vector<array<pair<long long, vector<int>>, 5>> f(n + 1);
        for (int i = 0; i < n; i++) {
            auto [l, r, weight, idx] = a[i];
            // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            int k = lower_bound(a.begin(), a.begin() + i, l, [](tuple& t, int val) { return t.r < val; }) - a.begin();
            for (int j = 1; j < 5; j++) {
                long long s1 = f[i][j].first;
			    // 为什么是 f[k] 不是 f[k+1]：上面算的是 >= l，-1 后得到 < l，但由于还要 +1，抵消了
                long long s2 = f[k][j - 1].first + weight;
                if (s1 > s2) {
                    f[i + 1][j] = f[i][j];
                    continue;
                }
                vector<int> new_id = f[k][j - 1].second;
                new_id.push_back(idx);
                // 2. 先使 new_id 有序，后面的二分才能根据中点判断整侧元素。
                ranges::sort(new_id);
                if (s1 == s2 && f[i][j].second < new_id) {
                    new_id = f[i][j].second;
                }
                f[i + 1][j] = {s2, new_id};
            }
        }
        return f[n][4].second;
    }
};
}

using Solution = method1::Solution;

// LeetCode 2830 · 销售利润最大化 / Maximize the Profit as the Salesman · Medium
// 配套笔记  ../LT_2830_二分查找_销售利润最大化.md
// 手算样例 1（参数列表 → 参考结果）  [5,[[0,0,1],[0,2,2],[1,3,2]]] → 3
// 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
// 04_二分查找 / 02_答案二分 · 全局 #1630
// https://leetcode.cn/problems/maximize-the-profit-as-the-salesman/
// 排序 + 二分查找 + 动态规划、动态规划、状态遍历
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2830.Maximize%20the%20Profit%20as%20the%20Salesman/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2830.%20Maximize%20the%20Profit%20as%20the%20Salesman
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/359/c/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 二分查找 + 动态规划
// 房屋不能重叠出售，要约之间存在先后约束。按结束位置排序后， $f[i]$ 表示前 $i$ 个要约的最大收益：不选第 $i$ 个则继承 $f[i-1]$，选则需找到最后一个结束位置不超过其起点的要约。结束位置单调，故该前驱可用二分在 $O(log n)$ 内定位。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是购买要约的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2830.Maximize%20the%20Profit%20as%20the%20Salesman/README.md
namespace method1 {
class Solution {
public:
    int maximizeTheProfit(int n, vector<vector<int>>& offers) {
        sort(offers.begin(), offers.end(), [](const vector<int>& a, const vector<int>& b) {
            return a[1] < b[1];
        });
        n = offers.size();
        vector<int> f(n + 1);
        vector<int> g;
        for (auto& o : offers) {
            g.push_back(o[1]);
        }
        for (int i = 1; i <= n; ++i) {
            auto o = offers[i - 1];
            // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            int j = lower_bound(g.begin(), g.end(), o[0]) - g.begin();
            // 写入 f[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
            f[i] = max(f[i - 1], f[j] + o[2]);
        }
        return f[n];
    }
};
}

// 解法 2 · 动态规划
// 时间 O(n + ／offers／)，空间 O(n + ／offers／)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2830.%20Maximize%20the%20Profit%20as%20the%20Salesman
namespace method2 {
class Solution {
 public:
  int maximizeTheProfit(int n, vector<vector<int>>& offers) {
    // dp[i] := the maximum amount of gold of selling the first i houses
    vector<int> dp(n + 1);
    vector<vector<pair<int, int>>> endToStartAndGolds(n);

    for (const vector<int>& offer : offers) {
      const int start = offer[0];
      const int end = offer[1];
      const int gold = offer[2];
      endToStartAndGolds[end].emplace_back(start, gold);
    }

    for (int end = 1; end <= n; ++end) {
      // Get at least the same gold as selling the first `end - 1` houses.
      dp[end] = dp[end - 1];
      for (const auto& [start, gold] : endToStartAndGolds[end - 1])
        // 写入 dp[end] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
        dp[end] = max(dp[end], dp[start] + gold);
    }

    return dp[n];
  }
};
}

// 解法 3 · 位运算
// 详见 动态规划入门：从记忆化搜索到递推【基础算法精讲 17】 定义 $f[i+1]$ 表示销售编号不超过 $i$ 的房屋的最大盈利。 考虑编号为 $i$ 的房屋卖或不卖： - 不卖，有 $f[i+1]=f[i]$。 - 卖，那么遍历所有 $end_j=i$ 的购买请求，有 $f[i+1] = max (f[start_j]+gold_j)$。为了方便遍历，可以先把所有 $end$ 相同的数据归类。 - 两种情况取最大值。 初始值 $f[0]=0$。 最终答案为 $f[n]$。
// 时间复杂度：O(n+m)，其中 m 为 offers 的长度。 空间复杂度：O(n+m)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/359/c/README.md
namespace method3 {
class Solution {
public:
    int maximizeTheProfit(int n, vector<vector<int>>& offers) {
        vector<vector<pair<int, int>>> groups(n);
        for (auto& offer : offers) {
            groups[offer[1]].emplace_back(offer[0], offer[2]);
        }

        vector<int> f(n + 1);
        for (int end = 0; end < n; end++) {
            f[end + 1] = f[end];
            for (auto& [start, gold] : groups[end]) {
                // 写入 f[end + 1] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                f[end + 1] = max(f[end + 1], f[start] + gold);
            }
        }
        return f[n];
    }
};
}

using Solution = method1::Solution;

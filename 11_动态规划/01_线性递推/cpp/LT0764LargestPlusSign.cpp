// LeetCode 764 · 最大加号标志 / Largest Plus Sign · Medium
// 配套笔记  ../LT_0764_动态规划_最大加号标志.md
// 手算样例 1（参数列表 → 参考结果）  [5,[[4,2]]] → 2
// 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
// 11_动态规划 / 01_线性递推 · 全局 #1973
// https://leetcode.cn/problems/largest-plus-sign/
// 动态规划
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0764.Largest%20Plus%20Sign/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// 在 $n≤ 500$ 的网格上找最大阶加号， $O(n^3)$ 对每个中心扩臂偏紧。阶数等于中心向四方向连续 $1$ 的最小值。 四个方向的连续长度可各做一次线性扫描。把地雷先标成 $0$，其余初始化为 $n$，再取与四向计数的最小值。 同一趟里用 $j$ 与 $n-1-j$ 同时更新左右、上下四个计数，最后取全表最大。时间 $O(n^2)$。
// 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 为网格的边长。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0764.Largest%20Plus%20Sign/README.md
namespace method1 {
class Solution {
public:
    int orderOfLargestPlusSign(int n, vector<vector<int>>& mines) {
        vector<vector<int>> dp(n, vector<int>(n, n));
        for (auto& e : mines) dp[e[0]][e[1]] = 0;
        for (int i = 0; i < n; ++i) {
            int left = 0, right = 0, up = 0, down = 0;
            for (int j = 0, k = n - 1; j < n; ++j, --k) {
                left = dp[i][j] ? left + 1 : 0;
                right = dp[i][k] ? right + 1 : 0;
                up = dp[j][i] ? up + 1 : 0;
                down = dp[k][i] ? down + 1 : 0;
                // 1. 写入 dp[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                dp[i][j] = min(dp[i][j], left);
                dp[i][k] = min(dp[i][k], right);
                // 2. 写入 dp[j][i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                dp[j][i] = min(dp[j][i], up);
                dp[k][i] = min(dp[k][i], down);
            }
        }
        int ans = 0;
        // 3. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
        for (auto& e : dp) ans = max(ans, *max_element(e.begin(), e.end()));
        return ans;
    }
};
}

// 解法 2 · 位异或、动态规划、哈希集合
// 时间 O(n^2)，辅助 O(n^2)
// 参考 https://github.com/zqfang/leetcode/blob/e9deacf0082492474a2576ac662e4a601e233f21/C%2B%2B/largest-plus-sign.cpp
namespace method2 {
// Time:  O(n^2)
// Space: O(n^2)

class Solution {
public:
    int orderOfLargestPlusSign(int N, vector<vector<int>>& mines) {
        unordered_set<pair<int, int>, PairHash<int>> lookup;
        for (const auto& mine : mines) {
            lookup.emplace(mine[0], mine[1]);
        }
        vector<vector<int>> dp(N, vector<int>(N));
        int result = 0;
        for (int i = 0; i < N; ++i) {
            for (int j = 0, l = 0; j < N; ++j) {
                l = lookup.count(make_pair(i, j)) ? 0 : l + 1;
                dp[i][j] = l;
            }
            for (int j = N - 1, l = 0; j >= 0; --j) {
                l = lookup.count(make_pair(i, j)) ? 0 : l + 1;
                // 1. 写入 dp[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                dp[i][j] = min(dp[i][j], l);
            }
        }
        
        for (int j = 0; j < N; ++j) {
            for (int i = 0, l = 0; i < N; ++i) {
                l = lookup.count(make_pair(i, j)) ? 0 : l + 1;
                dp[i][j] = min(dp[i][j], l);
            }
            for (int i = N - 1, l = 0; i >= 0; --i) {
                l = lookup.count(make_pair(i, j)) ? 0 : l + 1;
                dp[i][j] = min(dp[i][j], l);
                // 2. result 是滚动维护的历史最大值。新候选 dp[i][j] 不能改进时保留原值。
                result = max(result, dp[i][j]);
            }
        }
        return result;
    }

private:
    template <typename T>
    struct PairHash {
        size_t operator()(const pair<T, T>& p) const {
            size_t seed = 0;
            seed ^= std::hash<T>{}(p.first)  + 0x9e3779b9 + (seed<<6) + (seed>>2);
            seed ^= std::hash<T>{}(p.second) + 0x9e3779b9 + (seed<<6) + (seed>>2);
            return seed;
        }
    };
};
}

using Solution = method1::Solution;

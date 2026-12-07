// LeetCode 813 · 最大平均值和的分组 / Largest Sum of Averages · Medium
// 11_动态规划 / 01_线性递推 · 全局 #1179
// https://leetcode.cn/problems/largest-sum-of-averages/
// 前缀和 + 记忆化搜索、动态规划
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0813.Largest%20Sum%20of%20Averages/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 前缀和 + 记忆化搜索
// 把数组分成至多 $k$ 段、最大化各段平均值之和。段的分界未知，朴素子集划分过多； $n,k≤ 100$，按「从 $i$ 起还剩 $k$ 段」搜索并记忆化即可。 前缀和使一段 $[i,j)$ 的平均值 $O(1)$ 可得。 $k=1$ 时整段只能作为最后一组；否则枚举第一段右端，递归剩余。
// 时间复杂度 O(n^2k)，空间复杂度 O(nk)。其中 n 表示数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0813.Largest%20Sum%20of%20Averages/README.md
namespace method1 {
class Solution {
public:
    double largestSumOfAverages(vector<int>& nums, int k) {
        int n = nums.size();
        int s[n + 1];
        double f[n][k + 1];
        memset(f, 0, sizeof(f));
        s[0] = 0;
        for (int i = 0; i < n; ++i) {
            s[i + 1] = s[i] + nums[i];
        }
        auto dfs = [&](this auto&& dfs, int i, int k) -> double {
            if (i == n) {
                return 0;
            }
            if (k == 1) {
                return (s[n] - s[i]) * 1.0 / (n - i);
            }
            if (f[i][k] > 0) {
                return f[i][k];
            }
            double ans = 0;
            for (int j = i + 1; j < n; ++j) {
                ans = max(ans, (s[j] - s[i]) * 1.0 / (j - i) + dfs(j, k - 1));
            }
            return f[i][k] = ans;
        };
        return dfs(0, k);
    }
};
}

// 解法 2 · 动态规划
// 记忆化搜索的递归深度与枚举顺序可以改写成递推，去掉递归常数。 $f[i][j]$ 表示前 $i$ 个数分成 $j$ 组的最大平均值和，内层枚举上一组分界 $h$。 边界 $f[i][1]$ 即前 $i$ 个数的平均值。答案为 $f[n][k]$，复杂度同为 $O(n^2k)$。
// 时间复杂度 O(n^2k)，空间复杂度 O(nk)。其中 n 表示数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0813.Largest%20Sum%20of%20Averages/README.md
namespace method2 {
class Solution {
public:
    double largestSumOfAverages(vector<int>& nums, int k) {
        int n = nums.size();
        int s[n + 1];
        s[0] = 0;
        double f[n + 1][k + 1];
        memset(f, 0, sizeof(f));
        for (int i = 0; i < n; ++i) {
            s[i + 1] = s[i] + nums[i];
        }
        for (int i = 1; i <= n; ++i) {
            f[i][1] = s[i] * 1.0 / i;
            for (int j = 2; j <= min(i, k); ++j) {
                for (int h = 0; h < i; ++h) {
                    f[i][j] = max(f[i][j], f[h][j - 1] + (s[i] - s[h]) * 1.0 / (i - h));
                }
            }
        }
        return f[n][k];
    }
};
}

using Solution = method1::Solution;

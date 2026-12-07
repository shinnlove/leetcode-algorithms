// LeetCode 3610 · 目标和所需的最小质数个数 / Minimum Number of Primes to Sum to Target · Medium
// 11_动态规划 / 04_背包与计数 · 全局 #1872
// https://leetcode.cn/problems/minimum-number-of-primes-to-sum-to-target/
// 预处理 + 动态规划
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3610.Minimum%20Number%20of%20Primes%20to%20Sum%20to%20Target/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 预处理 + 动态规划
// 用前 $m$ 个素数（可重复）凑出 $n$，是完全背包。 $n,m≤ 1000$，枚举组合不可行，但 $O(mn)$ 的递推可接受。 先线性筛出前 $1000$ 个素数。令 $f[i]$ 为和为 $i$ 的最少个数，初值 $f[0]=0$，其余为 $\infty$。 对每个素数 $p$ 按 $i$ 从小到大更新 $f[i]=min(f[i],f[i-p]+1)$，允许同一素数使用多次。若 $f[n]$ 仍为 $\infty$ 则返回 $-1$。
// 时间复杂度 O(mn)，空间复杂度 O(n + M)。其中 M 为预处理的素数个数（这里为 1000）。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3610.Minimum%20Number%20of%20Primes%20to%20Sum%20to%20Target/README.md
namespace method1 {
class Solution {
public:
    int minNumberOfPrimes(int n, int m) {
        static vector<int> primes;
        if (primes.empty()) {
            int x = 2;
            int M = 1000;
            while ((int) primes.size() < M) {
                bool is_prime = true;
                for (int p : primes) {
                    if (p * p > x) break;
                    if (x % p == 0) {
                        is_prime = false;
                        break;
                    }
                }
                if (is_prime) primes.push_back(x);
                x++;
            }
        }

        vector<int> f(n + 1, INT_MAX);
        f[0] = 0;
        for (int x : vector<int>(primes.begin(), primes.begin() + m)) {
            for (int i = x; i <= n; ++i) {
                if (f[i - x] != INT_MAX) {
                    f[i] = min(f[i], f[i - x] + 1);
                }
            }
        }
        return f[n] < INT_MAX ? f[n] : -1;
    }
};
}

// 解法 2 · 数论, knapsack 动态规划
// 完整实现位于本题的 C++ 文件。返回处 `return dp[n] != INF ? dp[n] : -1` 给出了这一版最终取值的位置。
// 时间 O(min(mlogm, n) + nlog(log(min(mlogm, n))) + m * n) = O(nlog(log(min(m, n))) + m * n)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-number-of-primes-to-sum-to-target.cpp
namespace method2 {
// Time:  O(min(mlogm, n) + nlog(log(min(mlogm, n))) + m * n) = O(nlog(log(min(m, n))) + m * n)
// Space: O(n)

// number theory, knapsack dp
class Solution {
public:
    int minNumberOfPrimes(int n, int m) {
        static const int INF = numeric_limits<int>::max();

        vector<bool> is_prime(n + 1, true);
        vector<int> dp(n + 1, INF);
        // 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
        dp[0] = 0;
        for (int i = 2, cnt = 0; i <= n; ++i) {
            if (!is_prime[i]) {
                continue;
            }
            for (int j = i + i; j <= n; j += i) {
                is_prime[j] = false;
            }
            for (int j = i; j <= n; ++j) {
                if (dp[j - i] != INF) {
                    dp[j] = min(dp[j], dp[j - i] + 1);
                }
            }
            if (++cnt == m) {
                break;
            }
        }
        return dp[n] != INF ? dp[n] : -1;
    }
};
}

using Solution = method1::Solution;

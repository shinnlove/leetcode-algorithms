// LeetCode 1137 · 第 N 个泰波那契数 / N-th Tribonacci Number · Easy
// 配套笔记  ../LT_1137_动态规划_第_N_个泰波那契数.md
// 状态扩展为前三项。
// 手算样例 1（参数列表 → 参考结果）  [4] → 4
// 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
// 11_动态规划 / 01_线性递推 · 全局 #239
// https://leetcode.cn/problems/n-th-tribonacci-number/
// 动态规划、矩阵快速幂加速递推、动态规划 (自顶向下)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1137.N-th%20Tribonacci%20Number/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/n-th-tribonacci-number.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// 泰波那契由三项递推定义， $n≤ 37$ 时线性递推足够。用三个变量滚动保存最近三项，循环 $n$ 次后返回第一项，空间为常数。 根据题目中给出的递推式，我们可以使用动态规划求解。 我们定义三个变量 $a$, $b$, $c$，分别表示 $T_{n-3}$, $T_{n-2}$, $T_{n-1}$，初始值分别为 $0$, $1$, $1$。 然后从 $n$ 减小到 $0$，每次更新 $a$, $b$, $c$ 的值，直到 $n$ 为 $0$ 时，答案即为 $a$。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为给定的整数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1137.N-th%20Tribonacci%20Number/README.md
namespace method1 {
class Solution {
public:
    int tribonacci(int n) {
        long long a = 0, b = 1, c = 1;
        while (n--) {
            long long d = a + b + c;
            a = b;
            b = c;
            c = d;
        }
        return (int) a;
    }
};
}

// 解法 2 · 矩阵快速幂加速递推
// 方法一为 $O(n)$。将递推写成 $1× 3$ 状态乘 $3× 3$ 转移矩阵后，可用快速幂在 $O(log n)$ 次矩阵乘法得到 $T_n$，适合 $n$ 更大的情形。 我们设 $Tib(n)$ 表示一个 $1 × 3$ 的矩阵 $\begin{bmatrix} T_n & T_{n - 1} & T_{n - 2} \end{bmatrix}$，其中 $T_n$, $T_{n - 1}$ 和 $T_{n - 2}$ 分别表示第 $n$ 个、第 $n - 1$ 个和第 $n - 2$ 个泰波那契数。 我们希望根据 $Tib(n-1) = \begin{bmatrix} T_{n - 1} & T_{n - 2} & T_{n - 3} \end{bmatrix}$ 推出 $Tib(n)$。
// 时间复杂度 O(log n)，空间复杂度 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1137.N-th%20Tribonacci%20Number/README.md
namespace method2 {
class Solution {
public:
    int tribonacci(int n) {
        if (n == 0) {
            return 0;
        }
        // 边界自测  令 n 恰好等于 3，不会进入这一分支。若改变比较符号，最小反例是什么？
        if (n < 3) {
            return 1;
        }
        vector<vector<ll>> a = {{1, 1, 0}, {1, 0, 1}, {1, 0, 0}};
        vector<vector<ll>> res = pow(a, n - 3);
        return accumulate(res[0].begin(), res[0].end(), 0);
    }

private:
    using ll = long long;
    vector<vector<ll>> mul(vector<vector<ll>>& a, vector<vector<ll>>& b) {
        int m = a.size(), n = b[0].size();
        vector<vector<ll>> c(m, vector<ll>(n));
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                for (int k = 0; k < b.size(); ++k) {
                    c[i][j] += a[i][k] * b[k][j];
                }
            }
        }
        return c;
    }

    vector<vector<ll>> pow(vector<vector<ll>>& a, int n) {
        vector<vector<ll>> res = {{1, 1, 0}};
        while (n) {
            if (n & 1) {
                res = mul(res, a);
            }
            a = mul(a, a);
            n >>= 1;
        }
        return res;
    }
};
}

// 解法 3 · 动态规划 (自顶向下)
// 推演 dp[n] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
// The recursive solution wastes time by recomputing the same values over and over. We can fix this with memoization: store each computed result in a cache. Before computing T(n), check if it already exists in the cache. If so, return the cached value immediately. This transforms our exponential algorithm into a linear one, since each unique subproblem is solved only once.
// 时间: O(n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/n-th-tribonacci-number.md
namespace method3 {
class Solution {
    unordered_map<int, int> dp;

public:
    int tribonacci(int n) {
        if (n <= 2) {
            return n == 0 ? 0 : 1;
        }
        if (dp.count(n)) return dp[n];

        dp[n] = tribonacci(n - 1) + tribonacci(n - 2) + tribonacci(n - 3);
        // 需要交出的状态是 dp[n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return dp[n];
    }
};
}

using Solution = method1::Solution;

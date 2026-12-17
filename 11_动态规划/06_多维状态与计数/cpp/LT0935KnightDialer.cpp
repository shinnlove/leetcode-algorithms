// LeetCode 935 · 骑士拨号器 / Knight Dialer · Medium
// 配套笔记  ../LT_0935_动态规划_骑士拨号器.md
// 手算样例 1（参数列表 → 参考结果）  [1] → 10
// 自测  若把两个状态的某一维合并，后续可选的转移是否仍一致？据此判断这一维能否省去。
// 11_动态规划 / 06_多维状态与计数 · 全局 #850
// https://leetcode.cn/problems/knight-dialer/
// 递推、矩阵快速幂加速递推
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0935.Knight%20Dialer/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 递推
// 骑士在电话键盘上跳 $n-1$ 步， $n≤ 5000$。每格的前驱固定，长度为 $i$ 且落在数字 $d$ 的方案只依赖上一跳的前驱。用长度为 $10$ 的数组递推 $n-1$ 轮，最后求和取模。 根据题目描述，我们需要计算出长度为 $n$ 的不同电话号码的数量。其中，每个数字的上一个数字只有固定的几个，我们可以列出每个数字的上一个数字： | 当前数字 | 上一个数字 | | -------- | ---------- | | 0 | 4, 6 | | 1 | 6, 8 | | 2 | 7, 9 | | 3 | 4, 8 | | 4 | 0, 3, 9 | | 5 | | | 6 | 0, 1, 7 | | 7 | 2, 6 | | 8 | 1, 3 | | 9 | 2, 4 | 我们可以通过递推的方式，计算出长度为 $n$ 的不同电话号码的数量。设 $f[i]$ 表示长度为 $i$ 的不同电话号码的数量，初始时 $f[1] = 1$。
// 时间复杂度 O(n)，空间复杂度 O(／\Sigma／)。其中 n 为电话号码的长度，而 \Sigma 为数字集合，本题中 ／\Sigma／ = 10。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0935.Knight%20Dialer/README.md
namespace method1 {
class Solution {
public:
    int knightDialer(int n) {
        const int mod = 1e9 + 7;
        // 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        vector<long long> f(10, 1);
        while (--n) {
            vector<long long> g(10);
            g[0] = (f[4] + f[6]) % mod;
            g[1] = (f[6] + f[8]) % mod;
            g[2] = (f[7] + f[9]) % mod;
            g[3] = (f[4] + f[8]) % mod;
            g[4] = (f[0] + f[3] + f[9]) % mod;
            g[6] = (f[0] + f[1] + f[7]) % mod;
            g[7] = (f[2] + f[6]) % mod;
            g[8] = (f[1] + f[3]) % mod;
            g[9] = (f[2] + f[4]) % mod;
            f = g;
        }
        return accumulate(f.begin(), f.end(), 0LL) % mod;
    }
};
}

// 解法 2 · 矩阵快速幂加速递推
// 方法一为线性于 $n$ 的递推。该转移是常系数线性，可写成 $10× 10$ 矩阵，用快速幂在 $O(log n)$ 次矩阵乘内得到 $T(n)$。 我们假设 $T(n)$ 表示一个 $1 × 10$ 的矩阵 $\begin{bmatrix} F_0 & F_1 & F_2 … F_9 \end{bmatrix}$，其中 $F_i$ 表示第 $i$ 个电话号码的数量。我们希望根据 $T(n - 1)$ 推出 $T(n)$。
// 我们定义初始矩阵 res = \begin{bmatrix} 1 & 1 & 1 … 1 \end{bmatrix}，与 n - 1 个 base 矩阵相乘，即可得到 T(n)。最后，我们将 T(n) 中所有元素相加，取模 10^9 + 7，即为答案。求 base^{n - 1}，可以通过矩阵快速幂的方式，时间复杂度为 O(log n)。 时间复杂度 O(log n)，空间复杂度 O(／\Sigma／^2)。其中 \Sigma 为数字集合，本题中 ／\Sigma／ = 10。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0935.Knight%20Dialer/README.md
namespace method2 {
class Solution {
public:
    int knightDialer(int n) {
        const int mod = 1e9 + 7;
        vector<vector<int>> base = {
            {0, 0, 0, 0, 1, 0, 1, 0, 0, 0},
            {0, 0, 0, 0, 0, 0, 1, 0, 1, 0},
            {0, 0, 0, 0, 0, 0, 0, 1, 0, 1},
            {0, 0, 0, 0, 1, 0, 0, 0, 1, 0},
            {1, 0, 0, 1, 0, 0, 0, 0, 0, 1},
            {0, 0, 0, 0, 0, 0, 0, 0, 0, 0},
            {1, 1, 0, 0, 0, 0, 0, 1, 0, 0},
            {0, 0, 1, 0, 0, 0, 1, 0, 0, 0},
            {0, 1, 0, 1, 0, 0, 0, 0, 0, 0},
            {0, 0, 1, 0, 1, 0, 0, 0, 0, 0}};
        vector<vector<int>> res = pow(base, n - 1, mod);
        return accumulate(res[0].begin(), res[0].end(), 0LL) % mod;
    }

private:
    vector<vector<int>> mul(const vector<vector<int>>& a, const vector<vector<int>>& b, int mod) {
        int m = a.size(), n = b[0].size();
        vector<vector<int>> c(m, vector<int>(n, 0));
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                for (int k = 0; k < b.size(); ++k) {
                    c[i][j] = (c[i][j] + (1LL * a[i][k] * b[k][j]) % mod) % mod;
                }
            }
        }
        return c;
    }

    vector<vector<int>> pow(vector<vector<int>>& a, int n, int mod) {
        int size = a.size();
        vector<vector<int>> res(1, vector<int>(size, 1));
        // 边界自测  令 n 恰好等于 0，不会进入循环体。若改变比较符号，最小反例是什么？
        while (n > 0) {
            if (n % 2 == 1) {
                res = mul(res, a, mod);
            }
            a = mul(a, a, mod);
            n /= 2;
        }
        return res;
    }
};
}


using Solution = method1::Solution;

// LeetCode 3129 · 找出所有稳定的二进制数组 I / Find All Possible Stable Binary Arrays I · Medium
// 配套笔记  ../LT_3129_动态规划_找出所有稳定的二进制数组_I.md
// 手算样例 1（参数列表 → 参考结果）  [1,1,2] → 2
// 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
// 11_动态规划 / 01_线性递推 · 全局 #1076
// https://leetcode.cn/problems/find-all-possible-stable-binary-arrays-i/
// 记忆化搜索、动态规划
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3129.Find%20All%20Possible%20Stable%20Binary%20Arrays%20I/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 记忆化搜索
// 以 dfs(i - 1, j, 0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 稳定数组要求任意连续相同段长度不超过 $limit$。在 $zero$ 个 $0$ 与 $one$ 个 $1$ 上直接回溯，方案数随组合爆炸。 填完后的合法性只依赖剩余 $0$、 $1$ 个数以及下一位准备填的数字。连续超限等价于「连续填了 $limit+1$ 个相同位且再往前是另一种位」。 定义 $dfs(i,j,k)$ 为剩余 $i$ 个 $0$、 $j$ 个 $1$ 且下一位填 $k$ 的方案。转移为续填同色或改色，并减去超限的那一支。记忆化后状态量为 $O(zero one)$。
// 时间复杂度 O(zero one)，空间复杂度 O(zero one)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3129.Find%20All%20Possible%20Stable%20Binary%20Arrays%20I/README.md
namespace method1 {
class Solution {
public:
    int numberOfStableArrays(int zero, int one, int limit) {
        const int mod = 1e9 + 7;
        using ll = long long;
        vector<vector<array<ll, 2>>> f = vector<vector<array<ll, 2>>>(zero + 1, vector<array<ll, 2>>(one + 1, {-1, -1}));
        auto dfs = [&](this auto&& dfs, int i, int j, int k) -> ll {
            if (i < 0 || j < 0) {
                return 0;
            }
            if (i == 0) {
                return k == 1 && j <= limit;
            }
            if (j == 0) {
                return k == 0 && i <= limit;
            }
            ll& res = f[i][j][k];
            if (res != -1) {
                return res;
            }
            if (k == 0) {
                res = (dfs(i - 1, j, 0) + dfs(i - 1, j, 1) - dfs(i - limit - 1, j, 1) + mod) % mod;
            } else {
                res = (dfs(i, j - 1, 0) + dfs(i, j - 1, 1) - dfs(i, j - limit - 1, 0) + mod) % mod;
            }
            return res;
        };
        return (dfs(zero, one, 0) + dfs(zero, one, 1)) % mod;
    }
};
}

// 解法 2 · 动态规划
// 方法一的状态转移没有后效，递归与缓存的常系数在 $zero,one$ 接近上界时偏大。 同一递推可按剩余个数从小到大填表： $f[i][j][k]$ 表示用掉 $i$ 个 $0$、 $j$ 个 $1$ 且最后一位为 $k$。 边界为只填一种数字且长度不超过 $limit$ 的串。迭代加上模运算后直接读取 $f[zero][one][0]+f[zero][one][1]$。
// 时间复杂度 O(zero one)，空间复杂度 O(zero one)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3129.Find%20All%20Possible%20Stable%20Binary%20Arrays%20I/README.md
namespace method2 {
class Solution {
public:
    int numberOfStableArrays(int zero, int one, int limit) {
        const int mod = 1e9 + 7;
        using ll = long long;
        ll f[zero + 1][one + 1][2];
        memset(f, 0, sizeof(f));
        for (int i = 1; i <= min(zero, limit); ++i) {
            f[i][0][0] = 1;
        }
        for (int j = 1; j <= min(one, limit); ++j) {
            f[0][j][1] = 1;
        }
        for (int i = 1; i <= zero; ++i) {
            for (int j = 1; j <= one; ++j) {
                ll x = i - limit - 1 < 0 ? 0 : f[i - limit - 1][j][1];
                ll y = j - limit - 1 < 0 ? 0 : f[i][j - limit - 1][0];
                f[i][j][0] = (f[i - 1][j][0] + f[i - 1][j][1] - x + mod) % mod;
                f[i][j][1] = (f[i][j - 1][0] + f[i][j - 1][1] - y + mod) % mod;
            }
        }
        return (f[zero][one][0] + f[zero][one][1]) % mod;
    }
};
}

using Solution = method1::Solution;

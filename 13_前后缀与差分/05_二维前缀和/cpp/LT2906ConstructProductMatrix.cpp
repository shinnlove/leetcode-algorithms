// LeetCode 2906 · 构造乘积矩阵 / Construct Product Matrix · Medium
// 配套笔记  ../LT_2906_前后缀与差分_构造乘积矩阵.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,2],[3,4]]] → [[24,12],[8,6]]
// 自测  分清左上角重复计算的那一块。用只含一个格子的矩形验证加减号和偏移量。
// 13_前后缀与差分 / 05_二维前缀和 · 全局 #1695
// https://leetcode.cn/problems/construct-product-matrix/
// 前后缀分解、前缀和
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2906.Construct%20Product%20Matrix/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2906.%20Construct%20Product%20Matrix
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 前后缀分解
// 每个位置要填「其余元素之积」并对 $12345$ 取模。模数并非质数，不能对 $grid[i][j]$ 求逆；若某格为 $12345$ 的倍数，直接相除也会失效。 $n · m ≤ 10^5$，按行展开后与「除自身以外的乘积」相同。 先自右下向左上累计后缀乘积 $suf$（不含自身）写入 $p$，再自左上向右下用前缀乘积 $pre$ 乘入。两次扫描后 $p[i][j]$ 即为两侧之积，全程在模意义下更新。
// 时间复杂度 O(nm)，空间复杂度 O(1)。其中 n 和 m 分别是矩阵的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2906.Construct%20Product%20Matrix/README.md
namespace method1 {
class Solution {
public:
    vector<vector<int>> constructProductMatrix(vector<vector<int>>& grid) {
        const int mod = 12345;
        int n = grid.size(), m = grid[0].size();
        vector<vector<int>> p(n, vector<int>(m));
        long long suf = 1;
        for (int i = n - 1; i >= 0; --i) {
            for (int j = m - 1; j >= 0; --j) {
                p[i][j] = suf;
                suf = suf * grid[i][j] % mod;
            }
        }
        long long pre = 1;
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < m; ++j) {
                p[i][j] = p[i][j] * pre % mod;
                pre = pre * grid[i][j] % mod;
            }
        }
        return p;
    }
};
}

// 解法 2 · 前缀和
// 时间 O(mn)，空间 O(mn)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2906.%20Construct%20Product%20Matrix
namespace method2 {
class Solution {
 public:
  vector<vector<int>> constructProductMatrix(vector<vector<int>>& grid) {
    constexpr int kMod = 12345;
    const int m = grid.size();
    const int n = grid[0].size();
    vector<vector<int>> ans(m, vector<int>(n));
    vector<int> prefix{1};
    int suffix = 1;

    for (const vector<int>& row : grid)
      for (const int num : row)
        prefix.push_back(static_cast<long>(prefix.back()) * num % kMod);

    for (int i = m - 1; i >= 0; --i)
      for (int j = n - 1; j >= 0; --j) {
        ans[i][j] = prefix[i * n + j] * suffix % kMod;
        suffix = static_cast<long>(suffix) * grid[i][j] % kMod;
      }

    return ans;
  }
};
}

using Solution = method1::Solution;

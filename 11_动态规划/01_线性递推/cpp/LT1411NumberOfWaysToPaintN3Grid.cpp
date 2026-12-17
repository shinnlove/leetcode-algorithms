// LeetCode 1411 · 给 N x 3 网格图涂色的方案数 / Number of Ways to Paint N × 3 Grid · Hard
// 配套笔记  ../LT_1411_动态规划_给_N_x_3_网格图涂色的方案数.md
// 手算样例 1（参数列表 → 参考结果）  [1] → 12
// 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
// 11_动态规划 / 01_线性递推 · 全局 #1270
// https://leetcode.cn/problems/number-of-ways-to-paint-n-3-grid/
// 递推、状态压缩 + 动态规划、记忆化搜索（轮廓线 DP）
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1411.Number%20of%20Ways%20to%20Paint%20N%20%C3%97%203%20Grid/README.md
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/184/d/1411.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 递推
// 每格 $3$ 色且相邻不同色， $n≤ 5000$，直接给整张网格染色是 $3^{3n}$ 量级。一行仅三格，合法染色可按对称性分成两类： $010$ 型（两色）与 $012$ 型（三色）。 统计两类各自能转移到下一行的方案数，得到 $g_0=3f_0+2f_1$、 $g_1=2f_0+2f_1$。第一行两类各 $6$ 种，递推 $n-1$ 步后求和即可。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是网格的行数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1411.Number%20of%20Ways%20to%20Paint%20N%20%C3%97%203%20Grid/README.md
namespace method1 {
using ll = long long;

class Solution {
public:
    int numOfWays(int n) {
        int mod = 1e9 + 7;
        ll f0 = 6, f1 = 6;
        while (--n) {
            ll g0 = (f0 * 3 + f1 * 2) % mod;
            ll g1 = (f0 * 2 + f1 * 2) % mod;
            f0 = g0;
            f1 = g1;
        }
        return (int) (f0 + f1) % mod;
    }
};
}

// 解法 2 · 状态压缩 + 动态规划
// 推演 f[i] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
// 方法一依赖人工分类转移系数。列数固定为 $3$，一行至多 $3^3=27$ 种涂色，可把合法行状态显式枚举，再预处理行间是否相邻合法。 $f[i][j]$ 表示第 $i$ 行状态为 $j$ 的方案数，由上一行所有相容状态累加。滚动数组后空间只保留一层，实现不必推导封闭系数。
// 时间复杂度 O((m + n) 3^{2m})，空间复杂度 O(3^m)。其中 n 和 m 分别是网格的行数和列数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1411.Number%20of%20Ways%20to%20Paint%20N%20%C3%97%203%20Grid/README.md
namespace method2 {
class Solution {
public:
    int numOfWays(int n) {
        int m = 27;

        auto f1 = [&](int x) {
            int last = -1;
            for (int i = 0; i < 3; ++i) {
                if (x % 3 == last) {
                    return false;
                }
                last = x % 3;
                x /= 3;
            }
            return true;
        };
        auto f2 = [&](int x, int y) {
            for (int i = 0; i < 3; ++i) {
                if (x % 3 == y % 3) {
                    return false;
                }
                x /= 3;
                y /= 3;
            }
            return true;
        };

        const int mod = 1e9 + 7;
        unordered_set<int> valid;
        // 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        vector<int> f(m);
        for (int i = 0; i < m; ++i) {
            if (f1(i)) {
                valid.insert(i);
                f[i] = 1;
            }
        }
        unordered_map<int, vector<int>> d;
        for (int i : valid) {
            for (int j : valid) {
                if (f2(i, j)) {
                    d[i].push_back(j);
                }
            }
        }
        for (int k = 1; k < n; ++k) {
            vector<int> g(m);
            for (int i : valid) {
                for (int j : d[i]) {
                    g[j] = (g[j] + f[i]) % mod;
                }
            }
            f = move(g);
        }
        int ans = 0;
        for (int x : f) {
            ans = (ans + x) % mod;
        }
        return ans;
    }
};
}

// 解法 3 · 记忆化搜索（轮廓线 DP）
// 以 dfs(i - 1, 0, cur_row, 0) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 考虑暴力搜索，枚举每个格子涂哪种颜色。 从下往上涂色（这样可以在多组测试数据间复用记忆化的结果），我们需要知道： - 当前在给哪个格子涂色？用 $(i,j)$ 表示，即 $i$ 行 $j$ 列。 - $i+1$ 行具体怎么涂色？用 $preRow$ 表示。$(i,j)$ 的颜色不能等于 $(i+1,j)$ 的颜色。 - $i$ 行具体怎么涂色？用 $curRow$ 表示。$(i,j)$ 的颜色不能等于 $(i,j-1)$ 的颜色。 三种颜色分别用 $0,1,2$ 表示，存储一个格子的颜色信息需要 $2$ 个比特位，一行的颜色就需要 $2· 3 = 6$ 个比特位。 注意取模。为什么可以在中途取模？原理见 模运算的世界：当加减乘除遇上取模。
// 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/184/d/1411.md
namespace method3 {
constexpr int MOD = 1'000'000'007;

// 全局 memo，记忆化的内容可以在不同测试数据间共享
unordered_map<int, int> memo;

// (i, j)：当前位置 
// pre_row：上一行（i+1 行）的颜色
// cur_row：当前这一行已填入的颜色
int dfs(int i, int j, int pre_row, int cur_row) {
    if (i == 0) { // 所有格子都已涂色
        return 1; // 找到一个合法方案
    }

    if (j == 3) { // i 行已涂色
        // 开始对 i-1 行涂色，cur_row 变成 pre_row
        return dfs(i - 1, 0, cur_row, 0);
    }

    // 参数压缩到一个 int 中
    int key = (i << 14) | (j << 12) | (pre_row << 6) | cur_row;
    if (memo.contains(key)) { // 之前计算过
        // 需要交出的状态是 memo[key]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return memo[key];
    }

    int res = 0;
    for (int color = 0; color < 3; color++) { // 枚举 (i, j) 的颜色 color
        if (pre_row > 0 && color == (pre_row >> (j * 2) & 3) || // 不能和下面相邻格子 (i+1, j) 颜色相同
            j > 0 && color == (cur_row >> ((j - 1) * 2) & 3)) { // 不能和左侧相邻格子 (i, j-1) 颜色相同
            continue;
        }
        res = (res + dfs(i, j + 1, pre_row, cur_row | (color << (j * 2)))) % MOD;
    }

    memo[key] = res; // 记忆化
    return res;
}

class Solution {
public:
	int numOfWays(int n) {
		return dfs(n, 0, 0, 0);
	}
};
}

using Solution = method1::Solution;

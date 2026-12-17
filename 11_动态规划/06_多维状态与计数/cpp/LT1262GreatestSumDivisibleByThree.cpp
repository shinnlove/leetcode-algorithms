// LeetCode 1262 · 可被三整除的最大和 / Greatest Sum Divisible by Three · Medium
// 配套笔记  ../LT_1262_动态规划_可被三整除的最大和.md
// 手算样例 1（参数列表 → 参考结果）  [[3,6,5,1,8]] → 18
// 自测  若把两个状态的某一维合并，后续可选的转移是否仍一致？据此判断这一维能否省去。
// 11_动态规划 / 06_多维状态与计数 · 全局 #825
// https://leetcode.cn/problems/greatest-sum-divisible-by-three/
// 动态规划、动态规划（滚动数组）
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1262.Greatest%20Sum%20Divisible%20by%20Three/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// 要最大子序列和能被 $3$ 整除。 $n ≤ 4× 10^4$，不能枚举子集。和模 $3$ 只有三种余数，选或不选当前数只在这三种状态间转移。 $f[i][j]$ 为前 $i$ 个数中模 $3$ 余 $j$ 的最大和。不选则继承，选则从余数 $j-x$ 加上 $x$。答案为 $f[n][0]$。余数把目标约束压成常数个状态。 我们定义 $f[i][j]$ 表示前 $i$ 个数中选取若干个数，使得这若干个数的和模 $3$ 余 $j$ 的最大值。初始时 $f[0][0]=0$，其余为 $-\infty$。 对于 $f[i][j]$，我们可以考虑第 $i$ 个数 $x$ 的状态： - 如果我们不选 $x$，那么 $f[i][j]=f[i-1][j]$； - 如果我们选 $x$，那么 $f[i][j]=f[i-1][(j-x \bmod 3 + 3)\bmod 3]+x$。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1262.Greatest%20Sum%20Divisible%20by%20Three/README.md
namespace method1 {
class Solution {
public:
    int maxSumDivThree(vector<int>& nums) {
        int n = nums.size();
        const int inf = 1 << 30;
        // 1. 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        int f[n + 1][3];
        f[0][0] = 0;
        f[0][1] = f[0][2] = -inf;
        for (int i = 1; i <= n; ++i) {
            int x = nums[i - 1];
            for (int j = 0; j < 3; ++j) {
                // 2. 写入 f[i][j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                f[i][j] = max(f[i - 1][j], f[i - 1][(j - x % 3 + 3) % 3] + x);
            }
        }
        // 3. 需要交出的状态是 f[n][0]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[n][0];
    }
};
}

// 解法 2 · 动态规划（滚动数组）
// 方法一用 $O(n)$ 行。第 $i$ 行只读上一行三个值，滚动长度为 $3$ 的数组即可，空间降为常数，转移不变。
// f[i][j] 只与上一行三个余数状态有关，用长度为 3 的数组滚动即可，空间复杂度 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1262.Greatest%20Sum%20Divisible%20by%20Three/README.md
namespace method2 {
class Solution {
public:
    int maxSumDivThree(vector<int>& nums) {
        const int inf = 1 << 30;
        vector<int> f = {0, -inf, -inf};
        for (int& x : nums) {
            vector<int> g = f;
            for (int j = 0; j < 3; ++j) {
                g[j] = max(f[j], f[(j - x % 3 + 3) % 3] + x);
            }
            f = move(g);
        }
        // 需要交出的状态是 f[0]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[0];
    }
};
}

using Solution = method1::Solution;

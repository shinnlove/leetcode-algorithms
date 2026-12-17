// LeetCode 650 · 两个键的键盘 / 2 Keys Keyboard · Medium
// 配套笔记  ../LT_0650_动态规划_两个键的键盘.md
// 手算样例 1（参数列表 → 参考结果）  [3] → 3
// 自测  若把两个状态的某一维合并，后续可选的转移是否仍一致？据此判断这一维能否省去。
// 11_动态规划 / 06_多维状态与计数 · 全局 #636
// https://leetcode.cn/problems/2-keys-keyboard/
// 记忆化搜索、动态规划
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0650.2%20Keys%20Keyboard/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 记忆化搜索
// 推演 f[n] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
// 从 1 个 `A` 出发，只靠复制与粘贴得到 $n$ 个。操作序列对应把当前长度倍增或累加，搜索树很宽。 若最后一次是把长度为 $n/j$ 的文本粘贴到共 $j$ 份，则 $dfs(n)=min(dfs(n/j)+j)$。对因子记忆化， $n=1$ 为 $0$。 定义 $dfs(i)$ 为输出 $i$ 个字符的最少操作次数。初始化 `dfs(1)=0`。 当 $i\gt 1$ 时，有： $$ dfs(i)=min _{j \mid i} (dfs(\frac{i}{j})+j, i), 2≤ j\lt i $$
// 时间复杂度 O(n √{n})。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0650.2%20Keys%20Keyboard/README.md
namespace method1 {
class Solution {
public:
    vector<int> f;

    int minSteps(int n) {
        f.assign(n + 1, -1);
        return dfs(n);
    }

    int dfs(int n) {
        if (n == 1) return 0;
        if (f[n] != -1) return f[n];
        int ans = n;
        for (int i = 2; i * i <= n; ++i) {
            if (n % i == 0) {
                // ans 是滚动维护的历史最小值。新候选 dfs(n / i) + i 不能改进时保留原值。
                ans = min(ans, dfs(n / i) + i);
            }
        }
        f[n] = ans;
        return ans;
    }
};
}

// 解法 2 · 动态规划
// 记忆化是自顶向下。改成 $dp[i]$ 自底向上枚举因子，转移相同，避免递归。 记忆化搜索也可以改成动态规划。 $$ dp[i]=min _{j \mid i} (dp[\frac{i}{j}]+j, i), 2≤ j\lt i $$
// 时间复杂度 O(n √{n})。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0650.2%20Keys%20Keyboard/README.md
namespace method2 {
class Solution {
public:
    int minSteps(int n) {
        // 1. 分开记录 dp 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        vector<int> dp(n + 1);
        iota(dp.begin(), dp.end(), 0);
        dp[1] = 0;
        for (int i = 2; i < n + 1; ++i) {
            for (int j = 2; j * j <= i; ++j) {
                if (i % j == 0) {
                    // 2. 写入 dp[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
                    dp[i] = min(dp[i], dp[i / j] + j);
                }
            }
        }
        // 3. 需要交出的状态是 dp[n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return dp[n];
    }
};
}

// 解法 3 · 状态递推
// 时间 O(sqrt(n))，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/2-keys-keyboard.cpp
namespace method3 {
// Time:  O(sqrt(n))
// Space: O(1)

class Solution {
public:
    int minSteps(int n) {
        auto result = 0;
        // the answer is the sum of prime factors
        for (auto p = 2 ; p * p <= n; ++p) {
            while (n % p == 0) {
                result += p;
                n /= p;
            }
        }
        result += (n > 1) ? n : 0;
        return result;
    }
};
}

using Solution = method1::Solution;

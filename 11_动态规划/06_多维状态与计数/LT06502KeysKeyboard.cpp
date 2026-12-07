// LeetCode 650 · 两个键的键盘 / 2 Keys Keyboard · Medium
// 11_动态规划 / 06_多维状态与计数 · 全局 #636
// https://leetcode.cn/problems/2-keys-keyboard/
// 记忆化搜索、动态规划
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0650.2%20Keys%20Keyboard/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 记忆化搜索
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
        vector<int> dp(n + 1);
        iota(dp.begin(), dp.end(), 0);
        // 此处写入当前状态，依赖项要在本轮之前或本轮的正确方向上完成。
        dp[1] = 0;
        for (int i = 2; i < n + 1; ++i) {
            for (int j = 2; j * j <= i; ++j) {
                if (i % j == 0) {
                    dp[i] = min(dp[i], dp[i / j] + j);
                }
            }
        }
        return dp[n];
    }
};
}

// 解法 3 · 状态递推
// 完整实现位于本题的 C++ 文件。返回处 `return result` 给出了这一版最终取值的位置。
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

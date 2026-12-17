// LeetCode 403 · 青蛙过河 / Frog Jump · Hard
// 配套笔记  ../LT_0403_动态规划_青蛙过河.md
// 手算样例 1（参数列表 → 参考结果）  [[0,1,3,5,6,8,12,17]] → true
// 自测  若把两个状态的某一维合并，后续可选的转移是否仍一致？据此判断这一维能否省去。
// 11_动态规划 / 06_多维状态与计数 · 全局 #549
// https://leetcode.cn/problems/frog-jump/
// 哈希表 + 记忆化搜索、动态规划、Jump to
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0403.Frog%20Jump/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/403.%20Frog%20Jump
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表 + 记忆化搜索
// 推演 f[i][k] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
// 从每个石子尝试步长 $k-1,k,k+1$，同一「石子 + 上一步距」会被反复走到。 $n≤ 1100$，状态 $(i,k)$ 至多 $O(n^2)$ 个。 用哈希表把坐标映射到下标，记忆化 $dfs(i,k)$，只向确实存在的下一石子扩展。先建 $pos$，落点查询才是常数时间。 我们用哈希表 $pos$ 记录每个石子的下标，接下来设计一个函数 $dfs(i, k)$，表示青蛙从第 $i$ 个石子跳跃且上一次跳跃距离为 $k$，如果青蛙能够到达终点，那么函数返回 `true`，否则返回 `false`。 函数 $dfs(i, k)$ 的计算过程如下： 如果 $i$ 是最后一个石子的下标，那么青蛙已经到达终点，返回 `true`； 否则，我们需要枚举青蛙接下来的跳跃距离 $j$，其中 $j \in [k-1, k, k+1]$。
// 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 是石子的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0403.Frog%20Jump/README.md
namespace method1 {
class Solution {
public:
    bool canCross(vector<int>& stones) {
        int n = stones.size();
        vector<vector<int>> f(n, vector<int>(n, -1));
        unordered_map<int, int> pos;
        for (int i = 0; i < n; ++i) {
            pos[stones[i]] = i;
        }
        function<bool(int, int)> dfs = [&](int i, int k) -> bool {
            if (i == n - 1) {
                return true;
            }
            if (f[i][k] != -1) {
                // 需要交出的状态是 f[i][k]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[i][k];
            }
            for (int j = k - 1; j <= k + 1; ++j) {
                if (j > 0 && pos.count(stones[i] + j) && dfs(pos[stones[i] + j], j)) {
                    return f[i][k] = true;
                }
            }
            return f[i][k] = false;
        };
        return dfs(0, 0);
    }
};
}

// 解法 2 · 动态规划
// 推演 f[i][k] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
// 方法一的递归深度随路径增长。改为 $f[i][k]$ 表示能否以步长 $k$ 落到第 $i$ 块石子，由更早的 $j$ 转移， $k=stones[i]-stones[j]$。 若 $k-1>j$，更远的 $j$ 步长更大而中间石子更少，可以提前结束内层循环。自底向上填表，避免递归栈。 我们定义 $f[i][k]$ 表示青蛙能否达到「现在所处的石子编号」为 $i$，「上一次跳跃距离」为 $k$ 的状态。初始时 $f[0][0] = true$，其余均为 `false`。 考虑 $f[i]$，我们可以枚举上一块石子的编号 $j$，那么上一次跳跃的距离 $k=stones[i]-stones[j]$。如果 $k-1 \gt j$，那么青蛙无法从第 $j$ 块石子跳跃到第 $i$ 块石子，我们可以直接跳过这种情况。
// 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 是石子的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0403.Frog%20Jump/README.md
namespace method2 {
class Solution {
public:
    bool canCross(vector<int>& stones) {
        int n = stones.size();
        bool f[n][n];
        memset(f, false, sizeof(f));
        f[0][0] = true;
        for (int i = 1; i < n; ++i) {
            for (int j = i - 1; j >= 0; --j) {
                int k = stones[i] - stones[j];
                if (k - 1 > j) {
                    break;
                }
                f[i][k] = f[j][k - 1] || f[j][k] || f[j][k + 1];
                if (i == n - 1 && f[i][k]) {
                    return true;
                }
            }
        }
        return false;
    }
};
}

// 解法 3 · Jump to
// 推演 dp[i][k] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
// 时间 O(n^2)，空间 O(n^2)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/403.%20Frog%20Jump
namespace method3 {
class Solution {
 public:
  bool canCross(vector<int>& stones) {
    const int n = stones.size();
    // dp[i][j] := true if a frog can make a size j jump from stones[i]
    vector<vector<bool>> dp(n, vector<bool>(n + 1));
    dp[0][1] = true;

    for (int i = 1; i < n; ++i)
      for (int j = 0; j < i; ++j) {
        const int k = stones[i] - stones[j];
        if (k <= n && dp[j][k]) {
          dp[i][k - 1] = true;
          dp[i][k] = true;
          dp[i][k + 1] = true;
        }
      }

    return ranges::any_of(dp.back(), [](bool val) { return val; });
  }
};
}

using Solution = method1::Solution;

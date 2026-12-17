// LeetCode 1066 · 校园自行车分配 II / Campus Bikes II · Medium
// 配套笔记  ../LT_1066_动态规划_校园自行车分配_II.md
// 手算样例 1（参数列表 → 参考结果）  [[[0,0],[2,1]],[[1,2],[3,3]]] → 6
// 自测  为每一位写出对应对象。用只有一个置位的状态检验加入、移出或覆盖操作。
// 11_动态规划 / 12_状态压缩 · 全局 #1785
// https://leetcode.cn/problems/campus-bikes-ii/
// 状态压缩动态规划、记忆化、动态规划、位运算
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1066.Campus%20Bikes%20II/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1066.%20Campus%20Bikes%20II
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 状态压缩动态规划
// 工人与自行车至多 $10$ 个，全排列分配为 $m!\,P(m,n)$，偏大。已分配的自行车集合可用 $m$ 位掩码表示，状态数 $n· 2^m$ 可接受。 $f[i][j]$ 为前 $i$ 个工人使用集合 $j$ 的最小总距离。枚举 $j$ 中为 $1$ 的第 $k$ 辆车，从 $f[i-1][j\oplus 2^k]$ 加上这对曼哈顿距离转移。 答案为第 $n$ 行的最小值。
// 时间复杂度 O(nm 2^m)，空间复杂度 O(n 2^m)。其中 n 和 m 分别是工人和自行车的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1066.Campus%20Bikes%20II/README.md
namespace method1 {
class Solution {
public:
    int assignBikes(vector<vector<int>>& workers, vector<vector<int>>& bikes) {
        int n = workers.size(), m = bikes.size();
        // 1. 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        int f[n + 1][1 << m];
        memset(f, 0x3f, sizeof(f));
        f[0][0] = 0;
        for (int i = 1; i <= n; ++i) {
            for (int j = 0; j < 1 << m; ++j) {
                for (int k = 0; k < m; ++k) {
                    if (j >> k & 1) {
                        int d = abs(workers[i - 1][0] - bikes[k][0]) + abs(workers[i - 1][1] - bikes[k][1]);
                        // 2. 把下标变成只含一个置位的掩码。与操作可以检查该位，或操作可以加入该位。
                        f[i][j] = min(f[i][j], f[i - 1][j ^ (1 << k)] + d);
                    }
                }
            }
        }
        return *min_element(f[n], f[n] + (1 << m));
    }
};
}

// 解法 2 · 记忆化、动态规划、位运算
// 时间 O(m · 2^m)，空间 O(2^m)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1066.%20Campus%20Bikes%20II
namespace method2 {
class Solution {
 public:
  int assignBikes(vector<vector<int>>& workers, vector<vector<int>>& bikes) {
    vector<int> mem(1 << bikes.size(), INT_MAX);
    return assignBikes(workers, bikes, 0, 0, mem);
  }

 private:
  // Returns the minimum Manhattan distances to assign bikes to
  // workers[workerIndex..n), where `used` is the bitmask of the used bikes.
  int assignBikes(const vector<vector<int>>& workers,
                  const vector<vector<int>>& bikes, int workerIndex, int used,
                  vector<int>& mem) {
    if (workerIndex == workers.size())
      return 0;
    if (mem[used] != INT_MAX)
      // 需要交出的状态是 mem[used]。从这一格反推，检查最小输入时是否已经填入了正确初值。
      return mem[used];

    for (int bikeIndex = 0; bikeIndex < bikes.size(); ++bikeIndex)
      if ((used >> bikeIndex & 1) == 0)
        mem[used] =
            min(mem[used], dist(workers[workerIndex], bikes[bikeIndex]) +
                               assignBikes(workers, bikes, workerIndex + 1,
                                           used | 1 << bikeIndex, mem));

    return mem[used];
  }

  int dist(const vector<int>& p1, const vector<int>& p2) {
    return abs(p1[0] - p2[0]) + abs(p1[1] - p2[1]);
  }
};
}

// 解法 3 · 堆、动态规划、位运算
// 时间 O(w * b * 2^b)，空间 O(w * b * 2^b)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/campus-bikes-ii.cpp
namespace method3 {
// Time:  O(w * b * 2^b)
// Space: O(w * b * 2^b)

// if w = b, we can even apply Hungarian algorithm (see https://en.wikipedia.org/wiki/Hungarian_algorithm),
// it can be improved to O(w^3), see https://github.com/t3nsor/codebook/blob/master/bipartite-mincost.cpp
class Solution {
public:
    int assignBikes(vector<vector<int>>& workers, vector<vector<int>>& bikes) {
        vector<vector<double>> dp(2,
                                  vector<double>(1 << bikes.size(),
                                                 numeric_limits<double>::infinity()));
        dp[0][0] = 0;
        for (int i = 0; i < workers.size(); ++i) {
            dp[(i + 1) % 2] = vector<double>(1 << bikes.size(),
                                             numeric_limits<double>::infinity());
            for (int j = 0; j < bikes.size(); ++j) {
                for (int taken = 0; taken < (1 << bikes.size()); ++taken) {
                    // 把下标变成只含一个置位的掩码。与操作可以检查该位，或操作可以加入该位。
                    if (taken & (1 << j)) {
                        continue;
                    }
                    dp[(i + 1) % 2][taken | (1 << j)] =
                        min(dp[(i + 1) % 2][taken | (1 << j)],
                            dp[i % 2][taken] + manhattan(workers[i], bikes[j]));
                }
            }
        }
        return *min_element(dp[workers.size() % 2].cbegin(), dp[workers.size() % 2].cend());
    }

private:
    int manhattan(const vector<int>& p1, const vector<int>& p2) {
        return abs(p1[0] - p2[0]) + abs(p1[1] - p2[1]);
    }
};
}

using Solution = method1::Solution;

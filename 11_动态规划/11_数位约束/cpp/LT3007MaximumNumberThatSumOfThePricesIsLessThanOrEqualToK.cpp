// LeetCode 3007 · 价值和小于等于 K 的最大数字 / Maximum Number That Sum of the Prices Is Less Than or Equal to K · Medium
// 配套笔记  ../LT_3007_动态规划_价值和小于等于_K_的最大数字.md
// 手算样例 1（参数列表 → 参考结果）  [9,1] → 6
// 自测  前缀一旦严格小于上界，后续数位的选择范围会变宽。另行检查前导零是否算有效数位。
// 11_动态规划 / 11_数位约束 · 全局 #1689
// https://leetcode.cn/problems/maximum-number-that-sum-of-the-prices-is-less-than-or-equal-to-k/
// 二分查找 + 数位 DP、二分查找、位运算、试填法（逐位构造）
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3007.Maximum%20Number%20That%20Sum%20of%20the%20Prices%20Is%20Less%20Than%20or%20Equal%20to%20K/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3007.%20Maximum%20Number%20That%20Sum%20of%20the%20Prices%20Is%20Less%20Than%20or%20Equal%20to%20K
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/380/c/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 二分查找 + 数位 DP
// 以 dfs(pos, 0, true) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
// 价值随 $num$ 单调不减，而 $k$ 可达 $10^{15}$，不能逐个累加。 判定「 $1$ 到 $mid$ 的价值是否 $≤ k$」是一个典型的数位计数问题：每一位是否计分只取决于其下标是否为 $x$ 的倍数。 因此对 $num$ 二分，并用记忆化按二进制位统计：在受限/非受限下累计已经置位的有价位个数。
// 时间复杂度 O(log^2 k)，空间复杂度 O(log k)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3007.Maximum%20Number%20That%20Sum%20of%20the%20Prices%20Is%20Less%20Than%20or%20Equal%20to%20K/README.md
namespace method1 {
class Solution {
public:
    long long findMaximumNumber(long long k, int x) {
        using ll = long long;
        ll l = 1, r = 1e17;
        ll num = 0;
        ll f[65][65];
        auto dfs = [&](this auto&& dfs, int pos, int cnt, bool limit) -> ll {
            if (pos == 0) {
                return cnt;
            }
            if (!limit && f[pos][cnt] != -1) {
                // 需要交出的状态是 f[pos][cnt]。从这一格反推，检查最小输入时是否已经填入了正确初值。
                return f[pos][cnt];
            }
            int up = limit ? num >> (pos - 1) & 1 : 1;
            ll ans = 0;
            for (int i = 0; i <= up; ++i) {
                ans += dfs(pos - 1, cnt + (i == 1 && pos % x == 0), limit && i == up);
            }
            if (!limit) {
                f[pos][cnt] = ans;
            }
            return ans;
        };
        while (l < r) {
            ll mid = (l + r + 1) >> 1;
            num = mid;
            memset(f, -1, sizeof(f));
            int pos = 64 - __builtin_clzll(mid);
            if (dfs(pos, 0, true) <= k) {
                l = mid;
            } else {
                r = mid - 1;
            }
        }
        return l;
    }
};
}

// 解法 2 · 二分查找、位运算
// 时间 O(log 10^5)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3007.%20Maximum%20Number%20That%20Sum%20of%20the%20Prices%20Is%20Less%20Than%20or%20Equal%20to%20K
namespace method2 {
class Solution {
 public:
  long long findMaximumNumber(long long k, int x) {
    long l = 1;
    long r = 1e15;

    while (l < r) {
      const long m = (l + r + 1) / 2;
      if (getSumPrices(m, x) <= k)
        l = m;
      else
        r = m - 1;
    }

    return l;
  }

 private:
  // Returns the sum of prices of all numbers from 1 to `num`.
  long getSumPrices(long num, int x) {
    long sumPrices = 0;
    // Increment `num` to account the 0-th row in the count of groups.
    ++num;
    for (int i = std::bit_width(static_cast<unsigned long>(num)); i > 0; --i)
      // If the current column is valid, count the number of 1s in this column.
      if (i % x == 0) {
        // 把下标变成只含一个置位的掩码。与操作可以检查该位，或操作可以加入该位。
        const long groupSize = 1L << i;
        const long halfGroupSize = 1L << i - 1;
        sumPrices += num / groupSize * halfGroupSize;
        sumPrices += max(0L, (num % groupSize) - halfGroupSize);
      }
    return sumPrices;
  }
};
}

// 解法 3 · 试填法（逐位构造）
// - 时间复杂度：$O≤ft(\dfrac{log^2 k}{x}\right)$。$num$ 的二进制长度为 $m=O(x + log k)$，我们统计了其中的 $O(m/x)$ 个比特位，所以每次二分需要 $O≤ft(\dfrac{log k}{x}\right)$ 的时间。再算上 $O(x + log k)$ 的二分次数，总的时间复杂度为 $O≤ft(\dfrac{log^2 k}{x}\right)$。 - 空间复杂度：$O(1)$。 为方便计算，计算小于 $num$ 的价值和，最后返回的时候把 $num$ 减一，表示小于等于 $num$。 从高到低构建 $num$ 的每个比特位。设当前枚举到 $num$ 的从低到高的第 $i$ 个比特位（$i$ 从 $0$ 开始），设 $i$ 左边有 $pre_1$ 个编号是 $x$ 的倍数且填了 $1$ 的比特位。
// 时间复杂度：O(x+log k)。 空间复杂度：O(1)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/380/c/README.md
namespace method3 {
class Solution {
public:
    long long findMaximumNumber(long long k, int x) {
        long long num = 0, pre1 = 0;
        for (long long i = __lg((k + 1) << x); i >= 0; i--) {
            long long cnt = (pre1 << i) + (i / x << i >> 1);
            // 边界自测  令 cnt 恰好等于 k，仍会进入这一分支。若改变比较符号，最小反例是什么？
            if (cnt <= k) {
                k -= cnt;
                num |= 1LL << i;
                pre1 += (i + 1) % x == 0;
            }
        }
        return num - 1;
    }
};
}

using Solution = method1::Solution;

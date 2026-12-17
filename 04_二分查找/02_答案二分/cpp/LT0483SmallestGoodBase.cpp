// LeetCode 483 · 最小好进制 / Smallest Good Base · Hard
// 配套笔记  ../LT_0483_二分查找_最小好进制.md
// 手算样例 1（参数列表 → 参考结果）  ["13"] → "3"
// 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
// 04_二分查找 / 02_答案二分 · 全局 #1634
// https://leetcode.cn/problems/smallest-good-base/
// 二分查找、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0483.Smallest%20Good%20Base/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/483.%20Smallest%20Good%20Base
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 二分查找
// 找最小进制 $k≥ 2$，使 $n$ 在该进制下全是 $1$。 $k=n-1$ 一定可行（ $11_k$），但 $n$ 达 $10^{18}$，不能从 $2$ 扫到 $n$。 位数 $m+1$ 满足 $m<60$。从大 $m$ 往小枚举，对 $k$ 二分使 $1+k+…+k^m$ 等于 $n$。更大的 $m$ 对应更小的 $k$，因此从 $63$ 向下能先碰到最小进制。 等比和关于 $k$ 单调，二分有意义。找不到则退回 $n-1$。
// 时间复杂度 O(log^2 n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0483.Smallest%20Good%20Base/README.md
namespace method1 {
class Solution {
public:
    string smallestGoodBase(string n) {
        long long num = stoll(n);
        for (int len = 63; len >= 2; --len) {
            long long radix = getRadix(len, num);
            if (radix != -1) {
                return to_string(radix);
            }
        }
        return to_string(num - 1);
    }

    long long getRadix(int len, long long num) {
        long long l = 2, r = num - 1;
        while (l < r) {
            // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            long long mid = (l + r) >> 1;
            if (calc(mid, len) >= num) {
                // 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                r = mid;
            } else {
                // 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                l = mid + 1;
            }
        }
        return calc(r, len) == num ? r : -1;
    }

    long long calc(long long radix, int len) {
        long long p = 1, sum = 0;
        for (int i = 0; i < len; ++i) {
            if (LLONG_MAX - sum < p) {
                return LLONG_MAX;
            }
            sum += p;
            if (LLONG_MAX / p < radix) {
                p = LLONG_MAX;
            } else {
                p *= radix;
            }
        }
        return sum;
    }
};
}

// 解法 2 · 逐项维护状态
// 时间 O(log^2n)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/483.%20Smallest%20Good%20Base
namespace method2 {
class Solution {
 public:
  string smallestGoodBase(string n) {
    const long num = stol(n);

    for (int m = log2(num); m >= 2; --m) {
      const int k = pow(num, 1.0 / m);
      long sum = 1;
      long prod = 1;
      for (int i = 0; i < m; ++i) {
        prod *= k;
        // 本轮对 sum 的贡献是 prod。手推时保留累加前后的两个值，检查是否多算了一次。
        sum += prod;
      }
      if (sum == num)
        return to_string(k);
    }

    return to_string(num - 1);
  }
};
}

using Solution = method1::Solution;

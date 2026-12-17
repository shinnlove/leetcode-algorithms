// LeetCode 3495 · 使数组元素都变为零的最少操作次数 / Minimum Operations to Make Array Elements Zero · Hard
// 配套笔记  ../LT_3495_前后缀与差分_使数组元素都变为零的最少操作次数.md
// 手算样例 1（参数列表 → 参考结果）  [[[1,2],[2,4]]] → 3
// 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
// 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1891
// https://leetcode.cn/problems/minimum-operations-to-make-array-elements-zero/
// 前缀和
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3495.Minimum%20Operations%20to%20Make%20Array%20Elements%20Zero/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 前缀和
// 一次操作把范围内两个正数除以 $4$ 向下取整。 $l,r$ 达 $10^9$，询问 $10^5$，不能对区间逐个模拟。 单个 $x$ 变成 $0$ 的次数是满足 $4^p>x$ 的最小 $p$，按 $[4^{i-1},4^i)$ 分段。一次操作处理两个数，故区间总次数约为次数和的一半，但最慢的那个数仍可能单独卡住。 $f(x)$ 为 $[1,x]$ 的次数前缀和。对 $[l,r]$ 取 $max(⌈ s/2⌉,mx)$，其中 $s=f(r)-f(l-1)$， $mx$ 为 $r$ 自己的次数。
// 时间复杂度 O(q log M)，空间复杂度 O(1)。其中 q 是查询次数，而 M 是查询范围的最大值。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3495.Minimum%20Operations%20to%20Make%20Array%20Elements%20Zero/README.md
namespace method1 {
class Solution {
public:
    long long minOperations(vector<vector<int>>& queries) {
        auto f = [&](long long x) {
            long long res = 0;
            long long p = 1;
            int i = 1;
            // 边界自测  令 p 恰好等于 x，仍会进入循环体。若改变比较符号，最小反例是什么？
            while (p <= x) {
                long long cnt = min(p * 4 - 1, x) - p + 1;
                res += cnt * i;
                i++;
                p *= 4;
            }
            return res;
        };

        long long ans = 0;
        for (auto& q : queries) {
            int l = q[0], r = q[1];
            long long s = f(r) - f(l - 1);
            long long mx = f(r) - f(r - 1);
            ans += max((s + 1) / 2, mx);
        }
        return ans;
    }
};
}

// 解法 2 · 递归调用实现
// 时间 O(q)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3495.%20Minimum%20Operations%20to%20Make%20Array%20Elements%20Zero
namespace method2 {
class Solution {
 public:
  long long minOperations(vector<vector<int>>& queries) {
    long ans = 0;
    for (const vector<int>& query : queries) {
      const int l = query[0];
      const int r = query[1];
      ans += (getOperations(r) - getOperations(l - 1) + 1) / 2;
    }
    return ans;
  }

 private:
  // Returns the number of operations required for [1, n].
  long getOperations(int n) {
    long res = 0;
    int ops = 0;
    for (int powerOfFour = 1; powerOfFour <= n; powerOfFour *= 4) {
      const int l = powerOfFour;
      const int r = min(n, powerOfFour * 4 - 1);
      res += static_cast<long>(r - l + 1) * ++ops;
    }
    return res;
  }
};
}

using Solution = method1::Solution;

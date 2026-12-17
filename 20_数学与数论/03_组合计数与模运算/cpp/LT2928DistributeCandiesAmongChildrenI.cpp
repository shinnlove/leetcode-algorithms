// LeetCode 2928 · 给小朋友们分糖果 I / Distribute Candies Among Children I · Easy
// 配套笔记  ../LT_2928_数学与数论_给小朋友们分糖果_I.md
// 手算样例 1（参数列表 → 参考结果）  [5,2] → 3
// 自测  若计算中含有除法，先确认是否可以整除。对分子取模后直接做整数除法可能改变结果。
// 20_数学与数论 / 03_组合计数与模运算 · 全局 #1965
// https://leetcode.cn/problems/distribute-candies-among-children-i/
// 组合数学 + 容斥原理
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2928.Distribute%20Candies%20Among%20Children%20I/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 组合数学 + 容斥原理
// 与 III 相同的三点分配，仅 $n,limit ≤ 50$。三重枚举可行，但隔板加容斥仍是闭式： $C_{n+2}^{2}$ 减去三个「某人超过 $limit$」的情形，再加回两人同时越界。 $n>3· limit$ 时无解。约束很小，公式与较大数据版本共用，避免两套逻辑。
// 时间复杂度 O(1)，空间复杂度 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2928.Distribute%20Candies%20Among%20Children%20I/README.md
namespace method1 {
class Solution {
public:
    int distributeCandies(int n, int limit) {
        auto comb2 = [](int n) {
            return 1LL * n * (n - 1) / 2;
        };
        if (n > 3 * limit) {
            return 0;
        }
        long long ans = comb2(n + 2);
        // 边界自测  令 n 恰好等于 limit，不会进入这一分支。若改变比较符号，最小反例是什么？
        if (n > limit) {
            ans -= 3 * comb2(n - limit + 1);
        }
        if (n - 2 >= 2 * limit) {
            ans += 3 * comb2(n - 2 * limit);
        }
        return ans;
    }
};
}

// 解法 2 · 递归调用实现
// 时间 O(1)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2928.%20Distribute%20Candies%20Among%20Children%20I
namespace method2 {
class Solution {
 public:
  // Same as 2927. Distribute Candies Among Children III
  int distributeCandies(int n, int limit) {
    const int limitPlusOne = limit + 1;
    const int oneChildExceedsLimit = ways(n - limitPlusOne);
    const int twoChildrenExceedLimit = ways(n - 2 * limitPlusOne);
    const int threeChildrenExceedLimit = ways(n - 3 * limitPlusOne);
    // Principle of Inclusion-Exclusion (PIE)
    return ways(n) - 3 * oneChildExceedsLimit + 3 * twoChildrenExceedLimit -
           threeChildrenExceedLimit;
  }

 private:
  // Returns the number of ways to distribute n candies to 3 children.
  int ways(int n) {
    // 边界自测  令 n 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
    if (n < 0)
      return 0;
    // Stars and bars method:
    // e.g. '**|**|*' means to distribute 5 candies to 3 children, where
    // stars (*) := candies and bars (|) := dividers between children.
    return nCk(n + 2, 2);
  }

  int nCk(int n, int k) {
    int res = 1;
    for (int i = 1; i <= k; ++i)
      res = res * (n - i + 1) / i;
    return res;
  }
};
}

using Solution = method1::Solution;

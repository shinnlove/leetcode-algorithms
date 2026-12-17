// LeetCode 3312 · 查询排序后的最大公约数 / Sorted GCD Pair Queries · Hard
// 配套笔记  ../LT_3312_二分查找_查询排序后的最大公约数.md
// 手算样例 1（参数列表 → 参考结果）  [[2,3,4],[0,2,2]] → [1,2,2]
// 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
// 04_二分查找 / 02_答案二分 · 全局 #1190
// https://leetcode.cn/problems/sorted-gcd-pair-queries/
// 预处理 + 前缀和 + 二分查找
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3312.Sorted%20GCD%20Pair%20Queries/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 预处理 + 前缀和 + 二分查找
// 询问的是所有无序对 GCD 升序后的第 $q$ 项。 $n ≤ 10^5$，不能枚举数对。 对数论计数可先算「GCD 为 $i$ 的倍数」再容斥：倍数个数为 $v$ 时先加 $v(v-1)/2$，再从大到小减去 $cntG[2i],cntG[3i],\ldots$，得到恰为 $i$ 的对数。 对 $cntG$ 做前缀和后，每个询问二分第一个超过 $q$ 的位置即为答案。
// 时间复杂度 O(n + (M + q) log M)，空间复杂度 O(M)。其中 n 和 M 分别是数组 nums 的长度和最大值，而 q 是查询的数量。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3312.Sorted%20GCD%20Pair%20Queries/README.md
namespace method1 {
class Solution {
public:
    vector<int> gcdValues(vector<int>& nums, vector<long long>& queries) {
        int mx = ranges::max(nums);
        vector<int> cnt(mx + 1);
        vector<long long> cntG(mx + 1);
        for (int x : nums) {
            ++cnt[x];
        }
        for (int i = mx; i; --i) {
            long long v = 0;
            for (int j = i; j <= mx; j += i) {
                v += cnt[j];
                cntG[i] -= cntG[j];
            }
            cntG[i] += 1LL * v * (v - 1) / 2;
        }
        for (int i = 2; i <= mx; ++i) {
            cntG[i] += cntG[i - 1];
        }
        vector<int> ans;
        for (auto&& q : queries) {
            // 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
            ans.push_back(upper_bound(cntG.begin(), cntG.end(), q) - cntG.begin());
        }
        return ans;
    }
};
}

// 解法 2 · 二分查找、前缀和
// 时间 O(n · √{max(nums)})，空间 O(max(nums))
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3312.%20Sorted%20GCD%20Pair%20Queries
namespace method2 {
class Solution {
 public:
  vector<int> gcdValues(vector<int>& nums, vector<long long>& queries) {
    const int maxNum = ranges::max(nums);
    vector<int> ans;
    // countDivisor[d] := the number of `nums` having `num % d == 0`
    vector<int> countDivisor(maxNum + 1);
    // countGcdPair[g] := the number of pairs having gcd == g
    vector<long> countGcdPair(maxNum + 1);
    // prefixCountGcdPair[g] := the number of pairs having gcd <= g
    vector<long> prefixCountGcdPair{0};

    for (const int num : nums)
      for (int i = 1; i * i <= num; ++i)
        if (num % i == 0) {
          ++countDivisor[i];
          if (i != num / i)
            ++countDivisor[num / i];
        }

    for (int gcd = maxNum; gcd >= 1; --gcd) {
      // There are C(countDivisor[gcd], 2) pairs that have a common divisor
      // that's a multiple of `gcd` (including the one that equals to `gcd`).
      // So, substract the multiples of `gcd` to have the number of pairs with a
      // gcd that's exactly `gcd`.
      countGcdPair[gcd] =
          countDivisor[gcd] * static_cast<long>(countDivisor[gcd] - 1) / 2;
      for (int largerGcd = 2 * gcd; largerGcd <= maxNum; largerGcd += gcd)
        countGcdPair[gcd] -= countGcdPair[largerGcd];
    }

    for (int gcd = 1; gcd <= maxNum; ++gcd)
      prefixCountGcdPair.push_back(prefixCountGcdPair.back() +
                                   countGcdPair[gcd]);

    for (const long query : queries)
      ans.push_back(getNthGcdPair(query, prefixCountGcdPair));

    return ans;
  }

 private:
  // Returns the `query`-th gcd pair.
  int getNthGcdPair(long query, const vector<long>& prefixCountGcdPair) {
    int l = 1;
    // 1. r 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
    int r = prefixCountGcdPair.size() - 1;
    while (l < r) {
      const int m = (l + r) / 2;
      if (prefixCountGcdPair[m] < query + 1)
        // 2. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
        l = m + 1;
      else
        r = m;
    }
    return l;
  }
};
}

// 解法 3 · 数论, 频数表, 前缀和, 二分查找
// 时间 O(rlogr + qlogr), r = max(nums)，空间 O(r)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/sorted-gcd-pair-queries.cpp
namespace method3 {
// Time:  O(rlogr + qlogr), r = max(nums)
// Space: O(r)

// number theory, freq table, prefix sum, binary search
class Solution {
public:
    vector<int> gcdValues(vector<int>& nums, vector<long long>& queries) {
        unordered_map<int, int> cnt1;
        for (const auto& x : nums) {
            ++cnt1[x];
        }
        vector<int64_t> cnt2(ranges::max(nums) + 1);
        for (int g = size(cnt2) - 1; g >= 1; --g) {
            int64_t c = 0;
            for (int ng = g; ng < size(cnt2); ng += g) {
                c += cnt1[ng];
            }
            cnt2[g] = c * (c - 1) / 2;
            for (int ng = g + g; ng < size(cnt2); ng += g) {
                cnt2[g] -= cnt2[ng];
            }
        }
        vector<int64_t> prefix(size(cnt2) + 1);
        for (int i = 0; i < size(prefix) - 1; ++i) {
            prefix[i + 1] += prefix[i] + cnt2[i];
        }
        vector<int> result(size(queries));
        for (int i = 0; i < size(queries); ++i) {
            // 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
            result[i] = distance(cbegin(prefix), upper_bound(cbegin(prefix), cend(prefix), queries[i])) - 1;
        }
        return result;
    }
};
}

using Solution = method1::Solution;

// LeetCode 3381 · 长度可被 K 整除的子数组的最大元素和 / Maximum Subarray Sum With Length Divisible by K · Medium
// 配套笔记  ../LT_3381_前后缀与差分_长度可被_K_整除的子数组的最大元素和.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2],1] → 3
// 自测  从下标 0 开始的区间没有非空的左前缀，检查空前缀的初值和查表时机。
// 13_前后缀与差分 / 02_前缀和与哈希 · 全局 #881
// https://leetcode.cn/problems/maximum-subarray-sum-with-length-divisible-by-k/
// 前缀和 + 枚举
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3381.Maximum%20Subarray%20Sum%20With%20Length%20Divisible%20by%20K/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 前缀和 + 枚举
// 子数组长度是 $k$ 的倍数，当且仅当两端前缀下标模 $k$ 相同。 $n ≤ 2 × 10^5$，按余数维护最小前缀和。 $f[r]$ 记录余数为 $r$ 的前缀和最小值。扫到 $j$ 时，用 $s-f[j \bmod k]$ 更新答案，再把 $s$ 写入 $f[j \bmod k]$。 初始 $f[k-1]=0$ 对应空前缀（下标 $-1$）。 根据题目描述，要使得子数组的长度可以被 $k$ 整除，等价于要求子数组 $nums[i+1 \ldots j]$ 中，满足 $i \bmod k = j \bmod k$。 我们可以枚举子数组的右端点 $j$，并使用一个长度为 $k$ 的数组 $f$ 来记录每个模 $k$ 的前缀和的最小值。初始时 $f[k-1] = 0$，表示下标 $-1$ 的前缀和为 $0$。
// 时间复杂度 O(n)，空间复杂度 O(k)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3381.Maximum%20Subarray%20Sum%20With%20Length%20Divisible%20by%20K/README.md
namespace method1 {
class Solution {
public:
    long long maxSubarraySum(vector<int>& nums, int k) {
        using ll = long long;
        ll inf = 1e18;
        vector<ll> f(k, inf);
        // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
        ll ans = -inf;
        ll s = 0;
        f[k - 1] = 0;
        for (int i = 0; i < nums.size(); ++i) {
            // 2. 本轮对 s 的贡献是 nums[i]。手推时保留累加前后的两个值，检查是否多算了一次。
            s += nums[i];
            ans = max(ans, s - f[i % k]);
            // 3. 写入 f[i % k] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
            f[i % k] = min(f[i % k], s);
        }
        return ans;
    }
};
}

// 解法 2 · 前缀和
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3381.%20Maximum%20Subarray%20Sum%20With%20Length%20Divisible%20by%20K
namespace method2 {
class Solution {
 public:
  long long maxSubarraySum(std::vector<int>& nums, int k) {
    long ans = LONG_MIN;
    long prefix = 0;
    // minPrefix[i % k] := the minimum prefix sum of the first i numbers
    vector<long> minPrefix(k, LONG_MAX / 2);
    minPrefix[k - 1] = 0;

    for (int i = 0; i < nums.size(); ++i) {
      prefix += nums[i];
      // 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
      ans = max(ans, prefix - minPrefix[i % k]);
      minPrefix[i % k] = min(minPrefix[i % k], prefix);
    }

    return ans;
  }
};
}

// 解法 3 · 前缀和, 动态规划
// 时间 O(n)，空间 O(k)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-subarray-sum-with-length-divisible-by-k.cpp
namespace method3 {
// Time:  O(n)
// Space: O(k)

// prefix sum, dp
class Solution {
public:
    long long maxSubarraySum(vector<int>& nums, int k) {
        static const int64_t INF = numeric_limits<int64_t>::max();
        vector<int64_t> dp(k, INF);
        dp.back() = 0;
        int64_t result = numeric_limits<int64_t>::min();
        for (int64_t i = 0, curr = 0; i < size(nums); ++i) {
            curr += nums[i];
            if (dp[i % k] != INF) {
                // 1. result 是滚动维护的历史最大值。新候选 curr - dp[i % k] 不能改进时保留原值。
                result = max(result, curr - dp[i % k]);
            }
            // 2. 写入 dp[i % k] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
            dp[i % k] = min(dp[i % k] , curr);
        }
        return result;
    }
};
}

using Solution = method1::Solution;

// LeetCode 3351 · 好子序列的元素之和 / Sum of Good Subsequences · Hard
// 配套笔记  ../LT_3351_动态规划_好子序列的元素之和.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,1]] → 14
// 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
// 11_动态规划 / 03_子序列与字符串 · 全局 #1775
// https://leetcode.cn/problems/sum-of-good-subsequences/
// 题解实现、动态规划、状态遍历
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3351.Sum%20of%20Good%20Subsequences/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3351.%20Sum%20of%20Good%20Subsequences
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/423/c/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 前缀和
// 推演 f[x] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
// 好子序列要求相邻元素差的绝对值为 $1$。 $n ≤ 10^5$，不能枚举子序列，应按值做递推。 令 $g[x]$ 为以 $x$ 结尾的好子序列条数， $f[x]$ 为其元素和。新的 $x$ 可单独成段，也可接在已有的 $x-1$ 或 $x+1$ 之后。 接上时，新和为「旧和 + 旧条数 $× x$」。按输入顺序更新，才能把「当前 $x$」与「此前同值」一并计入。最后对所有 $f$ 求和取模。
// 逐项更新有限状态、频率或当前位置。按 n 个输入和 q 次单点更新计，期望 O(n+q) 时间，O(n+q) 辅助上界。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3351.Sum%20of%20Good%20Subsequences/README.md
namespace method1 {
class Solution {
public:
    int sumOfGoodSubsequences(vector<int>& nums) {
        const int mod = 1e9 + 7;
        int mx = ranges::max(nums);

        // 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        vector<long long> f(mx + 1), g(mx + 1);
        for (int x : nums) {
            f[x] += x;
            g[x] += 1;

            if (x > 0) {
                f[x] = (f[x] + f[x - 1] + g[x - 1] * x % mod) % mod;
                g[x] = (g[x] + g[x - 1]) % mod;
            }

            if (x + 1 <= mx) {
                f[x] = (f[x] + f[x + 1] + g[x + 1] * x % mod) % mod;
                g[x] = (g[x] + g[x + 1]) % mod;
            }
        }

        return accumulate(f.begin(), f.end(), 0LL) % mod;
    }
};
}

// 解法 2 · 动态规划
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3351.%20Sum%20of%20Good%20Subsequences
namespace method2 {
class Solution {
 public:
  int sumOfGoodSubsequences(vector<int>& nums) {
    constexpr int kMod = 1'000'000'007;
    const int maxNum = ranges::max(nums);
    // endsIn[i] := the number of good subsequences ending in i
    vector<long> endsIn(maxNum + 3);
    // dp[i] := the sum of good subsequences ending in i
    vector<long> dp(maxNum + 3);

    for (const int num : nums) {
      const long seqsToAppend = 1 + endsIn[num] + endsIn[num + 2];
      dp[num + 1] =
          (seqsToAppend * num + (dp[num + 1] + dp[num] + dp[num + 2])) % kMod;
      endsIn[num + 1] = (endsIn[num + 1] + seqsToAppend) % kMod;
    }

    return accumulate(dp.begin(), dp.end(), 0,
                      [&](int acc, int d) { return (acc + d) % kMod; });
  }
};
}

// 解法 3 · 状态递推
// - 时间复杂度：$O(n)$，其中 $n$ 是 $nums$ 的长度。 - 空间复杂度：$O(n)$。 也可以用数组代替哈希表，效率更高。
// 逐项更新有限状态、频率或当前位置。按 n 个输入和 q 次单点更新计，期望 O(n+q) 时间，O(n+q) 辅助上界。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/423/c/README.md
namespace method3 {
class Solution {
public:
    int sumOfGoodSubsequences(vector<int>& nums) {
        int MOD = 1'000'000'007;
        int mx = ranges::max(nums);
        // 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        vector<int> f(mx + 3);
        vector<int> cnt(mx + 3);
        for (int x : nums) {
            // 为避免出现 -1，所有下标加一
            long long c = cnt[x] + cnt[x + 2] + 1;
            f[x + 1] = (x * c + f[x] + f[x + 1] + f[x + 2]) % MOD;
            cnt[x + 1] = (cnt[x + 1] + c) % MOD;
        }
        return reduce(f.begin(), f.end(), 0LL) % MOD;
    }
};
}

using Solution = method1::Solution;

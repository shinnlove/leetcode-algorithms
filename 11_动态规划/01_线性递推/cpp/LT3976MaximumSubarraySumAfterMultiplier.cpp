// LeetCode 3976 · 乘以系数后最大子数组和 / Maximum Subarray Sum After Multiplier · Medium
// 11_动态规划 / 01_线性递推 · 全局 #1548
// https://leetcode.cn/problems/maximum-subarray-sum-after-multiplier/
// 动态规划
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3900-3999/3976.Maximum%20Subarray%20Sum%20After%20Multiplier/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// 子数组至多选一段连续位置乘 $k$ 或整除 $k$，也可全程不操作。 $n≤ 10^5$，需在线性时间内同时决策「尚未操作 / 正在乘 / 正在除 / 已经结束操作」。 $f[i][j]$ 表示以 $i$ 结尾、处于状态 $j$ 的最大和。四种状态之间按「开始乘或除、继续、结束」转移，每步也可从 $0$ 重新开段。答案为所有状态的最大。 滚动后空间可降为常数，时间 $O(n)$。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3900-3999/3976.Maximum%20Subarray%20Sum%20After%20Multiplier/README.md
namespace method1 {
class Solution {
public:
    long long maxSubarraySum(vector<int>& nums, int k) {
        int n = nums.size();
        long long inf = numeric_limits<long long>::min() / 4;

        vector<array<long long, 4>> f(n + 1);

        for (int i = 0; i <= n; i++) {
            f[i].fill(inf);
        }

        f[0][0] = 0;
        long long ans = inf;

        for (int i = 1; i <= n; i++) {
            long long x = nums[i - 1];

            f[i][0] = max(f[i - 1][0], 0LL) + x;
            f[i][1] = max({f[i - 1][0], f[i - 1][1], 0LL}) + x * k;
            f[i][2] = max({f[i - 1][0], f[i - 1][2], 0LL}) + (x / k);
            f[i][3] = max({f[i - 1][1], f[i - 1][2], f[i - 1][3]}) + x;

            ans = max(ans, *max_element(f[i].begin(), f[i].end()));
        }

        return ans;
    }
};
}

// 解法 2 · 动态规划, kadane's algorithm
// 完整实现位于本题的 C++ 文件。返回处 `return result` 给出了这一版最终取值的位置。
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-subarray-sum-after-multiplier.cpp
namespace method2 {
// Time:  O(n)
// Space: O(1)

// dp, kadane's algorithm
class Solution {
public:
    long long maxSubarraySum(vector<int>& nums, int k) {
        static const auto& NEG_INF = numeric_limits<int64_t>::min();
        enum {INIT, MULT, DIV, DONE};

        int64_t result = NEG_INF;
        vector<int64_t> dp(4, NEG_INF);
        for (const int64_t x : nums) {
            dp = {
                max(dp[INIT], static_cast<int64_t>(0)) + x,
                max({dp[MULT], dp[INIT], static_cast<int64_t>(0)}) + x * k,
                max({dp[DIV], dp[INIT], static_cast<int64_t>(0)}) + x / k,
                max({dp[DONE], dp[MULT], dp[DIV], static_cast<int64_t>(0)}) + x,
            };
            result = max(result, ranges::max(dp));
        }
        return result;
    }
};
}

using Solution = method1::Solution;

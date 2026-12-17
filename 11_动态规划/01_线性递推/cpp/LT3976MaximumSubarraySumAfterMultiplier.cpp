// LeetCode 3976 · 乘以系数后最大子数组和 / Maximum Subarray Sum After Multiplier · Medium
// 配套笔记  ../LT_3976_动态规划_乘以系数后最大子数组和.md
// 手算样例 1（参数列表 → 参考结果）  [[1,-2,3,4,-5],2] → 14
// 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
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
        // 1. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
        long long ans = inf;

        for (int i = 1; i <= n; i++) {
            long long x = nums[i - 1];

            // 2. 写入 f[i][0] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
            f[i][0] = max(f[i - 1][0], 0LL) + x;
            f[i][1] = max({f[i - 1][0], f[i - 1][1], 0LL}) + x * k;
            // 3. 写入 f[i][2] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
            f[i][2] = max({f[i - 1][0], f[i - 1][2], 0LL}) + (x / k);
            f[i][3] = max({f[i - 1][1], f[i - 1][2], f[i - 1][3]}) + x;

            ans = max(ans, *max_element(f[i].begin(), f[i].end()));
        }

        return ans;
    }
};
}

// 解法 2 · 动态规划, kadane's algorithm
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
            // result 是滚动维护的历史最大值。新候选 ranges::max(dp) 不能改进时保留原值。
            result = max(result, ranges::max(dp));
        }
        return result;
    }
};
}

using Solution = method1::Solution;

// LeetCode 3578 · 统计极差最大为 K 的分割方式数 / Count Partitions With Max-Min Difference at Most K · Medium
// 配套笔记  ../LT_3578_动态规划_统计极差最大为_K_的分割方式数.md
// 手算样例 1（参数列表 → 参考结果）  [[9,4,1,3,7],4] → 6
// 自测  在两个相邻候选发生边界相等时，检查上一段能否与下一段拼接，避免重计分界点。
// 11_动态规划 / 08_区间选择与分段 · 全局 #756
// https://leetcode.cn/problems/count-partitions-with-max-min-difference-at-most-k/
// 动态规划 + 双指针 + 有序集合、单调队列, 双指针, 滑动窗口, 动态规划, 前缀和
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3578.Count%20Partitions%20With%20Max-Min%20Difference%20at%20Most%20K/README.md
// https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/count-partitions-with-max-min-difference-at-most-k.cpp
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划 + 双指针 + 有序集合
// 划分的每段最大最小差 $≤ k$，方案数对模取余。 $f[r]$ 为前 $r$ 个元素的划分数，最后一段是某个 $[l,r]$，故 $f[r]=\sum f[j]$（ $j$ 使 $[j+1,r]$ 合法）。 合法左端随 $r$ 单调右移：用有序集合维护窗口最值，差值超过 $k$ 就右移 $l$。前缀和 $g$ 把上述求和降到 $O(1)$。 我们定义 $f[i]$ 表示将前 $i$ 个元素分割的方案数。如果一个数组满足最大值与最小值之差不超过 $k$，那么它的子数组也满足这个条件。因此，我们可以使用双指针来维护一个滑动窗口，表示当前的子数组。 当我们遍历到第 $r$ 个元素时，我们需要找到左指针 $l$，使得从 $l$ 到 $r$ 的子数组满足最大值与最小值之差不超过 $k$。我们可以使用有序集合来维护当前窗口内的元素，以便快速获取最大值和最小值。 每次添加一个新元素时，我们将其添加到有序集合中，并检查当前窗口的最大值和最小值之差。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3578.Count%20Partitions%20With%20Max-Min%20Difference%20at%20Most%20K/README.md
namespace method1 {
class Solution {
public:
    int countPartitions(vector<int>& nums, int k) {
        const int mod = 1e9 + 7;
        multiset<int> sl;
        int n = nums.size();
        // 1. 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        vector<int> f(n + 1, 0), g(n + 1, 0);
        f[0] = 1;
        g[0] = 1;
        int l = 1;
        for (int r = 1; r <= n; ++r) {
            int x = nums[r - 1];
            sl.insert(x);
            while (*sl.rbegin() - *sl.begin() > k) {
                sl.erase(sl.find(nums[l - 1]));
                ++l;
            }
            f[r] = (g[r - 1] - (l >= 2 ? g[l - 2] : 0) + mod) % mod;
            g[r] = (g[r - 1] + f[r]) % mod;
        }
        // 2. 需要交出的状态是 f[n]。从这一格反推，检查最小输入时是否已经填入了正确初值。
        return f[n];
    }
};
}

// 解法 2 · 单调队列, 双指针, 滑动窗口, 动态规划, 前缀和
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/count-partitions-with-max-min-difference-at-most-k.cpp
namespace method2 {
// Time:  O(n)
// Space: O(n)

// mono deque, two pointers, sliding window, dp, prefix sum
class Solution {
public:
    int countPartitions(vector<int>& nums, int k) {
        static const int MOD = 1e9 + 7;

        deque<int> max_dq, min_dq;
        // 分开记录 dp 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        vector<int> dp(size(nums) + 1);
        dp[0] = 1;
        for (int right = 0, left = 0, suffix = 0; right < size(nums); ++right) {
            suffix = (suffix + dp[right]) % MOD;
            while (!empty(max_dq) && nums[max_dq.back()] <= nums[right]) {
                max_dq.pop_back();
            }
            max_dq.emplace_back(right);
            while (!empty(min_dq) && nums[min_dq.back()] >= nums[right]) {
                min_dq.pop_back();
            }
            min_dq.emplace_back(right);
            while (nums[max_dq[0]] - nums[min_dq[0]] > k) {
                if (max_dq[0] == left) {
                    max_dq.pop_front();
                }
                if (min_dq[0] == left) {
                    min_dq.pop_front();
                }
                suffix = (((suffix - dp[left++]) % MOD) + MOD) % MOD;
            }
            dp[right + 1] = suffix;
        }
        return dp.back();
    }
};
}

using Solution = method1::Solution;

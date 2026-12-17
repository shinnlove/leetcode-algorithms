// LeetCode 3026 · 最大好子数组和 / Maximum Good Subarray Sum · Medium
// 配套笔记  ../LT_3026_前后缀与差分_最大好子数组和.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,5,6],1] → 11
// 自测  从下标 0 开始的区间没有非空的左前缀，检查空前缀的初值和查表时机。
// 13_前后缀与差分 / 02_前缀和与哈希 · 全局 #1001
// https://leetcode.cn/problems/maximum-good-subarray-sum/
// 前缀和 + 哈希表、前缀和
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3026.Maximum%20Good%20Subarray%20Sum/README.md
// https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-good-subarray-sum.cpp
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 前缀和 + 哈希表
// 好子数组要求两端之差的绝对值为 $k$，并求最大和。 $n ≤ 10^5$，枚举两端不可行。 子数组和等于两端前缀和之差。对固定右端 $x$，左端只需是 $x-k$ 或 $x+k$，且应取使前缀和最小的那次出现。 哈希表记录每个值对应的最小前缀和（不含自身），扫描时先用当前前缀更新答案，再把当前位置的前缀提供给下一个元素。 我们用一个哈希表 $p$ 记录 $nums[i]$ 的前缀数组 $nums[0..i-1]$ 的和 $s$，如果有多个相同的 $nums[i]$，我们只保留最小的 $s$。初始时，我们将 $p[nums[0]]$ 设为 $0$。另外，我们用一个变量 $s$ 记录当前的前缀和，初始时 $s = 0$。初始化答案 $ans$ 为 $-\infty$。 接下来，我们枚举 $nums[i]$，并且维护一个变量 $s$ 表示 $nums[0..i]$ 的和。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3026.Maximum%20Good%20Subarray%20Sum/README.md
namespace method1 {
class Solution {
public:
    long long maximumSubarraySum(vector<int>& nums, int k) {
        unordered_map<int, long long> p;
        p[nums[0]] = 0;
        long long s = 0;
        const int n = nums.size();
        long long ans = LONG_LONG_MIN;
        for (int i = 0;; ++i) {
            // 1. 本轮对 s 的贡献是 nums[i]。手推时保留累加前后的两个值，检查是否多算了一次。
            s += nums[i];
            auto it = p.find(nums[i] - k);
            if (it != p.end()) {
                // 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
                ans = max(ans, s - it->second);
            }
            it = p.find(nums[i] + k);
            if (it != p.end()) {
                ans = max(ans, s - it->second);
            }
            if (i + 1 == n) {
                break;
            }
            it = p.find(nums[i + 1]);
            if (it == p.end() || it->second > s) {
                p[nums[i + 1]] = s;
            }
        }
        return ans == LONG_LONG_MIN ? 0 : ans;
    }
};
}

// 解法 2 · 前缀和
// 时间 O(n)，空间 O(n)；时间 O(n)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-good-subarray-sum.cpp
namespace method2 {
// Time:  O(n)
// Space: O(n)

// prefix sum
class Solution {
public:
    long long maximumSubarraySum(vector<int>& nums, int k) {
        const auto NEG_INF = numeric_limits<int64_t>::min();
        const auto POS_INF = numeric_limits<int64_t>::max();

        unordered_map<int, int64_t> prefix;
        int64_t result = NEG_INF, curr = 0;
        for (const auto& x : nums) {
            prefix[x] = min(prefix.count(x) ? prefix[x] : POS_INF, curr);
            curr += x;
            if (prefix.count(x - k)) {
                // 1. result 是滚动维护的历史最大值。新候选 curr - prefix[x - k] 不能改进时保留原值。
                result = max(result, curr - prefix[x - k]);
            }
            if (prefix.count(x + k)) {
                // 2. result 是滚动维护的历史最大值。新候选 curr - prefix[x + k] 不能改进时保留原值。
                result = max(result, curr - prefix[x + k]);
            }
        }
        return result != NEG_INF ? result : 0;
    }
};
}

using Solution = method1::Solution;

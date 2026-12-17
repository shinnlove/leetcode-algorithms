// LeetCode 1590 · 使数组和能被 P 整除 / Make Sum Divisible by P · Medium
// 配套笔记  ../LT_1590_前后缀与差分_使数组和能被_P_整除.md
// 手算样例 1（参数列表 → 参考结果）  [[3,1,4,2],6] → 1
// 自测  从下标 0 开始的区间没有非空的左前缀，检查空前缀的初值和查表时机。
// 13_前后缀与差分 / 02_前缀和与哈希 · 全局 #659
// https://leetcode.cn/problems/make-sum-divisible-by-p/
// 前缀和 + 哈希表、枚举所有候选
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1590.Make%20Sum%20Divisible%20by%20P/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/make-sum-divisible-by-p.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 前缀和 + 哈希表
// 删除最短子数组，使剩余元素之和能被 $p$ 整除。 $n≤ 10^5$，不能枚举子数组。设总和模 $p$ 为 $k$，删除段的和也必须模 $p$ 等于 $k$。 扫描前缀和模 $p$，用哈希表记下每种余数最近一次出现的位置。当前余数为 $cur$ 时，查找余数 $(cur-k)\bmod p$ 的最近下标，两者之间即为候选删除段。全程删除则无解。 我们可以先求出数组 $nums$ 所有元素之和模 $p$ 的值，记为 $k$。如果 $k$ 为 $0$，说明数组 $nums$ 所有元素之和就是 $p$ 的倍数，直接返回 $0$ 即可。 如果 $k$ 不为 $0$，我们需要找到一个最短的子数组，使得删除该子数组后，剩余元素之和模 $p$ 的值为 $0$。 我们可以遍历数组 $nums$，维护当前的前缀和模 $p$ 的值，记为 $cur$。用哈希表 $last$ 记录每个前缀和模 $p$ 的值最后一次出现的位置。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1590.Make%20Sum%20Divisible%20by%20P/README.md
namespace method1 {
class Solution {
public:
    int minSubarray(vector<int>& nums, int p) {
        int k = 0;
        for (int& x : nums) {
            k = (k + x) % p;
        }
        if (k == 0) {
            return 0;
        }
        unordered_map<int, int> last;
        last[0] = -1;
        int n = nums.size();
        int ans = n;
        int cur = 0;
        for (int i = 0; i < n; ++i) {
            cur = (cur + nums[i]) % p;
            int target = (cur - k + p) % p;
            if (last.count(target)) {
                // ans 是滚动维护的历史最小值。新候选 i - last[target] 不能改进时保留原值。
                ans = min(ans, i - last[target]);
            }
            last[cur] = i;
        }
        return ans == n ? -1 : ans;
    }
};
}

// 解法 2 · 枚举所有候选
// We need to find the shortest subarray to remove so that the remaining elements sum to a multiple of `p`. The brute force approach tries every possible subarray length starting from 1. For each length, we slide a window across the array and check if removing that window leaves a sum divisible by `p`. We return the first (smallest) length `l` that works.
// 时间: O(n ^ 2) 空间: O(1)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/make-sum-divisible-by-p.md
namespace method2 {
class Solution {
public:
    int minSubarray(vector<int>& nums, int p) {
        int n = nums.size();
        long long totSum = 0;
        for (int num : nums) totSum += num;

        if (totSum % p == 0) return 0;

        for (int l = 1; l < n; l++) {
            long long curSum = 0;
            for (int i = 0; i < n; i++) {
                curSum += nums[i];
                if (i >= l) curSum -= nums[i - l];

                long long remainSum = totSum - curSum;
                if (remainSum % p == 0) return l;
            }
        }

        return -1;
    }
};
}

// 解法 3 · 前缀和
// If the total sum has remainder `r` when divided by `p`, we need to remove a subarray whose sum also has remainder `r` (mod `p`). This transforms the problem into finding the shortest subarray with a specific remainder. Using prefix sums, if the current prefix has remainder `curSum`, we look for an earlier prefix with remainder `(curSum - r + p) % p`. A hash map stores the most recent index for each remainder, allowing `O(1)…
// 时间: O(n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/make-sum-divisible-by-p.md
namespace method3 {
class Solution {
public:
    int minSubarray(vector<int>& nums, int p) {
        long total = 0;
        for (int num : nums) total += num;
        int remain = total % p;
        if (remain == 0) return 0;

        int res = nums.size();
        long curSum = 0;
        unordered_map<int, int> map;
        map[0] = -1;

        for (int i = 0; i < nums.size(); i++) {
            curSum = (curSum + nums[i]) % p;
            int prefix = (curSum - remain + p) % p;
            if (map.count(prefix)) {
                // res 是滚动维护的历史最小值。新候选 i - map[prefix] 不能改进时保留原值。
                res = min(res, i - map[prefix]);
            }
            map[curSum] = i;
        }

        return res == nums.size() ? -1 : res;
    }
};
}

using Solution = method1::Solution;

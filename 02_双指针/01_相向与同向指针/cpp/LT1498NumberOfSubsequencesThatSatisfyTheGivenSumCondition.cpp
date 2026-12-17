// LeetCode 1498 · 满足条件的子序列数目 / Number of Subsequences That Satisfy the Given Sum Condition · Medium
// 配套笔记  ../LT_1498_双指针_满足条件的子序列数目.md
// 排序后固定最小值，右边可选元素数形成二的幂。
// 手算样例 1（参数列表 → 参考结果）  [[3,5,6,7],9] → 4
// 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
// 02_双指针 / 01_相向与同向指针 · 全局 #442
// https://leetcode.cn/problems/number-of-subsequences-that-satisfy-the-given-sum-condition/
// 排序 + 二分查找、双指针、双指针 (优化)
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1498.Number%20of%20Subsequences%20That%20Satisfy%20the%20Given%20Sum%20Condition/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-subsequences-that-satisfy-the-given-sum-condition.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 二分查找
// 子序列只关心最小与最大，排序不改变可组成的最值对。 $n≤ 10^5$，枚举最小值 $nums[i]$，二分最大合法 $nums[j]$，中间元素可任意选，方案为 $2^{j-i}$。 预处理二的幂以免重复计算。若 $2· nums[i]>target$，更大的最小值已不可能。 由于题目中描述的是子序列，并且涉及到最小元素与最大元素的和，因此我们可以先对数组 $nums$ 进行排序。 然后我们枚举最小元素 $nums[i]$，对于每个 $nums[i]$，我们可以在 $nums[i + 1]$ 到 $nums[n - 1]$ 中找到最大元素 $nums[j]$，使得 $nums[i] + nums[j] ≤ target$，此时满足条件的子序列数目为 $2^{j - i}$，其中 $2^{j - i}$ 表示从 $nums[i + 1]$ 到 $nums[j]$ 的所有子序列的数目。我们将所有的子序列数目累加即可。
// 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1498.Number%20of%20Subsequences%20That%20Satisfy%20the%20Given%20Sum%20Condition/README.md
namespace method1 {
class Solution {
public:
    int numSubseq(vector<int>& nums, int target) {
        // 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
        sort(nums.begin(), nums.end());
        const int mod = 1e9 + 7;
        int n = nums.size();
        int f[n + 1];
        f[0] = 1;
        for (int i = 1; i <= n; ++i) {
            f[i] = (f[i - 1] * 2) % mod;
        }
        int ans = 0;
        for (int i = 0; i < n && nums[i] * 2 <= target; ++i) {
            // 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
            int j = upper_bound(nums.begin() + i + 1, nums.end(), target - nums[i]) - nums.begin() - 1;
            ans = (ans + f[j - i]) % mod;
        }
        return ans;
    }
};
}

// 解法 2 · 双指针
// After sorting, we use two pointers. The left pointer represents the minimum element we must include. The right pointer starts at the end and shrinks inward until the sum constraint is satisfied. Since the array is sorted, once the right pointer moves left, it never needs to go back.
// 时间: O(n log n) 空间: O(1) or O(n) depending on the sorting algorithm.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-subsequences-that-satisfy-the-given-sum-condition.md
namespace method2 {
class Solution {
public:
    int numSubseq(vector<int>& nums, int target) {
        // 1. 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
        sort(nums.begin(), nums.end());
        int res = 0, mod = 1000000007;
        // 2. r 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
        int r = nums.size() - 1;

        for (int i = 0; i < nums.size(); i++) {
            while (i <= r && nums[i] + nums[r] > target) {
                r--;
            }
            if (i <= r) {
                res = (res + power(2, r - i, mod)) % mod;
            }
        }
        return res;
    }

private:
    long long power(int base, int exp, int mod) {
        long long result = 1, b = base;
        while (exp > 0) {
            if (exp & 1) result = (result * b) % mod;
            b = (b * b) % mod;
            exp >>= 1;
        }
        return result;
    }
};
}

// 解法 3 · 双指针 (优化)
// We precompute all powers of `2` up to `n` to avoid repeated exponentiation. The two pointer logic moves inward from both ends: if the current pair satisfies the constraint, count the subsequences and advance the left pointer; otherwise, shrink the right pointer.
// 时间: O(n log n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-subsequences-that-satisfy-the-given-sum-condition.md
namespace method3 {
class Solution {
public:
    int numSubseq(vector<int>& nums, int target) {
        // 1. 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
        sort(nums.begin(), nums.end());
        int MOD = 1000000007;
        // 2. r 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
        int res = 0, l = 0, r = nums.size() - 1;
        vector<int> power(nums.size(), 1);

        for (int i = 1; i < nums.size(); i++) {
            power[i] = (power[i - 1] * 2) % MOD;
        }

        while (l <= r) {
            if (nums[l] + nums[r] <= target) {
                res = (res + power[r - l]) % MOD;
                l++;
            } else {
                r--;
            }
        }

        return res;
    }
};
}

using Solution = method1::Solution;

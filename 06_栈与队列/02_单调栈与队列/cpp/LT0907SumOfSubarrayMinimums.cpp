// LeetCode 907 · 子数组的最小值之和 / Sum of Subarray Minimums · Medium
// 配套笔记  ../LT_0907_栈与队列_子数组的最小值之和.md
// 每个元素贡献由左右边界决定，重复值必须一严一宽。
// 手算样例 1（参数列表 → 参考结果）  [[3,1,2,4]] → 17
// 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
// 06_栈与队列 / 02_单调栈与队列 · 全局 #250
// https://leetcode.cn/problems/sum-of-subarray-minimums/
// 单调栈、动态规划 + 栈、枚举所有候选
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0907.Sum%20of%20Subarray%20Minimums/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sum-of-subarray-minimums.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 单调栈
// 对每个子数组取最小值再求和，区间数为平方级，直接枚举不可行。改为贡献法：每个 $arr[i]$ 作为最小值出现的次数乘以自身。 用单调栈求左侧第一个更小、右侧第一个小于等于的边界，使相等元素只被一侧认领，避免重复。次数即为两侧跨度之积。 题目要求的是每个子数组的最小值之和，实际上相当于，对于每个元素 $arr[i]$，求以 $arr[i]$ 为最小值的子数组的个数，然后乘以 $arr[i]$，最后求和。 因此，题目的重点转换为：求以 $arr[i]$ 为最小值的子数组的个数。对于 $arr[i]$，我们找出其左边第一个小于 $arr[i]$ 的位置 $left[i]$，右侧第一个小于等于 $arr[i]$ 的位置 $right[i]$，则以 $arr[i]$ 为最小值的子数组的个数为 $(i - left[i]) × (right[i] - i)$。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 arr 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0907.Sum%20of%20Subarray%20Minimums/README.md
namespace method1 {
class Solution {
public:
    int sumSubarrayMins(vector<int>& arr) {
        int n = arr.size();
        vector<int> left(n, -1);
        vector<int> right(n, n);
        // 1. 栈内保留尚有可能参与后续比较的项。观察压入的是下标还是数值，二者能恢复的信息不同。
        stack<int> stk;
        for (int i = 0; i < n; ++i) {
            // 2. 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
            while (!stk.empty() && arr[stk.top()] >= arr[i]) {
                stk.pop();
            }
            if (!stk.empty()) {
                left[i] = stk.top();
            }
            stk.push(i);
        }
        stk = stack<int>();
        for (int i = n - 1; i >= 0; --i) {
            while (!stk.empty() && arr[stk.top()] > arr[i]) {
                stk.pop();
            }
            if (!stk.empty()) {
                right[i] = stk.top();
            }
            stk.push(i);
        }
        long long ans = 0;
        const int mod = 1e9 + 7;
        for (int i = 0; i < n; ++i) {
            ans += 1LL * (i - left[i]) * (right[i] - i) * arr[i] % mod;
            ans %= mod;
        }
        return ans;
    }
};
}

// 解法 2 · 动态规划 + 栈
// We can think of this problem dynamically. Let `dp[i]` represent the sum of minimums of all subarrays ending at index `i`. When we add element `arr[i]`, we need to consider: for subarrays where `arr[i]` is not the minimum, we can reuse previously computed values; for subarrays where `arr[i]` is the minimum, we count how many such subarrays exist. The stack helps us find where `arr[i]` stops being the minimum.
// 时间: O(n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sum-of-subarray-minimums.md
namespace method2 {
class Solution {
public:
    int sumSubarrayMins(vector<int>& arr) {
        const int MOD = 1e9 + 7;
        int n = arr.size();
        vector<int> dp(n, 0);
        stack<int> stack;
        long long res = 0;

        for (int i = 0; i < n; i++) {
            while (!stack.empty() && arr[stack.top()] > arr[i]) {
                stack.pop();
            }

            int j = stack.empty() ? -1 : stack.top();
            dp[i] = ((j != -1 ? dp[j] : 0) + arr[i] * (i - j)) % MOD;
            res = (res + dp[i]) % MOD;
            stack.push(i);
        }

        return res;
    }
};
}

// 解法 3 · 枚举所有候选
// For each subarray, we need to find its minimum element and add it to the total sum. The straightforward approach is to enumerate all possible subarrays by their start and end positions, tracking the running minimum as we extend each subarray.
// 时间: O(n ^ 2) 空间: O(1)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sum-of-subarray-minimums.md
namespace method3 {
class Solution {
public:
    int sumSubarrayMins(vector<int>& arr) {
        int n = arr.size(), res = 0;
        const int MOD = 1000000007;

        for (int i = 0; i < n; i++) {
            int minVal = arr[i];
            for (int j = i; j < n; j++) {
                // minVal 是滚动维护的历史最小值。新候选 arr[j] 不能改进时保留原值。
                minVal = min(minVal, arr[j]);
                res = (res + minVal) % MOD;
            }
        }

        return res;
    }
};
}

using Solution = method1::Solution;

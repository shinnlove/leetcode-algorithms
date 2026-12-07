// LeetCode 918 · 环形子数组的最大和 / Maximum Sum Circular Subarray · Medium
// 11_动态规划 / 01_线性递推 · 全局 #157
// https://leetcode.cn/problems/maximum-sum-circular-subarray/
// 维护前缀最值、枚举所有候选
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0918.Maximum%20Sum%20Circular%20Subarray/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-sum-circular-subarray.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 维护前缀最值
// 环形最大子段和有两种形态：不跨越端点时即普通最大子段；跨越时等于总和减去最小子段。一次扫描同时维护前缀最小与前缀最大，分别得到这两种量，最后取 $ans$ 与 $s-smi$ 的较大者。 求环形子数组的最大和，可以分为两种情况： - 情况一：最大和的子数组不包含环形部分，即为普通的最大子数组和； - 情况二：最大和的子数组包含环形部分，我们可以转换为：求数组总和减去最小子数组和。 因此，我们维护以下几个变量： - 前缀和最小值 $pmi$，初始值为 $0$； - 前缀和最大值 $pmx$，初始值为 $-\infty$； - 前缀和 $s$，初始值为 $0$； - 最小子数组和 $smi$，初始值为 $\infty$； - 答案 $ans$，初始值为 $-\infty$。 接下来，我们只需要遍历数组 $nums$，对于当前遍历到的元素 $x$，我们做以下更新操作：
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0918.Maximum%20Sum%20Circular%20Subarray/README.md
namespace method1 {
class Solution {
public:
    int maxSubarraySumCircular(vector<int>& nums) {
        const int inf = 1 << 30;
        int pmi = 0, pmx = -inf;
        int ans = -inf, s = 0, smi = inf;
        for (int x : nums) {
            s += x;
            ans = max(ans, s - pmi);
            smi = min(smi, s - pmx);
            pmi = min(pmi, s);
            pmx = max(pmx, s);
        }
        return max(ans, s - smi);
    }
};
}

// 解法 2 · 枚举所有候选
// Since the array is circular, any contiguous subarray can wrap around from the end back to the beginning. The most direct approach is to try every possible starting position and extend the subarray up to the full length of the array, tracking the maximum sum found. Using modular indexing allows us to wrap around seamlessly. While simple to understand, this method is slow because it examines every possible subarray.
// 时间: O(n ^ 2) 空间: O(1) extra space.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-sum-circular-subarray.md
namespace method2 {
class Solution {
public:
    int maxSubarraySumCircular(vector<int>& nums) {
        int n = nums.size();
        int res = nums[0];

        for (int i = 0; i < n; i++) {
            int curSum = 0;
            for (int j = i; j < i + n; j++) {
                curSum += nums[j % n];
                res = max(res, curSum);
            }
        }

        return res;
    }
};
}

// 解法 3 · Prefix & 后缀 Sums
// A circular subarray with maximum sum either lies entirely within the array (no wrap), or it wraps around (takes a prefix and a suffix). For the non-wrapping case, we can use standard Kadane's algorithm. For the wrapping case, we want the best prefix ending at some index combined with the best suffix starting after that index. By precomputing the maximum suffix sum from each position, we can efficiently find the best combina…
// 时间: O(n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-sum-circular-subarray.md
namespace method3 {
class Solution {
public:
    int maxSubarraySumCircular(vector<int>& nums) {
        int n = nums.size();
        vector<int> rightMax(n);
        rightMax[n - 1] = nums[n - 1];
        int suffixSum = nums[n - 1];

        for (int i = n - 2; i >= 0; --i) {
            suffixSum += nums[i];
            rightMax[i] = max(rightMax[i + 1], suffixSum);
        }

        int maxSum = nums[0];
        int curMax = 0;
        int prefixSum = 0;

        for (int i = 0; i < n; ++i) {
            curMax = max(curMax, 0) + nums[i];
            maxSum = max(maxSum, curMax);
            prefixSum += nums[i];
            if (i + 1 < n) {
                maxSum = max(maxSum, prefixSum + rightMax[i + 1]);
            }
        }

        return maxSum;
    }
};
}

using Solution = method1::Solution;

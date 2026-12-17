// LeetCode 53 · 最大子数组和 / Maximum Subarray · Medium
// 配套笔记  ../LT_0053_动态规划_最大子数组和.md
// 手算样例 1（参数列表 → 参考结果）  [[-2,1,-3,4,-1,2,1,-5,4]] → 6
// 自测  题目要求非空子数组。全为负数时应选最大的单个元素，不能用空数组的 0 胜出。
// 11_动态规划 / 01_线性递推 · 全局 #35
// https://leetcode.cn/problems/maximum-subarray/
// Kadane 维护以当前位置结尾的最佳和、分治合并跨中点区间、枚举区间并累计区间和
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-subarray.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/53.%20Maximum%20Subarray
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · Kadane 维护以当前位置结尾的最佳和
// We want the maximum sum of a contiguous subarray. Kadane’s Algorithm is based on one simple observation: - if the running sum becomes negative, keeping it will only reduce the sum of any future subarray So whenever the current sum drops below zero, we reset it and start a new subarray from the next element. As we scan the array once, we keep track of: - the best subarray sum ending at the current position - the best subarra…
// 时间: O(n) 空间: O(1)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-subarray.md
namespace method1 {
class Solution {
public:
    int maxSubArray(vector<int>& nums) {
        int maxSub = nums[0], curSum = 0;
        for (int num : nums) {
            if (curSum < 0) {
                curSum = 0;
            }
            curSum += num;
            // maxSub 是滚动维护的历史最大值。新候选 curSum 不能改进时保留原值。
            maxSub = max(maxSub, curSum);
        }
        return maxSub;
    }
};
}

// 解法 2 · 分治合并跨中点区间
// 推演 dp[i] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
// 时间 O(nlog n)，空间 O(log n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/53.%20Maximum%20Subarray
namespace method2 {
class Solution {
 public:
  int maxSubArray(vector<int>& nums) {
    // dp[i] := the maximum sum subarray ending in i
    vector<int> dp(nums.size());

    dp[0] = nums[0];
    for (int i = 1; i < nums.size(); ++i)
      // 写入 dp[i] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
      dp[i] = max(nums[i], dp[i - 1] + nums[i]);

    return ranges::max(dp);
  }
};
}

// 解法 3 · 枚举区间并累计区间和
// This problem asks us to find the maximum sum of any contiguous subarray. The most straightforward way to think about this is: - try every possible subarray - calculate its sum - keep track of the maximum sum we see A subarray is defined by a start index `i` and an end index `j`. By fixing `i` and expanding `j` to the right, we can compute the sum of all subarrays that start at `i`. This approach is easy to understand and wo…
// 时间: O(n ^ 2) 空间: O(1)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-subarray.md
namespace method3 {
class Solution {
public:
    int maxSubArray(vector<int>& nums) {
        int n = nums.size(), res = nums[0];
        for (int i = 0; i < n; i++) {
            int cur = 0;
            for (int j = i; j < n; j++) {
                // 本轮对 cur 的贡献是 nums[j]。手推时保留累加前后的两个值，检查是否多算了一次。
                cur += nums[j];
                res = max(res, cur);
            }
        }
        return res;
    }
};
}

using Solution = method1::Solution;

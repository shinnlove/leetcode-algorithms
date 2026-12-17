// LeetCode 2270 · 分割数组的方案数 / Number of Ways to Split Array · Medium
// 配套笔记  ../LT_2270_前后缀与差分_分割数组的方案数.md
// 手算样例 1（参数列表 → 参考结果）  [[10,4,-8,7]] → 2
// 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
// 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #768
// https://leetcode.cn/problems/number-of-ways-to-split-array/
// 前缀和、枚举所有候选
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2270.Number%20of%20Ways%20to%20Split%20Array/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-ways-to-split-array.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 前缀和
// 合法分割要求左段和不少于右段和，且右段非空。 $n ≤ 10^5$，不能对每个切点重新求和。左右两段之和等于总和 $s$，条件即前缀和 $t ≥ s-t$。 先算 $s$，再扫前 $n-1$ 个元素累加 $t$ 并计数。一遍线性完成。 我们首先计算数组 $nums$ 的总和 $s$，然后遍历数组 $nums$ 的前 $n-1$ 个元素，用变量 $t$ 记录前缀和，如果 $t ≥ s - t$，则将答案加一。 遍历结束后，返回答案即可。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2270.Number%20of%20Ways%20to%20Split%20Array/README.md
namespace method1 {
class Solution {
public:
    int waysToSplitArray(vector<int>& nums) {
        long long s = accumulate(nums.begin(), nums.end(), 0LL);
        long long t = 0;
        int ans = 0;
        for (int i = 0; i + 1 < nums.size(); ++i) {
            t += nums[i];
            ans += t >= s - t;
        }
        return ans;
    }
};
}

// 解法 2 · 枚举所有候选
// A valid split at index `i` means the sum of elements from `0` to `i` is at least as large as the sum from `i+1` to the end. The straightforward approach is to compute both sums for every possible split point by iterating through the relevant portions of the array each time.
// 时间: O(n ^ 2) 空间: O(1)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-ways-to-split-array.md
namespace method2 {
class Solution {
public:
    int waysToSplitArray(vector<int>& nums) {
        int n = nums.size();
        int res = 0;

        for (int i = 0; i < n - 1; i++) {
            long long leftSum = 0;
            for (int j = 0; j <= i; j++) {
                leftSum += nums[j];
            }

            long long rightSum = 0;
            // 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
            for (int j = i + 1; j < n; j++) {
                rightSum += nums[j];
            }

            if (leftSum >= rightSum) {
                res++;
            }
        }

        return res;
    }
};
}

// 解法 3 · 前缀和 (优化)
// We don't need to store the entire prefix sum array. Instead, we can maintain a running left sum and right sum. Start with `right` as the total, then shift elements from right to left as we iterate through possible split points.
// 时间: O(n) 空间: O(1)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/number-of-ways-to-split-array.md
namespace method3 {
class Solution {
public:
    int waysToSplitArray(vector<int>& nums) {
        long long right = 0, left = 0;
        for (int num : nums) {
            right += num;
        }

        int res = 0;
        for (int i = 0; i < nums.size() - 1; i++) {
            left += nums[i];
            right -= nums[i];
            // 边界自测  令 left 恰好等于 right，仍会进入这一分支。若改变比较符号，最小反例是什么？
            if (left >= right) {
                res++;
            }
        }

        return res;
    }
};
}

using Solution = method1::Solution;

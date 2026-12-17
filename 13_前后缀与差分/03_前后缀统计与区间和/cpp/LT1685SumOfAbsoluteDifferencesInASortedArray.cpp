// LeetCode 1685 · 有序数组中差绝对值之和 / Sum of Absolute Differences in a Sorted Array · Medium
// 配套笔记  ../LT_1685_前后缀与差分_有序数组中差绝对值之和.md
// 手算样例 1（参数列表 → 参考结果）  [[2,3,5]] → [4,3,5]
// 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
// 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #967
// https://leetcode.cn/problems/sum-of-absolute-differences-in-a-sorted-array/
// 求和 + 枚举、枚举所有候选、前缀和
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1685.Sum%20of%20Absolute%20Differences%20in%20a%20Sorted%20Array/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sum-of-absolute-differences-in-a-sorted-array.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1685.%20Sum%20of%20Absolute%20Differences%20in%20a%20Sorted%20Array
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 求和 + 枚举
// 数组已排序， $\lvert x-y \rvert$ 在左侧是 $x-y$、右侧是 $y-x$。对每个 $i$，绝对值之和可用左侧和、右侧和在 $O(1)$ 内写出。 记总加和 $s$、已扫加和 $t$，则 $ans[i]=x· i-t+(s-t)-x·(n-i)$，再把 $x$ 累进 $t$。 我们先求出数组 $nums$ 所有元素的和，记为 $s$，用变量 $t$ 记录当前已经枚举过的元素之和。 接下来枚举 $nums[i]$，那么 $ans[i] = nums[i] × i - t + s - t - nums[i] × (n - i)$，然后我们更新 $t$，即 $t = t + nums[i]$。继续枚举下一个元素，直到枚举完所有元素。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1685.Sum%20of%20Absolute%20Differences%20in%20a%20Sorted%20Array/README.md
namespace method1 {
class Solution {
public:
    vector<int> getSumAbsoluteDifferences(vector<int>& nums) {
        int s = accumulate(nums.begin(), nums.end(), 0), t = 0;
        int n = nums.size();
        vector<int> ans(n);
        for (int i = 0; i < n; ++i) {
            int v = nums[i] * i - t + s - t - nums[i] * (n - i);
            ans[i] = v;
            t += nums[i];
        }
        return ans;
    }
};
}

// 解法 2 · 枚举所有候选
// For each element, we need to compute the sum of absolute differences with all other elements. Since we need every pair, the straightforward approach is to iterate through every element and compute the difference with every other element, summing them up.
// 时间: O(n ^ 2) 空间: O(n) for the output array.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sum-of-absolute-differences-in-a-sorted-array.md
namespace method2 {
class Solution {
public:
    vector<int> getSumAbsoluteDifferences(vector<int>& nums) {
        int n = nums.size();
        vector<int> res;

        for (int i = 0; i < n; i++) {
            int sum = 0;
            for (int j = 0; j < n; j++) {
                // 本轮对 sum 的贡献是 abs(nums[i] - nums[j])。手推时保留累加前后的两个值，检查是否多算了一次。
                sum += abs(nums[i] - nums[j]);
            }
            res.push_back(sum);
        }

        return res;
    }
};
}

// 解法 3 · 前缀和
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1685.%20Sum%20of%20Absolute%20Differences%20in%20a%20Sorted%20Array
namespace method3 {
class Solution {
 public:
  vector<int> getSumAbsoluteDifferences(vector<int>& nums) {
    const int n = nums.size();
    vector<int> ans;
    // prefix[i] := sum(nums[0..i])
    vector<int> prefix(n);
    // suffix[i] := sum(nums[i..n - 1])
    vector<int> suffix(n);

    prefix[0] = nums[0];
    for (int i = 1; i < n; ++i)
      prefix[i] = prefix[i - 1] + nums[i];

    suffix[n - 1] = nums[n - 1];
    for (int i = n - 2; i >= 0; --i)
      suffix[i] = suffix[i + 1] + nums[i];

    for (int i = 0; i < nums.size(); ++i) {
      const int left = nums[i] * (i + 1) - prefix[i];
      const int right = suffix[i] - nums[i] * (n - i);
      ans.push_back(left + right);
    }

    return ans;
  }
};
}

using Solution = method1::Solution;

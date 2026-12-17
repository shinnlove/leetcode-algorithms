// LeetCode 3487 · 删除后的最大子数组元素和 / Maximum Unique Subarray Sum After Deletion · Easy
// 15_贪心 / 01_局部选择与证明 · 全局 #905
// https://leetcode.cn/problems/maximum-unique-subarray-sum-after-deletion/
// 贪心 + 哈希表
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3487.Maximum%20Unique%20Subarray%20Sum%20After%20Deletion/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心 + 哈希表
// 可删除任意元素，剩下的子序列（题面按子数组但删除后要唯一）须元素互不相同且和最大。负数列里最优是留下最大的那个负数。 若存在正数，负数与重复正数都不会进入最优：负数减小总和，重复则不合法。 先看全局最大，非正则直接返回。否则用集合收集出现过的正数并累加。 我们先找出数组中的最大值 $mx$，如果 $mx ≤ 0$，那么数组中所有元素都小于等于 $0$，由于需要选出一个元素和最大的非空子数组，那么最大元素和就是 $mx$。 如果 $mx > 0$，那么我们需要找出数组中所有不同的正整数，并且这些正整数的和最大。我们可以使用一个哈希表 $s$ 来记录所有不同的正整数，然后遍历数组，将所有不同的正整数加起来即可。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3487.Maximum%20Unique%20Subarray%20Sum%20After%20Deletion/README.md
namespace method1 {
class Solution {
public:
    int maxSum(vector<int>& nums) {
        int mx = ranges::max(nums);
        if (mx <= 0) {
            return mx;
        }
        unordered_set<int> s;
        int ans = 0;
        for (int x : nums) {
            if (x < 0 || s.contains(x)) {
                continue;
            }
            ans += x;
            s.insert(x);
        }
        return ans;
    }
};
}

// 解法 2 · 哈希集合
// 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3487.%20Maximum%20Unique%20Subarray%20Sum%20After%20Deletion
namespace method2 {
class Solution {
 public:
  int maxSum(vector<int>& nums) {
    const int mx = ranges::max(nums);
    if (mx <= 0)
      return mx;
    unordered_set<int> numsSet(nums.begin(), nums.end());
    return accumulate(numsSet.begin(), numsSet.end(), 0,
                      [](int acc, int num) { return acc + max(0, num); });
  }
};
}

using Solution = method1::Solution;

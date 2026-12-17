// LeetCode 1546 · 和为目标值且不重叠的非空子数组的最大数目 / Maximum Number of Non-Overlapping Subarrays With Sum Equals Target · Medium
// 配套笔记  ../LT_1546_前后缀与差分_和为目标值且不重叠的非空子数组的最大数目.md
// 手算样例 1（参数列表 → 参考结果）  [[1,1,1,1,1],2] → 2
// 自测  从下标 0 开始的区间没有非空的左前缀，检查空前缀的初值和查表时机。
// 13_前后缀与差分 / 02_前缀和与哈希 · 全局 #1791
// https://leetcode.cn/problems/maximum-number-of-non-overlapping-subarrays-with-sum-equals-target/
// 贪心 + 前缀和 + 哈希表
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1546.Maximum%20Number%20of%20Non-Overlapping%20Subarrays%20With%20Sum%20Equals%20Target/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心 + 前缀和 + 哈希表
// 选出尽量多段互不重叠、和为 $target$ 的子数组。 $n≤ 10^5$，区间 DP 不可行。若两段相交，留下更靠左结束的那段不会减少后续可选数量。 从左到右用前缀和哈希表找最早结束的和为 $target$ 的段，计入答案后从下一段重新开始。贪心保证每段都尽量短、尽早结束，从而给后面留下更多空间。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1546.Maximum%20Number%20of%20Non-Overlapping%20Subarrays%20With%20Sum%20Equals%20Target/README.md
namespace method1 {
class Solution {
public:
    int maxNonOverlapping(vector<int>& nums, int target) {
        int ans = 0, n = nums.size();
        for (int i = 0; i < n; ++i) {
            unordered_set<int> vis{{0}};
            int s = 0;
            while (i < n) {
                // 本轮对 s 的贡献是 nums[i]。手推时保留累加前后的两个值，检查是否多算了一次。
                s += nums[i];
                if (vis.count(s - target)) {
                    ++ans;
                    break;
                }
                ++i;
                vis.insert(s);
            }
        }
        return ans;
    }
};
}

// 解法 2 · 前缀和
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1546.%20Maximum%20Number%20of%20Non-Overlapping%20Subarrays%20With%20Sum%20Equals%20Target
namespace method2 {
class Solution {
 public:
  int maxNonOverlapping(vector<int>& nums, int target) {
    // Ending the subarray ASAP always has a better result.
    int ans = 0;
    int prefix = 0;
    unordered_set<int> prefixes{0};

    // Greedily find the subarrays that equal to the target.
    for (const int num : nums) {
      // Check if there is a subarray ends in here and equals to the target.
      prefix += num;
      if (prefixes.contains(prefix - target)) {
        // Find one and discard all the prefixes that have been used.
        ++ans;
        prefix = 0;
        prefixes = {0};
      } else {
        prefixes.insert(prefix);
      }
    }

    return ans;
  }
};
}

// 解法 3 · 哈希计数
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-number-of-non-overlapping-subarrays-with-sum-equals-target.cpp
namespace method3 {
// Time:  O(n)
// Space: O(n)

class Solution {
public:
    int maxNonOverlapping(vector<int>& nums, int target) {
        unordered_map<int, int> lookup = {{0, -1}};
        int result = 0, accu = 0, right = -1;
        for (int i = 0; i < nums.size(); ++i) {
            accu += nums[i];
            if (lookup.count(accu - target) && lookup[accu - target] >= right) {
                right = i;
                ++result;  // greedy
            }
            lookup[accu] = i;
        }
        return result; 
    }
};
}

using Solution = method1::Solution;

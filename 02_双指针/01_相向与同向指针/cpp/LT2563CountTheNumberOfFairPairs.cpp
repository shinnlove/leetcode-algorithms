// LeetCode 2563 · 统计公平数对的数目 / Count the Number of Fair Pairs · Medium
// 配套笔记  ../LT_2563_双指针_统计公平数对的数目.md
// 手算样例 1（参数列表 → 参考结果）  [[0,1,7,4,4,5],3,6] → 6
// 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
// 02_双指针 / 01_相向与同向指针 · 全局 #598
// https://leetcode.cn/problems/count-the-number-of-fair-pairs/
// 排序 + 二分查找、两次相向双指针
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2563.Count%20the%20Number%20of%20Fair%20Pairs/README.md
// https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/332/b/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 二分查找
// 统计满足 $lower≤ nums[i]+nums[j]≤ upper$ 的无序对。双重循环在 $n≤ 10^5$ 时不可行。 和只与取值有关，排序不改变答案。固定 $x=nums[i]$ 后，另一侧落在 $[lower-x,upper-x]$，两次下界之差即个数，下标从 $i+1$ 起以免重复。
// 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2563.Count%20the%20Number%20of%20Fair%20Pairs/README.md
namespace method1 {
class Solution {
public:
    long long countFairPairs(vector<int>& nums, int lower, int upper) {
        long long ans = 0;
        // 1. 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
        sort(nums.begin(), nums.end());
        for (int i = 0; i < nums.size(); ++i) {
            // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            auto j = lower_bound(nums.begin() + i + 1, nums.end(), lower - nums[i]);
            // 2. 左侧只允许严格小于查找值的项。若全部偏小，得到的是区间末尾之后的插入位置。
            auto k = lower_bound(nums.begin() + i + 1, nums.end(), upper - nums[i] + 1);
            ans += k - j;
        }
        return ans;
    }
};
}

// 解法 2 · 两次相向双指针
// - 时间复杂度：$O(nlog n)$，其中 $n$ 为 $nums$ 的长度。瓶颈在排序上。 - 空间复杂度：$O(1)$。忽略排序的栈开销。 我们也可以枚举左边的 $i$，统计右边有多少个合法的 $j$。 枚举 $i$，计算满足 $j>i$ 且 $nums[j] ≤ upper - nums[i]$ 的 $j$ 的个数，记作 $\text{count}(upper)$。 枚举 $i$，计算满足 $j>i$ 且 $nums[j] < lower - nums[i]$，也就是 $nums[j] ≤ lower - 1 - nums[i]$ 的 $j$ 的个数，记作 $\text{count}(lower-1)$。 答案就是 $\text{count}(upper) - \text{count}(lower-1)$。 怎么计算 $\text{count}(upper)$？ 初始化 $j=n-1$。
// 排序主导 O(n log n) 时间，计数、结果缓冲与排序工作空间保守上界 O(n)。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/332/b/README.md
namespace method2 {
class Solution {
public:
    long long countFairPairs(vector<int>& nums, int lower, int upper) {
        // 1. 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
        ranges::sort(nums);

        auto count = [&](int upper) {
            long long res = 0;
            // 2. j 从最后一个合法下标起步。若左右端重合，要按题意决定是否处理最后这一项。
            int j = nums.size() - 1;
            for (int i = 0; i < nums.size(); i++) {
                while (j > i && nums[j] > upper - nums[i]) {
                    j--;
                }
                if (j == i) {
                    break;
                }
                // 3. 本轮对 res 的贡献是 j - i。手推时保留累加前后的两个值，检查是否多算了一次。
                res += j - i;
            }
            return res;
        };

        return count(upper) - count(lower - 1);
    }
};
}

// 解法 3 · 排序
// 时间 O(sort)，空间 O(sort)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2563.%20Count%20the%20Number%20of%20Fair%20Pairs
namespace method3 {
class Solution {
 public:
  long long countFairPairs(vector<int>& nums, int lower, int upper) {
    // nums[i] + nums[j] == nums[j] + nums[i], so the condition that i < j
    // degrades to i != j and we can sort the array.
    // 1. 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
    ranges::sort(nums);
    return countLess(nums, upper) - countLess(nums, lower - 1);
  }

 private:
  long countLess(const vector<int>& nums, int sum) {
    long res = 0;
    for (int i = 0, j = nums.size() - 1; i < j; ++i) {
      while (i < j && nums[i] + nums[j] > sum)
        --j;
      // 2. 本轮对 res 的贡献是 j - i。手推时保留累加前后的两个值，检查是否多算了一次。
      res += j - i;
    }
    return res;
  }
};
}

using Solution = method1::Solution;

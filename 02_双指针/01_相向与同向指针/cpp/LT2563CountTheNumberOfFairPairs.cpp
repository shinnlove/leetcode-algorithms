// LeetCode 2563 · 统计公平数对的数目 / Count the Number of Fair Pairs · Medium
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
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(nums.begin(), nums.end());
        for (int i = 0; i < nums.size(); ++i) {
            // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            auto j = lower_bound(nums.begin() + i + 1, nums.end(), lower - nums[i]);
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
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        ranges::sort(nums);

        auto count = [&](int upper) {
            long long res = 0;
            int j = nums.size() - 1;
            for (int i = 0; i < nums.size(); i++) {
                while (j > i && nums[j] > upper - nums[i]) {
                    j--;
                }
                if (j == i) {
                    break;
                }
                res += j - i;
            }
            return res;
        };

        return count(upper) - count(lower - 1);
    }
};
}

// 解法 3 · 排序
// 代码使用递归调用。与首解相比，省去二分定位、字符排序键。 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
// 时间 O(sort)，空间 O(sort)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2563.%20Count%20the%20Number%20of%20Fair%20Pairs
namespace method3 {
class Solution {
 public:
  long long countFairPairs(vector<int>& nums, int lower, int upper) {
    // nums[i] + nums[j] == nums[j] + nums[i], so the condition that i < j
    // degrades to i != j and we can sort the array.
    // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
    ranges::sort(nums);
    return countLess(nums, upper) - countLess(nums, lower - 1);
  }

 private:
  long countLess(const vector<int>& nums, int sum) {
    long res = 0;
    for (int i = 0, j = nums.size() - 1; i < j; ++i) {
      while (i < j && nums[i] + nums[j] > sum)
        --j;
      res += j - i;
    }
    return res;
  }
};
}

using Solution = method1::Solution;

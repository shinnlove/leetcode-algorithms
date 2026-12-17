// LeetCode 2824 · 统计和小于目标的下标对数目 / Count Pairs Whose Sum is Less than Target · Easy
// 配套笔记  ../LT_2824_双指针_统计和小于目标的下标对数目.md
// 手算样例 1（参数列表 → 参考结果）  [[-1,1,2,3,1],2] → 3
// 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
// 02_双指针 / 01_相向与同向指针 · 全局 #588
// https://leetcode.cn/problems/count-pairs-whose-sum-is-less-than-target/
// 排序 + 二分查找、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2824.Count%20Pairs%20Whose%20Sum%20is%20Less%20than%20Target/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2824.%20Count%20Pairs%20Whose%20Sum%20is%20Less%20than%20Target
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 二分查找
// $n$ 不大时两重循环亦可，但排序后对每个右端点 $j$ 二分查找满足 $nums[i]+nums[j]<target$ 的 $i$ 的个数，可将比较化为有序前缀上的下界查询。 我们先对数组 $nums$ 进行排序，然后枚举 $j$，在 $[0, j)$ 的范围内使用二分查找第一个大于等于 $target - nums[j]$ 的下标 $i$，那么 $[0, i)$ 的范围内的所有下标 $k$ 都满足条件，因此答案增加 $i$。 遍历结束后，我们返回答案。
// 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2824.Count%20Pairs%20Whose%20Sum%20is%20Less%20than%20Target/README.md
namespace method1 {
class Solution {
public:
    int countPairs(vector<int>& nums, int target) {
        // 1. 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
        sort(nums.begin(), nums.end());
        int ans = 0;
        for (int j = 0; j < nums.size(); ++j) {
            // 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            int i = lower_bound(nums.begin(), nums.begin() + j, target - nums[j]) - nums.begin();
            // 2. 本轮对 ans 的贡献是 i。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += i;
        }
        return ans;
    }
};
}

// 解法 2 · 逐项维护状态
// 时间 O(n^2)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2824.%20Count%20Pairs%20Whose%20Sum%20is%20Less%20than%20Target
namespace method2 {
class Solution {
 public:
  int countPairs(vector<int>& nums, int target) {
    int ans = 0;

    for (int i = 0; i < nums.size(); ++i)
      // 从 i 的后一项开始，保证 i 与 j 不重合，同一对位置也不会交换次序再查一次。
      for (int j = i + 1; j < nums.size(); ++j)
        if (nums[i] + nums[j] < target)
          ++ans;

    return ans;
  }
};
}

// 解法 3 · 排序, 双指针
// 时间 O(nlogn)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/count-pairs-whose-sum-is-less-than-target.cpp
namespace method3 {
// Time:  O(nlogn)
// Space: O(1)

// sort, two pointers
class Solution {
public:
    int countPairs(vector<int>& nums, int target) {
        sort(begin(nums), end(nums));
        int result = 0;
        int left = 0, right = size(nums) - 1;
        // 当 left 和 right 指向同一位置，循环结束。检查这最后一个位置的结果如何确定。
        while (left < right) {
            if (nums[left] + nums[right] < target) {
                result += right - left;
                ++left;
            } else {
                --right;
            }
        }
        return result;
    }
};
}

using Solution = method1::Solution;

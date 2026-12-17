// LeetCode 2560 · 打家劫舍 IV / House Robber IV · Medium
// 配套笔记  ../LT_2560_二分查找_打家劫舍_IV.md
// 手算样例 1（参数列表 → 参考结果）  [[2,3,5,9],2] → 5
// 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
// 04_二分查找 / 02_答案二分 · 全局 #570
// https://leetcode.cn/problems/house-robber-iv/
// 二分查找 + 贪心
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2560.House%20Robber%20IV/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 二分查找 + 贪心
// 能力定义为所偷房屋金额的最大值，房屋不能相邻，要偷至少 $k$ 间并最小化该能力。枚举子集在 $n≤ 10^5$ 下不可行。 能力 $x$ 越大越容易凑满 $k$ 间，故对 $x$ 二分。检验时从左到右贪心：金额不超过 $x$ 且与上一间不相邻就偷，能偷满 $k$ 则 $x$ 可行。 $bisect\_left$ 给出最小可行能力。 题目求的是窃贼的最小窃取能力，我们可以二分枚举窃贼的窃取能力，对于枚举的能力 $x$，我们可以通过贪心的方式判断窃贼是否能够窃取至少 $k$ 间房屋，具体地，我们从左到右遍历数组，对于当前遍历到的房屋 $i$，如果 $nums[i] ≤ x$ 且 $i$ 与上一个窃取的房屋的下标之差大于 $1$，则窃贼可以窃取房屋 $i$，否则窃贼不能窃取房屋 $i$。
// 时间复杂度 O(n log m)，空间复杂度 O(1)。其中 n 和 m 分别是数组 nums 的长度和数组 nums 中的最大值。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2560.House%20Robber%20IV/README.md
namespace method1 {
class Solution {
public:
    int minCapability(vector<int>& nums, int k) {
        auto f = [&](int x) {
            int cnt = 0, j = -2;
            for (int i = 0; i < nums.size(); ++i) {
                if (nums[i] > x || i == j + 1) {
                    continue;
                }
                ++cnt;
                j = i;
            }
            return cnt >= k;
        };
        int left = 0, right = *max_element(nums.begin(), nums.end());
        while (left < right) {
            // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            int mid = (left + right) >> 1;
            if (f(mid)) {
                // 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                right = mid;
            } else {
                // 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                left = mid + 1;
            }
        }
        return left;
    }
};
}

// 解法 2 · 二分+动态规划
// 说，有个小偷公司，给小偷定的 KPI 是偷至少 $k$ 间房子，要求偷的房子不能相邻。 张三作为其中的一个小偷，他不想偷太多，否则一不小心就「数额巨大」，这可太刑了。所以张三计划，在他偷过的房子中，偷走的最大金额要尽量地小。 这个最小值是多少呢？ 给定数组 $nums$，从中选择一个长度至少为 $k$ 的子序列 $A$，要求 $A$ 中没有任何元素在 $nums$ 中是相邻的。 最小化 $max(A)$。 有关二分的三种写法，请看【基础算法精讲 04】。本文采用开区间写法。 看到「最大化最小值」或者「最小化最大值」就要想到二分答案，这是一个固定的套路。 对于本题，「偷走的最大金额」越小，能偷的房子就越少，反之越多。例如 $nums=[1,4,2,3]$，在最大金额为 $2$ 时，$nums$ 中只有 $1$ 和 $2$ 是可以偷的；在最大金额为 $4$ 时，$nums$ 中 $1,2,3,4$ 都可以偷。
// 参数二分最多 O(log(R+1)) 轮，R 是候选值域宽度。每轮线性检查 n 项，时间 O(n log(R+1))，计数变量 O(1)，若排序另有预处理。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/331/c/README.md
namespace method2 {
class Solution {
    bool check(vector<int> &nums, int k, int mx) {
        int f0 = 0, f1 = 0;
        for (int x: nums) {
            if (x > mx) {
                f0 = f1;
            } else {
                int tmp = f1;
                // 1. f1 是滚动维护的历史最大值。新候选 f0 + 1 不能改进时保留原值。
                f1 = max(f1, f0 + 1);
                f0 = tmp;
            }
        }
        return f1 >= k;
    }

public:
    int minCapability(vector<int> &nums, int k) {
        int left = 0, right = *max_element(nums.begin(), nums.end());
        while (left + 1 < right) { // 开区间写法
            // 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            int mid = left + (right - left) / 2;
            (check(nums, k, mid) ? right : left) = mid;
        }
        return right;
    }
};
}

// 解法 3 · 二分查找
// 时间 O(log (max(nums) - min(nums)))，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2560.%20House%20Robber%20IV
namespace method3 {
class Solution {
 public:
  int minCapability(vector<int>& nums, int k) {
    int l = ranges::min(nums);
    int r = ranges::max(nums);

    while (l < r) {
      const int m = (l + r) / 2;
      if (numStolenHouses(nums, m) >= k)
        r = m;
      else
        // 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
        l = m + 1;
    }

    return l;
  }

 private:
  int numStolenHouses(const vector<int>& nums, int capacity) {
    int stolenHouses = 0;
    for (int i = 0; i < nums.size(); ++i)
      if (nums[i] <= capacity) {
        ++stolenHouses;
        ++i;
      }
    return stolenHouses;
  }
};
}

using Solution = method1::Solution;

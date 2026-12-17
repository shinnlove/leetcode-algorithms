// LeetCode 1283 · 使结果不超过阈值的最小除数 / Find the Smallest Divisor Given a Threshold · Medium
// 配套笔记  ../LT_1283_二分查找_使结果不超过阈值的最小除数.md
// 除数越大向上取整的总和越小。
// 手算样例 1（参数列表 → 参考结果）  [[1,2,5,9],6] → 5
// 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
// 04_二分查找 / 02_答案二分 · 全局 #390
// https://leetcode.cn/problems/find-the-smallest-divisor-given-a-threshold/
// 二分查找
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1283.Find%20the%20Smallest%20Divisor%20Given%20a%20Threshold/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 二分查找
// 除数越大，向上取整之和越小，存在单调性。 $n ≤ 5× 10^4$，枚举除数不可行。在 $[1,max nums]$ 上二分最小 $v$，使 $\sum ⌈ nums_i/v ⌉ ≤ threshold$。判定一遍线性扫描。 我们注意到，对于一个数字 $v$，如果将 $nums$ 中的每个数字都除以 $v$ 的结果之和小于等于 $threshold$，那么所有大于 $v$ 的值都满足条件。这存在着单调性，因此我们可以使用二分查找的方法找到最小的满足条件的 $v$。 我们定义二分查找的左边界 $l=1$, $r=max(nums)$，每次取 $mid=(l+r)/2$，计算 $nums$ 中每个数字除以 $mid$ 的结果之和 $s$，如果 $s$ 小于等于 $threshold$，那么说明 $mid$ 满足条件，我们将 $r$ 更新为 $mid$，否则将 $l$ 更新为 $mid+1$。 最后返回 $l$ 即可。
// 时间复杂度 O(n log M)，空间复杂度 O(1)。其中 n 是数组 nums 的长度，而 M 是数组 nums 中的最大值。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1283.Find%20the%20Smallest%20Divisor%20Given%20a%20Threshold/README.md
namespace method1 {
class Solution {
public:
    int smallestDivisor(vector<int>& nums, int threshold) {
        int l = 1;
        int r = *max_element(nums.begin(), nums.end());
        while (l < r) {
            // 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            int mid = (l + r) >> 1;
            int s = 0;
            for (int x : nums) {
                s += (x + mid - 1) / mid;
            }
            if (s <= threshold) {
                // 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                r = mid;
            } else {
                // 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                l = mid + 1;
            }
        }
        return l;
    }
};
}

// 解法 2 · 二分查找、双指针
// 时间 O(nlogmax(nums))，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1283.%20Find%20the%20Smallest%20Divisor%20Given%20a%20Threshold
namespace method2 {
class Solution {
 public:
  int smallestDivisor(vector<int>& nums, int threshold) {
    int l = 1;
    int r = ranges::max(nums);

    while (l < r) {
      const int m = (l + r) / 2;
      if (sumDivision(nums, m) <= threshold)
        r = m;
      else
        // 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
        l = m + 1;
    }

    return l;
  }

 private:
  int sumDivision(const vector<int>& nums, int m) {
    int sum = 0;
    for (const int num : nums)
      sum += (num - 1) / m + 1;
    return sum;
  }
};
}

using Solution = method1::Solution;

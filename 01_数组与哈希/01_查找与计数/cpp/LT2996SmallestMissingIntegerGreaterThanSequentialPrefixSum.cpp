// LeetCode 2996 · 大于等于顺序前缀和的最小缺失整数 / Smallest Missing Integer Greater Than Sequential Prefix Sum · Easy
// 配套笔记  ../LT_2996_数组与哈希_大于等于顺序前缀和的最小缺失整数.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,2,5]] → 6
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #946
// https://leetcode.cn/problems/smallest-missing-integer-greater-than-sequential-prefix-sum/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2996.Smallest%20Missing%20Integer%20Greater%20Than%20Sequential%20Prefix%20Sum/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 最长顺序前缀是从下标 $0$ 起的连续递增段，其和为 $s$，再找不在数组中的最小 $≥ s$ 的整数。 $n ≤ 50$，先扫描前缀和，再用集合判断 $s,s+1,\ldots$ 是否出现。 值域很小，线性递增即可碰到缺口。 我们先求出数组 $nums$ 的最长顺序前缀和 $s$，然后从 $s$ 开始枚举整数 $x$，如果 $x$ 不在数组 $nums$ 中，那么 $x$ 就是答案。 由于题目中 $nums[i] ≤ 50$，我们可以用一个长度为 $51$ 的数组（或者哈希表）来记录数组中出现过的整数，从而快速判断一个整数是否在数组 $nums$ 中。
// 时间复杂度 O(n + M)，空间复杂度 O(M)。其中 n 是数组 nums 的长度，而 M 是数组元素的上限，本题中 M = 51。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2996.Smallest%20Missing%20Integer%20Greater%20Than%20Sequential%20Prefix%20Sum/README.md
namespace method1 {
class Solution {
public:
    int missingInteger(vector<int>& nums) {
        int s = nums[0];
        for (int j = 1; j < nums.size() && nums[j] == nums[j - 1] + 1; ++j) {
            // 本轮对 s 的贡献是 nums[j]。手推时保留累加前后的两个值，检查是否多算了一次。
            s += nums[j];
        }

        const int m = 51;
        bool st[m] = {};
        for (int x : nums) {
            st[x] = true;
        }

        while (s < m && st[s]) {
            ++s;
        }
        return s;
    }
};
}

// 解法 2 · 哈希集合
// 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2996.%20Smallest%20Missing%20Integer%20Greater%20Than%20Sequential%20Prefix%20Sum
namespace method2 {
class Solution {
 public:
  int missingInteger(vector<int>& nums) {
    const unordered_set<int> numsSet{nums.begin(), nums.end()};
    int ans = nums[0];

    for (int i = 1; i < nums.size(); ++i) {
      if (nums[i] != nums[i - 1] + 1)
        break;
      // 本轮对 ans 的贡献是 nums[i]。手推时保留累加前后的两个值，检查是否多算了一次。
      ans += nums[i];
    }

    while (numsSet.contains(ans))
      ++ans;

    return ans;
  }
};
}

using Solution = method1::Solution;

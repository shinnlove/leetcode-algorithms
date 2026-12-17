// LeetCode 2918 · 数组的最小相等和 / Minimum Equal Sum of Two Arrays After Replacing Zeros · Medium
// 配套笔记  ../LT_2918_贪心_数组的最小相等和.md
// 手算样例 1（参数列表 → 参考结果）  [[3,2,0,1,0],[6,5,0]] → 12
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1409
// https://leetcode.cn/problems/minimum-equal-sum-of-two-arrays-after-replacing-zeros/
// 分情况讨论
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2918.Minimum%20Equal%20Sum%20of%20Two%20Arrays%20After%20Replacing%20Zeros/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 分情况讨论
// 每个 $0$ 至少换成 $1$，故两数组可达和的下界分别是把 $0$ 都看成 $1$ 后的 $s_1,s_2$。若无 $0$，和便固定，无法再抬升。 不妨设 $s_1 ≤ s_2$。相等则答案即该值；若 $s_1 < s_2$，则较小一侧必须仍有 $0$ 才能补齐到 $s_2$，否则无解。把零个数与求和一并扫描即可判定。
// 时间复杂度 O(n + m)，空间复杂度 O(1)。其中 n 和 m 分别是数组 nums1 和 nums2 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2918.Minimum%20Equal%20Sum%20of%20Two%20Arrays%20After%20Replacing%20Zeros/README.md
namespace method1 {
class Solution {
public:
    long long minSum(vector<int>& nums1, vector<int>& nums2) {
        long long s1 = 0, s2 = 0;
        bool hasZero = false;
        for (int x : nums1) {
            hasZero |= x == 0;
            s1 += max(x, 1);
        }
        for (int x : nums2) {
            s2 += max(x, 1);
        }
        // 边界自测  令 s1 恰好等于 s2，不会进入这一分支。若改变比较符号，最小反例是什么？
        if (s1 > s2) {
            return minSum(nums2, nums1);
        }
        if (s1 == s2) {
            return s1;
        }
        return hasZero ? s2 : -1;
    }
};
}

// 解法 2 · 前缀和
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2918.%20Minimum%20Equal%20Sum%20of%20Two%20Arrays%20After%20Replacing%20Zeros
namespace method2 {
class Solution {
 public:
  long long minSum(vector<int>& nums1, vector<int>& nums2) {
    const long sum1 = accumulate(nums1.begin(), nums1.end(), 0L);
    const long sum2 = accumulate(nums2.begin(), nums2.end(), 0L);
    const int zero1 = ranges::count(nums1, 0);
    const int zero2 = ranges::count(nums2, 0);
    if (zero1 == 0 && sum1 < sum2 + zero2)
      return -1;
    if (zero2 == 0 && sum2 < sum1 + zero1)
      return -1;
    return max(sum1 + zero1, sum2 + zero2);
  }
};
}

using Solution = method1::Solution;

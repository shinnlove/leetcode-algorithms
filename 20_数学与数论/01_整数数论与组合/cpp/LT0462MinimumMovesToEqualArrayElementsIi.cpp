// LeetCode 462 · 最小操作次数使数组元素相等 II / Minimum Moves to Equal Array Elements II · Medium
// 配套笔记  ../LT_0462_数学与数论_最小操作次数使数组元素相等_II.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3]] → 2
// 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
// 20_数学与数论 / 01_整数数论与组合 · 全局 #1557
// https://leetcode.cn/problems/minimum-moves-to-equal-array-elements-ii/
// 排序 + 中位数、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0462.Minimum%20Moves%20to%20Equal%20Array%20Elements%20II/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/462.%20Minimum%20Moves%20to%20Equal%20Array%20Elements%20II
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 排序 + 中位数
// 每次把一个数加一或减一，求变成相等的最少次数。目标值若选两端，距离之和会变大。 一维点到汇合点的距离之和在中位数处最小：两端点到汇合点的贡献是常数，问题缩小到内部点。排序后取中位数，累加绝对差。 不必关心最终值是奇数长度的正中还是偶数长度的两个中位之一，二者距离和相同。
// 时间复杂度 O(n log n)，空间复杂度 O(log n)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0462.Minimum%20Moves%20to%20Equal%20Array%20Elements%20II/README.md
namespace method1 {
class Solution {
public:
    int minMoves2(vector<int>& nums) {
        // 1. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sort(nums.begin(), nums.end());
        int k = nums[nums.size() >> 1];
        int ans = 0;
        for (int& v : nums) {
            // 2. 本轮对 ans 的贡献是 abs(v - k)。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += abs(v - k);
        }
        return ans;
    }
};
}

// 解法 2 · 前缀和
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/462.%20Minimum%20Moves%20to%20Equal%20Array%20Elements%20II
namespace method2 {
class Solution {
 public:
  int minMoves2(vector<int>& nums) {
    const int n = nums.size();
    nth_element(nums.begin(), nums.begin() + n / 2, nums.end());
    const int median = nums[n / 2];
    return accumulate(nums.begin(), nums.end(), 0, [&](int acc, int num) {
      return acc + abs(num - median);
    });
  }
};
}

// 解法 3 · 排序
// 给定数组 $nums$，每次操作，可以把其中一个数加一或者减一。把 $nums$ 的所有数都变成一样的，最少要操作多少次？ 定理：把所有数都变成 $nums$ 的中位数是最优的。 证明。 无论 $n$ 是奇数还是偶数，中位数的下标都可以取 $≤ft⌊\dfrac{n}{2}\right⌋$。 算法： 1. 计算 $nums$ 的中位数 $median$。可以排序，也可以用快速选择算法（见 C++）。 2. 计算 $|nums_i - median|$ 的总和，即为答案。
// 时间复杂度：O(nlog n) 或 O(n)，其中 n 是 nums 的长度。用快速选择算法可以做到 O(n)，见 C++、Rust 代码。 空间复杂度：O(1)。忽略排序时的栈开销。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/problems/462.md
namespace method3 {
class Solution {
public:
    int minMoves2(vector<int>& nums) {
        int m = nums.size() / 2;
        ranges::nth_element(nums, nums.begin() + m);
        int median = nums[m];

        int ans = 0;
        for (int x : nums) {
            // 本轮对 ans 的贡献是 abs(x - median)。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += abs(x - median);
        }
        return ans;
    }
};
}

using Solution = method1::Solution;

// LeetCode 413 · 等差数列划分 / Arithmetic Slices · Medium
// 配套笔记  ../LT_0413_动态规划_等差数列划分.md
// 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4]] → 3
// 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
// 11_动态规划 / 01_线性递推 · 全局 #537
// https://leetcode.cn/problems/arithmetic-slices/
// 遍历计数、$O(n)$ space
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0413.Arithmetic%20Slices/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/413.%20Arithmetic%20Slices
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 遍历计数
// 枚举所有长度至少为 $3$ 的子数组再验公差，需要 $O(n^2)$。 $n≤ 5000$ 勉强可行，但相邻公差一旦确定，整段贡献可以闭式累加。 一次扫描维护当前公差与连续段内新增切片数 $cnt$：公差不变则 $cnt$ 加一并计入答案，否则重置。 长度为 $L$ 的等差段恰好贡献 $1+2+…+(L-2)$ 个切片，边走边加 $cnt$ 即完成求和。 我们用 $d$ 表示当前相邻两个元素的差值，用 $cnt$ 表示当前等差数列的长度，初始时 $d = 3000$, $cnt = 2$。 遍历数组 `nums`，对于相邻的两个元素 $a$ 和 $b$，如果 $b - a = d$，则说明当前元素 $b$ 也属于当前等差数列，此时 $cnt$ 自增 1；否则说明当前元素 $b$ 不属于当前等差数列，此时更新 $d = b - a$，且 $cnt = 2$。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0413.Arithmetic%20Slices/README.md
namespace method1 {
class Solution {
public:
    int numberOfArithmeticSlices(vector<int>& nums) {
        int ans = 0, cnt = 0;
        int d = 3000;
        for (int i = 0; i < nums.size() - 1; ++i) {
            if (nums[i + 1] - nums[i] == d) {
                ++cnt;
            } else {
                d = nums[i + 1] - nums[i];
                cnt = 0;
            }
            // 本轮对 ans 的贡献是 cnt。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += cnt;
        }
        return ans;
    }
};
}

// 解法 2 · $O(n)$ space
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/413.%20Arithmetic%20Slices
namespace method2 {
class Solution {
 public:
  int numberOfArithmeticSlices(vector<int>& nums) {
    int ans = 0;
    int dp = 0;  // the number of arithmetic slices ending in index i

    for (int i = 2; i < nums.size(); ++i)
      if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2])
        // 本轮对 ans 的贡献是 ++dp。手推时保留累加前后的两个值，检查是否多算了一次。
        ans += ++dp;
      else
        dp = 0;

    return ans;
  }
};
}

// 解法 3 · $O(1)$ space
// 推演 dp[i] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/413.%20Arithmetic%20Slices
namespace method3 {
class Solution {
 public:
  int numberOfArithmeticSlices(vector<int>& nums) {
    const int n = nums.size();
    if (n < 3)
      return 0;

    // 分开记录 dp 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
    vector<int> dp(
        n);  // dp[i] := the number of arithmetic slices ending in index i

    for (int i = 2; i < nums.size(); ++i)
      if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2])
        dp[i] = dp[i - 1] + 1;

    return accumulate(dp.begin(), dp.end(), 0);
  }
};
}

using Solution = method1::Solution;

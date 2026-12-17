// LeetCode 3354 · 使数组元素等于零 / Make Array Elements Equal to Zero · Easy
// 配套笔记  ../LT_3354_前后缀与差分_使数组元素等于零.md
// 手算样例 1（参数列表 → 参考结果）  [[1,0,2,0,3]] → 2
// 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
// 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #926
// https://leetcode.cn/problems/make-array-elements-equal-to-zero/
// 枚举 + 前缀和、$O(n)$ space
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3354.Make%20Array%20Elements%20Equal%20to%20Zero/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3354.%20Make%20Array%20Elements%20Equal%20to%20Zero
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 枚举 + 前缀和
// 从某个 $0$ 出发，遇到正数则减一并转向，问有多少起点与初始方向能使数组归零。 $n$ 允许线性枚举每个 $0$。 过程等价于左右两侧的总和需要匹配：左右相等则可朝任一方向；相差 $1$ 时只能先走向较大的一侧。 用前缀和 $l$ 与总和 $s$ 在一次遍历中判断每个 $0$，避免模拟每次移动。 假设我们初始向左移动，遇到了一个非零元素，那么我们就需要将这个元素减一，然后改变移动方向，继续移动。 因此，我们可以维护每个零值元素左侧的元素和 $l$，右侧元素的和 $s - l$。如果 $l = s - l$，即左侧元素和等于右侧元素和，那么我们可以选择当前零值元素，向左或向右移动，答案加 $2$；如果 $|l - (s - l)| = 1$，此时如果左侧元素和更大，那么我们可以选择当前零值元素，向左移动，答案加 $1$，如果右侧元素和更大，那么我们可以选择当前零值元素，向右移动，答案加 $1$。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3354.Make%20Array%20Elements%20Equal%20to%20Zero/README.md
namespace method1 {
class Solution {
public:
    int countValidSelections(vector<int>& nums) {
        int s = accumulate(nums.begin(), nums.end(), 0);
        int ans = 0, l = 0;
        for (int x : nums) {
            if (x) {
                l += x;
            } else if (l * 2 == s) {
                // 本轮对 ans 的贡献是 2。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += 2;
            } else if (abs(l * 2 - s) <= 1) {
                ++ans;
            }
        }
        return ans;
    }
};
}

// 解法 2 · $O(n)$ space
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3354.%20Make%20Array%20Elements%20Equal%20to%20Zero
namespace method2 {
class Solution {
 public:
  int countValidSelections(vector<int>& nums) {
    int ans = 0;
    int prefix = 0;
    int suffix = accumulate(nums.begin(), nums.end(), 0);

    for (int i = 0; i < nums.size(); ++i) {
      suffix -= nums[i];
      prefix += nums[i];
      if (nums[i] > 0)
        continue;
      if (prefix == suffix)
        ans += 2;  // Go to either direction.
      if (abs(prefix - suffix) == 1)
        ans += 1;  // Go to the direction with the larger sum.
    }

    return ans;
  }
};
}

// 解法 3 · 逐项维护状态
// 每打掉一个砖块，小球的移动方向就要反向，所以要想打掉所有砖块，起始位置左右的砖块个数之差不能超过 $1$。 设整个数组的元素和为 $total$。遍历数组的同时，维护前缀和 $pre$。 如果 $nums[i]=0$，那么这个位置可以是起始位置吗？分类讨论： - 如果前缀和 $pre$ 等于后缀和 $total-pre$，那么小球初始方向可以向左，也可以向右，答案加 $2$。 - 如果前缀和比后缀和多 $1$，那么小球初始方向必须向左，才能打掉所有砖块，答案加 $1$。 - 如果前缀和比后缀和少 $1$，那么小球初始方向必须向右，才能打掉所有砖块，答案加 $1$。 - 其余情况，不能是起始位置。
// 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
// 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/424/a/README.md
namespace method3 {
class Solution {
public:
    int countValidSelections(vector<int>& nums) {
        int total = reduce(nums.begin(), nums.end());
        int ans = 0, pre = 0;
        for (int x : nums) {
            if (x) {
                pre += x;
            } else if (pre * 2 == total) {
                // 本轮对 ans 的贡献是 2。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += 2;
            } else if (abs(pre * 2 - total) == 1) {
                ans++;
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;

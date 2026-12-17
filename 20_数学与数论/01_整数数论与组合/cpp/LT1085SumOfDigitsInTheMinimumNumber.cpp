// LeetCode 1085 · 最小元素各数位之和 / Sum of Digits in the Minimum Number · Easy
// 配套笔记  ../LT_1085_数学与数论_最小元素各数位之和.md
// 手算样例 1（参数列表 → 参考结果）  [[34,23,1,24,75,33,54,8]] → 0
// 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
// 20_数学与数论 / 01_整数数论与组合 · 全局 #1950
// https://leetcode.cn/problems/sum-of-digits-in-the-minimum-number/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1085.Sum%20of%20Digits%20in%20the%20Minimum%20Number/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 只需最小值的数位和的奇偶：和为偶数返回 $1$，奇数返回 $0$。先线性找最小，再按位取模累加。 数位和 $s$ 的最低位即奇偶， $s\&1$ 为 $1$ 时返回 $0$，因此答案为 $s\&1\oplus 1$。 不必把数字转成字符串。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1085.Sum%20of%20Digits%20in%20the%20Minimum%20Number/README.md
namespace method1 {
class Solution {
public:
    int sumOfDigits(vector<int>& nums) {
        int x = *min_element(nums.begin(), nums.end());
        int s = 0;
        for (; x > 0; x /= 10) {
            s += x % 10;
        }
        return s & 1 ^ 1;
    }
};
}

using Solution = method1::Solution;

// LeetCode 2769 · 找出最大的可达成数字 / Find the Maximum Achievable Number · Easy
// 配套笔记  ../LT_2769_数学与数论_找出最大的可达成数字.md
// 手算样例 1（参数列表 → 参考结果）  [4,1] → 6
// 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
// 20_数学与数论 / 01_整数数论与组合 · 全局 #1276
// https://leetcode.cn/problems/find-the-maximum-achievable-number/
// 数学
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2769.Find%20the%20Maximum%20Achievable%20Number/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 数学
// 一次操作让 $x$ 与 $num$ 朝相反方向各走 $1$，最多 $t$ 次，求能与 $num$ 相等的最大 $x$。模拟逐步逼近没有必要。 每次操作把 $x-num$ 缩小 $2$，故最大可行的 $x$ 为 $num+2t$。
// 时间复杂度 O(1)，空间复杂度 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2769.Find%20the%20Maximum%20Achievable%20Number/README.md
namespace method1 {
class Solution {
public:
    int theMaximumAchievableX(int num, int t) {
        return num + t * 2;
    }
};
}

using Solution = method1::Solution;

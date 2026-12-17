// LeetCode 2520 · 统计能整除数字的位数 / Count the Digits That Divide a Number · Easy
// 配套笔记  ../LT_2520_数学与数论_统计能整除数字的位数.md
// 手算样例 1（参数列表 → 参考结果）  [7] → 1
// 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
// 20_数学与数论 / 01_整数数论与组合 · 全局 #984
// https://leetcode.cn/problems/count-the-digits-that-divide-a-number/
// 枚举
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2520.Count%20the%20Digits%20That%20Divide%20a%20Number/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 枚举
// 统计 $num$ 中能整除自身的数位个数。 $num$ 至多十位，枚举每一位即可。 用除十取余依次取出数位 $val$，判断 $num \bmod val = 0$。题目保证不含 $0$，故无需处理除零。 我们直接枚举整数 $num$ 的每一位上的数 $val$，若 $val$ 能够整除 $num$，那么答案加一。 枚举结束后，返回答案即可。
// 时间复杂度 O(log num)，空间复杂度 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2520.Count%20the%20Digits%20That%20Divide%20a%20Number/README.md
namespace method1 {
class Solution {
public:
    int countDigits(int num) {
        int ans = 0;
        for (int x = num; x > 0; x /= 10) {
            if (num % (x % 10) == 0) {
                ++ans;
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;

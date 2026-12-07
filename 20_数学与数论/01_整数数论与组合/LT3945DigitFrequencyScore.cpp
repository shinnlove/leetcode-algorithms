// LeetCode 3945 · 计算数字频率得分 / Digit Frequency Score · Easy
// 20_数学与数论 / 01_整数数论与组合 · 全局 #1597
// https://leetcode.cn/problems/digit-frequency-score/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3900-3999/3945.Digit%20Frequency%20Score/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 题面将得分定义为各位数字之和。不断对 $10$ 取模并整除，累加余数即可，直至 $n$ 变为 $0$。 位数为 $O(log n)$，无需转字符串。
// 时间复杂度 O(log n)，空间复杂度 O(1)。其中 log n 是数字 n 的位数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3900-3999/3945.Digit%20Frequency%20Score/README.md
namespace method1 {
class Solution {
public:
    int digitFrequencyScore(int n) {
        int ans = 0;
        for (; n > 0; n /= 10) {
            ans += n % 10;
        }
        return ans;
    }
};
}

using Solution = method1::Solution;

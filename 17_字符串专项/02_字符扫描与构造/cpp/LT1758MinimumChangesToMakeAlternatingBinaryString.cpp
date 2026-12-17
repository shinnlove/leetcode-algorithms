// LeetCode 1758 · 生成交替二进制字符串的最少操作数 / Minimum Changes To Make Alternating Binary String · Easy
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #1600
// https://leetcode.cn/problems/minimum-changes-to-make-alternating-binary-string/
// 一次遍历
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1758.Minimum%20Changes%20To%20Make%20Alternating%20Binary%20String/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 一次遍历
// 目标只有两种交替串： $0101\ldots$ 与 $1010\ldots$。对其中一种的修改次数为 $cnt$，另一种恰为 $n-cnt$。 一次遍历统计与 $0101\ldots$ 的差异，答案取 $cnt$ 与 $n-cnt$ 的较小者。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1758.Minimum%20Changes%20To%20Make%20Alternating%20Binary%20String/README.md
namespace method1 {
class Solution {
public:
    int minOperations(string s) {
        int cnt = 0, n = s.size();
        for (int i = 0; i < n; ++i) cnt += s[i] != "01"[i & 1];
        return min(cnt, n - cnt);
    }
};
}

using Solution = method1::Solution;

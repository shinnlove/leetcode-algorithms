// LeetCode 2575 · 找出字符串的可整除数组 / Find the Divisibility Array of a String · Medium
// 配套笔记  ../LT_2575_字符串专项_找出字符串的可整除数组.md
// 手算样例 1（参数列表 → 参考结果）  ["998244353",3] → [1,1,0,0,0,1,1,0,0]
// 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #1510
// https://leetcode.cn/problems/find-the-divisibility-array-of-a-string/
// 遍历 + 取模
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2575.Find%20the%20Divisibility%20Array%20of%20a%20String/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 遍历 + 取模
// 判断每个前缀表示的整数能否被 $m$ 整除。前缀长度达 $10^5$，不能真的构造大整数。 模运算可递推： $x≤ftarrow (10x+d)\bmod m$。当前余数为 $0$ 则该位记 $1$，否则记 $0$。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 word 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2575.Find%20the%20Divisibility%20Array%20of%20a%20String/README.md
namespace method1 {
class Solution {
public:
    vector<int> divisibilityArray(string word, int m) {
        vector<int> ans;
        long long x = 0;
        for (char& c : word) {
            x = (x * 10 + c - '0') % m;
            ans.push_back(x == 0 ? 1 : 0);
        }
        return ans;
    }
};
}

using Solution = method1::Solution;

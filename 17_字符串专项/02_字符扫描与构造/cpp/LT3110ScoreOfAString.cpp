// LeetCode 3110 · 字符串的分数 / Score of a String · Easy
// 配套笔记  ../LT_3110_字符串专项_字符串的分数.md
// 手算样例 1（参数列表 → 参考结果）  ["hello"] → 13
// 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #877
// https://leetcode.cn/problems/score-of-a-string/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3110.Score%20of%20a%20String/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 分数定义为相邻字符 ASCII 差的绝对值之和，定义本身已是一遍线性扫描。 $n$ 的规模下无需预处理或分段。相邻对互不依赖，直接累加即可。 因此对 $s$ 的相邻字符取 `ord` 后求绝对差并求和。时间和额外空间均为线性与常数。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3110.Score%20of%20a%20String/README.md
namespace method1 {
class Solution {
public:
    int scoreOfString(string s) {
        int ans = 0;
        for (int i = 1; i < s.size(); ++i) {
            ans += abs(s[i] - s[i - 1]);
        }
        return ans;
    }
};
}

using Solution = method1::Solution;

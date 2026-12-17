// LeetCode 161 · 相隔为 1 的编辑距离 / One Edit Distance · Medium
// 配套笔记  ../LT_0161_双指针_相隔为_1_的编辑距离.md
// 手算样例 1（参数列表 → 参考结果）  ["ab","acb"] → true
// 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
// 02_双指针 / 01_相向与同向指针 · 全局 #1971
// https://leetcode.cn/problems/one-edit-distance/
// 分情况讨论
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0161.One%20Edit%20Distance/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 分情况讨论
// 判断能否用恰好一次插入、删除或替换把 $s$ 变成 $t$。长度差超过 $1$ 则不可能。 $n≤ 10^4$。先保证 $s$ 不短于 $t$，扫到第一处不同：等长则比较后面是否相同（替换），不等长则比较 $s$ 删掉该字符后是否等于 $t$ 剩余（删除）。全部相同则只能是 $s$ 恰好比 $t$ 多一个字符。
// 时间复杂度 O(m)，空间复杂度 O(1)。其中 m 为字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0161.One%20Edit%20Distance/README.md
namespace method1 {
class Solution {
public:
    bool isOneEditDistance(string s, string t) {
        int m = s.size(), n = t.size();
        if (m < n) return isOneEditDistance(t, s);
        if (m - n > 1) return false;
        for (int i = 0; i < n; ++i) {
            if (s[i] != t[i]) {
                if (m == n) return s.substr(i + 1) == t.substr(i + 1);
                return s.substr(i + 1) == t.substr(i);
            }
        }
        return m == n + 1;
    }
};
}

using Solution = method1::Solution;

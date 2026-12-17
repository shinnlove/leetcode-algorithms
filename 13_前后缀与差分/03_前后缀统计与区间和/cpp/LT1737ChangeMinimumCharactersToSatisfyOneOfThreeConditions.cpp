// LeetCode 1737 · 满足三条件之一需改变的最少字符数 / Change Minimum Characters to Satisfy One of Three Conditions · Medium
// 配套笔记  ../LT_1737_前后缀与差分_满足三条件之一需改变的最少字符数.md
// 手算样例 1（参数列表 → 参考结果）  ["aba","caa"] → 2
// 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
// 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #1797
// https://leetcode.cn/problems/change-minimum-characters-to-satisfy-one-of-three-conditions/
// 计数 + 枚举
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1737.Change%20Minimum%20Characters%20to%20Satisfy%20One%20of%20Three%20Conditions/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 计数 + 枚举
// 三种目标：整段 $a$ 严格小于整段 $b$、相反、或两串都变成同一字母。字母只有 $26$ 个，可枚举分界或目标字母。 先计数。第三种对每个字母 $c$ 统计两串中非 $c$ 的个数。前两种枚举分界 $c$，把一侧全部改到 $c$ 之前、另一侧改到 $c$ 及之后。 三种最小值即为答案。
// 时间复杂度 O(m + n + C^2)。其中 m 和 n 分别为字符串 a 和 b 的长度，而 C 为字符集大小。本题中 C = 26。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1737.Change%20Minimum%20Characters%20to%20Satisfy%20One%20of%20Three%20Conditions/README.md
namespace method1 {
class Solution {
public:
    int minCharacters(string a, string b) {
        int m = a.size(), n = b.size();
        vector<int> cnt1(26);
        vector<int> cnt2(26);
        // 1. cnt1 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
        for (char& c : a) ++cnt1[c - 'a'];
        for (char& c : b) ++cnt2[c - 'a'];
        int ans = m + n;
        // 2. ans 是滚动维护的历史最小值。新候选 m + n - cnt1[i] - cnt2[i] 不能改进时保留原值。
        for (int i = 0; i < 26; ++i) ans = min(ans, m + n - cnt1[i] - cnt2[i]);
        auto f = [&](vector<int>& cnt1, vector<int>& cnt2) {
            for (int i = 1; i < 26; ++i) {
                int t = 0;
                for (int j = i; j < 26; ++j) t += cnt1[j];
                for (int j = 0; j < i; ++j) t += cnt2[j];
                // 3. ans 是滚动维护的历史最小值。新候选 t 不能改进时保留原值。
                ans = min(ans, t);
            }
        };
        f(cnt1, cnt2);
        f(cnt2, cnt1);
        return ans;
    }
};
}

using Solution = method1::Solution;

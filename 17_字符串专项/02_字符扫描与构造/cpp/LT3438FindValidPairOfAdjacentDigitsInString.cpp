// LeetCode 3438 · 找到字符串中合法的相邻数字 / Find Valid Pair of Adjacent Digits in String · Easy
// 配套笔记  ../LT_3438_字符串专项_找到字符串中合法的相邻数字.md
// 手算样例 1（参数列表 → 参考结果）  ["2523533"] → "23"
// 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #1833
// https://leetcode.cn/problems/find-valid-pair-of-adjacent-digits-in-string/
// 计数
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3438.Find%20Valid%20Pair%20of%20Adjacent%20Digits%20in%20String/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 计数
// 合法对要求两数字不同，且各自在全串中的出现次数恰好等于该数字本身。 $|s|≤ 100$，先计数再扫相邻对即可。 若边扫边计数，右侧尚未出现的数字会把频次算错。 先用长为 $10$ 的数组统计全局频次，再按从左到右的相邻对检查 $x\neq y$ 且 $cnt[x]=x$、 $cnt[y]=y$，返回第一对。
// 时间复杂度 O(n)，空间复杂度 O(／\Sigma／)。其中 n 为字符串 s 的长度，而 \Sigma 为字符串 s 中出现的字符集，本题中 \Sigma = \{1, 2, \ldots, 9\}。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3438.Find%20Valid%20Pair%20of%20Adjacent%20Digits%20in%20String/README.md
namespace method1 {
class Solution {
public:
    string findValidPair(string s) {
        int cnt[10]{};
        for (char c : s) {
            // cnt 以 c - '0' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++cnt[c - '0'];
        }
        for (int i = 1; i < s.size(); ++i) {
            int x = s[i - 1] - '0';
            int y = s[i] - '0';
            if (x != y && cnt[x] == x && cnt[y] == y) {
                return s.substr(i - 1, 2);
            }
        }
        return "";
    }
};
}

using Solution = method1::Solution;

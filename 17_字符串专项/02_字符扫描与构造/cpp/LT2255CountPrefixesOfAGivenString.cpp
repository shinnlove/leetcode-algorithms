// LeetCode 2255 · 统计是给定字符串前缀的字符串数目 / Count Prefixes of a Given String · Easy
// 配套笔记  ../LT_2255_字符串专项_统计是给定字符串前缀的字符串数目.md
// 手算样例 1（参数列表 → 参考结果）  [["a","b","c","ab","bc","abc"],"abc"] → 3
// 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #1989
// https://leetcode.cn/problems/count-prefixes-of-a-given-string/
// 遍历计数
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2255.Count%20Prefixes%20of%20a%20Given%20String/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 遍历计数
// 统计 $words$ 中有多少个串是 $s$ 的前缀。词数与串长均不超过 $10^3$ 与 $10$，对每个词判断 $s$ 是否以其开头即可，无需字典树。 直接调用 $startswith$，命中则计入。总比较次数与词数乘 $s$ 长度同阶。
// 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m 和 n 分别是数组 words 的长度和字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2255.Count%20Prefixes%20of%20a%20Given%20String/README.md
namespace method1 {
class Solution {
public:
    int countPrefixes(vector<string>& words, string s) {
        int ans = 0;
        for (auto& w : words) {
            ans += s.starts_with(w);
        }
        return ans;
    }
};
}

using Solution = method1::Solution;

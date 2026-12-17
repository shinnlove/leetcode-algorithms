// LeetCode 1400 · 构造 K 个回文字符串 / Construct K Palindrome Strings · Medium
// 配套笔记  ../LT_1400_贪心_构造_K_个回文字符串.md
// 手算样例 1（参数列表 → 参考结果）  ["annabelle",2] → true
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1417
// https://leetcode.cn/problems/construct-k-palindrome-strings/
// 计数
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1400.Construct%20K%20Palindrome%20Strings/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 计数
// 若枚举将 $s$ 划分成 $k$ 段并逐段验证回文，划分方案数随 $n$ 指数增长。 $n,k≤ 10^5$，因此只能依据回文的计数性质直接判定可否构造。 每个回文串至多有一个出现奇数次的字符作为中心，其余字符必须成对出现。 $k$ 个回文串至多消耗 $k$ 个奇数字符；同时每个回文至少占用一个字符，故 $|s|<k$ 时必然不可行。 为此先比较长度与 $k$，再用哈希表统计各字符频次，判断奇数频次的个数是否不超过 $k$。偶对可任意拆分到各串中，不必真正构造。
// 时间复杂度 O(n)，空间复杂度 O(C)。其中 n 是字符串 s 的长度；而 C 是字符集大小，这里 C=26。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1400.Construct%20K%20Palindrome%20Strings/README.md
namespace method1 {
class Solution {
public:
    bool canConstruct(string s, int k) {
        if (s.size() < k) {
            return false;
        }
        int cnt[26]{};
        for (char& c : s) {
            // cnt 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++cnt[c - 'a'];
        }
        int x = 0;
        for (int v : cnt) {
            x += v & 1;
        }
        return x <= k;
    }
};
}

// 解法 2 · 哈希计数
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/construct-k-palindrome-strings.cpp
namespace method2 {
// Time:  O(n)
// Space: O(1)

class Solution {
public:
    bool canConstruct(string s, int k) {
        bitset<26> odd;
        for (const auto& c : s) {
            odd.flip(c - 'a');
        }
        return odd.count() <= k && k <= s.length();
    }
};
}

using Solution = method1::Solution;

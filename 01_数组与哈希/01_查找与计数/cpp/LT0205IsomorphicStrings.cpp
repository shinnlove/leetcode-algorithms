// LeetCode 205 · 同构字符串 / Isomorphic Strings · Easy
// 配套笔记  ../LT_0205_数组与哈希_同构字符串.md
// 字符之间要求双向一一映射。
// 手算样例 1（参数列表 → 参考结果）  ["egg","add"] → true
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #144
// https://leetcode.cn/problems/isomorphic-strings/
// 哈希表或数组
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0205.Isomorphic%20Strings/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表或数组
// 同构要求 $s$ 与 $t$ 的字符一一对应；仅记录单向映射无法发现多对一。两串等长且字符集有限，一遍扫描即可判定。 为此维护 $d_1,d_2$ 分别记录 $s\to t$ 与 $t\to s$，一旦与已有映射冲突则返回否，否则更新后继续。 我们可以用两个哈希表或数组 $d_1$ 和 $d_2$ 记录 $s$ 和 $t$ 中字符的映射关系。 遍历 $s$ 和 $t$，如果 $d_1$ 和 $d_2$ 中对应的字符映射关系不同，则返回 `false`，否则更新 $d_1$ 和 $d_2$ 中对应的字符映射关系。遍历结束，说明 $s$ 和 $t$ 是同构的，返回 `true`。
// 时间复杂度 O(n)，空间复杂度 O(C)。其中 n 为字符串 s 的长度；而 C 为字符集大小，本题中 C = 256。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0205.Isomorphic%20Strings/README.md
namespace method1 {
class Solution {
public:
    bool isIsomorphic(string s, string t) {
        int d1[256]{};
        int d2[256]{};
        int n = s.size();
        for (int i = 0; i < n; ++i) {
            char a = s[i], b = t[i];
            if (d1[a] != d2[b]) {
                return false;
            }
            d1[a] = d2[b] = i + 1;
        }
        return true;
    }
};
}

// 解法 2 · 哈希表 (两次扫描)
// Two strings are isomorphic if there's a one-to-one mapping between their characters. We need to ensure that each character in `s` maps to exactly one character in `t`, and vice versa. A single pass checking only `s -> t` mapping isn't enough because two different characters in `s` could map to the same character in `t`. By running the check twice (once for `(s, t)` and once for `(t, s)`), we guarantee the mapping is bijective.
// 时间: O(n) 空间: O(m)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/isomorphic-strings.md
namespace method2 {
class Solution {
private:
    bool helper(const string& s, const string& t) {
        unordered_map<char, char> map;
        for (int i = 0; i < s.length(); i++) {
            if (map.count(s[i]) && map[s[i]] != t[i]) {
                return false;
            }
            map[s[i]] = t[i];
        }
        return true;
    }

public:
    bool isIsomorphic(string s, string t) {
        return helper(s, t) && helper(t, s);
    }
};
}

using Solution = method1::Solution;

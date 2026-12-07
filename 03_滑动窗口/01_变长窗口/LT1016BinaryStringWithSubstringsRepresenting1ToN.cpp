// LeetCode 1016 · 子串能表示从 1 到 N 数字的二进制串 / Binary String With Substrings Representing 1 To N · Medium
// 03_滑动窗口 / 01_变长窗口 · 全局 #1685
// https://leetcode.cn/problems/binary-string-with-substrings-representing-1-to-n/
// 脑筋急转弯
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1016.Binary%20String%20With%20Substrings%20Representing%201%20To%20N/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 脑筋急转弯
// $n$ 可达 $10^9$，逐个检查 $[1,n]$ 的二进制是否为 $s$ 的子串不可行。 $s$ 长度至多 $1000$，它能提供的互异子串远少于 $10^9$，故 $n>1000$ 时可直接判否。 若整数 $x$ 的二进制出现在 $s$ 中，则 $⌊ x/2⌋$ 相当于去掉最低位，也一定作为子串出现。因此只需验证较大的一半，即 $[⌊ n/2⌋+1,n]$。 在 $n≤ 1000$ 的前提下对这些值调用子串查找即可。
// 时间复杂度 O(m^2 log m)，空间复杂度 O(log n)。其中 m 是字符串 s 的长度，而 n 为题目给定的正整数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1016.Binary%20String%20With%20Substrings%20Representing%201%20To%20N/README.md
namespace method1 {
class Solution {
public:
    bool queryString(string s, int n) {
        if (n > 1000) {
            return false;
        }
        for (int i = n; i > n / 2; --i) {
            string b = bitset<32>(i).to_string();
            b = b.substr(b.find_first_not_of('0'));
            if (s.find(b) == string::npos) {
                return false;
            }
        }
        return true;
    }
};
}

using Solution = method1::Solution;

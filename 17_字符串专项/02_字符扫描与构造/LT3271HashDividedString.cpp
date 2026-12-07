// LeetCode 3271 · 哈希分割字符串 / Hash Divided String · Medium
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #1865
// https://leetcode.cn/problems/hash-divided-string/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3271.Hash%20Divided%20String/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 把 $s$ 每 $k$ 个字符映射成一个字母： $\sum (s_j-a) \bmod 26$。 $n≤ 1000$ 且 $n$ 能被 $k$ 整除，按块模拟即可。 步长 $k$ 切开，块内累加码点再取模，转回字符。线性一遍。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3271.Hash%20Divided%20String/README.md
namespace method1 {
class Solution {
public:
    string stringHash(string s, int k) {
        string ans;
        int n = s.length();
        for (int i = 0; i < n; i += k) {
            int t = 0;
            for (int j = i; j < i + k; ++j) {
                t += s[j] - 'a';
            }
            int hashedChar = t % 26;
            ans += ('a' + hashedChar);
        }
        return ans;
    }
};
}

using Solution = method1::Solution;

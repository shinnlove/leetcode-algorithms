// LeetCode 1446 · 连续字符 / Consecutive Characters · Easy
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #1468
// https://leetcode.cn/problems/consecutive-characters/
// 遍历计数
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1446.Consecutive%20Characters/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 遍历计数
// $n≤ 500$，一遍扫描统计当前相同字符的连续长度 $t$，遇不同字符则重置，维护最大值。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1446.Consecutive%20Characters/README.md
namespace method1 {
class Solution {
public:
    int maxPower(string s) {
        int ans = 1, t = 1;
        for (int i = 1; i < s.size(); ++i) {
            if (s[i] == s[i - 1]) {
                ans = max(ans, ++t);
            } else {
                t = 1;
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;

// LeetCode 2223 · 构造字符串的总得分和 / Sum of Scores of Built Strings · Hard
// 配套笔记  ../LT_2223_二分查找_构造字符串的总得分和.md
// 手算样例 1（参数列表 → 参考结果）  ["babab"] → 9
// 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
// 04_二分查找 / 01_有序查找与边界 · 全局 #1819
// https://leetcode.cn/problems/sum-of-scores-of-built-strings/
// 题解实现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2223.Sum%20of%20Scores%20of%20Built%20Strings/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 前缀和
// 每个前缀添加过程得到的 $s_i$ 其实是 $s$ 的长度为 $i$ 的后缀，其得分是该后缀与 $s$ 本身的最长公共前缀。对每个后缀暴力比较是 $O(n^2)$， $n ≤ 10^5$ 不可接受。 这些 LCP 正是 Z 函数： $z[i]$ 表示 $s[i:]$ 与 $s$ 的最长公共前缀，再补上 $z[0]=n$。线性求出 Z 数组后求和即可。若用字符串哈希，也可对每个起点二分 LCP，时间 $O(n log n)$。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2223.Sum%20of%20Scores%20of%20Built%20Strings/README.md
namespace method1 {
class Solution {
public:
    long long sumScores(string s) {
        int n = s.size();
        vector<int> z(n);
        for (int i = 1, l = 0, r = 0; i < n; ++i) {
            // 边界自测  令 i 恰好等于 r，仍会进入这一分支。若改变比较符号，最小反例是什么？
            if (i <= r) {
                z[i] = min(r - i + 1, z[i - l]);
            }
            while (i + z[i] < n && s[z[i]] == s[i + z[i]]) {
                ++z[i];
            }
            if (i + z[i] - 1 > r) {
                l = i;
                r = i + z[i] - 1;
            }
        }
        return n + accumulate(z.begin(), z.end(), 0LL);
    }
};
}

using Solution = method1::Solution;

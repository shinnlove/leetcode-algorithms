// LeetCode 664 · 奇怪的打印机 / Strange Printer · Hard
// 11_动态规划 / 03_子序列与字符串 · 全局 #1705
// https://leetcode.cn/problems/strange-printer/
// 动态规划
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0664.Strange%20Printer/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// 打印机一次可把一段连续位置打成同一字符，求最少次数。长度为 $n≤ 100$，区间划分适合 DP。 $f[i][j]$ 为打完 $s[i..j]$ 的最少次数。两端同色则可并入上一次印刷，否则枚举切点。按区间长度递推保证子区间已算出。
// 时间复杂度 O(n^3)，空间复杂度 O(n^2)。其中 n 是字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0664.Strange%20Printer/README.md
namespace method1 {
class Solution {
public:
    int strangePrinter(string s) {
        int n = s.size();
        int f[n][n];
        memset(f, 0x3f, sizeof(f));
        for (int i = n - 1; ~i; --i) {
            f[i][i] = 1;
            for (int j = i + 1; j < n; ++j) {
                if (s[i] == s[j]) {
                    f[i][j] = f[i][j - 1];
                } else {
                    for (int k = i; k < j; ++k) {
                        f[i][j] = min(f[i][j], f[i][k] + f[k + 1][j]);
                    }
                }
            }
        }
        return f[0][n - 1];
    }
};
}

using Solution = method1::Solution;

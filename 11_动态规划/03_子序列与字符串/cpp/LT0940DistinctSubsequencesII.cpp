// LeetCode 940 · 不同的子序列 II / Distinct Subsequences II · Hard
// 配套笔记  ../LT_0940_动态规划_不同的子序列_II.md
// 动态规划：不同非空子序列的个数， n\le 2000，不能枚举子集。以末字符分类： f[c] 表示当前以 c 结尾的不同子序列数。
// 手算样例 1（参数列表 → 参考结果）  ["abc"] → 7
// 自测  空前缀与首个元素相差一个位置。若状态下标代表长度，最后一个元素的下标要减一。
// 11_动态规划 / 03_子序列与字符串 · 全局 #550
// https://leetcode.cn/problems/distinct-subsequences-ii/
// 动态规划、动态规划优化
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0940.Distinct%20Subsequences%20II/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 动态规划
// 不同非空子序列的个数， $n≤ 2000$，不能枚举子集。以末字符分类： $f[c]$ 表示当前以 $c$ 结尾的不同子序列数。读入 $c$ 时，它可以接在此前任意子序列之后，也可以单独成串，故 $f[c]≤ftarrow \sum f+1$，重复字符会覆盖旧的以 $c$ 结尾的集合。 我们定义 $f[i]$ 表示以第 $i$ 个小写字母结尾的不同子序列的个数。初始时 $f$ 中所有元素均为 $0$。 遍历字符串 $s$，对于当前字符 $c$，我们将 $f[c]$ 更新为 $\sum_{i=0}^{25} f[i] + 1$。其中 $\sum_{i=0}^{25} f[i]$ 表示此前已经得到的所有不同子序列的个数，而 $+1$ 表示字符 $c$ 本身也可以作为一个子序列。 最后，答案为 $\sum_{i=0}^{25} f[i]$，对 $10^9 + 7$ 取余。
// 时间复杂度 O(n × C)，空间复杂度 O(C)。其中 n 是字符串 s 的长度，而 C 是字符集的大小，本题中 C = 26。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0940.Distinct%20Subsequences%20II/README.md
namespace method1 {
class Solution {
public:
    int distinctSubseqII(string s) {
        const int mod = 1e9 + 7;
        // 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        int f[26]{};
        for (char& c : s) {
            int x = 1;
            for (int v : f) {
                x = (x + v) % mod;
            }
            f[c - 'a'] = x;
        }
        int ans = 0;
        for (int v : f) {
            ans = (ans + v) % mod;
        }
        return ans;
    }
};
}

// 解法 2 · 动态规划优化
// 推演 f[i] 时，把本轮新写入的状态和上一轮仍需读取的状态分别标出来。
// 方法一每次更新要扫 $26$ 个格子。维护总和 $ans$，新增量为 $ans-f[i]+1$，即可 $O(1)$ 更新 $f[i]$ 与 $ans$。 在方法一的基础上，我们可以维护一个变量 $ans$ 表示当前 $f$ 数组中所有元素的和。每次更新 $f[i]$ 时，新增的不同子序列个数为 $ans - f[i] + 1$，据此同时更新 $ans$ 与 $f[i]$ 即可。 相似题目： - 1987. 不同的好子序列数目
// 时间复杂度 O(n)，空间复杂度 O(C)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0940.Distinct%20Subsequences%20II/README.md
namespace method2 {
class Solution {
public:
    int distinctSubseqII(string s) {
        const int mod = 1e9 + 7;
        // 分开记录 f 的初始状态和递推结果。检查初值是否也可能是一个有效答案。
        int f[26]{};
        int ans = 0;
        for (char& c : s) {
            int i = c - 'a';
            int add = (ans + 1 + mod - f[i]) % mod;
            ans = (ans + add) % mod;
            f[i] = (f[i] + add) % mod;
        }
        return ans;
    }
};
}

// 解法 3 · 前缀和
// 时间 O(26n) = O(n)，空间 O(26) = O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/940.%20Distinct%20Subsequences%20II
namespace method3 {
class Solution {
 public:
  int distinctSubseqII(string s) {
    constexpr int kMod = 1'000'000'007;
    // endsIn[i] := the number of subsequence that end in ('a' + i)
    vector<long> endsIn(26);

    for (const char c : s)
      endsIn[c - 'a'] = accumulate(endsIn.begin(), endsIn.end(), 1L) % kMod;

    return accumulate(endsIn.begin(), endsIn.end(), 0L) % kMod;
  }
};
}

using Solution = method1::Solution;

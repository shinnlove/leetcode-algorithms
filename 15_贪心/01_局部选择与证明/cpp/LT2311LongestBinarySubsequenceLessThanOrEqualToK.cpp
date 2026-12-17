// LeetCode 2311 · 小于等于 K 的最长二进制子序列 / Longest Binary Subsequence Less Than or Equal to K · Medium
// 配套笔记  ../LT_2311_贪心_小于等于_K_的最长二进制子序列.md
// 手算样例 1（参数列表 → 参考结果）  ["1001010",5] → 5
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1180
// https://leetcode.cn/problems/longest-binary-subsequence-less-than-or-equal-to-k/
// 贪心、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2311.Longest%20Binary%20Subsequence%20Less%20Than%20or%20Equal%20to%20K/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2311.%20Longest%20Binary%20Subsequence%20Less%20Than%20or%20Equal%20to%20K
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心
// 子序列对应的数值须 $≤ k$。 $s$ 长至多 $1000$，枚举子集不可行。所有 $0$ 不增加数值，理应全部保留。 高位的 $1$ 代价更大，因此从右向左考虑能否再收一个 $1$。用当前已选长度作为该 $1$ 的权值下标，若并入后仍 $≤ k$ 则收下。超过约 $30$ 位必然大于 $k$，可直接跳过。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2311.Longest%20Binary%20Subsequence%20Less%20Than%20or%20Equal%20to%20K/README.md
namespace method1 {
class Solution {
public:
    int longestSubsequence(string s, int k) {
        int ans = 0, v = 0;
        for (int i = s.size() - 1; ~i; --i) {
            if (s[i] == '0') {
                ++ans;
            } else if (ans < 30 && (v | 1 << ans) <= k) {
                v |= 1 << ans;
                ++ans;
            }
        }
        return ans;
    }
};
}

// 解法 2 · 状态递推
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2311.%20Longest%20Binary%20Subsequence%20Less%20Than%20or%20Equal%20to%20K
namespace method2 {
class Solution {
 public:
  int longestSubsequence(string s, int k) {
    int oneCount = 0;
    int num = 0;
    int pow = 1;

    // Take as many 1s as possible from the right.
    for (int i = s.length() - 1; i >= 0 && num + pow <= k; --i) {
      if (s[i] == '1') {
        ++oneCount;
        num += pow;
      }
      pow *= 2;
    }

    return ranges::count(s, '0') + oneCount;
  }
};
}

using Solution = method1::Solution;

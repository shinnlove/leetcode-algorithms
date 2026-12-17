// LeetCode 821 · 字符的最短距离 / Shortest Distance to a Character · Easy
// 配套笔记  ../LT_0821_双指针_字符的最短距离.md
// 手算样例 1（参数列表 → 参考结果）  ["loveleetcode","e"] → [3,2,1,0,1,0,0,1,2,2,1,0]
// 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
// 02_双指针 / 01_相向与同向指针 · 全局 #1338
// https://leetcode.cn/problems/shortest-distance-to-a-character/
// 两次遍历
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0821.Shortest%20Distance%20to%20a%20Character/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 两次遍历
// 对每个位置求到最近字符 $c$ 的距离。若对每个下标向两侧扫描， $n≤ 10^4$ 时平方级偏慢。注意到最近的 $c$ 只可能来自左侧或右侧。 从左向右记录最近的 $c$ 下标，再从右向左扫一遍取更近者。两遍线性扫描即可填满答案数组。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0821.Shortest%20Distance%20to%20a%20Character/README.md
namespace method1 {
class Solution {
public:
    vector<int> shortestToChar(string s, char c) {
        int n = s.size();
        const int inf = 1 << 30;
        vector<int> ans(n, inf);
        for (int i = 0, pre = -inf; i < n; ++i) {
            if (s[i] == c) {
                pre = i;
            }
            ans[i] = min(ans[i], i - pre);
        }
        for (int i = n - 1, suf = inf; ~i; --i) {
            if (s[i] == c) {
                suf = i;
            }
            ans[i] = min(ans[i], suf - i);
        }
        return ans;
    }
};
}

// 解法 2 · 逐项维护状态
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/821.%20Shortest%20Distance%20to%20a%20Character
namespace method2 {
class Solution {
 public:
  vector<int> shortestToChar(string s, char c) {
    const int n = s.length();
    vector<int> ans(n);
    int prev = -n;

    for (int i = 0; i < n; ++i) {
      if (s[i] == c)
        prev = i;
      ans[i] = i - prev;
    }

    for (int i = prev - 1; i >= 0; --i) {
      if (s[i] == c)
        prev = i;
      ans[i] = min(ans[i], prev - i);
    }

    return ans;
  }
};
}

using Solution = method1::Solution;

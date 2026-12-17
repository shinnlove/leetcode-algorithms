// LeetCode 1963 · 使字符串平衡的最小交换次数 / Minimum Number of Swaps to Make the String Balanced · Medium
// 配套笔记  ../LT_1963_贪心_使字符串平衡的最小交换次数.md
// 手算样例 1（参数列表 → 参考结果）  ["][]["] → 1
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1101
// https://leetcode.cn/problems/minimum-number-of-swaps-to-make-the-string-balanced/
// 贪心、栈、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1963.Minimum%20Number%20of%20Swaps%20to%20Make%20the%20String%20Balanced/README.md
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-number-of-swaps-to-make-the-string-balanced.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1963.%20Minimum%20Number%20of%20Swaps%20to%20Make%20the%20String%20Balanced
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心
// 括号可任意交换，不必邻接。扫描匹配后，剩余形态必为若干 `]` 后接若干 `[`。 未匹配左括号个数为 $x$ 时，每次交换两端可消掉两个，故次数为 $⌊(x+1)/2⌋$。一遍计数即可。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1963.Minimum%20Number%20of%20Swaps%20to%20Make%20the%20String%20Balanced/README.md
namespace method1 {
class Solution {
public:
    int minSwaps(string s) {
        int x = 0;
        for (char& c : s) {
            if (c == '[') {
                ++x;
            } else if (x) {
                --x;
            }
        }
        return (x + 1) / 2;
    }
};
}

// 解法 2 · 栈
// A balanced string has every `]` matched with a preceding `[`. We use a `stack` to track unmatched opening brackets. When we see `[`, we push it. When we see `]` and the `stack` is not empty, we pop (the bracket is matched). If the `stack` is empty when we see `]`, that closing bracket is unmatched. After processing, the `stack` contains only unmatched `[` brackets. Since the string has equal counts of `[` and `]`, the numbe…
// 时间: O(n) 空间: O(n)
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-number-of-swaps-to-make-the-string-balanced.md
namespace method2 {
class Solution {
public:
    int minSwaps(string s) {
        vector<char> stack;
        for (char c : s) {
            if (c == '[') {
                stack.push_back(c);
            } else if (!stack.empty()) {
                stack.pop_back();
            }
        }
        return (stack.size() + 1) / 2;
    }
};
}

// 解法 3 · 逐项维护状态
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1963.%20Minimum%20Number%20of%20Swaps%20to%20Make%20the%20String%20Balanced
namespace method3 {
class Solution {
 public:
  int minSwaps(string s) {
    // Cancel out all the matched pairs, then we'll be left with "]]]..[[[".
    // The answer is ceil(the number of unmatched pairs / 2).
    int unmatched = 0;

    for (const char c : s)
      if (c == '[')
        ++unmatched;
      else if (unmatched > 0)  // c == ']' and there's a match.
        --unmatched;

    return (unmatched + 1) / 2;
  }
};
}

using Solution = method1::Solution;

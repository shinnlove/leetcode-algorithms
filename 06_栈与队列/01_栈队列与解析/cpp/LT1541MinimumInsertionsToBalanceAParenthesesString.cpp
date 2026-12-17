// LeetCode 1541 · 平衡括号字符串的最少插入次数 / Minimum Insertions to Balance a Parentheses String · Medium
// 配套笔记  ../LT_1541_栈与队列_平衡括号字符串的最少插入次数.md
// 手算样例 1（参数列表 → 参考结果）  ["(()))"] → 1
// 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
// 06_栈与队列 / 01_栈队列与解析 · 全局 #801
// https://leetcode.cn/problems/minimum-insertions-to-balance-a-parentheses-string/
// 贪心、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1541.Minimum%20Insertions%20to%20Balance%20a%20Parentheses%20String/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1541.%20Minimum%20Insertions%20to%20Balance%20a%20Parentheses%20String
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心
// 合法括号要求每个 '(' 配两个连续的 ')'。 $n≤ 10^5$，反复扫描插入位置不如一次贪心。 从左到右维护尚未匹配的左括号个数 $x$。遇到 '(' 则 $x$ 加一；遇到 ')' 时，若不是成对则先插入一个右括号。此时若没有左括号可配，再插入一个 '('，否则消耗一个 $x$。扫完后每个剩余的左括号还要补两个 ')'。 我们用 $x$ 表示字符串中待匹配的左括号的数量，初始时为 $0$。遍历字符串 $s$： 如果遇到左括号，则 $x$ 的值加 $1$；如果遇到右括号，我们分情况讨论： - 如果有两个连续的右括号，那么我们先让指针往后移动一位；否则，我们需要插入一个右括号，使得出现两个连续的右括号，因此插入次数加 $1$； - 如果 $x = 0$，说明当前没有待匹配的左括号，我们需要插入一个左括号，用于匹配上面准备好的两个连续的右括号，因此插入次数加 $1$；否则，我们让 $x$ 的值减 $1$。 然后指针往后移动一位，继续下一次遍历。
// 时间复杂度 O(n)，空间复杂度 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1541.Minimum%20Insertions%20to%20Balance%20a%20Parentheses%20String/README.md
namespace method1 {
class Solution {
public:
    int minInsertions(string s) {
        int ans = 0, x = 0;
        int n = s.size();
        for (int i = 0; i < n; ++i) {
            if (s[i] == '(') {
                ++x;
            } else {
                if (i < n - 1 && s[i + 1] == ')') {
                    ++i;
                } else {
                    ++ans;
                }
                if (x == 0) {
                    ++ans;
                } else {
                    --x;
                }
            }
        }
        ans += x << 1;
        return ans;
    }
};
}

// 解法 2 · 逐项维护状态
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1541.%20Minimum%20Insertions%20to%20Balance%20a%20Parentheses%20String
namespace method2 {
class Solution {
 public:
  int minInsertions(string s) {
    int neededRight = 0;   // Increment by 2 for each '('.
    int missingLeft = 0;   // Increment by 1 for each missing '('.
    int missingRight = 0;  // Increment by 1 for each missing ')'.

    for (const char c : s)
      if (c == '(') {
        if (neededRight % 2 == 1) {
          // e.g. "()(..."
          ++missingRight;
          --neededRight;
        }
        neededRight += 2;
      } else if (--neededRight < 0) {  // c == ')'
        // e.g. "()))..."
        ++missingLeft;
        neededRight += 2;
      }

    return neededRight + missingLeft + missingRight;
  }
};
}

using Solution = method1::Solution;

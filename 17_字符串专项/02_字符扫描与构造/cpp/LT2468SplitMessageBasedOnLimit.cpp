// LeetCode 2468 · 根据限制分割消息 / Split Message Based on Limit · Hard
// 配套笔记  ../LT_2468_字符串专项_根据限制分割消息.md
// 手算样例 2（参数列表 → 参考结果）  ["short message",15] → ["short mess<1/2>","age<2/2>"]
// 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #1928
// https://leetcode.cn/problems/split-message-based-on-limit/
// 枚举分段数量 + 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2468.Split%20Message%20Based%20on%20Limit/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 枚举分段数量 + 模拟
// 每段带后缀 $<j/k>$，总长度上限 $limit$。 $n ≤ 10^4$，从 $k=1$ 枚举段数：所有下标数字、总段数字与三个符号的长度可 $O(1)$ 累加。剩余容量 $≥ n$ 时按 $limit$ 切正文并接上后缀。
// 时间复杂度 O(n log n)，空间复杂度 O(1)。其中 n 为字符串 message 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2468.Split%20Message%20Based%20on%20Limit/README.md
namespace method1 {
class Solution {
public:
    vector<string> splitMessage(string message, int limit) {
        int n = message.size();
        int sa = 0;
        vector<string> ans;
        for (int k = 1; k <= n; ++k) {
            int lk = to_string(k).size();
            sa += lk;
            int sb = lk * k;
            int sc = 3 * k;
            if (k * limit - (sa + sb + sc) >= n) {
                int i = 0;
                for (int j = 1; j <= k; ++j) {
                    string tail = "<" + to_string(j) + "/" + to_string(k) + ">";
                    string t = message.substr(i, limit - tail.size()) + tail;
                    ans.emplace_back(t);
                    i += limit - tail.size();
                }
                break;
            }
        }
        return ans;
    }
};
}

// 解法 2 · 递归调用实现
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2468.%20Split%20Message%20Based%20on%20Limit
namespace method2 {
class Solution {
 public:
  vector<string> splitMessage(string message, int limit) {
    const int kMessageLength = message.length();
    int b = 1;
    // the total length of a: initialized with the length of "1"
    int aLength = sz(1);

    // the total length of b := b * sz(b)
    // The total length of "</>" := b * 3
    while (b * limit < b * (sz(b) + 3) + aLength + kMessageLength) {
      // If the length of the last suffix "<b/b>" := sz(b) * 2 + 3 >= limit,
      // then it's impossible that the length of "*<b/b>" <= limit.
      if (sz(b) * 2 + 3 >= limit)
        return {};
      aLength += sz(++b);
    }

    vector<string> ans;

    for (int i = 0, a = 1; a <= b; ++a) {
      // the length of "<a/b>" := sz(a) + sz(b) + 3
      const int j = limit - (sz(a) + sz(b) + 3);
      ans.push_back(message.substr(i, j) + "<" + to_string(a) + "/" +
                    to_string(b) + ">");
      i += j;
    }

    return ans;
  }

 private:
  int sz(int num) {
    return to_string(num).length();
  }
};
}

using Solution = method1::Solution;

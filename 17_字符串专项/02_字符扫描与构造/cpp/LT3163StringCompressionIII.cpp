// LeetCode 3163 · 压缩字符串 III / String Compression III · Medium
// 配套笔记  ../LT_3163_字符串专项_压缩字符串_III.md
// 手算样例 1（参数列表 → 参考结果）  ["abcde"] → "1a1b1c1d1e"
// 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #942
// https://leetcode.cn/problems/string-compression-iii/
// 双指针、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3163.String%20Compression%20III/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3163.%20String%20Compression%20III
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 双指针
// 压缩规则是把连续相同字符写成次数（至多 $9$）加字符。手写下标容易在跨 $9$ 时出错。 `groupby` 已按字符分段，每段长度再按 $9$ 切开即可。 对每段 $k$ 反复取 $x=min(9,k)$ 追加 `str(x)+c`。一遍线性拼接。 我们可以利用双指针，统计每个字符的连续出现次数。假如当前字符 $c$ 连续出现了 $k$ 次，然后我们将 $k$ 划分成若干个 $x$，每个 $x$ 最大为 $9$，然后将 $x$ 和 $c$ 拼接起来，将每个 $x$ 和 $c$ 拼接起来到结果中。 最后返回结果即可。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 word 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3163.String%20Compression%20III/README.md
namespace method1 {
class Solution {
public:
    string compressedString(string word) {
        string ans;
        int n = word.length();
        for (int i = 0; i < n;) {
            int j = i + 1;
            while (j < n && word[j] == word[i]) {
                ++j;
            }
            int k = j - i;
            // 边界自测  令 k 恰好等于 0，不会进入循环体。若改变比较符号，最小反例是什么？
            while (k > 0) {
                int x = min(9, k);
                ans.push_back('0' + x);
                ans.push_back(word[i]);
                k -= x;
            }
            i = j;
        }
        return ans;
    }
};
}

// 解法 2 · 逐项维护状态
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3163.%20String%20Compression%20III
namespace method2 {
class Solution {
 public:
  string compressedString(string word) {
    const int n = word.length();
    string ans;

    for (int i = 0, j = 0; i < n; i = j) {
      int count = 0;
      while (j < n && word[j] == word[i] && count < 9) {
        ++j;
        ++count;
      }
      ans += to_string(count) + word[i];
    }

    return ans;
  }
};
}

using Solution = method1::Solution;

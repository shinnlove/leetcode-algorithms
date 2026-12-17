// LeetCode 809 · 情感丰富的文字 / Expressive Words · Medium
// 配套笔记  ../LT_0809_双指针_情感丰富的文字.md
// 手算样例 1（参数列表 → 参考结果）  ["heeellooo",["hello","hi","helo"]] → 1
// 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
// 02_双指针 / 01_相向与同向指针 · 全局 #1923
// https://leetcode.cn/problems/expressive-words/
// 遍历计数 + 双指针、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0809.Expressive%20Words/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/809.%20Expressive%20Words
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 遍历计数 + 双指针
// 伸展要求查询串的连续段只能拉长、且拉长后该段长度至少为 $3$，不能改字母或缩短。 $s$ 与单词都很短，对每个单词做一次双指针对齐即可。 同步扫描两串的连续段，字母必须相同；若原段更长，或目标段短于 $3$ 却与原段长度不等，则不能伸展。两串同时扫完才算匹配。
// 时间复杂度 O(nm + Σ_{i=0}^{m-1} w_i)。其中 n 和 m 分别为字符串 s 和数组 words 的长度，而 w_i 为数组 words 中第 i 个单词的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0809.Expressive%20Words/README.md
namespace method1 {
class Solution {
public:
    int expressiveWords(string s, vector<string>& words) {
        auto check = [](string& s, string& t) -> int {
            int m = s.size(), n = t.size();
            if (n > m) return 0;
            int i = 0, j = 0;
            while (i < m && j < n) {
                if (s[i] != t[j]) return 0;
                int k = i;
                while (k < m && s[k] == s[i]) ++k;
                int c1 = k - i;
                i = k, k = j;
                while (k < n && t[k] == t[j]) ++k;
                int c2 = k - j;
                j = k;
                if (c1 < c2 || (c1 < 3 && c1 != c2)) return 0;
            }
            return i == m && j == n;
        };

        int ans = 0;
        for (string& t : words) ans += check(s, t);
        return ans;
    }
};
}

// 解法 2 · 逐项维护状态
// 时间 O(／words／max(／words[i]／)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/809.%20Expressive%20Words
namespace method2 {
class Solution {
 public:
  int expressiveWords(string s, vector<string>& words) {
    int ans = 0;

    for (const string& word : words)
      if (isStretchy(s, word))
        ++ans;

    return ans;
  }

 private:
  bool isStretchy(const string& s, const string& word) {
    const int n = s.length();
    const int m = word.length();

    int j = 0;
    for (int i = 0; i < n; ++i)
      if (j < m && s[i] == word[j])
        ++j;
      else if (i > 1 && s[i] == s[i - 1] && s[i - 1] == s[i - 2])
        continue;
      else if (0 < i && i + 1 < n && s[i - 1] == s[i] && s[i] == s[i + 1])
        continue;
      else
        return false;

    return j == m;
  }
};
}

using Solution = method1::Solution;

// LeetCode 2182 · 构造限制重复的字符串 / Construct String With Repeat Limit · Medium
// 15_贪心 / 01_局部选择与证明 · 全局 #1896
// https://leetcode.cn/problems/construct-string-with-repeat-limit/
// 贪心、哈希计数
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2182.Construct%20String%20With%20Repeat%20Limit/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2182.%20Construct%20String%20With%20Repeat%20Limit
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心
// 要用完尽可能多、字典序尽可能大的字符，且同一字符不能连续超过 $repeatLimit$ 次。应优先放当前剩余最多的最大字母，放满限额后再插入一个次大字母隔开。 计数 $26$ 个字母，从 `z` 向 `a` 扫描；指针 $j$ 指向严格更小且仍有剩余的字母。每次先放 $i$ 至多 $repeatLimit$ 个，若 $i$ 仍剩则夹一个 $j$。 $j$ 单调左移，总代价与串长及字母表成线性。
// 时间复杂度 O(n + ／\Sigma／)，空间复杂度 O(／\Sigma／)。其中 n 是字符串 s 的长度，而 \Sigma 是字符集，本题中 ／\Sigma／ = 26。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2182.Construct%20String%20With%20Repeat%20Limit/README.md
namespace method1 {
class Solution {
public:
    string repeatLimitedString(string s, int repeatLimit) {
        int cnt[26]{};
        for (char& c : s) {
            ++cnt[c - 'a'];
        }
        string ans;
        for (int i = 25, j = 24; ~i; --i) {
            j = min(j, i - 1);
            while (1) {
                for (int k = min(cnt[i], repeatLimit); k; --k) {
                    ans += 'a' + i;
                    --cnt[i];
                }
                if (cnt[i] == 0) {
                    break;
                }
                while (j >= 0 && cnt[j] == 0) {
                    --j;
                }
                if (j < 0) {
                    break;
                }
                ans += 'a' + j;
                --cnt[j];
            }
        }
        return ans;
    }
};
}

// 解法 2 · 哈希计数
// 完整实现位于本题的 C++ 文件。返回处 `return -1` 给出了这一版最终取值的位置。
// 时间 O(／s／)，空间 O(／s／)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2182.%20Construct%20String%20With%20Repeat%20Limit
namespace method2 {
class Solution {
 public:
  string repeatLimitedString(string s, int repeatLimit) {
    string ans;
    vector<int> count(26);

    for (const char c : s)
      ++count[c - 'a'];

    while (true) {
      const bool addOne = !ans.empty() && shouldAddOne(ans, count);
      const int i = getLargestChar(ans, count);
      if (i == -1)
        break;
      const int repeats = addOne ? 1 : min(count[i], repeatLimit);
      ans += string(repeats, 'a' + i);
      count[i] -= repeats;
    }

    return ans;
  }

 private:
  bool shouldAddOne(const string& ans, const vector<int>& count) {
    for (int i = 25; i >= 0; --i)
      if (count[i])
        return ans.back() == 'a' + i;
    return false;
  }

  int getLargestChar(const string& ans, const vector<int>& count) {
    for (int i = 25; i >= 0; --i)
      if (count[i] && (ans.empty() || ans.back() != 'a' + i))
        return i;
    return -1;
  }
};
}

using Solution = method1::Solution;

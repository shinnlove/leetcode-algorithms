// LeetCode 522 · 最长特殊序列 II / Longest Uncommon Subsequence II · Medium
// 02_双指针 / 01_相向与同向指针 · 全局 #1683
// https://leetcode.cn/problems/longest-uncommon-subsequence-ii/
// 判断子序列、排序、哈希集合
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0522.Longest%20Uncommon%20Subsequence%20II/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/522.%20Longest%20Uncommon%20Subsequence%20II
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 判断子序列
// 多串情形下，较长串仍可能是另一串的子序列，不能再只比长度。 $n ≤ 50$ 且串长短，枚举每个串判断它是否为其余串的子序列是可行的。 双指针检查 $s$ 是否为 $t$ 的子序列。若某个 $s$ 不是任何其他串的子序列，它就是独有的，用其长度更新答案。全部都是别人的子序列则返回 $-1$。
// 时间复杂度 O(n^2m)，空间复杂度 O(1)。其中 n 是字符串列表的长度，而 m 是字符串的平均长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0522.Longest%20Uncommon%20Subsequence%20II/README.md
namespace method1 {
class Solution {
public:
    int findLUSlength(vector<string>& strs) {
        int ans = -1;
        int n = strs.size();
        auto check = [&](const string& s, const string& t) {
            int m = s.size(), n = t.size();
            int i = 0;
            for (int j = 0; i < m && j < n; ++j) {
                if (s[i] == t[j]) {
                    ++i;
                }
            }
            return i == m;
        };
        for (int i = 0, j; i < n; ++i) {
            int x = strs[i].size();
            for (j = 0; j < n; ++j) {
                if (i != j && check(strs[i], strs[j])) {
                    x = -1;
                    break;
                }
            }
            ans = max(ans, x);
        }
        return ans;
    }
};
}

// 解法 2 · 排序、哈希集合
// 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
// 时间 O(n^2\ell), 其中 n = ／strs／ and \ell = max(／strs[i]／)，空间 O(\Sigma ／strs[i]／)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/522.%20Longest%20Uncommon%20Subsequence%20II
namespace method2 {
class Solution {
 public:
  int findLUSlength(vector<string>& strs) {
    unordered_set<string> seen;
    unordered_set<string> duplicates;

    for (const string& str : strs)
      if (seen.contains(str))
        duplicates.insert(str);
      else
        seen.insert(str);

    // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
    ranges::sort(strs, ranges::greater{},
                 [](const string& s) { return s.length(); });

    for (int i = 0; i < strs.size(); ++i) {
      if (duplicates.contains(strs[i]))
        continue;
      bool isASubsequence = false;
      for (int j = 0; j < i; ++j)
        isASubsequence |= isSubsequence(strs[i], strs[j]);
      if (!isASubsequence)
        return strs[i].length();
    }

    return -1;
  }

 private:
  // Returns true if a is a subsequence of b.
  bool isSubsequence(const string& a, const string& b) {
    int i = 0;
    for (const char c : b)
      if (i < a.length() && c == a[i])
        ++i;
    return i == a.length();
  };
};
}

// 解法 3 · 排序
// 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
// 时间 O(l * n^2)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/longest-uncommon-subsequence-ii.cpp
namespace method3 {
// Time:  O(l * n^2)
// Space: O(1)

class Solution {
public:
    int findLUSlength(vector<string>& strs) {
        // 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        sort(strs.begin(), strs.end(),
             [](const string& a, const string& b) { return a.length() > b.length(); });
        for (int i = 0; i < strs.size(); ++i) {
            bool all_of = true;
            for (int j = 0; j < strs.size() && strs[j].length() >= strs[i].length(); ++j) {
                if (i != j && isSubsequence(strs[i], strs[j])) {
                    all_of = false;
                    break;
                }
            }
            if (all_of) {
                return strs[i].length();
            }
        }
        return -1;
    }

private:
    bool isSubsequence(const string& a, const string& b) {
        int i = 0;
        for (int j = 0; j < b.length() && i < a.length(); ++j) {
            if (a[i] == b[j]) {
                ++i;
            }
        }
        return i == a.length();
    }
};
}

using Solution = method1::Solution;

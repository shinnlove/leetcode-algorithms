// LeetCode 1525 · 字符串的好分割数目 / Number of Good Ways to Split a String · Medium
// 配套笔记  ../LT_1525_前后缀与差分_字符串的好分割数目.md
// 手算样例 1（参数列表 → 参考结果）  ["aacaba"] → 2
// 自测  从下标 0 开始的区间没有非空的左前缀，检查空前缀的初值和查表时机。
// 13_前后缀与差分 / 02_前缀和与哈希 · 全局 #1222
// https://leetcode.cn/problems/number-of-good-ways-to-split-a-string/
// 哈希表、哈希集合、前缀和
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1525.Number%20of%20Good%20Ways%20to%20Split%20a%20String/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1525.%20Number%20of%20Good%20Ways%20to%20Split%20a%20String
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 哈希表
// 统计使左右两段不同字符种数相等的拆分位置。 $n≤ 10^5$，若对每个切点各扫一遍左右，总时间平方级。 右侧字符种数可由全局计数得到，左侧种数随指针单调增加。从左到右移动切点：把当前字符记入左侧集合，并从右侧计数中减一，计数归零则从右侧表删除。两侧键的个数相等时即可计入答案，一次遍历完成。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1525.Number%20of%20Good%20Ways%20to%20Split%20a%20String/README.md
namespace method1 {
class Solution {
public:
    int numSplits(string s) {
        unordered_map<char, int> cnt;
        for (char& c : s) {
            // cnt 以 c 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++cnt[c];
        }
        unordered_set<char> vis;
        int ans = 0;
        for (char& c : s) {
            vis.insert(c);
            if (--cnt[c] == 0) {
                cnt.erase(c);
            }
            ans += vis.size() == cnt.size();
        }
        return ans;
    }
};
}

// 解法 2 · 哈希集合、前缀和
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1525.%20Number%20of%20Good%20Ways%20to%20Split%20a%20String
namespace method2 {
class Solution {
 public:
  int numSplits(string s) {
    const int n = s.length();
    int ans = 0;
    // prefix[i] := the number of unique letters in s[0..i]
    vector<int> prefix(n);
    // suffix[i] := of unique letters in s[i..n)
    vector<int> suffix(n);
    unordered_set<int> seen;

    for (int i = 0; i < n; ++i) {
      seen.insert(s[i]);
      prefix[i] = seen.size();
    }

    seen.clear();

    for (int i = n - 1; i >= 0; --i) {
      seen.insert(s[i]);
      suffix[i] = seen.size();
    }

    for (int i = 0; i + 1 < n; ++i)
      if (prefix[i] == suffix[i + 1])
        ++ans;

    return ans;
  }
};
}

// 解法 3 · 哈希计数
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/number-of-good-ways-to-split-a-string.cpp
namespace method3 {
// Time:  O(n)
// Space: O(1)

class Solution {
public:
    int numSplits(string s) {
        vector<int> left(26), right(26);
        int right_count = 0;
        for (const auto& c : s) {
            right_count += int(++right[c - 'a'] == 1);
        }
        int result = 0, left_count = 0;
        for (const auto& c : s) {
            left_count += int(++left[c - 'a'] == 1);
            right_count -= int(--right[c - 'a'] == 0);
            result += int(left_count == right_count);
        }
        return result;
    }
};
}

using Solution = method1::Solution;

// LeetCode 3517 · 最小回文排列 I / Smallest Palindromic Rearrangement I · Medium
// 配套笔记  ../LT_3517_排序与分治_最小回文排列_I.md
// 手算样例 1（参数列表 → 参考结果）  ["z"] → "z"
// 自测  排序会改变原来的位置，检查题目是否仍需要用原下标恢复结果。
// 21_排序与分治 / 03_排序应用与分治构造 · 全局 #711
// https://leetcode.cn/problems/smallest-palindromic-rearrangement-i/
// 计数、排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3517.Smallest%20Palindromic%20Rearrangement%20I/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3517.%20Smallest%20Palindromic%20Rearrangement%20I
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 计数
// $s$ 已是回文，重排后仍须回文，故只需决定前半部分的字符多重集。统计频次后，每个字符一半排在左侧，至多一个奇数次字符居中，右侧镜像。 为使字典序最小，左侧应按字母表从小到大放置。一次计数即可构造。 我们首先统计字符串中每个字符的出现次数，记录在哈希表或数组 $cnt$ 中。由于字符串是回文字符串，因此每个字符的出现次数要么是偶数次，要么有且仅有一个字符出现奇数次。 接下来，我们从字典序最小的字符开始，依次将每个字符的一半次数添加到结果字符串的前半部分 $t$ 中。如果某个字符出现了奇数次，我们将该字符记录为中间字符 $ch$。最后，我们将 $t$、 $ch$ 和 $t$ 的反转拼接起来，得到最终的按字典序排列的最小回文排列。
// 时间复杂度 O(n)，空间复杂度 O(／\Sigma／)。其中 n 是字符串的长度，而 ／\Sigma／ 是字符集的大小，本题中 ／\Sigma／=26。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3517.Smallest%20Palindromic%20Rearrangement%20I/README.md
namespace method1 {
class Solution {
public:
    string smallestPalindrome(string s) {
        vector<int> cnt(26);
        for (char c : s) {
            // 1. cnt 以 c - 'a' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[c - 'a']++;
        }
        string t = "";
        string ch = "";
        for (char c = 'a'; c <= 'z'; ++c) {
            int v = cnt[c - 'a'] / 2;
            if (v > 0) {
                t.append(v, c);
            }
            cnt[c - 'a'] -= v * 2;
            if (cnt[c - 'a'] == 1) {
                ch = string(1, c);
            }
        }
        string ans = t;
        // 2. 本轮对 ans 的贡献是 ch。手推时保留累加前后的两个值，检查是否多算了一次。
        ans += ch;
        string rev = t;
        reverse(rev.begin(), rev.end());
        // 3. 本轮对 ans 的贡献是 rev。手推时保留累加前后的两个值，检查是否多算了一次。
        ans += rev;
        return ans;
    }
};
}

// 解法 2 · 排序
// 时间 O(sort)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3517.%20Smallest%20Palindromic%20Rearrangement%20I
namespace method2 {
class Solution {
 public:
  string smallestPalindrome(string s) {
    const int n = s.length();
    const string sortedHalf = getSortedHalf(s);
    return sortedHalf + (n % 2 ? string(1, s[n / 2]) : "") +
           reversed(sortedHalf);
  }

 private:
  string getSortedHalf(const string& s) {
    string half = s.substr(0, s.length() / 2);
    // 直接重排 half 会改变下标对应的元素。后面若需要原下标，必须另行保留。
    ranges::sort(half);
    return half;
  }

  string reversed(const string& s) {
    return {s.rbegin(), s.rend()};
  }
};
}

using Solution = method1::Solution;

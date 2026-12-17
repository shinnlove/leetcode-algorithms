// LeetCode 2384 · 最大回文数字 / Largest Palindromic Number · Medium
// 配套笔记  ../LT_2384_贪心_最大回文数字.md
// 手算样例 1（参数列表 → 参考结果）  ["444947137"] → "7449447"
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1846
// https://leetcode.cn/problems/largest-palindromic-number/
// 统计 + 贪心
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2384.Largest%20Palindromic%20Number/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 统计 + 贪心
// 用给定数字重排成最大回文，可丢弃部分数字。 $n ≤ 10^5$，应按数位贪心而非搜索排列。 统计频次后，最大的奇数次数字做中心并留偶数次。再从 $0$ 到 $9$ 把一半贴到两侧。去掉两端的 $0$；若空则答案为 $0$。
// 时间复杂度 O(n)。其中 n 为 num 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2384.Largest%20Palindromic%20Number/README.md
namespace method1 {
class Solution {
public:
    string largestPalindromic(string num) {
        vector<int> cnt(10);
        // 1. cnt 以 c - '0' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
        for (char c : num) ++cnt[c - '0'];
        string mid = "";
        for (int i = 9; ~i; --i) {
            if (cnt[i] % 2) {
                mid += (i + '0');
                // 2. cnt 以 i 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                --cnt[i];
                break;
            }
        }
        string t = "";
        for (int i = 0; i < 10; ++i) {
            if (cnt[i]) {
                cnt[i] >>= 1;
                while (cnt[i]--) {
                    t += (i + '0');
                }
            }
        }
        while (t.size() && t.back() == '0') {
            t.pop_back();
        }
        string ans = t;
        reverse(ans.begin(), ans.end());
        // 3. 本轮对 ans 的贡献是 mid + t。手推时保留累加前后的两个值，检查是否多算了一次。
        ans += mid + t;
        return ans == "" ? "0" : ans;
    }
};
}

// 解法 2 · 哈希计数
// 时间 O(n)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2384.%20Largest%20Palindromic%20Number
namespace method2 {
class Solution {
 public:
  string largestPalindromic(string num) {
    unordered_map<char, int> count;

    for (const char c : num)
      // count 以 c 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
      ++count[c];

    const string firstHalf = getFirstHalf(count);
    const string mid = getMid(count);
    const string ans = firstHalf + mid + reversed(firstHalf);
    return ans.empty() ? "0" : ans;
  }

 private:
  string getFirstHalf(const unordered_map<char, int>& count) {
    string firstHalf;
    for (char c = '9'; c >= '0'; --c) {
      const auto it = count.find(c);
      if (it == count.cend())
        continue;
      const int freq = it->second;
      firstHalf += string(freq / 2, c);
    }
    const int index = firstHalf.find_first_not_of('0');
    return index == string::npos ? "" : firstHalf.substr(index);
  }

  string getMid(const unordered_map<char, int>& count) {
    for (char c = '9'; c >= '0'; --c) {
      const auto it = count.find(c);
      if (it == count.cend())
        continue;
      const int freq = it->second;
      if (freq % 2 == 1)
        return string(1, c);
    }
    return "";
  }

  string reversed(const string& s) {
    return {s.rbegin(), s.rend()};
  }
};
}

using Solution = method1::Solution;

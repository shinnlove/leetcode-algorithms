// LeetCode 564 · 寻找最近的回文数 / Find the Closest Palindrome · Hard
// 配套笔记  ../LT_0564_字符串专项_寻找最近的回文数.md
// 手算样例 1（参数列表 → 参考结果）  ["123"] → "121"
// 自测  分别以单个字符和两个字符之间为中心，检查奇偶长度的回文边界。
// 17_字符串专项 / 01_回文与中心扩展 · 全局 #1612
// https://leetcode.cn/problems/find-the-closest-palindrome/
// 题解实现、逐项迭代
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0564.Find%20the%20Closest%20Palindrome/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/564.%20Find%20the%20Closest%20Palindrome
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 逐项维护状态
// 要找与 $n$ 数值最接近且不等于 $n$ 的回文数。在附近枚举整数再判断回文，范围漫无边界。 最近回文只可能来自「镜像前半」及其 $\pm 1$，再加上位数变化的 $99\ldots9$ 与 $100\ldots001$。对前半加减一后按长度镜像，丢掉 $n$ 本身，再按距离、再按数值选取。候选只有常数个。
// 对 d 位数生成常数个镜像候选；按字符生成 O(d) 时间、O(d) 空间。任意精度整数转换和比较另计。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0564.Find%20the%20Closest%20Palindrome/README.md
namespace method1 {
using i128 = __int128_t;

class Solution {
public:
    string nearestPalindromic(string n) {
        i128 x = parse(n);
        int l = n.size();
        set<i128> res;
        res.insert(pow10(l - 1) - 1);
        res.insert(pow10(l) + 1);
        i128 left = parse(n.substr(0, (l + 1) / 2));
        for (int d = -1; d <= 1; ++d) {
            i128 i = left + d;
            i128 j = l % 2 == 0 ? i : i / 10;
            while (j) {
                // 1. i 中已有的十进制数字先左移一位，再把读到的新数字放进个位。
                i = i * 10 + j % 10;
                j /= 10;
            }
            res.insert(i);
        }
        res.erase(x);
        i128 ans = -1;
        for (i128 t : res) {
            i128 dt = iabs(t - x);
            i128 da = iabs(ans - x);
            if (ans == -1 || dt < da || (dt == da && t < ans)) {
                ans = t;
            }
        }
        return toStr(ans);
    }

private:
    i128 parse(const string& s) {
        i128 x = 0;
        for (char c : s) {
            // 2. x 中已有的十进制数字先左移一位，再把读到的新数字放进个位。
            x = x * 10 + (c - '0');
        }
        return x;
    }

    i128 pow10(int k) {
        i128 x = 1;
        while (k--) {
            x *= 10;
        }
        return x;
    }

    i128 iabs(i128 x) {
        return x < 0 ? -x : x;
    }

    string toStr(i128 x) {
        if (x == 0) {
            return "0";
        }
        string s;
        while (x) {
            s.push_back(char('0' + x % 10));
            x /= 10;
        }
        reverse(s.begin(), s.end());
        return s;
    }
};
}

// 解法 2 · 逐项维护状态
// 时间 O(log n)，空间 O(log n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/564.%20Find%20the%20Closest%20Palindrome
namespace method2 {
class Solution {
 public:
  string nearestPalindromic(string n) {
    const auto& [prevPalindrome, nextPalindrome] = getPalindromes(n);
    return abs(prevPalindrome - stol(n)) <= abs(nextPalindrome - stol(n))
               ? to_string(prevPalindrome)
               : to_string(nextPalindrome);
  }

 private:
  // Returns the two closest palindromes to the given number.
  pair<long, long> getPalindromes(const string& s) {
    const long num = stol(s);
    const int n = s.length();
    pair<long, long> palindromes;
    const string half = s.substr(0, (n + 1) / 2);
    const string reversedHalf = reversed(half.substr(0, n / 2));
    const long candidate = stol(half + reversedHalf);

    // 边界自测  令 candidate 恰好等于 num，不会进入这一分支。若改变比较符号，最小反例是什么？
    if (candidate < num)
      palindromes.first = candidate;
    else {
      const string prevHalf = to_string(stol(half) - 1);
      const string reversedPrevHalf = reversed(prevHalf.substr(0, n / 2));
      if (n % 2 == 0 && stol(prevHalf) == 0)
        palindromes.first = 9;
      else if (n % 2 == 0 && prevHalf == "9")
        palindromes.first = stol(prevHalf + '9' + reversedPrevHalf);
      else
        palindromes.first = stol(prevHalf + reversedPrevHalf);
    }

    if (candidate > num)
      palindromes.second = candidate;
    else {
      const string& nextHalf = to_string(stol(half) + 1);
      const string& reversedNextHalf = reversed(nextHalf.substr(0, n / 2));
      palindromes.second = stol(nextHalf + reversedNextHalf);
    }

    return palindromes;
  }

  string reversed(const string& s) {
    return {s.rbegin(), s.rend()};
  }
};
}

// 解法 3 · 哈希集合、前缀和
// 时间 O(l)，空间 O(l)
// 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-the-closest-palindrome.cpp
namespace method3 {
// Time:  O(l)
// Space: O(l)

class Solution {
public:
    string nearestPalindromic(string n) {
        const auto l = n.size();
        unordered_set<long long> candidates;
        candidates.emplace(static_cast<long long>(pow(10, l)) + 1);
        candidates.emplace(static_cast<long long>(pow(10, l - 1)) - 1);
        auto prefix = stol(n.substr(0, (l + 1) / 2));
        for (long long i = -1; i <= 1; ++i) {
            auto p = to_string(prefix + i);
            auto pp = p + string(p.rbegin() + (l % 2), p.rend());
            candidates.emplace(stol(pp));
        }
        long long num = stol(n), closest_val = numeric_limits<long long>::max();
        candidates.erase(num);
        for (const auto& val : candidates) {
            if (abs(val - num) < abs(closest_val - num)) {
                closest_val = val;
            } else if (abs(val - num) == abs(closest_val - num)) {
                // closest_val 是滚动维护的历史最小值。新候选 val 不能改进时保留原值。
                closest_val = min(closest_val, val);
            }
        }
        return to_string(closest_val);
    }
};
}

using Solution = method1::Solution;

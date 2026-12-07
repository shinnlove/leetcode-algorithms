// LeetCode 468 · 验证IP地址 / Validate IP Address · Medium
// 17_字符串专项 / 03_解析与编码 · 全局 #680
// https://leetcode.cn/problems/validate-ip-address/
// 模拟、哈希集合
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0468.Validate%20IP%20Address/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/468.%20Validate%20IP%20Address
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 要区分 IPv4、IPv6 与非法。正则可以写，但前导零、空段、字符集等边界更容易在拆分后逐段检查。 按 `.` 分成 $4$ 段判 IPv4：禁止前导零，必须是 $0$– $255$ 的数字。按 `:` 分成 $8$ 段判 IPv6：长度 $1$– $4$ 且均为十六进制。都不满足则 $Neither$。 先 IPv4 再 IPv6，两种格式的分隔符不同，不会同时成立。空段会在长度或 $isdigit$ 检查中失败。 我们可以定义两个函数 `isIPv4` 和 `isIPv6` 来判断一个字符串是否是有效的 IPv4 地址和 IPv6 地址。 函数 `isIPv4` 的实现如下： 1. 我们首先判断字符串 `s` 是否以 `.` 结尾，如果是的话，说明 `s` 不是一个有效的 IPv4 地址，直接返回 `false`。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 queryIP 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0468.Validate%20IP%20Address/README.md
namespace method1 {
class Solution {
public:
    string validIPAddress(string queryIP) {
        if (isIPv4(queryIP)) {
            return "IPv4";
        }
        if (isIPv6(queryIP)) {
            return "IPv6";
        }
        return "Neither";
    }

private:
    bool isIPv4(const string& s) {
        if (s.empty() || s.back() == '.') {
            return false;
        }
        vector<string> ss = split(s, '.');
        if (ss.size() != 4) {
            return false;
        }
        for (const string& t : ss) {
            if (t.empty() || (t.size() > 1 && t[0] == '0')) {
                return false;
            }
            int x = convert(t);
            if (x < 0 || x > 255) {
                return false;
            }
        }
        return true;
    }

    bool isIPv6(const string& s) {
        if (s.empty() || s.back() == ':') {
            return false;
        }
        vector<string> ss = split(s, ':');
        if (ss.size() != 8) {
            return false;
        }
        for (const string& t : ss) {
            if (t.size() < 1 || t.size() > 4) {
                return false;
            }
            for (char c : t) {
                if (!isxdigit(c)) {
                    return false;
                }
            }
        }
        return true;
    }

    int convert(const string& s) {
        int x = 0;
        for (char c : s) {
            if (!isdigit(c)) {
                return -1;
            }
            x = x * 10 + (c - '0');
            if (x > 255) {
                return x;
            }
        }
        return x;
    }

    vector<string> split(const string& s, char delimiter) {
        vector<string> tokens;
        string token;
        istringstream iss(s);
        while (getline(iss, token, delimiter)) {
            tokens.push_back(token);
        }
        return tokens;
    }
};
}

// 解法 2 · 哈希集合
// 完整实现位于本题的 C++ 文件。返回处 `return true` 给出了这一版最终取值的位置。
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/468.%20Validate%20IP%20Address
namespace method2 {
class Solution {
 public:
  string validIPAddress(string queryIP) {
    string digit;
    istringstream iss(queryIP);

    if (ranges::count(queryIP, '.') == 3) {
      for (int i = 0; i < 4; ++i)  // Make sure that we have four parts.
        if (!getline(iss, digit, '.') || !isIPv4(digit))
          return "Neither";
      return "IPv4";
    }

    if (ranges::count(queryIP, ':') == 7) {
      for (int i = 0; i < 8; ++i)  // Make sure that we have eight parts.
        if (!getline(iss, digit, ':') || !isIPv6(digit))
          return "Neither";
      return "IPv6";
    }

    return "Neither";
  }

 private:
  static inline string validIPv6Chars = "0123456789abcdefABCDEF";

  bool isIPv4(const string& digit) {
    if (digit.empty() || digit.length() > 3)
      return false;
    if (digit.length() > 1 && digit[0] == '0')
      return false;

    for (const char c : digit)
      if (c < '0' || c > '9')
        return false;

    const int num = stoi(digit);
    return 0 <= num && num <= 255;
  }

  bool isIPv6(const string& digit) {
    if (digit.empty() || digit.length() > 4)
      return false;

    for (const char c : digit)
      if (validIPv6Chars.find(c) == string::npos)
        return false;

    return true;
  }
};
}

using Solution = method1::Solution;

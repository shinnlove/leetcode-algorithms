// LeetCode 761 · 特殊的二进制字符串 / Special Binary String · Hard
// 配套笔记  ../LT_0761_字符串专项_特殊的二进制字符串.md
// 手算样例 1（参数列表 → 参考结果）  ["11011000"] → "11100100"
// 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #1512
// https://leetcode.cn/problems/special-binary-string/
// 递归 + 排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0761.Special%20Binary%20String/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 递归 + 排序
// 特殊二进制串与合法括号串同构： $1$ 配 $0$。交换相邻特殊子串可使字典序变大，长度仅 $50$，但应利用递归结构而非枚举交换。 整串由若干并列的「 $1+$ 特殊串 $+0$」组成，内部仍是特殊串。要最大，应把各段内部先最大化，再按字典序从大到小拼接。 用计数找到每个平衡段，对去掉外壳后的内部递归，得到的列表逆序排序后连接。
// 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 是字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0761.Special%20Binary%20String/README.md
namespace method1 {
class Solution {
public:
    string makeLargestSpecial(string s) {
        if (s == "") {
            return s;
        }
        vector<string> ans;
        int cnt = 0;
        for (int i = 0, j = 0; i < s.size(); ++i) {
            cnt += s[i] == '1' ? 1 : -1;
            if (cnt == 0) {
                ans.push_back("1" + makeLargestSpecial(s.substr(j + 1, i - j - 1)) + "0");
                j = i + 1;
            }
        }
        sort(ans.begin(), ans.end(), greater<string>{});
        return accumulate(ans.begin(), ans.end(), ""s);
    }
};
}

// 解法 2 · 排序
// 时间 O(n^2)，空间 O(n)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/761.%20Special%20Binary%20String
namespace method2 {
class Solution {
 public:
  string makeLargestSpecial(string s) {
    vector<string> specials;
    int count = 0;

    for (int i = 0, j = 0; j < s.length(); ++j) {
      count += s[j] == '1' ? 1 : -1;
      if (count == 0) {  // Find a special string.
        const string& inner = s.substr(i + 1, j - i - 1);
        specials.push_back('1' + makeLargestSpecial(inner) + '0');
        i = j + 1;
      }
    }

    ranges::sort(specials, greater<>());
    return join(specials);
  }

 private:
  string join(const vector<string>& specials) {
    string joined;
    for (const string& special : specials)
      joined += special;
    return joined;
  }
};
}

using Solution = method1::Solution;

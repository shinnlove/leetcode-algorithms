// LeetCode 833 · 字符串中的查找与替换 / Find And Replace in String · Medium
// 配套笔记  ../LT_0833_字符串专项_字符串中的查找与替换.md
// 手算样例 1（参数列表 → 参考结果）  ["abcd",[0,2],["a","cd"],["eee","ffff"]] → "eeebffff"
// 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #1768
// https://leetcode.cn/problems/find-and-replace-in-string/
// 模拟、排序
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0833.Find%20And%20Replace%20in%20String/README.md
// https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/833.%20Find%20And%20Replace%20in%20String
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 多组替换同时生效，且只有 $source$ 与 $s$ 在给定下标精确匹配才替换。从左扫描时若立即改写，后续下标会错位。 先在原串下标上标记哪些位置匹配成功，再从左到右拼接：命中则写入 $target$ 并跳过 $source$ 长度，否则抄原字符。
// 时间复杂度 O(L)，空间复杂度 O(n)。其中 L 是所有字符串的长度之和，而 n 是字符串 s 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0833.Find%20And%20Replace%20in%20String/README.md
namespace method1 {
class Solution {
public:
    string findReplaceString(string s, vector<int>& indices, vector<string>& sources, vector<string>& targets) {
        int n = s.size();
        vector<int> d(n, -1);
        for (int k = 0; k < indices.size(); ++k) {
            int i = indices[k];
            if (s.compare(i, sources[k].size(), sources[k]) == 0) {
                d[i] = k;
            }
        }
        string ans;
        for (int i = 0; i < n;) {
            if (~d[i]) {
                ans += targets[d[i]];
                i += sources[d[i]].size();
            } else {
                ans += s[i++];
            }
        }
        return ans;
    }
};
}

// 解法 2 · 排序
// 时间 O(nlog n + n／s／), 其中 n = ／indices／，空间 O(n + ／s／)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/833.%20Find%20And%20Replace%20in%20String
namespace method2 {
class Solution {
 public:
  string findReplaceString(string s, vector<int>& indices,
                           vector<string>& sources, vector<string>& targets) {
    vector<tuple<int, string, string>> operations;

    for (int i = 0; i < indices.size(); ++i)
      operations.emplace_back(indices[i], sources[i], targets[i]);

    ranges::sort(operations, greater<>());

    for (const auto& [index, source, target] : operations)
      if (string_view(s.data() + index, source.length()) == source)
        s = s.substr(0, index) + target + s.substr(index + source.length());

    return s;
  }
};
}

using Solution = method1::Solution;

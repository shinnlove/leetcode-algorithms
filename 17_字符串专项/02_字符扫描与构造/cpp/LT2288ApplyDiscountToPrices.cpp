// LeetCode 2288 · 价格减免 / Apply Discount to Prices · Medium
// 配套笔记  ../LT_2288_字符串专项_价格减免.md
// 手算样例 2（参数列表 → 参考结果）  ["1 2 $3 4 $5 $6 7 8$ $9 $10$",100] → "1 2 $0.00 4 $0.00 $0.00 7 8$ $0.00 $10$"
// 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #1707
// https://leetcode.cn/problems/apply-discount-to-prices/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2288.Apply%20Discount%20to%20Prices/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 句子中形如 $\$$ 加正整数的单词视为价格，打完折后保留两位小数。长度 $10^5$，按空格拆词后逐个判断即可。 首字符为 $\$$ 且其余全是数字则改写为折扣后的金额，再拼回句子。
// 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 sentence 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2288.Apply%20Discount%20to%20Prices/README.md
namespace method1 {
class Solution {
public:
    string discountPrices(string sentence, int discount) {
        istringstream is(sentence);
        string w;
        string ans;
        auto check = [](string s) {
            if (s[0] != '$' || s.size() == 1) {
                return false;
            }
            for (int i = 1; i < s.size(); ++i) {
                if (!isdigit(s[i])) {
                    return false;
                }
            }
            return true;
        };
        while (is >> w) {
            if (check(w)) {
                long long v = stoll(w.substr(1)) * (100 - discount);
                char t[20];
                sprintf(t, "$%lld.%02lld", v / 100, v % 100);
                ans += t;
            } else {
                ans += w;
            }
            ans += ' ';
        }
        ans.pop_back();
        return ans;
    }
};
}

using Solution = method1::Solution;

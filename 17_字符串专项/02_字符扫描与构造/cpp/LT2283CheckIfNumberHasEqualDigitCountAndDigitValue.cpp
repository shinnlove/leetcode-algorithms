// LeetCode 2283 · 判断一个数的数字计数是否等于数位的值 / Check if Number Has Equal Digit Count and Digit Value · Easy
// 配套笔记  ../LT_2283_字符串专项_判断一个数的数字计数是否等于数位的值.md
// 手算样例 1（参数列表 → 参考结果）  ["1210"] → true
// 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
// 17_字符串专项 / 02_字符扫描与构造 · 全局 #1919
// https://leetcode.cn/problems/check-if-number-has-equal-digit-count-and-digit-value/
// 计数 + 枚举
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2283.Check%20if%20Number%20Has%20Equal%20Digit%20Count%20and%20Digit%20Value/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 计数 + 枚举
// 要求 $num[i]$ 等于数字 $i$ 在串中的出现次数。长度至多 $10$，先计数再按下标核对即可。 $Counter$ 统计各位，再检查 $cnt[i]$ 是否等于 $num[i]$。
// 时间复杂度 O(n)，空间复杂度 O(／\Sigma／)。其中 n 是字符串 num 的长度，而 ／\Sigma／ 是数字的取值范围，即 10。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2283.Check%20if%20Number%20Has%20Equal%20Digit%20Count%20and%20Digit%20Value/README.md
namespace method1 {
class Solution {
public:
    bool digitCount(string num) {
        int cnt[10]{};
        for (char& c : num) {
            // cnt 以 c - '0' 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            ++cnt[c - '0'];
        }
        for (int i = 0; i < num.size(); ++i) {
            if (cnt[i] != num[i] - '0') {
                return false;
            }
        }
        return true;
    }
};
}

using Solution = method1::Solution;

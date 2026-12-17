// LeetCode 166 · 分数到小数 / Fraction to Recurring Decimal · Medium
// 配套笔记  ../LT_0166_字符串专项_分数到小数.md
// 余数重复意味着循环节，记录首次出现位置。
// 手算样例 1（参数列表 → 参考结果）  [1,2] → "0.5"
// 自测  跟踪下一个尚未解析的字符位置。每完成一个片段后，检查是否还需要消费分隔符。
// 17_字符串专项 / 03_解析与编码 · 全局 #501
// https://leetcode.cn/problems/fraction-to-recurring-decimal/
// 数学 + 哈希表
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0166.Fraction%20to%20Recurring%20Decimal/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 数学 + 哈希表
// 把分数转成小数，循环节要加括号。长除法产生循环，当且仅当余数重复。先处理符号与整数部分；小数阶段用哈希表记下每个余数第一次出现的位置，余数再现则在该位置插入括号。余数为 $0$ 则是有限小数。 我们首先判断 $numerator$ 是否为 $0$，如果是，则直接返回 `"0"`。 接着我们判断 $numerator$ 和 $denominator$ 是否异号，如果是，则结果为负数，我们将结果的第一个字符设为 `"-"`。 然后我们将 $numerator$ 和 $denominator$ 取绝对值，分别记为 $a$ 和 $b$。由于分子和分母的范围为 $[-2^{31}, 2^{31} - 1]$，直接取绝对值可能会溢出，因此我们将 $a$ 和 $b$ 都转换为长整型。 接着我们计算整数部分，即 $a$ 除以 $b$ 的整数部分，将其转换为字符串并添加到结果中。然后我们将 $a$ 取余 $b$，记为 $a$。
// 时间复杂度 O(l)，空间复杂度 O(l)。其中 l 为结果的长度，本题中 l < 10^4。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0166.Fraction%20to%20Recurring%20Decimal/README.md
namespace method1 {
class Solution {
public:
    string fractionToDecimal(int numerator, int denominator) {
        if (numerator == 0) {
            return "0";
        }
        string ans;
        bool neg = (numerator > 0) ^ (denominator > 0);
        if (neg) {
            ans += "-";
        }
        long long a = abs(1LL * numerator), b = abs(1LL * denominator);
        ans += to_string(a / b);
        a %= b;
        if (a == 0) {
            return ans;
        }
        ans += ".";
        unordered_map<long long, int> d;
        while (a) {
            d[a] = ans.size();
            a *= 10;
            ans += to_string(a / b);
            a %= b;
            if (d.contains(a)) {
                ans.insert(d[a], "(");
                ans += ")";
                break;
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;

// LeetCode 12 · 整数转罗马数字 / Integer to Roman · Medium
// 配套笔记  ../LT_0012_数学与数论_整数转罗马数字.md
// 按数值从大到小贪心拼罗马数字。
// 手算样例 1（参数列表 → 参考结果）  [3749] → "MMMDCCXLIX"
// 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
// 20_数学与数论 / 01_整数数论与组合 · 全局 #108
// https://leetcode.cn/problems/integer-to-roman/
// 贪心
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0012.Integer%20to%20Roman/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心
// 按千、百、十、个分别查表，再单独处理 $4$、 $9$ 的减法写法，在 $1 ≤ num ≤ 3999$ 的范围内可以接受，但普通累加与减法形式要分成两套规则，分支多、容易遗漏。 注意到，若把 $CM=900$、 $CD=400$、 $XC=90$ 等也视为独立面额，罗马数字就变成一组从大到小的固定面值。题目保证表示唯一，因此每次选取还能放下的最大面额一定合法。我们按面额从大到小扫描，当前剩余值不小于该面额时便减去并拼接对应符号。 我们可以先将所有可能的符号 $cs$ 和对应的数值 $vs$ 列出来，然后从大到小枚举每个数值 $vs[i]$，每次尽可能多地使用该数值对应的符号 $cs[i]$，直到数字 $num$ 变为 $0$。
// 时间复杂度 O(m)，空间复杂度 O(m)。其中 m 为符号的个数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0012.Integer%20to%20Roman/README.md
namespace method1 {
class Solution {
public:
    string intToRoman(int num) {
        vector<string> cs = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};
        vector<int> vs = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
        string ans;
        for (int i = 0; i < cs.size(); ++i) {
            while (num >= vs[i]) {
                num -= vs[i];
                // 本轮对 ans 的贡献是 cs[i]。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += cs[i];
            }
        }
        return ans;
    }
};
}

using Solution = method1::Solution;

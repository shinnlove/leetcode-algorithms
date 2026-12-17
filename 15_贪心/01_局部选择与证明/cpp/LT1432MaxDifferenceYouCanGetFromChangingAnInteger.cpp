// LeetCode 1432 · 改变一个整数能得到的最大差值 / Max Difference You Can Get From Changing an Integer · Medium
// 配套笔记  ../LT_1432_贪心_改变一个整数能得到的最大差值.md
// 手算样例 1（参数列表 → 参考结果）  [555] → 888
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1054
// https://leetcode.cn/problems/max-difference-you-can-get-from-changing-an-integer/
// 贪心
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1432.Max%20Difference%20You%20Can%20Get%20From%20Changing%20an%20Integer/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心
// $num≤ 10^8$，数位很少。一次替换会改写所有相同数字，要让差值最大，应分别构造替换后的最大数与最小数。 最大数：从高位找到第一个不是 $9$ 的数字，把它全部换成 $9$。最小数：若首位不是 $1$，把该数字全换成 $1$；否则在后续位找一个不是 $0$ 或 $1$ 的数字换成 $0$，以免出现前导零或与首位冲突。 要想得到最大差值，那么我们应该拿到最大值与最小值，这样差值最大。 因此，我们先从高到低枚举 $nums$ 每个位置上的数，如果数字不为 `9`，就将所有该数字替换为 `9`，得到最大整数 $a$。 接下来，我们再从高到低枚举 $nums$ 每个位置上的数，首位不能为 `0`，因此如果首位不为 `1`，我们将其替换为 `1`；如果非首位，且数字不与首位相同，我们将其替换为 `0`，得到最大整数 $b$。 答案为差值 $a - b$。
// 时间复杂度 O(log num)，空间复杂度 O(log num)。其中 nums 为给定整数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1432.Max%20Difference%20You%20Can%20Get%20From%20Changing%20an%20Integer/README.md
namespace method1 {
class Solution {
public:
    int maxDiff(int num) {
        auto replace = [](string& s, char a, char b) {
            for (auto& c : s) {
                if (c == a) {
                    c = b;
                }
            }
        };
        string a = to_string(num);
        string b = a;
        for (int i = 0; i < a.size(); ++i) {
            if (a[i] != '9') {
                replace(a, a[i], '9');
                break;
            }
        }
        if (b[0] != '1') {
            replace(b, b[0], '1');
        } else {
            for (int i = 1; i < b.size(); ++i) {
                if (b[i] != '0' && b[i] != '1') {
                    replace(b, b[i], '0');
                    break;
                }
            }
        }
        return stoi(a) - stoi(b);
    }
};
}

using Solution = method1::Solution;

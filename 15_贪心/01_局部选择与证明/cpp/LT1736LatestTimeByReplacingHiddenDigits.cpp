// LeetCode 1736 · 替换隐藏数字得到的最晚时间 / Latest Time by Replacing Hidden Digits · Easy
// 配套笔记  ../LT_1736_贪心_替换隐藏数字得到的最晚时间.md
// 手算样例 1（参数列表 → 参考结果）  ["2?:?0"] → "23:50"
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #1889
// https://leetcode.cn/problems/latest-time-by-replacing-hidden-digits/
// 贪心
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1736.Latest%20Time%20by%20Replacing%20Hidden%20Digits/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心
// 合法时刻为 $00$:$00$ 到 $23$:$59$，要把 $?$ 换成数字使时刻尽量晚。各位约束局部，从左到右贪心取最大可行数字即可。 小时十位依赖个位是否已是 $4$– $9$；小时个位依赖十位是否为 $2$；分钟两位分别最大为 $5$ 与 $9$。
// 时间复杂度 O(1)，空间复杂度 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1736.Latest%20Time%20by%20Replacing%20Hidden%20Digits/README.md
namespace method1 {
class Solution {
public:
    string maximumTime(string time) {
        if (time[0] == '?') {
            time[0] = (time[1] >= '4' && time[1] <= '9') ? '1' : '2';
        }
        if (time[1] == '?') {
            time[1] = (time[0] == '2') ? '3' : '9';
        }
        if (time[3] == '?') {
            time[3] = '5';
        }
        if (time[4] == '?') {
            time[4] = '9';
        }
        return time;
    }
};
}

using Solution = method1::Solution;

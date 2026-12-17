// LeetCode 1323 · 6 和 9 组成的最大数字 / Maximum 69 Number · Easy
// 配套笔记  ../LT_1323_贪心_6_和_9_组成的最大数字.md
// 手算样例 1（参数列表 → 参考结果）  [9669] → 9969
// 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
// 15_贪心 / 01_局部选择与证明 · 全局 #842
// https://leetcode.cn/problems/maximum-69-number/
// 贪心
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1323.Maximum%2069%20Number/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 贪心
// 只能把 $6$ 改成 $9$，改一处后要让数值最大。高位的提升大于低位，因此把最左边的 $6$ 换成 $9$ 即可；若没有 $6$，原数已是最大。字符串上只替换首次出现的 `'6'` 与这一观察一致。 我们将数组转换为字符串，然后从左到右遍历字符串，找到第一个出现的 $6$，将其替换为 $9$，然后返回转换后的字符串对应的整数即可。
// 时间复杂度 O(log num)，空间复杂度 O(log num)。其中 num 为给定的整数。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1323.Maximum%2069%20Number/README.md
namespace method1 {
class Solution {
public:
    int maximum69Number(int num) {
        string s = to_string(num);
        for (char& ch : s) {
            if (ch == '6') {
                ch = '9';
                break;
            }
        }
        return stoi(s);
    }
};
}

using Solution = method1::Solution;

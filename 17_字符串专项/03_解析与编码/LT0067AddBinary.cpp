// LeetCode 67 · 二进制求和 / Add Binary · Medium
// 17_字符串专项 / 03_解析与编码 · 全局 #138
// https://leetcode.cn/problems/add-binary/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0067.Add%20Binary/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 二进制串长度可达 $10^4$，不能转换成普通整数再相加。 两串长度可能不同，最高位仍可能再产生进位，这与十进制竖式相同。为此从低位对齐向高位累加，用 $carry$ 记录进位；两个指针自末尾同步前移，缺位视为 $0$，循环条件同时包含 $carry$，使最后多出的进位也会写入答案。 我们用一个变量 $carry$ 记录当前的进位，用两个指针 $i$ 和 $j$ 分别指向 $a$ 和 $b$ 的末尾，从末尾到开头逐位相加即可。
// 时间复杂度 O(max(m, n))，空间复杂度 O(max(m, n))。其中 m 和 n 分别为字符串 a 和 b 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0067.Add%20Binary/README.md
namespace method1 {
class Solution {
public:
    string addBinary(string a, string b) {
        string ans;
        int i = a.size() - 1, j = b.size() - 1;
        for (int carry = 0; i >= 0 || j >= 0 || carry; --i, --j) {
            carry += (i >= 0 ? a[i] - '0' : 0) + (j >= 0 ? b[j] - '0' : 0);
            ans.push_back((carry % 2) + '0');
            carry /= 2;
        }
        reverse(ans.begin(), ans.end());
        return ans;
    }
};
}

using Solution = method1::Solution;

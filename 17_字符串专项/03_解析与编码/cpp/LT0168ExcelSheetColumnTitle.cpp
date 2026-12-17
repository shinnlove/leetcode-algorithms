// LeetCode 168 · Excel 表列名称 / Excel Sheet Column Title · Easy
// 配套笔记  ../LT_0168_字符串专项_Excel_表列名称.md
// 列名是没有零位的二十六进制。
// 手算样例 1（参数列表 → 参考结果）  [1] → "A"
// 自测  跟踪下一个尚未解析的字符位置。每完成一个片段后，检查是否还需要消费分隔符。
// 17_字符串专项 / 03_解析与编码 · 全局 #377
// https://leetcode.cn/problems/excel-sheet-column-title/
// 递归、Iteration
// https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/excel-sheet-column-title.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 递归
// Excel columns use a bijective base-26 system where A=1, B=2, ..., Z=26. Unlike standard base conversion where digits range from 0 to base-1, here digits range from 1 to 26. This means we need to adjust by subtracting 1 before finding each digit. After subtracting 1, we can use modulo 26 to find the rightmost character and divide by 26 to get the remaining prefix. Recursion handles this naturally: first solve for the prefix …
// 时间: O(log n) 空间: O(log n) for recursion stack.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/excel-sheet-column-title.md
namespace method1 {
class Solution {
public:
    string convertToTitle(int columnNumber) {
        if (columnNumber == 0) {
            return "";
        }
        int n = columnNumber - 1;
        return convertToTitle(n / 26) + char('A' + n % 26);
    }
};
}

// 解法 2 · 逐项维护状态
// The iterative approach works from right to left, building the result string in reverse. At each step, we extract the rightmost character, then reduce the number for the next iteration. Since we build characters from least significant to most significant, we reverse the result at the end. This avoids recursion overhead and makes the process explicit: subtract 1, find the character via modulo, divide by 26, and repeat until t…
// 时间: O(log n) 空间: O(1) extra space.
// 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/excel-sheet-column-title.md
namespace method2 {
class Solution {
public:
    string convertToTitle(int columnNumber) {
        string res;
        // 边界自测  令 columnNumber 恰好等于 0，不会进入循环体。若改变比较符号，最小反例是什么？
        while (columnNumber > 0) {
            columnNumber--;
            int offset = columnNumber % 26;
            res += ('A' + offset);
            columnNumber /= 26;
        }
        reverse(res.begin(), res.end());
        return res;
    }
};
}

using Solution = method1::Solution;

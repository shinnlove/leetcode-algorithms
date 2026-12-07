# LT_0168_字符串专项_Excel_表列名称

[Java（2 解）](<LT0168ExcelSheetColumnTitle.java>) · [Python（2 解）](<lt0168_excel_sheet_column_title.py>) · [C++（2 解）](<LT0168ExcelSheetColumnTitle.cpp>)

全局 **#0377 / 2000** · **47.06 分** · 简单 · 17_字符串专项 / 03_解析与编码

中国站 168 · 美国站 168 · Excel Sheet Column Title · 数学、字符串

## 题意与边界

给你一个整数 columnNumber ，返回它在 Excel 表中相对应的列名称。 

 例如： 

 
A -> 1
B -> 2
C -> 3
...
Z -> 26
AA -> 27
AB -> 28 
...

1 <= columnNumber <= 2^(31) - 1

输入 `[1]` → `"A"`

输入 `[28]` → `"AB"`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 递归 | 时间: O(log n) 空间: O(log n) for recursion stack. |
| Java 2 · Python 2 · C++ 2 | 逐项维护状态 | 时间: O(log n) 空间: O(1) extra space. |

### 递归

Excel columns use a bijective base-26 system where A=1, B=2, ..., Z=26. Unlike standard base conversion where digits range from 0 to base-1, here digits range from 1 to 26. This means we need to adjust by subtracting 1 before finding each digit.

After subtracting 1, we can use modulo 26 to find the rightmost character and divide by 26 to get the remaining prefix. Recursion handles this naturally: first solve for the prefix (if any), then append the current character.

```python
class Solution:
    def convertToTitle(self, columnNumber: int) -> str:
        if columnNumber == 0:
            return ""

        n = columnNumber - 1
        return self.convertToTitle(n // 26) + chr(n % 26 + ord('A'))
```

### 逐项维护状态

The iterative approach works from right to left, building the result string in reverse. At each step, we extract the rightmost character, then reduce the number for the next iteration. Since we build characters from least significant to most significant, we reverse the result at the end.

This avoids recursion overhead and makes the process explicit: subtract 1, find the character via modulo, divide by 26, and repeat until the number becomes 0.

## 手写时容易漏掉

- 列名是没有零位的二十六进制。

## 三语源码与本地验证

Java 类 `LT0168ExcelSheetColumnTitle`，包名 `com.shinnlove.springall.algorithm.leetcode.string_17.encoding`。题目入口 `convertToTitle`。每种语言的编号与上表一致。

`python3 run.py --id 168 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [12 整数转罗马数字](<../../20_数学与数论/01_整数数论与组合/LT_0012_数学与数论_整数转罗马数字.md>) | 按数值从大到小贪心拼罗马数字 |
| [273 整数转换英文表示](<LT_0273_字符串专项_整数转换英文表示.md>) | 按千为单位分组生成英文数字 |
| [38 外观数列](<LT_0038_字符串专项_外观数列.md>) | 对上一项按连续段计数后编码 |
| [13 罗马数字转整数](<LT_0013_字符串专项_罗马数字转整数.md>) | 较小数字在较大数字左侧时相减 |
| [8 字符串转换整数 (atoi)](<LT_0008_字符串专项_字符串转换整数_(atoi).md>) | 跳空格符号后解析数字，溢出要在乘十之前判断 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/excel-sheet-column-title/) · [美国站](https://leetcode.com/problems/excel-sheet-column-title/) · [中文官方正文](https://leetcode.cn/problems/excel-sheet-column-title/solutions/excelbiao-lie-ming-cheng-by-leetcode-sol-hgj4/)

官方正文列出 方法一：数学。

[C++1 / C++2 / Java1 / Java2 / Python1 / Python2](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/excel-sheet-column-title.md)

公司样本命中 Google、Amazon、Meta。F 频率 20.16，B 覆盖 9.90，C 官方清单 0.0，T 迁移 12.0，E 学习成本 5.0。

# LT_0168_字符串专项_Excel_表列名称

[Java（2 解）](<java/LT0168ExcelSheetColumnTitle.java>) · [Python（2 解）](<python/lt0168_excel_sheet_column_title.py>) · [C++（2 解）](<cpp/LT0168ExcelSheetColumnTitle.cpp>)

全局 **#0377 / 2000** · **47.06 分** · 简单 · 17_字符串专项 / 03_解析与编码

中国站 168 · 美国站 168 · Excel Sheet Column Title · 数学、字符串

[中国站](https://leetcode.cn/problems/excel-sheet-column-title/) · [美国站](https://leetcode.com/problems/excel-sheet-column-title/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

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

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `columnNumber = 1` | `"A"` |
| 2 | `columnNumber = 28` | `"AB"` |

留意样例 1。第 10 节会用同一组输入，验证一处容易写错的细节。

## 03 · 先想一个直接做法

按题意先手算「Excel 表列名称」的最小样例。先把输入拆成若干字段，逐段转换成数值或中间结构，再拼接结果。

## 04 · 找到瓶颈

若输入很长或数值超出内置类型，整体转换可能溢出。分隔符、符号和进位也会影响解释。

## 05 · 推导算法

<details>
<summary>查看推导 · 递归</summary>

**递归**

1. columnNumber 满足什么条件可立即得出结果？
2. 补全递归参数和返回值，考虑 n

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。先遮住最右列，按执行顺序推算每一步的结果。

样例数据为 `columnNumber = 1`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| 判断 `columnNumber == 0` | `columnNumber=1` | `False` |
| `n = columnNumber - 1` | `columnNumber=1` | `n=0` |
| 判断 `columnNumber == 0` | `columnNumber=0` | `True` |
| 返回 `''` | `columnNumber=0` | `""` |
| 返回 `self.convertToTitle(n // 26) + chr(n % 26 + ord('A'))` | `columnNumber=1, n=0` | `"A"` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

列名是没有零位的二十六进制。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **递归**。

当前字符在什么上下文里出现？区分已经确认的部分、正在积累的部分，以及遇到边界时必须完成的操作。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. columnNumber 满足什么条件可立即得出结果？
2. 补全递归参数和返回值，考虑 n

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public String convertToTitle(int columnNumber) {
        if (/* TODO 1 · columnNumber 满足什么条件可立即得出结果？ */) {
            return "";
        }
        int n = columnNumber - 1;
        return /* TODO 2 · 补全递归参数和返回值，考虑 n */;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 递归</summary>

```java
class Solution {
    public String convertToTitle(int columnNumber) {
        if (columnNumber == 0) {
            return "";
        }
        int n = columnNumber - 1;
        return convertToTitle(n / 26) + (char) ('A' + n % 26);
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0168ExcelSheetColumnTitle`，包名 `com.shinnlove.springall.algorithm.leetcode.string_17.encoding`。题目入口 `convertToTitle`。各语言的实现编号见第 11 节。

`python3 run.py --id 168 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

```sh
python3 run.py --id 168 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 列名是没有零位的二十六进制。

**改错一处会怎样？** 在 Python 解法 1 中，把 `columnNumber - 1` 改为 `columnNumber`，漏掉了一次偏移。本地样例 1 的参数为 `[1]`，修改后得到 `"B"`，参考结果为 `"A"`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 递归 | 时间: O(log n) 空间: O(log n) for recursion stack. |
| Java 2 · Python 2 · C++ 2 | 逐项维护状态 | 时间: O(log n) 空间: O(1) extra space. |

## 12 · 解法与取舍

先对照 **递归** 与 **逐项维护状态**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>递归 · 补充实现</summary>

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

</details>

<details>
<summary>逐项维护状态</summary>

The iterative approach works from right to left, building the result string in reverse. At each step, we extract the rightmost character, then reduce the number for the next iteration. Since we build characters from least significant to most significant, we reverse the result at the end.

This avoids recursion overhead and makes the process explicit: subtract 1, find the character via modulo, divide by 26, and repeat until the number becomes 0.

</details>

## 13 · 面试追问

**把条件换成「12 整数转罗马数字」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

按数值从大到小贪心拼罗马数字

</details>

## 14 · 英文回答

> I’ll walk through one step of `convertToTitle` using the Python version. With `columnNumber=1`, the condition `columnNumber == 0` evaluates to `False`.

> I state what one recursive call must accomplish and test the base case first. I also account for the maximum depth of the call stack.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [12 整数转罗马数字](<../../20_数学与数论/01_整数数论与组合/LT_0012_数学与数论_整数转罗马数字.md>) | 按数值从大到小贪心拼罗马数字 |
| [273 整数转换英文表示](<LT_0273_字符串专项_整数转换英文表示.md>) | 按千为单位分组生成英文数字 |
| [38 外观数列](<LT_0038_字符串专项_外观数列.md>) | 对上一项按连续段计数后编码 |
| [13 罗马数字转整数](<LT_0013_字符串专项_罗马数字转整数.md>) | 较小数字在较大数字左侧时相减 |
| [8 字符串转换整数 (atoi)](<LT_0008_字符串专项_字符串转换整数_(atoi).md>) | 跳空格符号后解析数字，溢出要在乘十之前判断 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/excel-sheet-column-title/) · [美国站](https://leetcode.com/problems/excel-sheet-column-title/) · [中文官方正文](https://leetcode.cn/problems/excel-sheet-column-title/solutions/excelbiao-lie-ming-cheng-by-leetcode-sol-hgj4/)

官方正文列出 方法一：数学。

[C++1 / C++2 / Java1 / Java2 / Python1 / Python2](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/excel-sheet-column-title.md)

公司样本命中 Google、Amazon、Meta。F 频率 20.16，B 覆盖 9.90，C 官方清单 0.0，T 迁移 12.0，E 学习成本 5.0。

</details>

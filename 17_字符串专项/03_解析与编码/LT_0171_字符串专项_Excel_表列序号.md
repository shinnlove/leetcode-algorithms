# LT_0171_字符串专项_Excel_表列序号

[Java（1 解）](<LT0171ExcelSheetColumnNumber.java>) · [Python（1 解）](<lt0171_excel_sheet_column_number.py>) · [C++（2 解）](<LT0171ExcelSheetColumnNumber.cpp>)

全局 **#0665 / 2000** · **36.31 分** · 简单 · 17_字符串专项 / 03_解析与编码

中国站 171 · 美国站 171 · Excel Sheet Column Number · 数学、字符串

## 题意与边界

给你一个字符串 columnTitle ，表示 Excel 表格中的列名称。返回 该列名称对应的列序号 。 

 例如： 

 
A -> 1
B -> 2
C -> 3
...
Z -> 26
AA -> 27
AB -> 28 
...

1 <= columnTitle.length <= 7 
 columnTitle 仅由大写英文组成 
 columnTitle 在范围 ["A", "FXSHRXW"] 内

输入 `["A"]` → `1`

输入 `["AB"]` → `28`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 进制转换 | 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串 columnTitle 的长度。 |
| C++ 2 | 前缀和 | 时间 O(n)，空间 O(1) |

### 进制转换

列名转序号，是 $168$ 的逆过程：每位是 $1\ldots 26$ 的 $26$ 进制。从左到右累加 $ans=ans× 26 + (c-'A'+1)$，与把十进制字符串转整数同一套路。

Excel 表格中的列名称是一种 26 进制的表示方法。例如，"AB" 表示的列序号是 $1 × 26 + 2 = 28$。

因此，我们可以遍历字符串 `columnTitle`，将每个字符转换为对应的数值，然后计算结果即可。

```python
class Solution:
    def titleToNumber(self, columnTitle: str) -> int:
        ans = 0
        for c in map(ord, columnTitle):
            ans = ans * 26 + c - ord("A") + 1
        return ans
```

### 前缀和

完整实现位于本题的 C++ 文件。返回处 `[](int acc, char c) { return acc * 26 + (c - 'A' + 1); })` 给出了这一版最终取值的位置。

## 手写时容易漏掉

- 进制转换：列名转序号，是 168 的逆过程：每位是 1\ldots 26 的 26 进制。从左到右累加 ans=ans\times 26 + (c-'A'+1)，与把十进制字符串转整数同一套路。

## 三语源码与本地验证

Java 类 `LT0171ExcelSheetColumnNumber`，包名 `com.shinnlove.springall.algorithm.leetcode.string_17.encoding`。题目入口 `titleToNumber`。每种语言的编号与上表一致。

`python3 run.py --id 171 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [168 Excel 表列名称](<LT_0168_字符串专项_Excel_表列名称.md>) | 列名是没有零位的二十六进制 |
| [166 分数到小数](<LT_0166_字符串专项_分数到小数.md>) | 余数重复意味着循环节，记录首次出现位置 |
| [273 整数转换英文表示](<LT_0273_字符串专项_整数转换英文表示.md>) | 按千为单位分组生成英文数字 |
| [14 最长公共前缀](<LT_0014_字符串专项_最长公共前缀.md>) | 同属「字符串专项_解析与编码比较」，对照题的主解为字符比较。 |
| [13 罗马数字转整数](<LT_0013_字符串专项_罗马数字转整数.md>) | 同属「字符串专项_解析与编码比较」，对照题的主解为哈希表 + 模拟。 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/excel-sheet-column-number/) · [美国站](https://leetcode.com/problems/excel-sheet-column-number/) · [中文官方正文](https://leetcode.cn/problems/excel-sheet-column-number/solutions/excelbiao-lie-xu-hao-by-leetcode-solutio-r29l/)

官方正文列出 方法一：进制转换。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0171.Excel%20Sheet%20Column%20Number/README.md) · [C++2](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/171.%20Excel%20Sheet%20Column%20Number)

公司样本命中 Google、Amazon。F 频率 12.71，B 覆盖 6.60，C 官方清单 0.0，T 迁移 12.0，E 学习成本 5.0。

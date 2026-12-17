# LT_0171_字符串专项_Excel_表列序号

[Java（1 解）](<java/LT0171ExcelSheetColumnNumber.java>) · [Python（1 解）](<python/lt0171_excel_sheet_column_number.py>) · [C++（2 解）](<cpp/LT0171ExcelSheetColumnNumber.cpp>)

全局 **#0665 / 2000** · **36.31 分** · 简单 · 17_字符串专项 / 03_解析与编码

中国站 171 · 美国站 171 · Excel Sheet Column Number · 数学、字符串

[中国站](https://leetcode.cn/problems/excel-sheet-column-number/) · [美国站](https://leetcode.com/problems/excel-sheet-column-number/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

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

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `columnTitle = "A"` | `1` |
| 2 | `columnTitle = "AB"` | `28` |

留意样例 1。第 10 节会用同一组输入，验证一处容易写错的细节。

## 03 · 先想一个直接做法

列名转序号，是 $168$ 的逆过程：每位是 $1\ldots 26$ 的 $26$ 进制。

## 04 · 找到瓶颈

从左到右累加 $ans=ans× 26 + (c-'A'+1)$，与把十进制字符串转整数同一套路。

## 05 · 推导算法

<details>
<summary>查看推导 · 进制转换</summary>

列名转序号，是 $168$ 的逆过程：每位是 $1\ldots 26$ 的 $26$ 进制。从左到右累加 $ans=ans× 26 + (c-'A'+1)$，与把十进制字符串转整数同一套路。

Excel 表格中的列名称是一种 26 进制的表示方法。例如，"AB" 表示的列序号是 $1 × 26 + 2 = 28$。

因此，我们可以遍历字符串 `columnTitle`，将每个字符转换为对应的数值，然后计算结果即可。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。先遮住最右列，按执行顺序推算每一步的结果。

样例数据为 `columnTitle = "A"`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `ans = 0` | — | `ans=0` |
| 取一项 | `columnTitle="A"` | `c=65` |
| `ans = ans * 26 + c - ord('A') + 1` | `ans=0, c=65` | `ans=1` |
| 返回 `ans` | `columnTitle="A", ans=1` | `1` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

进制转换：列名转序号，是 168 的逆过程：每位是 1\ldots 26 的 26 进制。从左到右累加 ans=ans\times 26 + (c-'A'+1)，与把十进制字符串转整数同一套路。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **进制转换**。

从左到右累加 $ans=ans× 26 + (c-'A'+1)$，与把十进制字符串转整数同一套路。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 从 ans 读取正确位置的字符
2. 选出保存最终结果的变量

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public int titleToNumber(String columnTitle) {
        int ans = 0;
        for (int i = 0; i < columnTitle.length(); ++i) {
            ans = /* TODO 1 · 从 ans 读取正确位置的字符 */;
        }
        return /* TODO 2 · 选出保存最终结果的变量 */;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 进制转换</summary>

```java
class Solution {
    public int titleToNumber(String columnTitle) {
        int ans = 0;
        for (int i = 0; i < columnTitle.length(); ++i) {
            ans = ans * 26 + (columnTitle.charAt(i) - 'A' + 1);
        }
        return ans;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0171ExcelSheetColumnNumber`，包名 `com.shinnlove.springall.algorithm.leetcode.string_17.encoding`。题目入口 `titleToNumber`。各语言的实现编号见第 11 节。

`python3 run.py --id 171 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

```sh
python3 run.py --id 171 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 进制转换：列名转序号，是 168 的逆过程：每位是 1\ldots 26 的 26 进制。从左到右累加 ans=ans\times 26 + (c-'A'+1)，与把十进制字符串转整数同一套路。

**改错一处会怎样？** 在 Python 解法 1 中，把 `ans * 26 + c - ord('A') + 1` 改为 `ans * 26 + c - ord('A')`，处理两端的偏移时少算了一位。本地样例 1 的参数为 `["A"]`，修改后得到 `0`，参考结果为 `1`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 进制转换 | 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串 columnTitle 的长度。 |
| C++ 2 | 前缀和 | 时间 O(n)，空间 O(1) |

## 12 · 解法与取舍

先对照 **进制转换** 与 **前缀和**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>进制转换 · 补充实现</summary>

```python
class Solution:
    def titleToNumber(self, columnTitle: str) -> int:
        ans = 0
        for c in map(ord, columnTitle):
            ans = ans * 26 + c - ord("A") + 1
        return ans
```

</details>

<details>
<summary>前缀和</summary>

完整实现位于本题的 C++ 文件。返回处 `[](int acc, char c) { return acc * 26 + (c - 'A' + 1); })` 给出了这一版最终取值的位置。

</details>

## 13 · 面试追问

**把条件换成「168 Excel 表列名称」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

列名是没有零位的二十六进制

</details>

## 14 · 英文回答

> I’ll walk through one step of `titleToNumber` using the Python version. With `columnTitle="A", ans=1`, the expression `ans` returns `1`.

> I define how each character changes the current state and test the transition at the end of the input.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [168 Excel 表列名称](<LT_0168_字符串专项_Excel_表列名称.md>) | 列名是没有零位的二十六进制 |
| [166 分数到小数](<LT_0166_字符串专项_分数到小数.md>) | 余数重复意味着循环节，记录首次出现位置 |
| [273 整数转换英文表示](<LT_0273_字符串专项_整数转换英文表示.md>) | 按千为单位分组生成英文数字 |
| [14 最长公共前缀](<LT_0014_字符串专项_最长公共前缀.md>) | 同属「字符串专项_解析与编码比较」，对照题的主解为字符比较。 |
| [13 罗马数字转整数](<LT_0013_字符串专项_罗马数字转整数.md>) | 同属「字符串专项_解析与编码比较」，对照题的主解为哈希表 + 模拟。 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/excel-sheet-column-number/) · [美国站](https://leetcode.com/problems/excel-sheet-column-number/) · [中文官方正文](https://leetcode.cn/problems/excel-sheet-column-number/solutions/excelbiao-lie-xu-hao-by-leetcode-solutio-r29l/)

官方正文列出 方法一：进制转换。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0171.Excel%20Sheet%20Column%20Number/README.md) · [C++2](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/171.%20Excel%20Sheet%20Column%20Number)

公司样本命中 Google、Amazon。F 频率 12.71，B 覆盖 6.60，C 官方清单 0.0，T 迁移 12.0，E 学习成本 5.0。

</details>

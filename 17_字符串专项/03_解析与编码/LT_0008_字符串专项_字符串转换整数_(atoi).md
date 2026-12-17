# LT_0008_字符串专项_字符串转换整数_(atoi)

[Java（2 解）](<java/LT0008StringToIntegerAtoi.java>) · [Python（2 解）](<python/lt0008_string_to_integer_atoi.py>) · [C++（2 解）](<cpp/LT0008StringToIntegerAtoi.cpp>)

全局 **#0274 / 2000** · **52.27 分** · 中等 · 17_字符串专项 / 03_解析与编码

中国站 8 · 美国站 8 · String to Integer (atoi) · 字符串

[中国站](https://leetcode.cn/problems/string-to-integer-atoi/) · [美国站](https://leetcode.com/problems/string-to-integer-atoi/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

请你来实现一个 myAtoi(string s) 函数，使其能将字符串转换成一个 32 位有符号整数。

函数 myAtoi(string s) 的算法如下：

空格： 读入字符串并丢弃无用的前导空格（ " " ）
符号： 检查下一个字符（假设还未到字符末尾）为 '-' 还是 '+' 。如果两者都不存在，则假定结果为正。
转换： 通过跳过前置零来读取该整数，直到遇到非数字字符或到达字符串的结尾。如果没有读取数字，则结果为0。
舍入： 如果整数数超过 32 位有符号整数范围 [−2^(31), 2^(31 )− 1] ，需要截断这个整数，使其保持在这个范围内。具体来说，小于 −2^(31) 的整数应该被舍入为 −2^(31) ，大于 2^(31 )− 1 的整数应该被舍入为 2^(31 )− 1 。

返回整数作为最终结果。

0 <= s.length <= 200
s 由英文字母（大写和小写）、数字（ 0-9 ）、 ' ' 、 '+' 、 '-' 和 '.' 组成

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `s = "42"` | `42` |
| 2 | `s = " -042"` | `-42` |

字符串 42 没有前导空格或负号。先读 4 得到 4，再把已有值乘 10 并加上 2，得到 42。

## 03 · 先想一个直接做法

先提取前导空格后的可选符号和连续数字，用足够大的整数保存完整数值，再将它限制到 32 位有符号整数范围。

## 04 · 找到瓶颈

输入中的连续数字可能很长，甚至会让 long 溢出。若在乘 10 之前就能判定下一位会越界，便无需保存完整大整数。

## 05 · 推导算法

<details>
<summary>查看推导 · 遍历字符串</summary>

转换规则只需从左到右扫描一遍，时间复杂度为 $O(n)$， $n ≤ 200$ 可以接受。顺序不可颠倒：符号出现在数字之前，数字必须连续，一旦遇到非数字就应停止；最后还要把结果限制在 $32$ 位整数范围内。
若不允许使用 $64$ 位整数，则不能先算出完整结果再截断。我们累加绝对值，每次乘 $10$ 之前与 $⌊ (2^{31}-1)/10 ⌋$ 比较，一旦越界则按符号分别返回 $2^{31}-1$ 或 $-2^{31}$。正负情形共用同一上界，最后再乘以 $sign$；空串或全空格没有数字，返回 $0$。

我们首先判断字符串是否为空，如果是，直接返回 $0$。

否则，我们需要遍历字符串，跳过前导空格，判断第一个非空格字符是否为正负号。

接着遍历后面的字符，如果是数字，我们判断添加该数字是否会导致整数溢出，如果会，我们根据正负号返回结果。否则我们将数字添加到结果中。继续遍历后面的字符，直到遇到非数字字符或者遍历结束。

遍历结束后，我们根据正负号返回结果。

同面试题 67. 把字符串转换成整数。

**对照 Java 的关键语句**

1. res 中已有的十进制数字先左移一位，再把读到的新数字放进个位。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `s = "42"`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| 判断 `not s` | `s="42"` | `False` |
| `sign = -1 if s[i] == '-' else 1` | `s[0]="4", i=0` | `sign=1` |
| `res, flag = (0, (2 ** 31 - 1) // 10)` | — | `res=0, flag=214748364` |
| `c = int(s[i])` | `s[0]="4", i=0` | `c=4` |
| `res = res * 10 + c` | `res=0, c=4` | `res=4` |
| `i += 1` | `i=0` | `i=1` |
| `c = int(s[i])` | `s[1]="2", i=1` | `c=2` |
| 返回 `sign * res` | `s="42", sign=1, res=42` | `42` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

比较累积值与 214748364。若恰好相等且下一位大于 7，代码直接按符号返回上限或下限。负数恰好为 −2147483648 时也会得到正确的下限。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **遍历字符串**。

res 中已有的十进制数字先左移一位，再把读到的新数字放进个位。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. s、i 在什么状态下需要再执行一轮？
2. i、n 满足什么条件可立即得出结果？
3. s、i 应满足哪种字符匹配条件？
4. s、i 满足什么条件后可提前终止？

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public int myAtoi(String s) {
        if (s == null) return 0;
        int n = s.length();
        if (n == 0) return 0;
        int i = 0;
        while (/* TODO 1 · s、i 在什么状态下需要再执行一轮？ */) {
            if (/* TODO 2 · i、n 满足什么条件可立即得出结果？ */) return 0;
        }
        int sign = 1;
        if (/* TODO 3 · s、i 应满足哪种字符匹配条件？ */) sign = -1;
        if (s.charAt(i) == '-' || s.charAt(i) == '+') ++i;
        int res = 0, flag = Integer.MAX_VALUE / 10;
        for (; i < n; ++i) {
            if (/* TODO 4 · s、i 满足什么条件后可提前终止？ */) break;
            if (res > flag || (res == flag && s.charAt(i) > '7'))
                return /* TODO 5 · 区分两种返回情况，检查 sign */;
            res = /* TODO 6 · 从 res 读取正确位置的字符 */;
        }
        return sign * res;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 遍历字符串</summary>

```java
class Solution {
    public int myAtoi(String s) {
        if (s == null) return 0;
        int n = s.length();
        if (n == 0) return 0;
        int i = 0;
        while (s.charAt(i) == ' ') {
            if (++i == n) return 0;
        }
        int sign = 1;
        if (s.charAt(i) == '-') sign = -1;
        if (s.charAt(i) == '-' || s.charAt(i) == '+') ++i;
        int res = 0, flag = Integer.MAX_VALUE / 10;
        for (; i < n; ++i) {
            if (s.charAt(i) < '0' || s.charAt(i) > '9') break;
            if (res > flag || (res == flag && s.charAt(i) > '7'))
                return sign > 0 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            res = res * 10 + (s.charAt(i) - '0');
        }
        return sign * res;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0008StringToIntegerAtoi`，包名 `com.shinnlove.springall.algorithm.leetcode.string_17.encoding`。题目入口 `myAtoi`。各语言的实现编号见第 11 节。

`python3 run.py --id 8 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 6 组本地用例。

```sh
python3 run.py --id 8 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 跳空格符号后解析数字，溢出要在乘十之前判断。

**改错一处会怎样？** 在 Python 解法 1 中，把 `i = 0` 改为 `i = 1`，这一个初值或标记值会影响后续处理。本地样例 1 的参数为 `["42"]`，修改后得到 `2`，参考结果为 `42`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 遍历字符串 | 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串的长度。我们只需要依次处理所有字符。 |
| Java 2 | 字符排序键实现 | 时间 O(n)，空间 O(1) |
| Python 2 | 正则匹配实现 | 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。 |
| C++ 2 | 递归调用实现 | 时间 O(n)，空间 O(1) |

## 12 · 解法与取舍

先对照 **遍历字符串** 与 **字符排序键实现**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>遍历字符串 · 补充实现</summary>

```python
class Solution:
    def myAtoi(self, s: str) -> int:
        if not s:
            return 0
        n = len(s)
        if n == 0:
            return 0
        i = 0
        while s[i] == ' ':
            i += 1
            if i == n:
                return 0
        sign = -1 if s[i] == '-' else 1
        if s[i] in ['-', '+']:
            i += 1
        res, flag = 0, (2**31 - 1) // 10
        while i < n:
            if not s[i].isdigit():
                break
            c = int(s[i])
            if res > flag or (res == flag and c > 7):
                return 2**31 - 1 if sign > 0 else -(2**31)
            res = res * 10 + c
            i += 1
        return sign * res
```

</details>

<details>
<summary>字符排序键实现</summary>

代码使用字符排序键。与首解相比，省去乘除取位。 完整实现位于本题的 Java 文件。返回处 `return sign * (int) num` 给出了这一版最终取值的位置。

</details>

<details>
<summary>正则匹配实现</summary>

Python代码如下。

</details>

<details>
<summary>递归调用实现</summary>

代码使用递归调用。与首解相比，省去乘除取位。 完整实现位于本题的 C++ 文件。返回处 `return sign * num` 给出了这一版最终取值的位置。

</details>

## 13 · 面试追问

**遇到 12abc34 时，为什么不能继续读取 34？**

<details>
<summary>展开参考思路</summary>

本题只解析开头连续的数字段。读到 a 时转换已经结束，后面即使还有数字也不再参与，答案是 12。

</details>

## 14 · 英文回答

> I skip leading spaces, read at most one sign, and consume consecutive digits. Before multiplying by ten, I check whether the next digit would exceed the allowed magnitude and clamp the result if needed.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [2 两数相加](<../../08_链表/02_合并与排序/LT_0002_链表_两数相加.md>) | 同一进位思想迁移到低位在前的链表 |
| [65 有效数字](<LT_0065_字符串专项_有效数字.md>) | 是否合法与转成数值不同，要识别符号小数点指数位置 |
| [43 字符串相乘](<LT_0043_字符串专项_字符串相乘.md>) | 逐位乘法把乘积累积到对应结果位 |
| [38 外观数列](<LT_0038_字符串专项_外观数列.md>) | 对上一项按连续段计数后编码 |
| [66 加一](<../../20_数学与数论/01_整数数论与组合/LT_0066_数学与数论_加一.md>) | 数字数组加一，注意连续九与最终扩容 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/string-to-integer-atoi/) · [美国站](https://leetcode.com/problems/string-to-integer-atoi/) · [中文官方正文](https://leetcode.cn/problems/string-to-integer-atoi/solutions/zi-fu-chuan-zhuan-huan-zheng-shu-atoi-by-leetcode-/)

官方正文列出 方法一：自动机。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0008.String%20to%20Integer%20%28atoi%29/README.md) · [C++2 / Java2](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/8.%20String%20to%20Integer%20%28atoi%29) · [Python2](https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/1-99/8.%20String%20to%20Integer%20%28atoi%29%20%E5%AD%97%E7%AC%A6%E4%B8%B2%E8%BD%AC%E6%8D%A2%E6%95%B4%E6%95%B0%20%28atoi%29.md)

公司样本命中 Google、Amazon、Meta。F 频率 26.37，B 覆盖 9.90，C 官方清单 0.0，T 迁移 12.0，E 学习成本 4.0。

</details>

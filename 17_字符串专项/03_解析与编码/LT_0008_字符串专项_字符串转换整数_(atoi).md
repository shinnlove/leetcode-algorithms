# LT_0008_字符串专项_字符串转换整数_(atoi)

[Java（2 解）](<LT0008StringToIntegerAtoi.java>) · [Python（2 解）](<lt0008_string_to_integer_atoi.py>) · [C++（2 解）](<LT0008StringToIntegerAtoi.cpp>)

全局 **#0274 / 2000** · **52.27 分** · 中等 · 17_字符串专项 / 03_解析与编码

中国站 8 · 美国站 8 · String to Integer (atoi) · 字符串

## 题意与边界

请你来实现一个 myAtoi(string s) 函数，使其能将字符串转换成一个 32 位有符号整数。 

 函数 myAtoi(string s) 的算法如下： 

 
 空格： 读入字符串并丢弃无用的前导空格（ " " ） 
 符号： 检查下一个字符（假设还未到字符末尾）为 '-' 还是 '+' 。如果两者都不存在，则假定结果为正。 
 转换： 通过跳过前置零来读取该整数，直到遇到非数字字符或到达字符串的结尾。如果没有读取数字，则结果为0。 
 舍入： 如果整数数超过 32 位有符号整数范围 [−2^(31), 2^(31 )− 1] ，需要截断这个整数，使其保持在这个范围内。具体来说，小于 −2^(31) 的整数应该被舍入为 −2^(31) ，大于 2^(31 )− 1 的整数应该被舍入为 2^(31 )− 1 。 
 

 返回整数作为最终结果。

0 <= s.length <= 200 
 s 由英文字母（大写和小写）、数字（ 0-9 ）、 ' ' 、 '+' 、 '-' 和 '.' 组成

输入 `["42"]` → `42`

输入 `[" -042"]` → `-42`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 遍历字符串 | 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串的长度。我们只需要依次处理所有字符。 |
| Java 2 | 字符排序键实现 | 时间 O(n)，空间 O(1) |
| Python 2 | 正则匹配实现 | 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。 |
| C++ 2 | 递归调用实现 | 时间 O(n)，空间 O(1) |

### 遍历字符串

转换规则只需从左到右扫描一遍，时间复杂度为 $O(n)$， $n ≤ 200$ 可以接受。顺序不可颠倒：符号出现在数字之前，数字必须连续，一旦遇到非数字就应停止；最后还要把结果限制在 $32$ 位整数范围内。
若不允许使用 $64$ 位整数，则不能先算出完整结果再截断。我们累加绝对值，每次乘 $10$ 之前与 $⌊ (2^{31}-1)/10 ⌋$ 比较，一旦越界则按符号分别返回 $2^{31}-1$ 或 $-2^{31}$。正负情形共用同一上界，最后再乘以 $sign$；空串或全空格没有数字，返回 $0$。

我们首先判断字符串是否为空，如果是，直接返回 $0$。

否则，我们需要遍历字符串，跳过前导空格，判断第一个非空格字符是否为正负号。

接着遍历后面的字符，如果是数字，我们判断添加该数字是否会导致整数溢出，如果会，我们根据正负号返回结果。否则我们将数字添加到结果中。继续遍历后面的字符，直到遇到非数字字符或者遍历结束。

遍历结束后，我们根据正负号返回结果。

同面试题 67. 把字符串转换成整数。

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

### 字符排序键实现

代码使用字符排序键。与首解相比，省去乘除取位。 完整实现位于本题的 Java 文件。返回处 `return sign * (int) num` 给出了这一版最终取值的位置。

### 正则匹配实现

Python代码如下。

### 递归调用实现

代码使用递归调用。与首解相比，省去乘除取位。 完整实现位于本题的 C++ 文件。返回处 `return sign * num` 给出了这一版最终取值的位置。

## 手写时容易漏掉

- 跳空格符号后解析数字，溢出要在乘十之前判断。

## 三语源码与本地验证

Java 类 `LT0008StringToIntegerAtoi`，包名 `com.shinnlove.springall.algorithm.leetcode.string_17.encoding`。题目入口 `myAtoi`。每种语言的编号与上表一致。

`python3 run.py --id 8 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 6 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [2 两数相加](<../../08_链表/02_合并与排序/LT_0002_链表_两数相加.md>) | 同一进位思想迁移到低位在前的链表 |
| [65 有效数字](<LT_0065_字符串专项_有效数字.md>) | 是否合法与转成数值不同，要识别符号小数点指数位置 |
| [43 字符串相乘](<LT_0043_字符串专项_字符串相乘.md>) | 逐位乘法把乘积累积到对应结果位 |
| [38 外观数列](<LT_0038_字符串专项_外观数列.md>) | 对上一项按连续段计数后编码 |
| [66 加一](<../../20_数学与数论/01_整数数论与组合/LT_0066_数学与数论_加一.md>) | 数字数组加一，注意连续九与最终扩容 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/string-to-integer-atoi/) · [美国站](https://leetcode.com/problems/string-to-integer-atoi/) · [中文官方正文](https://leetcode.cn/problems/string-to-integer-atoi/solutions/zi-fu-chuan-zhuan-huan-zheng-shu-atoi-by-leetcode-/)

官方正文列出 方法一：自动机。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0008.String%20to%20Integer%20%28atoi%29/README.md) · [C++2 / Java2](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/8.%20String%20to%20Integer%20%28atoi%29) · [Python2](https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/1-99/8.%20String%20to%20Integer%20%28atoi%29%20%E5%AD%97%E7%AC%A6%E4%B8%B2%E8%BD%AC%E6%8D%A2%E6%95%B4%E6%95%B0%20%28atoi%29.md)

公司样本命中 Google、Amazon、Meta。F 频率 26.37，B 覆盖 9.90，C 官方清单 0.0，T 迁移 12.0，E 学习成本 4.0。

# LT_0050_数学与数论_Pow(x,_n)

[Java（2 解）](<LT0050PowxN.java>) · [Python（2 解）](<lt0050_powx_n.py>) · [C++（2 解）](<LT0050PowxN.cpp>)

全局 **#0101 / 2000** · **72.11 分** · 中等 · 20_数学与数论 / 01_整数数论与组合

中国站 50 · 美国站 50 · Pow(x, n) · 递归、数学

## 题意与边界

实现 pow( x , n ) ，即计算 x 的整数 n 次幂函数（即， x^(n) ^( )）。

-100.0 < x < 100.0 
 -2^(31) <= n <= 2^(31)-1 
 n 是一个整数 
 要么 x 不为零，要么 n > 0 。 
 -10^(4) <= x^(n) <= 10^(4)

输入 `[2.0,10]` → `1024.0`

输入 `[2.1,3]` → `9.261`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 数学（快速幂） | 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 为幂指数。 |
| Java 2 · Python 2 · C++ 2 | Binary Exponentiation (递归) | 时间: O(log n) 空间: O(log n) for recursion stack. |

### 数学（快速幂）

若把 $x$ 连乘 $|n|$ 次， $|n|$ 最大约 $2^{31}$，线性乘法容易超时；还要单独处理 $n < 0$ 时取倒数。
一次只乘一个 $x$ 没有利用幂的倍增结构。注意到 $x^{2k} = (x^k)^2$， $x^{2k+1} = x · (x^k)^2$，指数每次可以折半。
因此按 $n$ 的二进制位累乘：当前底不断平方，遇到 $1$ 位就乘进答案。负数指数先算正幂再取倒数。快速幂把 $O(|n|)$ 压成 $O(log |n|)$。

快速幂算法的核心思想是将幂指数 $n$ 拆分为若干个二进制位上的 $1$ 的和，然后将 $x$ 的 $n$ 次幂转化为 $x$ 的若干个幂的乘积。

```python
class Solution:
    def myPow(self, x: float, n: int) -> float:
        def qpow(a: float, n: int) -> float:
            ans = 1
            while n:
                if n & 1:
                    ans *= a
                a *= a
                n >>= 1
            return ans

        return qpow(x, n) if n >= 0 else 1 / qpow(x, -n)
```

### Binary Exponentiation (递归)

Computing \( x^n \) by multiplying `x` repeatedly works, but it becomes very slow when `n` is large.

A much better idea is to use binary exponentiation, which is based on these observations:

- If `n` is even:
 - \( x^n = (x^2)^{n/2} \)
- If `n` is odd:
 - \( x^n = x × (x^2)^{(n-1)/2} \)

This means we can:

- halve the exponent at each step
- square the base accordingly

By doing this recursively, the number of multiplications reduces from `O(n)` to `O(log n)`.

We also handle negative powers by:

- computing \( x^{|n|} \)
- taking the reciprocal if `n` is negative

## 手写时容易漏掉

- 快速幂，负指数先用 long 接住 Integer.MIN_VALUE。

## 三语源码与本地验证

Java 类 `LT0050PowxN`，包名 `com.shinnlove.springall.algorithm.leetcode.math_20.arithmetic`。题目入口 `myPow`。每种语言的编号与上表一致。

`python3 run.py --id 50 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 4 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [1922 统计好数字的数目](<LT_1922_数学与数论_统计好数字的数目.md>) | 奇偶位置独立选择后做模快速幂 |
| [12 整数转罗马数字](<LT_0012_数学与数论_整数转罗马数字.md>) | 按数值从大到小贪心拼罗马数字 |
| [29 两数相除](<LT_0029_数学与数论_两数相除.md>) | 用倍增加速减法，唯一溢出组合需处理 |
| [9 回文数](<LT_0009_数学与数论_回文数.md>) | 反转一半避免整个整数溢出 |
| [7 整数反转](<LT_0007_数学与数论_整数反转.md>) | 反转前检查是否会越过 int 边界 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/powx-n/) · [美国站](https://leetcode.com/problems/powx-n/) · [中文官方正文](https://leetcode.cn/problems/powx-n/solutions/powx-n-by-leetcode-solution/)

官方正文列出 方法一：快速幂 + 递归、方法二：快速幂 + 迭代。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0050.Pow%28x%2C%20n%29/README.md) · [C++2 / Java2 / Python2](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/pow-x-n.md)

公司样本命中 Google、Amazon、Meta、eBay。F 频率 30.41，B 覆盖 11.70，C 官方清单 14.0，T 迁移 12.0，E 学习成本 4.0。

# LT_0050_数学与数论_Pow(x,_n)

[Java（2 解）](<java/LT0050PowxN.java>) · [Python（2 解）](<python/lt0050_powx_n.py>) · [C++（2 解）](<cpp/LT0050PowxN.cpp>)

全局 **#0101 / 2000** · **72.11 分** · 中等 · 20_数学与数论 / 01_整数数论与组合

中国站 50 · 美国站 50 · Pow(x, n) · 递归、数学

[中国站](https://leetcode.cn/problems/powx-n/) · [美国站](https://leetcode.com/problems/powx-n/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

实现 pow( x , n ) ，即计算 x 的整数 n 次幂函数（即， x^(n) ^( )）。

-100.0 < x < 100.0
-2^(31) <= n <= 2^(31)-1
n 是一个整数
要么 x 不为零，要么 n > 0 。
-10^(4) <= x^(n) <= 10^(4)

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `x = 2.0, n = 10` | `1024.0` |
| 2 | `x = 2.1, n = 3` | `9.261` |

指数 10 写成二进制是 1010，拆成 8 + 2。底数依次平方得到 2、4、16、256，只把 4 和 256 乘进答案，结果为 1024。

## 03 · 先想一个直接做法

从 1 开始，每次乘一次 x，重复指数绝对值那么多次。负指数最后取倒数。

## 04 · 找到瓶颈

指数每增加一倍，重复连乘的次数也翻倍。已有 x 的四次幂时，只需把它与自身相乘就能得到八次幂。

## 05 · 推导算法

<details>
<summary>查看推导 · 数学（快速幂）</summary>

若把 $x$ 连乘 $|n|$ 次， $|n|$ 最大约 $2^{31}$，线性乘法容易超时；还要单独处理 $n < 0$ 时取倒数。
一次只乘一个 $x$ 没有利用幂的倍增结构。注意到 $x^{2k} = (x^k)^2$， $x^{2k+1} = x · (x^k)^2$，指数每次可以折半。
因此按 $n$ 的二进制位累乘：当前底不断平方，遇到 $1$ 位就乘进答案。负数指数先算正幂再取倒数。快速幂把 $O(|n|)$ 压成 $O(log |n|)$。

快速幂算法的核心思想是将幂指数 $n$ 拆分为若干个二进制位上的 $1$ 的和，然后将 $x$ 的 $n$ 次幂转化为 $x$ 的若干个幂的乘积。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `x = 2.0, n = 10`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `ans = 1` | — | `ans=1` |
| `a *= a` | `a=2.0` | `a=4.0` |
| `n >>= 1` | `n=10` | `n=5` |
| `ans *= a` | `ans=1, a=4.0` | `ans=4.0` |
| `ans *= a` | `ans=4.0, a=256.0` | `ans=1024.0` |
| `qpow` 返回 | `a=65536.0, n=0, ans=1024.0` | `1024.0` |
| 计算 `qpow(x, n)` | `x=2.0, n=10` | `1024.0` |
| 返回 `qpow(x, n) if n >= 0 else 1 / qpow(x, -n)` | `x=2.0, n=10` | `1024.0` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

看当前指数的最低位。奇数就把当前底数乘进答案，然后将底数平方、指数右移一位。指数为零时，初始答案 1 就是结果。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **数学（快速幂）**。

负数指数先算正幂再取倒数。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 区分两种返回情况，检查 n、x
2. 用 ans、a 推导 ans 的取值

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public double myPow(double x, int n) {
        return /* TODO 1 · 区分两种返回情况，检查 n、x */;
    }

    private double qpow(double a, long n) {
        double ans = 1;
        for (; n > 0; n >>= 1) {
            if ((n & 1) == 1) {
                ans = /* TODO 2 · 用 ans、a 推导 ans 的取值 */;
            }
            a = a * a;
        }
        return ans;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 数学（快速幂）</summary>

```java
class Solution {
    public double myPow(double x, int n) {
        return n >= 0 ? qpow(x, n) : 1 / qpow(x, -(long) n);
    }

    private double qpow(double a, long n) {
        double ans = 1;
        for (; n > 0; n >>= 1) {
            if ((n & 1) == 1) {
                ans = ans * a;
            }
            a = a * a;
        }
        return ans;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0050PowxN`，包名 `com.shinnlove.springall.algorithm.leetcode.math_20.arithmetic`。题目入口 `myPow`。各语言的实现编号见第 11 节。

`python3 run.py --id 50 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 4 组本地用例。

```sh
python3 run.py --id 50 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 快速幂，负指数先用 long 接住 Integer.MIN_VALUE。

**改错一处会怎样？** 在 Python 解法 1 中，把 `ans = 1` 改为 `ans = 0`，这一个初值或标记值会影响后续处理。本地样例 2 的参数为 `[2.1,3]`，修改后得到 `0.0`，参考结果为 `9.261`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 数学（快速幂） | 时间复杂度 O(log n)，空间复杂度 O(1)。其中 n 为幂指数。 |
| Java 2 · Python 2 · C++ 2 | Binary Exponentiation (递归) | 时间: O(log n) 空间: O(log n) for recursion stack. |

## 12 · 解法与取舍

先对照 **数学（快速幂）** 与 **Binary Exponentiation (递归)**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>数学（快速幂） · 补充实现</summary>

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

</details>

<details>
<summary>Binary Exponentiation (递归)</summary>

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

</details>

## 13 · 面试追问

**为什么代码写成 -(long) n，而不能先求负数再转成 long？**

<details>
<summary>展开参考思路</summary>

当 n 为最小的 int 时，它的相反数超过 int 上限。必须先扩大类型，再取负，才能得到正确的正指数。

</details>

## 14 · 英文回答

> I read the exponent one bit at a time. A set bit contributes the current power to the answer, and squaring gives me the power for the next bit.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [1922 统计好数字的数目](<LT_1922_数学与数论_统计好数字的数目.md>) | 奇偶位置独立选择后做模快速幂 |
| [12 整数转罗马数字](<LT_0012_数学与数论_整数转罗马数字.md>) | 按数值从大到小贪心拼罗马数字 |
| [29 两数相除](<LT_0029_数学与数论_两数相除.md>) | 用倍增加速减法，唯一溢出组合需处理 |
| [9 回文数](<LT_0009_数学与数论_回文数.md>) | 反转一半避免整个整数溢出 |
| [7 整数反转](<LT_0007_数学与数论_整数反转.md>) | 反转前检查是否会越过 int 边界 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/powx-n/) · [美国站](https://leetcode.com/problems/powx-n/) · [中文官方正文](https://leetcode.cn/problems/powx-n/solutions/powx-n-by-leetcode-solution/)

官方正文列出 方法一：快速幂 + 递归、方法二：快速幂 + 迭代。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0050.Pow%28x%2C%20n%29/README.md) · [C++2 / Java2 / Python2](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/pow-x-n.md)

公司样本命中 Google、Amazon、Meta、eBay。F 频率 30.41，B 覆盖 11.70，C 官方清单 14.0，T 迁移 12.0，E 学习成本 4.0。

</details>

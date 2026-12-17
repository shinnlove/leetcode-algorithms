# LT_0412_数学与数论_Fizz_Buzz

[Java（1 解）](<java/LT0412FizzBuzz.java>) · [Python（1 解）](<python/lt0412_fizz_buzz.py>) · [C++（1 解）](<cpp/LT0412FizzBuzz.cpp>)

全局 **#0326 / 2000** · **49.50 分** · 简单 · 20_数学与数论 / 01_整数数论与组合

中国站 412 · 美国站 412 · Fizz Buzz · 数学、字符串、模拟

[中国站](https://leetcode.cn/problems/fizz-buzz/) · [美国站](https://leetcode.com/problems/fizz-buzz/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给你一个整数 n ，返回一个字符串数组 answer （ 下标从 1 开始 ），其中：

answer[i] == "FizzBuzz" 如果 i 同时是 3 和 5 的倍数。
answer[i] == "Fizz" 如果 i 是 3 的倍数。
answer[i] == "Buzz" 如果 i 是 5 的倍数。
answer[i] == i （以字符串形式）如果上述条件全不满足。

1 <= n <= 10^(4)

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `n = 3` | `["1","2","Fizz"]` |
| 2 | `n = 5` | `["1","2","Fizz","4","Buzz"]` |

先判 $15$，避免同时满足两个条件时漏写 $FizzBuzz$。

## 03 · 先想一个直接做法

按规则输出 $1$ 到 $n$ 的读法，约束下线性扫描即可。

## 04 · 找到瓶颈

对每个 $i$ 先判断能否被 $15$ 整除，再判断 $3$ 与 $5$，最后才写入数字本身。

## 05 · 推导算法

<details>
<summary>查看推导 · 模拟</summary>

按规则输出 $1$ 到 $n$ 的读法，约束下线性扫描即可。
对每个 $i$ 先判断能否被 $15$ 整除，再判断 $3$ 与 $5$，最后才写入数字本身。先判 $15$，避免同时满足两个条件时漏写 $FizzBuzz$。

我们遍历从 1 到 n 的每个整数，对于每个整数，我们检查它是否是 3 和 5 的倍数，或者只是 3 的倍数，或者只是 5 的倍数。根据检查的结果，我们将相应的字符串添加到答案数组中。

**对照 Java 的关键语句**

1. 本轮对 s 的贡献是 i。手推时保留累加前后的两个值，检查是否多算了一次。
2. 样例 1 中，观察本行执行后 ans 的变化（节选）  ["1"] → ["1","2"] → ["1","2","Fizz"]。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `n = 3`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `ans = []` | — | `ans=[]` |
| 判断 `i % 15 == 0` | `i=1, n=3` | `False` |
| 判断 `i % 5 == 0` | `i=1, n=3` | `False` |
| `ans.append(str(i))` | `i=1, ans=[]` | `ans=["1"]` |
| `ans.append(str(i))` | `i=2, ans=["1"]` | `ans=["1","2"]` |
| 判断 `i % 3 == 0` | `i=3, n=3` | `True` |
| `ans.append('Fizz')` | `ans=["1","2"]` | `ans=["1","2","Fizz"]` |
| 返回 `ans` | `n=3, ans=["1","2","Fizz"]` | `["1","2","Fizz"]` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

先检查同时整除三与五的情况。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **模拟**。

本轮对 s 的贡献是 i。手推时保留累加前后的两个值，检查是否多算了一次。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. i 需要满足什么余数条件？
2. s 满足什么条件才执行下面的操作？
3. 把符合条件的值放入 ans，考虑 s

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public List<String> fizzBuzz(int n) {
        List<String> ans = new ArrayList<>();
        for (int i = 1; i <= n; ++i) {
            String s = "";
            if (/* TODO 1 · i 需要满足什么余数条件？ */) {
                s += "Fizz";
            }
            if (i % 5 == 0) {
                s += "Buzz";
            }
            if (/* TODO 2 · s 满足什么条件才执行下面的操作？ */) {
                s += i;
            }
            /* TODO 3 · 把符合条件的值放入 ans，考虑 s */;
        }
        return ans;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 模拟</summary>

```java
class Solution {
    public List<String> fizzBuzz(int n) {
        List<String> ans = new ArrayList<>();
        for (int i = 1; i <= n; ++i) {
            String s = "";
            if (i % 3 == 0) {
                s += "Fizz";
            }
            if (i % 5 == 0) {
                s += "Buzz";
            }
            if (s.length() == 0) {
                s += i;
            }
            ans.add(s);
        }
        return ans;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0412FizzBuzz`，包名 `com.shinnlove.springall.algorithm.leetcode.math_20.arithmetic`。题目入口 `fizzBuzz`。各语言的实现编号见第 11 节。

`python3 run.py --id 412 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

```sh
python3 run.py --id 412 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 先检查同时整除三与五的情况。

**改错一处会怎样？** 在 Python 解法 1 中，把 `range(1, n + 1)` 改为 `range(1, n)`，range 的停止位置不包含在内，这样会改变遍历边界。本地样例 1 的参数为 `[3]`，修改后得到 `["1","2"]`，参考结果为 `["1","2","Fizz"]`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 模拟 | 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是题目给定的整数。 |

## 12 · 解法与取舍

本题只有一组方法说明。可以将它与第 03 节的直接思路对照，再用同一组输入检查三种语言的状态表示。

<details>
<summary>模拟 · 补充实现</summary>

```python
class Solution:
    def fizzBuzz(self, n: int) -> list[str]:
        ans = []
        for i in range(1, n + 1):
            if i % 15 == 0:
                ans.append('FizzBuzz')
            elif i % 3 == 0:
                ans.append('Fizz')
            elif i % 5 == 0:
                ans.append('Buzz')
            else:
                ans.append(str(i))
        return ans
```

</details>

## 13 · 面试追问

**把条件换成「1291 顺次数」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

从起始数字逐位递增构造，范围内筛选

</details>

## 14 · 英文回答

> I’ll walk through one step of `fizzBuzz` using the Python version. With `i=1, n=3`, the condition `i % 15 == 0` evaluates to `False`.

> I write down the state just before each step, apply the rule once and check the new state. That also tells me when to stop.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [1291 顺次数](<LT_1291_数学与数论_顺次数.md>) | 从起始数字逐位递增构造，范围内筛选 |
| [628 三个数的最大乘积](<LT_0628_数学与数论_三个数的最大乘积.md>) | 最大乘积可能来自三个最大值或两个最小负数 |
| [258 各位相加](<LT_0258_数学与数论_各位相加.md>) | 数位和反复操作可用模九性质 |
| [204 计数质数](<LT_0204_数学与数论_计数质数.md>) | 埃氏筛从 p*p 开始标记 |
| [326 3 的幂](<LT_0326_数学与数论_3_的幂.md>) | 三的幂可反复整除或使用上限常量性质 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/fizz-buzz/) · [美国站](https://leetcode.com/problems/fizz-buzz/) · [中文官方正文](https://leetcode.cn/problems/fizz-buzz/solutions/fizz-buzz-by-leetcode-solution-s0s5/)

官方正文列出 方法一：模拟 + 字符串拼接。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0412.Fizz%20Buzz/README.md)

公司样本命中 Google、Amazon、Meta。F 频率 22.60，B 覆盖 9.90，C 官方清单 0.0，T 迁移 12.0，E 学习成本 5.0。

</details>

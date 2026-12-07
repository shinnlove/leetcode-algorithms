# LT_0412_数学与数论_Fizz_Buzz

[Java（1 解）](<LT0412FizzBuzz.java>) · [Python（1 解）](<lt0412_fizz_buzz.py>) · [C++（1 解）](<LT0412FizzBuzz.cpp>)

全局 **#0326 / 2000** · **49.50 分** · 简单 · 20_数学与数论 / 01_整数数论与组合

中国站 412 · 美国站 412 · Fizz Buzz · 数学、字符串、模拟

## 题意与边界

给你一个整数 n ，返回一个字符串数组 answer （ 下标从 1 开始 ），其中： 

 
 answer[i] == "FizzBuzz" 如果 i 同时是 3 和 5 的倍数。 
 answer[i] == "Fizz" 如果 i 是 3 的倍数。 
 answer[i] == "Buzz" 如果 i 是 5 的倍数。 
 answer[i] == i （以字符串形式）如果上述条件全不满足。

1 <= n <= 10^(4)

输入 `[3]` → `["1","2","Fizz"]`

输入 `[5]` → `["1","2","Fizz","4","Buzz"]`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 模拟 | 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是题目给定的整数。 |

### 模拟

按规则输出 $1$ 到 $n$ 的读法，约束下线性扫描即可。
对每个 $i$ 先判断能否被 $15$ 整除，再判断 $3$ 与 $5$，最后才写入数字本身。先判 $15$，避免同时满足两个条件时漏写 $FizzBuzz$。

我们遍历从 1 到 n 的每个整数，对于每个整数，我们检查它是否是 3 和 5 的倍数，或者只是 3 的倍数，或者只是 5 的倍数。根据检查的结果，我们将相应的字符串添加到答案数组中。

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

## 手写时容易漏掉

- 先检查同时整除三与五的情况。

## 三语源码与本地验证

Java 类 `LT0412FizzBuzz`，包名 `com.shinnlove.springall.algorithm.leetcode.math_20.arithmetic`。题目入口 `fizzBuzz`。每种语言的编号与上表一致。

`python3 run.py --id 412 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [1291 顺次数](<LT_1291_数学与数论_顺次数.md>) | 从起始数字逐位递增构造，范围内筛选 |
| [628 三个数的最大乘积](<LT_0628_数学与数论_三个数的最大乘积.md>) | 最大乘积可能来自三个最大值或两个最小负数 |
| [258 各位相加](<LT_0258_数学与数论_各位相加.md>) | 数位和反复操作可用模九性质 |
| [204 计数质数](<LT_0204_数学与数论_计数质数.md>) | 埃氏筛从 p*p 开始标记 |
| [326 3 的幂](<LT_0326_数学与数论_3_的幂.md>) | 三的幂可反复整除或使用上限常量性质 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/fizz-buzz/) · [美国站](https://leetcode.com/problems/fizz-buzz/) · [中文官方正文](https://leetcode.cn/problems/fizz-buzz/solutions/fizz-buzz-by-leetcode-solution-s0s5/)

官方正文列出 方法一：模拟 + 字符串拼接。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0412.Fizz%20Buzz/README.md)

公司样本命中 Google、Amazon、Meta。F 频率 22.60，B 覆盖 9.90，C 官方清单 0.0，T 迁移 12.0，E 学习成本 5.0。

# LT_0470_数学与数论_用_Rand7()_实现_Rand10()

[Java（3 解）](<java/LT0470ImplementRand10UsingRand7.java>) · [Python（3 解）](<python/lt0470_implement_rand10_using_rand7.py>) · [C++（3 解）](<cpp/LT0470ImplementRand10UsingRand7.cpp>)

全局 **#0781 / 2000** · **34.08 分** · 中等 · 20_数学与数论 / 01_整数数论与组合

中国站 470 · 美国站 470 · Implement Rand10() Using Rand7() · 数学、拒绝采样、概率与统计、随机化

[中国站](https://leetcode.cn/problems/implement-rand10-using-rand7/) · [美国站](https://leetcode.com/problems/implement-rand10-using-rand7/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给定方法 rand7 可生成 [1,7] 范围内的均匀随机整数，试写一个方法 rand10 生成 [1,10] 范围内的均匀随机整数。

你只能调用 rand7() 且不能调用其他方法。请不要使用系统的 Math.random() 方法。

每个测试用例将有一个内部参数 n ，即你实现的函数 rand10() 在测试时将被调用的次数。请注意，这不是传递给 rand10() 的参数。

1 <= n <= 10^(5)

## 02 · 样例拆解

这里的 n 是调用次数。表中给出一种可能的输出，单次调用返回一个数字。

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `n = 1` | `[2]` |
| 2 | `n = 2` | `[2,8]` |

两次调用可生成 $[1,49]$ 的均匀整数。

## 03 · 先想一个直接做法

用均匀的 $rand7$ 造均匀的 $rand10$。

## 04 · 找到瓶颈

直接 $rand7\bmod 10$ 会偏斜。

## 05 · 推导算法

<details>
<summary>查看推导 · 拒绝采样</summary>

用均匀的 $rand7$ 造均匀的 $rand10$。直接 $rand7\bmod 10$ 会偏斜。两次调用可生成 $[1,49]$ 的均匀整数。
拒绝采样：保留 $[1,40]$，映射为 $x\bmod 10+1$；落在 $41$– $49$ 则重来。 $40$ 能被 $10$ 整除，十个残差各出现四次，因而均匀。
期望调用次数为常数。拒绝区间保证每个结果概率相同。

我们可以使用拒绝采样的方法实现等概率生成任意区间的随机数。拒绝采样的思路是如果生成的随机数落在我们希望的区间内，那么就返回该随机数，否则会不断生成直到生成一个落在区间内的随机数为止。

对于本题，我们可以通过调用 $rand7()$ 两次来实现生成 $[1,10]$ 以内的随机数，具体如下：

我们生成一个大于等于 $1$ 且小于等于 $40$ 的整数 $x$，其中等概率生成的方式为 $x = (rand7() - 1) × 7 + rand7()$，然后，我们返回 $x \bmod 10 + 1$ 即可。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `n = 1`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| 计算 `rand7()` | — | `1` |
| 计算 `rand7() - 1` | — | `0` |
| 计算 `rand7()` | — | `1` |
| `j = rand7()` | — | `j=1` |
| 计算 `i * 7` | `i=0` | `0` |
| `x = i * 7 + j` | `i=0, j=1` | `x=1` |
| 判断 `x <= 40` | `x=1` | `True` |
| 返回 `x % 10 + 1` | `x=1` | `2` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

连续调用两次 Rand7 可以得到多少个等可能的有序数对？若要平均分成十组，哪些结果需要重抽？

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **拒绝采样**。

拒绝区间保证每个结果概率相同。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 在什么状态下需要再执行一轮？
2. x 满足什么条件可立即得出结果？

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution extends SolBase {
    public int rand10() {
        while (/* TODO 1 · 在什么状态下需要再执行一轮？ */) {
            int i = rand7() - 1;
            int j = rand7();
            int x = i * 7 + j;
            if (/* TODO 2 · x 满足什么条件可立即得出结果？ */) {
                return x % 10 + 1;
            }
        }
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 拒绝采样</summary>

```java
class Solution extends SolBase {
    public int rand10() {
        while (true) {
            int i = rand7() - 1;
            int j = rand7();
            int x = i * 7 + j;
            if (x <= 40) {
                return x % 10 + 1;
            }
        }
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0470ImplementRand10UsingRand7`，包名 `com.shinnlove.springall.algorithm.leetcode.math_20.arithmetic`。题目入口 `rand10`。各语言的实现编号见第 11 节。

`python3 run.py --id 470 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

```sh
python3 run.py --id 470 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 拒绝采样：用均匀的 rand7 造均匀的 rand10。直接 rand7\bmod 10 会偏斜。两次调用可生成 [1,49] 的均匀整数。   拒绝采样：保留 [1,40]，映射为 x\bmod 10+1；落在 41– 49 则重来。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 拒绝采样 | 期望时间复杂度为 O(1)，但是最坏情况下会达到无穷大的时间复杂度。空间复杂度为 O(1)。 |
| Java 2 · Python 2 · C++ 2 | 回收被拒绝的区间，继续扩展均匀状态 | 期望时间 O(1)，最坏重试次数无上界，辅助空间 O(1)。 |
| Java 3 · Python 3 · C++ 3 | 分别抽取公平的二选一与五选一 | rand7 的期望调用数为 7/6+7/5，期望时间 O(1)，辅助空间 O(1)。 |

## 12 · 解法与取舍

先对照 **拒绝采样** 与 **回收被拒绝的区间，继续扩展均匀状态**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>拒绝采样 · 补充实现</summary>

```python
class Solution:
    def rand10(self):
        """
        :rtype: int
        """
        while 1:
            i = rand7() - 1
            j = rand7()
            x = i * 7 + j
            if x <= 40:
                return x % 10 + 1
```

</details>

<details>
<summary>回收被拒绝的区间，继续扩展均匀状态</summary>

两次 rand7 得到 0～48；前 40 个状态可均分成十组。剩下 9 个状态与下一次 rand7 组合为 63 个，再保留 60 个；余下 3 个可扩为 21 个。最后只丢弃一个状态。每一层接受的每个余数次数相同。

</details>

<details>
<summary>分别抽取公平的二选一与五选一</summary>

先舍弃 7，在 1～6 里用奇偶取得一个公平比特；再独立舍弃 6、7，取得一个均匀的五选一下标。2 × 5 个等概率组合恰好对应 1～10。

</details>

## 13 · 面试追问

**把条件换成「384 打乱数组」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

Fisher–Yates洗牌：第i位从剩余区间[i,n)均匀选择一个位置交换，因此每种排列概率相同。reset必须返回原始顺序，不能把工作数组当原始快照

</details>

## 14 · 英文回答

> I’ll walk through one step of `rand10` using the Python version. With `x=1`, the condition `x <= 40` evaluates to `True`.

> I start with small cases, derive a relation that reduces the input, and check that intermediate arithmetic fits the chosen type.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [384 打乱数组](<LT_0384_数学与数论_打乱数组.md>) | Fisher–Yates洗牌：第i位从剩余区间[i,n)均匀选择一个位置交换，因此每种排列概率相同。reset必须返回原始顺序，不能把工作数组当原始快照 |
| [528 按权重随机选择](<../../13_前后缀与差分/03_前后缀统计与区间和/LT_0528_前后缀与差分_按权重随机选择.md>) | 权重前缀和映射随机区间，二分找所属项 |
| [382 链表随机节点](<LT_0382_数学与数论_链表随机节点.md>) | 链表蓄水池抽样：遍历第k个节点时以1/k概率将它选为答案，结束后每个节点被保留的概率均为1/n；无需提前知道链表长度 |
| [380 O(1) 时间插入、删除和获取随机元素](<../../14_数据结构设计/02_容器与交互设计/LT_0380_数据结构设计_O(1)_时间插入、删除和获取随机元素.md>) | 数组支持随机下标，哈希支持定位，删除与末尾交换 |
| [398 随机数索引](<LT_0398_数学与数论_随机数索引.md>) | 蓄水池抽样：扫描所有等于target的位置，第k次匹配以1/k概率替换答案；匹配位置无需提前建表，能以常量额外空间均匀选择 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/implement-rand10-using-rand7/) · [美国站](https://leetcode.com/problems/implement-rand10-using-rand7/) · [中文官方正文](https://leetcode.cn/problems/implement-rand10-using-rand7/solutions/yong-rand7-shi-xian-rand10-by-leetcode-s-qbmd/)

官方正文列出 方法一：拒绝采样。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0470.Implement%20Rand10%28%29%20Using%20Rand7%28%29/README.md)

公司样本命中 Google、Amazon、TikTok。F 频率 8.93，B 覆盖 9.15，C 官方清单 0.0，T 迁移 12.0，E 学习成本 4.0。

</details>

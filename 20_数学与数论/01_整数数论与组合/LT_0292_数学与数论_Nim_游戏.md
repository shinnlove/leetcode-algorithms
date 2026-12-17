# LT_0292_数学与数论_Nim_游戏

[Java（1 解）](<java/LT0292NimGame.java>) · [Python（1 解）](<python/lt0292_nim_game.py>) · [C++（1 解）](<cpp/LT0292NimGame.cpp>)

全局 **#0487 / 2000** · **41.74 分** · 简单 · 20_数学与数论 / 01_整数数论与组合

中国站 292 · 美国站 292 · Nim Game · 脑筋急转弯、极小化极大、数学、博弈、Nim 游戏、无偏博弈

[中国站](https://leetcode.cn/problems/nim-game/) · [美国站](https://leetcode.com/problems/nim-game/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

你和你的朋友，两个人一起玩 Nim 游戏 ：

桌子上有一堆石头。
你们轮流进行自己的回合， 你作为先手 。
每一回合，轮到的人拿掉 1 - 3 块石头。
拿掉最后一块石头的人就是获胜者。

假设你们每一步都是最优解。请编写一个函数，来判断你是否可以在给定石头数量为 n 的情况下赢得游戏。如果可以赢，返回 true ；否则，返回 false 。

1 <= n <= 2^(31) - 1

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `n = 4` | `false` |
| 2 | `n = 1` | `true` |

先试算 `canWinNim` 的第一组输入。第 06 节给出中间状态，能用来定位第一次算错的地方。

## 03 · 先想一个直接做法

每次可取 $1$ 到 $3$ 块，谁面对 $4$ 的倍数都无法一次取完，对手总能补到 $4$。

## 04 · 找到瓶颈

因此先手获胜当且仅当 $n$ 不能被 $4$ 整除。

## 05 · 推导算法

<details>
<summary>查看推导 · 找规律</summary>

每次可取 $1$ 到 $3$ 块，谁面对 $4$ 的倍数都无法一次取完，对手总能补到 $4$。因此先手获胜当且仅当 $n$ 不能被 $4$ 整除。

第一个得到 $4$ 的倍数（即 $n$ 能被 $4$ 整除）的将会输掉比赛。

证明：

1. 当 $n \lt 4$ 时，第一个玩家可以直接拿走所有的石头，所以第一个玩家将会赢得比赛。
1. 当 $n = 4$，无论第一个玩家选择 $1, 2, 3$ 哪个数字，第二个玩家总能选择剩下的数字，所以第一个玩家将会输掉比赛。
1. 当 $4 \lt n \lt 8$ 时，即 $n = 5, 6, 7$，第一个玩家可以相应地将数字减少为 $4$，那么 $4$ 这个死亡数字给到了第二个玩家，第二个玩家将会输掉比赛。
1. 当 $n = 8$，无论第一个玩家选择 $1, 2, 3$ 哪个数字，都会把 $4 \lt n \lt 8$ 的数字留给第二个，所以第一个玩家将会输掉比赛。
1. ...
1. 依次类推，当玩家拿到 $n$ 这个数字，且 $n$ 能被 $4$ 整除，他将会输掉比赛，否则他将赢得比赛。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。先遮住最右列，按执行顺序推算每一步的结果。

样例数据为 `n = 4`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| 计算 `n % 4` | `n=4` | `0` |
| 返回 `n % 4 != 0` | `n=4` | `False` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

每轮一至三枚，四的倍数是必败态。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **找规律**。

因此先手获胜当且仅当 $n$ 不能被 $4$ 整除。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 每回合可以取 1 至 3 个，怎样配对两轮取石数？

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public boolean canWinNim(int n) {
        return /* TODO 1 · 每回合可以取 1 至 3 个，怎样配对两轮取石数？ */;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 找规律</summary>

```java
class Solution {
    public boolean canWinNim(int n) {
        return n % 4 != 0;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0292NimGame`，包名 `com.shinnlove.springall.algorithm.leetcode.math_20.arithmetic`。题目入口 `canWinNim`。各语言的实现编号见第 11 节。

`python3 run.py --id 292 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

```sh
python3 run.py --id 292 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 每轮一至三枚，四的倍数是必败态。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 找规律 | 时间复杂度 O(1)，空间复杂度 O(1)。 |

## 12 · 解法与取舍

本题只有一组方法说明。可以将它与第 03 节的直接思路对照，再用同一组输入检查三种语言的状态表示。

<details>
<summary>找规律 · 补充实现</summary>

```python
class Solution:
    def canWinNim(self, n: int) -> bool:
        return n % 4 != 0
```

</details>

## 13 · 面试追问

**把条件换成「319 灯泡开关」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

只有完全平方数有奇数个因子

</details>

## 14 · 英文回答

> I’ll walk through one step of `canWinNim` using the Python version. With `n=4`, the expression `n % 4 != 0` returns `False`.

> I start with small cases, derive a relation that reduces the input, and check that intermediate arithmetic fits the chosen type.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [319 灯泡开关](<LT_0319_数学与数论_灯泡开关.md>) | 只有完全平方数有奇数个因子 |
| [60 排列序列](<LT_0060_数学与数论_排列序列.md>) | 阶乘数表示定位字典序第 K 个排列 |
| [1291 顺次数](<LT_1291_数学与数论_顺次数.md>) | 从起始数字逐位递增构造，范围内筛选 |
| [1922 统计好数字的数目](<LT_1922_数学与数论_统计好数字的数目.md>) | 奇偶位置独立选择后做模快速幂 |
| [633 平方数之和](<LT_0633_数学与数论_平方数之和.md>) | 双指针寻找两个平方数的和 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/nim-game/) · [美国站](https://leetcode.com/problems/nim-game/) · [中文官方正文](https://leetcode.cn/problems/nim-game/solutions/nim-you-xi-by-leetcode-solution-95g8/)

官方正文列出 方法一：数学推理。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0292.Nim%20Game/README.md)

公司样本命中 Google、Amazon、Meta。F 频率 14.84，B 覆盖 9.90，C 官方清单 0.0，T 迁移 12.0，E 学习成本 5.0。

</details>

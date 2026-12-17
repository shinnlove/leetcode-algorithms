# LT_3021_数学与数论_Alice_和_Bob_玩鲜花游戏

[Java（2 解）](<java/LT3021AliceAndBobPlayingFlowerGame.java>) · [Python（2 解）](<python/lt3021_alice_and_bob_playing_flower_game.py>) · [C++（2 解）](<cpp/LT3021AliceAndBobPlayingFlowerGame.cpp>)

全局 **#1760 / 2000** · **20.42 分** · 中等 · 20_数学与数论 / 01_整数数论与组合

中国站 3021 · 美国站 3021 · Alice and Bob Playing Flower Game · 数学

[中国站](https://leetcode.cn/problems/alice-and-bob-playing-flower-game/) · [美国站](https://leetcode.com/problems/alice-and-bob-playing-flower-game/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

Alice 和 Bob 在一片田野上玩一个回合制游戏，他们之间有两排花。Alice 和 Bob 之间第一排有 x 朵花，第二排有 y 朵花。

游戏过程如下：

Alice 先行动。
每一次行动中，当前玩家必须选择其中一排，然后在这边摘一朵鲜花。
一次行动结束后，如果两排上都没有剩下鲜花，那么 当前 玩家抓住对手并赢得游戏的胜利。

给你两个整数 n 和 m ，你的任务是求出满足以下条件的所有 (x, y) 对：

按照上述规则，Alice 必须赢得游戏。
第一排的鲜花数目 x 必须在区间 [1,n] 之间。
第二排的鲜花数目 y 必须在区间 [1,m] 之间。

请你返回满足题目描述的数对 (x, y) 的数目。

1 <= n, m <= 10^(5)

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `n = 3, m = 2` | `3` |
| 2 | `n = 1, m = 1` | `0` |

奇数对偶数、偶数对奇数各构成合法对。

## 03 · 先想一个直接做法

每步从某一行摘一朵，先手在 $x+y$ 为奇数时获胜。

## 04 · 找到瓶颈

$n,m ≤ 10^5$，枚举格子不可行。

## 05 · 推导算法

<details>
<summary>查看推导 · 数学</summary>

每步从某一行摘一朵，先手在 $x+y$ 为奇数时获胜。 $n,m ≤ 10^5$，枚举格子不可行。 奇数对偶数、偶数对奇数各构成合法对。两侧奇数个数为 $⌈ n/2 ⌉$ 等，乘积相加即得。 因此用整除直接计算四类奇偶个数再交叉相乘。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。先遮住最右列，按执行顺序推算每一步的结果。

样例数据为 `n = 3, m = 2`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `a1 = (n + 1) // 2` | `n=3` | `a1=2` |
| `b1 = (m + 1) // 2` | `m=2` | `b1=1` |
| `a2 = n // 2` | `n=3` | `a2=1` |
| `b2 = m // 2` | `m=2` | `b2=1` |
| 返回 `a1 * b2 + a2 * b1` | `n=3, m=2, a1=2` | `3` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

两侧奇数个数为 $⌈ n/2 ⌉$ 等，乘积相加即得。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **数学**。

因此用整除直接计算四类奇偶个数再交叉相乘。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 用 n 推导 a1 的取值
2. 用 a1、b2、a2、b1 得到最终结果，留意整数运算

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public long flowerGame(int n, int m) {
        long a1 = /* TODO 1 · 用 n 推导 a1 的取值 */;
        long b1 = (m + 1) / 2;
        long a2 = n / 2;
        long b2 = m / 2;
        return /* TODO 2 · 用 a1、b2、a2、b1 得到最终结果，留意整数运算 */;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 数学</summary>

```java
class Solution {
    public long flowerGame(int n, int m) {
        long a1 = (n + 1) / 2;
        long b1 = (m + 1) / 2;
        long a2 = n / 2;
        long b2 = m / 2;
        return a1 * b2 + a2 * b1;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT3021AliceAndBobPlayingFlowerGame`，包名 `com.shinnlove.springall.algorithm.leetcode.math_20.arithmetic`。题目入口 `flowerGame`。各语言的实现编号见第 11 节。

`python3 run.py --id 3021 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 3021 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

**改错一处会怎样？** 在 Python 解法 1 中，把 `n + 1` 改为 `n`，漏掉了一次偏移。本地样例 1 的参数为 `[3,2]`，修改后得到 `2`，参考结果为 `3`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 数学 | 时间复杂度 O(1)，空间复杂度 O(1)。 |
| Java 2 · Python 2 · C++ 2 | 数学（优化） | 时间复杂度 O(1)，空间复杂度 O(1)。 |

## 12 · 解法与取舍

先对照 **数学** 与 **数学（优化）**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>数学 · 补充实现</summary>

```python
class Solution:
    def flowerGame(self, n: int, m: int) -> int:
        a1 = (n + 1) // 2
        b1 = (m + 1) // 2
        a2 = n // 2
        b2 = m // 2
        return a1 * b2 + a2 * b1
```

</details>

<details>
<summary>数学（优化）</summary>

方法一的交叉乘积按 $n,m$ 的奇偶展开后，四种情形均可写成 $⌊ nm/2 ⌋$。 因此不必再分奇偶，一次整除乘法即可。

</details>

## 13 · 面试追问

**把两个 int 相乘后赋给 long，为什么还可能出错？**

<details>
<summary>展开参考思路</summary>

乘法会先按 int 计算。比如 50000×50000 超出 int，必须在运算前提升至少一个操作数的类型。

</details>

## 14 · 英文回答

> I’ll walk through one step of `flowerGame` using the Python version. With `n=3, m=2, a1=2`, the expression `a1 * b2 + a2 * b1` returns `3`.

> I start with a small example and derive the formula from the constraints. I check both sides of any boundary where the formula changes.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [50 Pow(x, n)](<LT_0050_数学与数论_Pow(x,_n).md>) | 同一专题。比较「Pow(x, n)」的数学（快速幂）与本题的数学各自维护什么状态。 |
| [12 整数转罗马数字](<LT_0012_数学与数论_整数转罗马数字.md>) | 同一专题。比较「整数转罗马数字」的贪心与本题的数学各自维护什么状态。 |
| [9 回文数](<LT_0009_数学与数论_回文数.md>) | 同一专题。比较「回文数」的反转一半数字与本题的数学各自维护什么状态。 |
| [66 加一](<LT_0066_数学与数论_加一.md>) | 同一专题。比较「加一」的模拟与本题的数学各自维护什么状态。 |
| [7 整数反转](<LT_0007_数学与数论_整数反转.md>) | 同一专题。比较「整数反转」的数学与本题的数学各自维护什么状态。 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/alice-and-bob-playing-flower-game/) · [美国站](https://leetcode.com/problems/alice-and-bob-playing-flower-game/) · [中文官方正文](https://leetcode.cn/problems/alice-and-bob-playing-flower-game/solutions/alice-he-bob-wan-xian-hua-you-xi-by-leet-pkhl/)

官方正文列出 方法一：数学。

[C++1 / C++2 / Java1 / Java2 / Python1 / Python2](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3021.Alice%20and%20Bob%20Playing%20Flower%20Game/README.md)

公司样本命中 Google、Amazon。F 频率 3.82，B 覆盖 6.60，C 官方清单 0，T 迁移 6，E 学习成本 4。

</details>

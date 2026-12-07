# LT_3021_数学与数论_Alice_和_Bob_玩鲜花游戏

[Java（2 解）](<LT3021AliceAndBobPlayingFlowerGame.java>) · [Python（2 解）](<lt3021_alice_and_bob_playing_flower_game.py>) · [C++（2 解）](<LT3021AliceAndBobPlayingFlowerGame.cpp>)

全局 **#1760 / 2000** · **20.42 分** · 中等 · 20_数学与数论 / 01_整数数论与组合

中国站 3021 · 美国站 3021 · Alice and Bob Playing Flower Game · 数学

## 题意与边界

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

输入 `[3,2]` → `3`

输入 `[1,1]` → `0`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 数学 | 时间复杂度 O(1)，空间复杂度 O(1)。 |
| Java 2 · Python 2 · C++ 2 | 数学（优化） | 时间复杂度 O(1)，空间复杂度 O(1)。 |

### 数学

每步从某一行摘一朵，先手在 $x+y$ 为奇数时获胜。 $n,m ≤ 10^5$，枚举格子不可行。 奇数对偶数、偶数对奇数各构成合法对。两侧奇数个数为 $⌈ n/2 ⌉$ 等，乘积相加即得。 因此用整除直接计算四类奇偶个数再交叉相乘。

```python
class Solution:
    def flowerGame(self, n: int, m: int) -> int:
        a1 = (n + 1) // 2
        b1 = (m + 1) // 2
        a2 = n // 2
        b2 = m // 2
        return a1 * b2 + a2 * b1
```

### 数学（优化）

方法一的交叉乘积按 $n,m$ 的奇偶展开后，四种情形均可写成 $⌊ nm/2 ⌋$。 因此不必再分奇偶，一次整除乘法即可。

## 三语源码与本地验证

Java 类 `LT3021AliceAndBobPlayingFlowerGame`，包名 `com.shinnlove.springall.algorithm.leetcode.math_20.arithmetic`。题目入口 `flowerGame`。每种语言的编号与上表一致。

`python3 run.py --id 3021 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [50 Pow(x, n)](<LT_0050_数学与数论_Pow(x,_n).md>) | 同一专题。比较「Pow(x, n)」的数学（快速幂）与本题的数学各自维护什么状态。 |
| [12 整数转罗马数字](<LT_0012_数学与数论_整数转罗马数字.md>) | 同一专题。比较「整数转罗马数字」的贪心与本题的数学各自维护什么状态。 |
| [9 回文数](<LT_0009_数学与数论_回文数.md>) | 同一专题。比较「回文数」的反转一半数字与本题的数学各自维护什么状态。 |
| [66 加一](<LT_0066_数学与数论_加一.md>) | 同一专题。比较「加一」的模拟与本题的数学各自维护什么状态。 |
| [7 整数反转](<LT_0007_数学与数论_整数反转.md>) | 同一专题。比较「整数反转」的数学与本题的数学各自维护什么状态。 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/alice-and-bob-playing-flower-game/) · [美国站](https://leetcode.com/problems/alice-and-bob-playing-flower-game/) · [中文官方正文](https://leetcode.cn/problems/alice-and-bob-playing-flower-game/solutions/alice-he-bob-wan-xian-hua-you-xi-by-leet-pkhl/)

官方正文列出 方法一：数学。

[C++1 / C++2 / Java1 / Java2 / Python1 / Python2](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3021.Alice%20and%20Bob%20Playing%20Flower%20Game/README.md)

公司样本命中 Google、Amazon。F 频率 3.82，B 覆盖 6.60，C 官方清单 0，T 迁移 6，E 学习成本 4。

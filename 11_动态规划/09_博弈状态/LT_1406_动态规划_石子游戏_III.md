# LT_1406_动态规划_石子游戏_III

[Java（3 解）](<LT1406StoneGameIII.java>) · [Python（3 解）](<lt1406_stone_game_iii.py>) · [C++（3 解）](<LT1406StoneGameIII.cpp>)

全局 **#0743 / 2000** · **34.81 分** · 困难 · 11_动态规划 / 09_博弈状态

中国站 1406 · 美国站 1406 · Stone Game III · 极小化极大、数组、数学、动态规划、博弈、零和博弈

## 题意与边界

Alice 和 Bob 继续他们的石子游戏。几堆石子 排成一行 ，每堆石子都对应一个得分，由数组 stoneValue 给出。 

 Alice 和 Bob 轮流取石子， Alice 总是先开始。在每个玩家的回合中，该玩家可以拿走剩下石子中的的前 1、2 或 3 堆石子 。比赛一直持续到所有石头都被拿走。 

 每个玩家的最终得分为他所拿到的每堆石子的对应得分之和。每个玩家的初始分数都是 0 。 

 比赛的目标是决出最高分，得分最高的选手将会赢得比赛，比赛也可能会出现平局。 

 假设 Alice 和 Bob 都采取 最优策略 。 

 如果 Alice 赢了就返回 "Alice" ， Bob 赢了就返回 "Bob" ， 分数相同返回 "Tie" 。

1 <= stoneValue.length <= 5 * 10^(4) 
 -1000 <= stoneValue[i] <= 1000

输入 `[[1,2,3,7]]` → `"Bob"`

输入 `[[1,2,3,-9]]` → `"Alice"`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 记忆化搜索 | 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是石子的堆数。 |
| Java 2 · Python 2 · C++ 2 | 动态规划 | 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是石子堆的数量。 |
| Java 3 · Python 3 · C++ 3 | 动态规划 (自顶向下) - I | 时间: O(n) 空间: O(n) |

### 记忆化搜索

双方每次取 $1$～ $3$ 堆，若直接递归所有取法，状态树随 $n≤ 5× 10^4$ 迅速膨胀，同一后缀会被反复计算。
对当前玩家而言，只需最大化「本轮取走石子之和减去对手在剩余局面上的最优差值」。定义 $dfs(i)$ 为从下标 $i$ 起的最优得分差，枚举取到 $i,i+1,i+2$ 即可。
对 $dfs(i)$ 记忆化后每个起点只计算一次。 $dfs(0)$ 的正负决定 Alice、Bob 或平局。

我们设计一个函数 $dfs(i)$，表示当前玩家在 $[i, n)$ 范围内进行游戏时，可以获得的最大得分差值。如果 $dfs(0) \gt 0$，则表示先手玩家 Alice 可以获胜；如果 $dfs(0) \lt 0$，则表示后手玩家 Bob 可以获胜；否则，表示两人打成平局。

函数 $dfs(i)$ 的执行逻辑如下：

```python
class Solution:
    def stoneGameIII(self, stoneValue: list[int]) -> str:
        # 参数相同的子问题复用结果，缓存键必须覆盖所有会影响后续选择的状态。
        @cache
        def dfs(i: int) -> int:
            if i >= len(stoneValue):
                return 0
            ans = -inf
            s = 0
            for j in range(i, i + 3):
                if j >= len(stoneValue):
                    break
                s += stoneValue[j]
                ans = max(ans, s - dfs(j + 1))
            return ans

        res = dfs(0)
        if res == 0:
            return 'Tie'
        return 'Alice' if res > 0 else 'Bob'
```

### 动态规划

双方每次取 $1$～ $3$ 堆。枚举整条对局是指数级的，而 $n≤ 5× 10^4$。
当前玩家要最大化「本轮取走石子之和减去对手在剩余局面上的最优差值」。从下标 $i$ 出发的差值只依赖 $i+1$、 $i+2$ 与 $i+3$ 三个更靠后的起点。
按这个递推搜索时仍会先调用下一堆再返回，调用链深度为 $n$，栈会溢出。
从末尾往前走时，更靠后的差值已经就绪。令 $f[i]$ 为从 $i$ 起的最优得分差，我们从 $i=n-1$ 填到 $0$，再看 $f[0]$ 的正负。

我们定义 $f[i]$ 表示当前玩家在 $[i, n)$ 范围内进行游戏时，可以获得的最大得分差值。如果 $f[0] \gt 0$，则表示先手玩家 Alice 可以获胜；如果 $f[0] \lt 0$，则表示后手玩家 Bob 可以获胜；否则，表示两人打成平局。

$f[i]$ 的计算方式如下：

### 动态规划 (自顶向下) - I

Alice and Bob take turns picking `1`, `2`, or `3` stones from the front. Both play optimally: Alice maximizes her score while Bob minimizes Alice's score. We track the score difference (Alice minus Bob) throughout the game. At each state, we know whose turn it is and the current position. Alice adds stone values to the running score, while Bob subtracts them. The final result tells us who wins based on whether the difference is positive, negative, or zero.

## 手写时容易漏掉

- 记忆化搜索：双方每次取 1～ 3 堆，若直接递归所有取法，状态树随 n\le 5\times 10^4 迅速膨胀，同一后缀会被反复计算。   对当前玩家而言，只需最大化「本轮取走石子之和减去对手在剩余局面上的最优差值」。
- 辅助空间包含递归栈；链状树或深搜索的高度可达到输入规模，不能一律写成 O(log n)。

## 三语源码与本地验证

Java 类 `LT1406StoneGameIII`，包名 `com.shinnlove.springall.algorithm.leetcode.dp_11.game`。题目入口 `stoneGameIII`。每种语言的编号与上表一致。

`python3 run.py --id 1406 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [1140 石子游戏 II](<LT_1140_动态规划_石子游戏_II.md>) | 前缀和 + 记忆化搜索：双方轮流从剩余前缀取 1..2M 堆，状态为起点下标与当前 M。直接搜索重复子问题很多。前缀和给出「从 i 到末尾的石子总和」，当前人得到的是该总和减去对手在新状态的最优。   若 2M 已覆盖剩余堆，则一次取完；否则枚举取堆数并记忆化 |
| [464 我能赢吗](<LT_0464_动态规划_我能赢吗.md>) | 状态压缩 + 记忆化搜索：两人轮流从 1..n 里不放回取数，累计先达到目标者胜。 n\le 20，状态是已选集合，全集枚举博弈树会重复。   总和不足则无人能赢。否则 dfs(mask,s)：枚举未选的 i，若 s+i 已达目标或对手在新状态下必败，则当前赢。对 mask 记忆化 |
| [877 石子游戏](<LT_0877_动态规划_石子游戏.md>) | 记忆化搜索：两端取石子的零和博弈，求先手是否得分更高。堆数 \le 500，状态可用区间 [i,j] 上「当前手相对对手的净收益」表示。   dfs(i,j) 取 piles[i]-dfs(i+1,j) 与 piles[j]-dfs(i,j-1) 的较大者 |
| [1900 最佳运动员的比拼回合](<LT_1900_动态规划_最佳运动员的比拼回合.md>) | 记忆化搜索 + 二进制枚举：状态是当前人数与两名指定选手的位置。枚举其他对局胜者，强制两名选手晋级，再按原顺序压缩到下一轮；当两人首尾相对即下一场相遇 |
| [486 预测赢家](<LT_0486_动态规划_预测赢家.md>) | 用当前玩家相对对手的最大净得分建模 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/stone-game-iii/) · [美国站](https://leetcode.com/problems/stone-game-iii/) · [中文官方正文](https://leetcode.cn/problems/stone-game-iii/solutions/shi-zi-you-xi-iii-by-leetcode-solution/)

官方正文列出 方法一：动态规划、方法二：另一种状态的设计思路。

[C++1 / C++2 / Java1 / Java2 / Python1 / Python2](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1406.Stone%20Game%20III/README.md) · [C++3 / Java3 / Python3](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/stone-game-iii.md)

公司样本命中 Google、Amazon、Meta。F 频率 13.91，B 覆盖 9.90，C 官方清单 0.0，T 迁移 9.0，E 学习成本 2.0。

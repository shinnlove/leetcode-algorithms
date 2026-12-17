# LT_1406_动态规划_石子游戏_III

[Java（3 解）](<java/LT1406StoneGameIII.java>) · [Python（3 解）](<python/lt1406_stone_game_iii.py>) · [C++（3 解）](<cpp/LT1406StoneGameIII.cpp>)

全局 **#0743 / 2000** · **34.81 分** · 困难 · 11_动态规划 / 09_博弈状态

中国站 1406 · 美国站 1406 · Stone Game III · 极小化极大、数组、数学、动态规划、博弈、零和博弈

[中国站](https://leetcode.cn/problems/stone-game-iii/) · [美国站](https://leetcode.com/problems/stone-game-iii/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

Alice 和 Bob 继续他们的石子游戏。几堆石子 排成一行 ，每堆石子都对应一个得分，由数组 stoneValue 给出。

Alice 和 Bob 轮流取石子， Alice 总是先开始。在每个玩家的回合中，该玩家可以拿走剩下石子中的的前 1、2 或 3 堆石子 。比赛一直持续到所有石头都被拿走。

每个玩家的最终得分为他所拿到的每堆石子的对应得分之和。每个玩家的初始分数都是 0 。

比赛的目标是决出最高分，得分最高的选手将会赢得比赛，比赛也可能会出现平局。

假设 Alice 和 Bob 都采取 最优策略 。

如果 Alice 赢了就返回 "Alice" ， Bob 赢了就返回 "Bob" ， 分数相同返回 "Tie" 。

1 <= stoneValue.length <= 5 * 10^(4)
-1000 <= stoneValue[i] <= 1000

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `stoneValue = [1,2,3,7]` | `"Bob"` |
| 2 | `stoneValue = [1,2,3,-9]` | `"Alice"` |

定义 $dfs(i)$ 为从下标 $i$ 起的最优得分差，枚举取到 $i,i+1,i+2$ 即可。

## 03 · 先想一个直接做法

双方每次取 $1$～ $3$ 堆，若直接递归所有取法，状态树随 $n≤ 5× 10^4$ 迅速膨胀，同一后缀会被反复计算。

## 04 · 找到瓶颈

对当前玩家而言，只需最大化「本轮取走石子之和减去对手在剩余局面上的最优差值」。

## 05 · 推导算法

<details>
<summary>查看推导 · 记忆化搜索</summary>

双方每次取 $1$～ $3$ 堆，若直接递归所有取法，状态树随 $n≤ 5× 10^4$ 迅速膨胀，同一后缀会被反复计算。
对当前玩家而言，只需最大化「本轮取走石子之和减去对手在剩余局面上的最优差值」。定义 $dfs(i)$ 为从下标 $i$ 起的最优得分差，枚举取到 $i,i+1,i+2$ 即可。
对 $dfs(i)$ 记忆化后每个起点只计算一次。 $dfs(0)$ 的正负决定 Alice、Bob 或平局。

我们设计一个函数 $dfs(i)$，表示当前玩家在 $[i, n)$ 范围内进行游戏时，可以获得的最大得分差值。如果 $dfs(0) \gt 0$，则表示先手玩家 Alice 可以获胜；如果 $dfs(0) \lt 0$，则表示后手玩家 Bob 可以获胜；否则，表示两人打成平局。

函数 $dfs(i)$ 的执行逻辑如下：

**对照 Java 的关键语句**

1. 需要交出的状态是 f[i]。从这一格反推，检查最小输入时是否已经填入了正确初值。
2. 给 ans 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
3. 本轮对 s 的贡献是 stoneValue[j]。手推时保留累加前后的两个值，检查是否多算了一次。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `stoneValue = [1,2,3,7]`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `ans = -inf` | — | `ans=-inf` |
| `s += stoneValue[j]` | `s=0, stoneValue[0]=1, j=0` | `s=1` |
| 判断 `i >= len(stoneValue)` | `i=4, stoneValue=[1,2,3,7]` | `True` |
| `ans = max(ans, s - dfs(j + 1))` | `ans=-inf, s=7, j=3` | `ans=7` |
| 判断 `j >= len(stoneValue)` | `j=4, stoneValue=[1,2,3,7], i=2` | `True` |
| `ans = max(ans, s - dfs(j + 1))` | `ans=-7, s=6, j=2` | `ans=-1` |
| `res = dfs(0)` | — | `res=-1` |
| 返回 `'Alice' if res > 0 else 'Bob'` | `stoneValue=[1,2,3,7], res=-1` | `"Bob"` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

每次可以拿走一到三堆。若拿完后对手从剩余局面能净胜 4 分，这 4 分对你是加分还是减分？

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **记忆化搜索**。

需要交出的状态是 f[i]。从这一格反推，检查最小输入时是否已经填入了正确初值。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 调用 dfs，如何确定首个子问题的参数？
2. 区分两种返回情况，检查 res
3. f、i 对应的子问题是否已经计算过？
4. 比较可行的状态转移，确定最优值，留意 ans、s、j

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    private int[] stoneValue;
    private Integer[] f;
    private int n;

    public String stoneGameIII(int[] stoneValue) {
        this.stoneValue = stoneValue;
        this.n = stoneValue.length;
        this.f = new Integer[n];
        int res = /* TODO 1 · 调用 dfs，如何确定首个子问题的参数？ */;
        if (res == 0) {
            return "Tie";
        }
        return /* TODO 2 · 区分两种返回情况，检查 res */;
    }

    private int dfs(int i) {
        if (i >= n) {
            return 0;
        }
        if (/* TODO 3 · f、i 对应的子问题是否已经计算过？ */) {
            return f[i];
        }
        int ans = Integer.MIN_VALUE;
        int s = 0;
        for (int j = i; j < i + 3 && j < n; j++) {
            s += stoneValue[j];
            ans = /* TODO 4 · 比较可行的状态转移，确定最优值，留意 ans、s、j */;
        }
        return /* TODO 5 · 将当前子问题的结果写回记忆表并返回 */;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 记忆化搜索</summary>

```java
class Solution {
    private int[] stoneValue;
    private Integer[] f;
    private int n;

    public String stoneGameIII(int[] stoneValue) {
        this.stoneValue = stoneValue;
        this.n = stoneValue.length;
        this.f = new Integer[n];
        int res = dfs(0);
        if (res == 0) {
            return "Tie";
        }
        return res > 0 ? "Alice" : "Bob";
    }

    private int dfs(int i) {
        if (i >= n) {
            return 0;
        }
        if (f[i] != null) {
            return f[i];
        }
        int ans = Integer.MIN_VALUE;
        int s = 0;
        for (int j = i; j < i + 3 && j < n; j++) {
            s += stoneValue[j];
            ans = Math.max(ans, s - dfs(j + 1));
        }
        return f[i] = ans;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT1406StoneGameIII`，包名 `com.shinnlove.springall.algorithm.leetcode.dp_11.game`。题目入口 `stoneGameIII`。各语言的实现编号见第 11 节。

`python3 run.py --id 1406 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

```sh
python3 run.py --id 1406 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 记忆化搜索：双方每次取 1～ 3 堆，若直接递归所有取法，状态树随 n\le 5\times 10^4 迅速膨胀，同一后缀会被反复计算。   对当前玩家而言，只需最大化「本轮取走石子之和减去对手在剩余局面上的最优差值」。
- 辅助空间包含递归栈；链状树或深搜索的高度可达到输入规模，不能一律写成 O(log n)。

**改错一处会怎样？** 在 Python 解法 1 中，把 `i >= len(stoneValue)` 改为 `i > len(stoneValue)`，两边相等时这个条件会从真变假。本地样例 3 的参数为 `[[1,2,3,6]]`，修改后得到 `"Bob"`，参考结果为 `"Tie"`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 记忆化搜索 | 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是石子的堆数。 |
| Java 2 · Python 2 · C++ 2 | 动态规划 | 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是石子堆的数量。 |
| Java 3 · Python 3 · C++ 3 | 动态规划 (自顶向下) - I | 时间: O(n) 空间: O(n) |

## 12 · 解法与取舍

先对照 **记忆化搜索** 与 **动态规划**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>记忆化搜索 · 补充实现</summary>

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

</details>

<details>
<summary>动态规划</summary>

双方每次取 $1$～ $3$ 堆。枚举整条对局是指数级的，而 $n≤ 5× 10^4$。
当前玩家要最大化「本轮取走石子之和减去对手在剩余局面上的最优差值」。从下标 $i$ 出发的差值只依赖 $i+1$、 $i+2$ 与 $i+3$ 三个更靠后的起点。
按这个递推搜索时仍会先调用下一堆再返回，调用链深度为 $n$，栈会溢出。
从末尾往前走时，更靠后的差值已经就绪。令 $f[i]$ 为从 $i$ 起的最优得分差，我们从 $i=n-1$ 填到 $0$，再看 $f[0]$ 的正负。

我们定义 $f[i]$ 表示当前玩家在 $[i, n)$ 范围内进行游戏时，可以获得的最大得分差值。如果 $f[0] \gt 0$，则表示先手玩家 Alice 可以获胜；如果 $f[0] \lt 0$，则表示后手玩家 Bob 可以获胜；否则，表示两人打成平局。

$f[i]$ 的计算方式如下：

</details>

<details>
<summary>动态规划 (自顶向下) - I</summary>

Alice and Bob take turns picking `1`, `2`, or `3` stones from the front. Both play optimally: Alice maximizes her score while Bob minimizes Alice's score. We track the score difference (Alice minus Bob) throughout the game. At each state, we know whose turn it is and the current position. Alice adds stone values to the running score, while Bob subtracts them. The final result tells us who wins based on whether the difference is positive, negative, or zero.

</details>

## 13 · 面试追问

**剩余数字之和相同，是否就能共享同一状态？**

<details>
<summary>展开参考思路</summary>

不一定。[1,5] 与 [3,3] 的总和都是 6，但从两端取一个时能够获得的分数不同。状态要保留会影响后续动作的信息。

</details>

## 14 · 英文回答

> I’ll walk through one step of `stoneGameIII` using the Python version. With `i=4, stoneValue=[1,2,3,7]`, the condition `i >= len(stoneValue)` evaluates to `True`.

> I cache each subproblem by the state that determines its answer. I count the number of distinct states separately from the work per state.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [1140 石子游戏 II](<LT_1140_动态规划_石子游戏_II.md>) | 前缀和 + 记忆化搜索：双方轮流从剩余前缀取 1..2M 堆，状态为起点下标与当前 M。直接搜索重复子问题很多。前缀和给出「从 i 到末尾的石子总和」，当前人得到的是该总和减去对手在新状态的最优。   若 2M 已覆盖剩余堆，则一次取完；否则枚举取堆数并记忆化 |
| [464 我能赢吗](<LT_0464_动态规划_我能赢吗.md>) | 状态压缩 + 记忆化搜索：两人轮流从 1..n 里不放回取数，累计先达到目标者胜。 n\le 20，状态是已选集合，全集枚举博弈树会重复。   总和不足则无人能赢。否则 dfs(mask,s)：枚举未选的 i，若 s+i 已达目标或对手在新状态下必败，则当前赢。对 mask 记忆化 |
| [877 石子游戏](<LT_0877_动态规划_石子游戏.md>) | 记忆化搜索：两端取石子的零和博弈，求先手是否得分更高。堆数 \le 500，状态可用区间 [i,j] 上「当前手相对对手的净收益」表示。   dfs(i,j) 取 piles[i]-dfs(i+1,j) 与 piles[j]-dfs(i,j-1) 的较大者 |
| [1900 最佳运动员的比拼回合](<LT_1900_动态规划_最佳运动员的比拼回合.md>) | 记忆化搜索 + 二进制枚举：状态是当前人数与两名指定选手的位置。枚举其他对局胜者，强制两名选手晋级，再按原顺序压缩到下一轮；当两人首尾相对即下一场相遇 |
| [486 预测赢家](<LT_0486_动态规划_预测赢家.md>) | 用当前玩家相对对手的最大净得分建模 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/stone-game-iii/) · [美国站](https://leetcode.com/problems/stone-game-iii/) · [中文官方正文](https://leetcode.cn/problems/stone-game-iii/solutions/shi-zi-you-xi-iii-by-leetcode-solution/)

官方正文列出 方法一：动态规划、方法二：另一种状态的设计思路。

[C++1 / C++2 / Java1 / Java2 / Python1 / Python2](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1406.Stone%20Game%20III/README.md) · [C++3 / Java3 / Python3](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/stone-game-iii.md)

公司样本命中 Google、Amazon、Meta。F 频率 13.91，B 覆盖 9.90，C 官方清单 0.0，T 迁移 9.0，E 学习成本 2.0。

</details>

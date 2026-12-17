# LT_1871_滑动窗口_跳跃游戏_VII

[Java（3 解）](<java/LT1871JumpGameVII.java>) · [Python（3 解）](<python/lt1871_jump_game_vii.py>) · [C++（3 解）](<cpp/LT1871JumpGameVII.cpp>)

全局 **#0627 / 2000** · **37.35 分** · 中等 · 03_滑动窗口 / 01_变长窗口

中国站 1871 · 美国站 1871 · Jump Game VII · 字符串、动态规划、前缀和、滑动窗口

[中国站](https://leetcode.cn/problems/jump-game-vii/) · [美国站](https://leetcode.com/problems/jump-game-vii/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给你一个下标从 0 开始的二进制字符串 s 和两个整数 minJump 和 maxJump 。一开始，你在下标 0 处，且该位置的值一定为 '0' 。当同时满足如下条件时，你可以从下标 i 移动到下标 j 处：

i + minJump <= j <= min(i + maxJump, s.length - 1) 且
s[j] == '0' .

如果你可以到达 s 的下标 s.length - 1 处，请你返回 true ，否则返回 false 。

2 <= s.length <= 10^(5)
s[i] 要么是 '0' ，要么是 '1'
s[0] == '0'
1 <= minJump <= maxJump < s.length

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `s = "011010", minJump = 2, maxJump = 3` | `true` |
| 2 | `s = "01101110", minJump = 2, maxJump = 3` | `false` |

$f[i]$ 表示 $i$ 可达，当且仅当 $s[i]='0'$ 且区间 $[i-maxJump,i-minJump]$ 中存在可达点。

## 03 · 先想一个直接做法

从 $0$ 起只能跳到距离在 $[minJump,maxJump]$ 内的 `'0'`，问能否到达末尾。

## 04 · 找到瓶颈

$n≤ 10^5$，对每个位置再扫跳跃区间会超时。

## 05 · 推导算法

<details>
<summary>查看推导 · 前缀和 + 动态规划</summary>

从 $0$ 起只能跳到距离在 $[minJump,maxJump]$ 内的 `'0'`，问能否到达末尾。 $n≤ 10^5$，对每个位置再扫跳跃区间会超时。
$f[i]$ 表示 $i$ 可达，当且仅当 $s[i]='0'$ 且区间 $[i-maxJump,i-minJump]$ 中存在可达点。用 $f$ 的前缀和在 $O(1)$ 内查询该区间，从左到右更新即可。

我们定义一个长度为 $n+1$ 的前缀和数组 $pre$，其中 $pre[i]$ 表示 $s$ 的前 $i$ 个位置中能够到达的个数。定义一个长度为 $n$ 的布尔数组 $f$，其中 $f[i]$ 表示 $s[i]$ 是否能够到达。初始时 $pre[1] = 1$，而 $f[0] = true$。

考虑 $i \in [1, n)$，如果 $s[i] = 0$，那么我们需要判断 $s$ 的前 $i$ 个位置中是否存在一个位置 $j$，满足 $j$ 能够到达且 $j$ 到 $i$ 的距离在 $[minJump, maxJump]$ 之间。如果存在这样的位置 $j$，那么我们就有 $f[i] = true$，否则 $f[i] = false$。在判断 $j$ 是否存在时，我们可以通过前缀和数组 $pre$ 在 $O(1)$ 的时间内判断是否存在这样的位置 $j$。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `s = "011010", minJump = 2, maxJump = 3`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `pre = [0] * (n + 1)` | `n=6` | `pre=[0,0,0,0,0,0,0]` |
| `pre[1] = 1` | — | `pre[1]=1` |
| `f = [True] + [False] * (n - 1)` | `n=6` | `f=[True,False,False,False,False,False]` |
| `pre[i + 1] = pre[i] + f[i]` | `i=1, pre[1]=1, f[1]=False` | `pre[2]=1` |
| `l, r = (max(0, i - maxJump), i - minJump)` | `i=3, maxJump=3, minJump=2` | `l=0, r=1` |
| `f[i] = l <= r and pre[r + 1] - pre[l] > 0` | `i=3, l=0, r=1` | `f[3]=True` |
| 判断 `s[i] == '0'` | `s[5]="0", i=5, minJump=2` | `True` |
| 返回 `f[-1]` | `s="011010", minJump=2, maxJump=3` | `True` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

前缀和 + 动态规划：从 0 起只能跳到距离在 [minJump,maxJump] 内的 `'0'`，问能否到达末尾。 n\le 10^5，对每个位置再扫跳跃区间会超时。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **前缀和 + 动态规划**。

用 $f$ 的前缀和在 $O(1)$ 内查询该区间，从左到右更新即可。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. s、i 应满足哪种字符匹配条件？
2. 用 i、maxJump 确定候选的极值，留意窗口范围
3. 用 l、r、pre 选取正确的下标并计算本轮的值
4. 用 f、n 计算本题要求的返回值

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public boolean canReach(String s, int minJump, int maxJump) {
        int n = s.length();
        int[] pre = new int[n + 1];
        pre[1] = 1;
        boolean[] f = new boolean[n];
        f[0] = true;
        for (int i = 1; i < n; ++i) {
            if (/* TODO 1 · s、i 应满足哪种字符匹配条件？ */) {
                int l = /* TODO 2 · 用 i、maxJump 确定候选的极值，留意窗口范围 */;
                int r = i - minJump;
                f[i] = /* TODO 3 · 用 l、r、pre 选取正确的下标并计算本轮的值 */;
            }
            pre[i + 1] = pre[i] + (f[i] ? 1 : 0);
        }
        return /* TODO 4 · 用 f、n 计算本题要求的返回值 */;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 前缀和 + 动态规划</summary>

```java
class Solution {
    public boolean canReach(String s, int minJump, int maxJump) {
        int n = s.length();
        int[] pre = new int[n + 1];
        pre[1] = 1;
        boolean[] f = new boolean[n];
        f[0] = true;
        for (int i = 1; i < n; ++i) {
            if (s.charAt(i) == '0') {
                int l = Math.max(0, i - maxJump);
                int r = i - minJump;
                f[i] = l <= r && pre[r + 1] - pre[l] > 0;
            }
            pre[i + 1] = pre[i] + (f[i] ? 1 : 0);
        }
        return f[n - 1];
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT1871JumpGameVII`，包名 `com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.variable`。题目入口 `canReach`。各语言的实现编号见第 11 节。

`python3 run.py --id 1871 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 1871 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 前缀和 + 动态规划：从 0 起只能跳到距离在 [minJump,maxJump] 内的 `'0'`，问能否到达末尾。 n\le 10^5，对每个位置再扫跳跃区间会超时。

**改错一处会怎样？** 在 Python 解法 1 中，把 `pre[r + 1] - pre[l] > 0` 改为 `pre[r + 1] - pre[l] >= 0`，两边相等时这个条件会从假变真。本地样例 2 的参数为 `["01101110",2,3]`，修改后得到 `True`，参考结果为 `False`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 前缀和 + 动态规划 | 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。 |
| Java 2 · Python 2 · C++ 2 | 广度优先搜索 | 时间: O(n) 空间: O(n) |
| Java 3 · Python 3 · C++ 3 | 动态规划 (滑动窗口) | 时间: O(n) 空间: O(n) |

## 12 · 解法与取舍

先对照 **前缀和 + 动态规划** 与 **广度优先搜索**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>前缀和 + 动态规划 · 补充实现</summary>

```python
class Solution:
    def canReach(self, s: str, minJump: int, maxJump: int) -> bool:
        n = len(s)
        pre = [0] * (n + 1)
        pre[1] = 1
        f = [True] + [False] * (n - 1)
        for i in range(1, n):
            if s[i] == "0":
                l, r = max(0, i - maxJump), i - minJump
                f[i] = l <= r and pre[r + 1] - pre[l] > 0
            pre[i + 1] = pre[i] + f[i]
        return f[-1]
```

</details>

<details>
<summary>广度优先搜索</summary>

BFS naturally explores positions level by level, where each level represents positions reachable in one jump. The key optimization is tracking the farthest index we've already processed. When processing position `i`, we only need to check new positions starting from `max(i + minJump, farthest + 1)` to avoid revisiting positions already added to the queue.

</details>

<details>
<summary>动态规划 (滑动窗口)</summary>

Position `i` is reachable if any position in `[i - maxJump, i - minJump]` is reachable (and `s[i] == '0'`). Instead of checking all positions in this range for each `i`, we maintain a running count of reachable positions within the window. As we move forward, we add newly entering positions to the count and remove positions that exit the window.

</details>

## 13 · 面试追问

**把条件换成「55 跳跃游戏」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

维护当前能到达的最远位置

</details>

## 14 · 英文回答

> I’ll walk through one step of `canReach` using the Python version. With `s[5]="0", i=5, minJump=2`, the condition `s[i] == '0'` evaluates to `True`.

> I compute cumulative sums so I can reuse earlier work. The initial zero represents the empty prefix and makes ranges starting at index zero easier to handle.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [55 跳跃游戏](<../../15_贪心/01_局部选择与证明/LT_0055_贪心_跳跃游戏.md>) | 维护当前能到达的最远位置 |
| [45 跳跃游戏 II](<../../15_贪心/01_局部选择与证明/LT_0045_贪心_跳跃游戏_II.md>) | 用当前层边界与下一层最远位置计算最少跳数 |
| [1345 跳跃游戏 IV](<../../07_图与网格搜索/01_DFS与BFS/LT_1345_图与网格搜索_跳跃游戏_IV.md>) | BFS与同值下标表：下标是图节点，相邻下标和同值下标均有边。BFS分层得到最少跳跃数；扩展某个值的全部下标后立即清空该值列表，防止反复扫描退化为平方 |
| [847 访问所有节点的最短路径](<../../07_图与网格搜索/01_DFS与BFS/LT_0847_图与网格搜索_访问所有节点的最短路径.md>) | 状态压缩 + BFS：求访问所有结点的最短路，边可重复走。 n\le 12，路径本身不能当状态，但「当前点 + 已访问集合」只有 n\cdot 2^n 个。   从每个点出发做状态压缩 BFS，状态 (i,mask) 表示位于 i 且访问集合为 mask |
| [1293 网格中的最短路径](<../../07_图与网格搜索/01_DFS与BFS/LT_1293_图与网格搜索_网格中的最短路径.md>) | 状态还要记录剩余消障碍额度，单纯坐标去重不够 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/jump-game-vii/) · [美国站](https://leetcode.com/problems/jump-game-vii/) · [中文官方正文](https://leetcode.cn/problems/jump-game-vii/solutions/tiao-yue-you-xi-vii-by-leetcode-solution-rsyv/)

官方正文列出 方法一：动态规划 + 前缀和优化、由于我们从 i=minJump 开始动态规划，因此需要将 [0,minJump) 这部分的前缀和预处理出来。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1871.Jump%20Game%20VII/README.md) · [C++2 / C++3 / Java2 / Java3 / Python2 / Python3](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/jump-game-vii.md)

公司样本命中 Google、Amazon、Meta。F 频率 14.45，B 覆盖 9.90，C 官方清单 0.0，T 迁移 9.0，E 学习成本 4.0。

</details>

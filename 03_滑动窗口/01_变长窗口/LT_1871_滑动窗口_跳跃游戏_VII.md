# LT_1871_滑动窗口_跳跃游戏_VII

[Java（3 解）](<LT1871JumpGameVII.java>) · [Python（3 解）](<lt1871_jump_game_vii.py>) · [C++（3 解）](<LT1871JumpGameVII.cpp>)

全局 **#0627 / 2000** · **37.35 分** · 中等 · 03_滑动窗口 / 01_变长窗口

中国站 1871 · 美国站 1871 · Jump Game VII · 字符串、动态规划、前缀和、滑动窗口

## 题意与边界

给你一个下标从 0 开始的二进制字符串 s 和两个整数 minJump 和 maxJump 。一开始，你在下标 0 处，且该位置的值一定为 '0' 。当同时满足如下条件时，你可以从下标 i 移动到下标 j 处： 

 
 i + minJump <= j <= min(i + maxJump, s.length - 1) 且 
 s[j] == '0' . 
 

 如果你可以到达 s 的下标 s.length - 1 处，请你返回 true ，否则返回 false 。

2 <= s.length <= 10^(5) 
 s[i] 要么是 '0' ，要么是 '1' 
 s[0] == '0' 
 1 <= minJump <= maxJump < s.length

输入 `["011010",2,3]` → `true`

输入 `["01101110",2,3]` → `false`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 前缀和 + 动态规划 | 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。 |
| Java 2 · Python 2 · C++ 2 | 广度优先搜索 | 时间: O(n) 空间: O(n) |
| Java 3 · Python 3 · C++ 3 | 动态规划 (滑动窗口) | 时间: O(n) 空间: O(n) |

### 前缀和 + 动态规划

从 $0$ 起只能跳到距离在 $[minJump,maxJump]$ 内的 `'0'`，问能否到达末尾。 $n≤ 10^5$，对每个位置再扫跳跃区间会超时。
$f[i]$ 表示 $i$ 可达，当且仅当 $s[i]='0'$ 且区间 $[i-maxJump,i-minJump]$ 中存在可达点。用 $f$ 的前缀和在 $O(1)$ 内查询该区间，从左到右更新即可。

我们定义一个长度为 $n+1$ 的前缀和数组 $pre$，其中 $pre[i]$ 表示 $s$ 的前 $i$ 个位置中能够到达的个数。定义一个长度为 $n$ 的布尔数组 $f$，其中 $f[i]$ 表示 $s[i]$ 是否能够到达。初始时 $pre[1] = 1$，而 $f[0] = true$。

考虑 $i \in [1, n)$，如果 $s[i] = 0$，那么我们需要判断 $s$ 的前 $i$ 个位置中是否存在一个位置 $j$，满足 $j$ 能够到达且 $j$ 到 $i$ 的距离在 $[minJump, maxJump]$ 之间。如果存在这样的位置 $j$，那么我们就有 $f[i] = true$，否则 $f[i] = false$。在判断 $j$ 是否存在时，我们可以通过前缀和数组 $pre$ 在 $O(1)$ 的时间内判断是否存在这样的位置 $j$。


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

### 广度优先搜索

BFS naturally explores positions level by level, where each level represents positions reachable in one jump. The key optimization is tracking the farthest index we've already processed. When processing position `i`, we only need to check new positions starting from `max(i + minJump, farthest + 1)` to avoid revisiting positions already added to the queue.

### 动态规划 (滑动窗口)

Position `i` is reachable if any position in `[i - maxJump, i - minJump]` is reachable (and `s[i] == '0'`). Instead of checking all positions in this range for each `i`, we maintain a running count of reachable positions within the window. As we move forward, we add newly entering positions to the count and remove positions that exit the window.

## 手写时容易漏掉

- 前缀和 + 动态规划：从 0 起只能跳到距离在 [minJump,maxJump] 内的 `'0'`，问能否到达末尾。 n\le 10^5，对每个位置再扫跳跃区间会超时。

## 三语源码与本地验证

Java 类 `LT1871JumpGameVII`，包名 `com.shinnlove.springall.algorithm.leetcode.slidingwindow_03.variable`。题目入口 `canReach`。每种语言的编号与上表一致。

`python3 run.py --id 1871 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [55 跳跃游戏](<../../15_贪心/01_局部选择与证明/LT_0055_贪心_跳跃游戏.md>) | 维护当前能到达的最远位置 |
| [45 跳跃游戏 II](<../../15_贪心/01_局部选择与证明/LT_0045_贪心_跳跃游戏_II.md>) | 用当前层边界与下一层最远位置计算最少跳数 |
| [1345 跳跃游戏 IV](<../../07_图与网格搜索/01_DFS与BFS/LT_1345_图与网格搜索_跳跃游戏_IV.md>) | BFS与同值下标表：下标是图节点，相邻下标和同值下标均有边。BFS分层得到最少跳跃数；扩展某个值的全部下标后立即清空该值列表，防止反复扫描退化为平方 |
| [847 访问所有节点的最短路径](<../../07_图与网格搜索/01_DFS与BFS/LT_0847_图与网格搜索_访问所有节点的最短路径.md>) | 状态压缩 + BFS：求访问所有结点的最短路，边可重复走。 n\le 12，路径本身不能当状态，但「当前点 + 已访问集合」只有 n\cdot 2^n 个。   从每个点出发做状态压缩 BFS，状态 (i,mask) 表示位于 i 且访问集合为 mask |
| [1293 网格中的最短路径](<../../07_图与网格搜索/01_DFS与BFS/LT_1293_图与网格搜索_网格中的最短路径.md>) | 状态还要记录剩余消障碍额度，单纯坐标去重不够 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/jump-game-vii/) · [美国站](https://leetcode.com/problems/jump-game-vii/) · [中文官方正文](https://leetcode.cn/problems/jump-game-vii/solutions/tiao-yue-you-xi-vii-by-leetcode-solution-rsyv/)

官方正文列出 方法一：动态规划 + 前缀和优化、由于我们从 i=minJump 开始动态规划，因此需要将 [0,minJump) 这部分的前缀和预处理出来。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1871.Jump%20Game%20VII/README.md) · [C++2 / C++3 / Java2 / Java3 / Python2 / Python3](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/jump-game-vii.md)

公司样本命中 Google、Amazon、Meta。F 频率 14.45，B 覆盖 9.90，C 官方清单 0.0，T 迁移 9.0，E 学习成本 4.0。

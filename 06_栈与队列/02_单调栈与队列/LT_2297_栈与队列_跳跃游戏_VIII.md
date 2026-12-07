# LT_2297_栈与队列_跳跃游戏_VIII

[Java（2 解）](<LT2297JumpGameViii.java>) · [Python（2 解）](<lt2297_jump_game_viii.py>) · [C++（2 解）](<LT2297JumpGameViii.cpp>)

全局 **#1720 / 2000** · **20.65 分** · 中等 · 06_栈与队列 / 02_单调栈与队列

中国站 2297 · 美国站 2297 · Jump Game VIII · 栈、图、数组、动态规划、最短路、单调栈

## 题意与边界

给定一个长度为 n 的下标从 0 开始的整数数组 nums 。初始位置为下标 0 。当 i < j 时，你可以从下标 i 跳转到下标 j : 

 
 对于在 i < k < j 范围内的所有下标 k 有 nums[i] <= nums[j] 和 nums[k] < nums[i] , 或者 
 对于在 i < k < j 范围内的所有下标 k 有 nums[i] > nums[j] 和 nums[k] >= nums[i] 。 
 

 你还得到了一个长度为 n 的整数数组 costs ，其中 costs[i] 表示跳转 到 下标 i 的代价。 

 返回 跳转到 下标 n - 1 的最小代价。

输入 `[[3,2,4,4,1],[3,7,6,4,2]]` → `8`

输入 `[[0,1,2],[1,1,1]]` → `2`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 单调栈 + 动态规划 | 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组长度。 |
| Java 2 · Python 2 · C++ 2 | 动态规划 | 时间 O(n)，空间 O(n) |

### 单调栈 + 动态规划

从 $i$ 只能跳到「下一个 $≥ nums[i]$」或「下一个 $< nums[i]$」的位置，求到达终点的最小花费。 $n$ 较大时不能对每个 $i$ 向右扫描。这两个后继正是单调栈能在线性时间内求出的。 从右往左分别维护严格递增、非严格递减的栈，得到邻接表 $g[i]$。再按 $i$ 从小到大松弛 $f[j] = min(f[j], f[i]+costs[j])$。边数 $O(n)$，最短路即一遍 DP。

```python
class Solution:
    def minCost(self, nums: list[int], costs: list[int]) -> int:
        n = len(nums)
        g = defaultdict(list)
        stk = []
        for i in range(n - 1, -1, -1):
            while stk and nums[stk[-1]] < nums[i]:
                stk.pop()
            if stk:
                g[i].append(stk[-1])
            stk.append(i)

        stk = []
        for i in range(n - 1, -1, -1):
            while stk and nums[stk[-1]] >= nums[i]:
                stk.pop()
            if stk:
                g[i].append(stk[-1])
            stk.append(i)

        f = [inf] * n
        f[0] = 0
        for i in range(n):
            for j in g[i]:
                f[j] = min(f[j], f[i] + costs[j])
        return f[n - 1]
```

### 动态规划

完整实现位于本题的 Python 文件。返回处 `return dp[-1]` 给出了这一版最终取值的位置。

## 三语源码与本地验证

Java 类 `LT2297JumpGameViii`，包名 `com.shinnlove.springall.algorithm.leetcode.stackqueue_06.monotonic`。题目入口 `minCost`。每种语言的编号与上表一致。

`python3 run.py --id 2297 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [45 跳跃游戏 II](<../../15_贪心/01_局部选择与证明/LT_0045_贪心_跳跃游戏_II.md>) | 题面列出的相似题。对照「跳跃游戏 II」的贪心，观察输入条件与返回值的变化。 |
| [55 跳跃游戏](<../../15_贪心/01_局部选择与证明/LT_0055_贪心_跳跃游戏.md>) | 题面列出的相似题。对照「跳跃游戏」的贪心，观察输入条件与返回值的变化。 |
| [1306 跳跃游戏 III](<../../07_图与网格搜索/01_DFS与BFS/LT_1306_图与网格搜索_跳跃游戏_III.md>) | 题面列出的相似题。对照「跳跃游戏 III」的BFS，观察输入条件与返回值的变化。 |
| [1345 跳跃游戏 IV](<../../07_图与网格搜索/01_DFS与BFS/LT_1345_图与网格搜索_跳跃游戏_IV.md>) | 题面列出的相似题。对照「跳跃游戏 IV」的题解实现，观察输入条件与返回值的变化。 |
| [1340 跳跃游戏 V](<../../11_动态规划/01_线性递推/LT_1340_动态规划_跳跃游戏_V.md>) | 题面列出的相似题。对照「跳跃游戏 V」的记忆化搜索，观察输入条件与返回值的变化。 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/jump-game-viii/) · [美国站](https://leetcode.com/problems/jump-game-viii/) · [官方正文未核实](https://leetcode.com/problems/jump-game-viii/editorial/)

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2297.Jump%20Game%20VIII/README.md) · [C++2 / Java2 / Python2](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2297.%20Jump%20Game%20IX)

公司样本命中 Amazon。F 频率 4.35，B 覆盖 3.30，C 官方清单 0，T 迁移 9，E 学习成本 4。

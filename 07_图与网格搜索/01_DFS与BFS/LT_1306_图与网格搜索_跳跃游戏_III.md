# LT_1306_图与网格搜索_跳跃游戏_III

[Java（3 解）](<LT1306JumpGameIii.java>) · [Python（3 解）](<lt1306_jump_game_iii.py>) · [C++（3 解）](<LT1306JumpGameIii.cpp>)

全局 **#1330 / 2000** · **24.66 分** · 中等 · 07_图与网格搜索 / 01_DFS与BFS

中国站 1306 · 美国站 1306 · Jump Game III · 深度优先搜索、广度优先搜索、数组

## 题意与边界

给定一个非负整数数组 arr ，你最开始位于该数组的起始下标 start 处。当你位于下标 i 处时，你可以跳到 i + arr[i] 或者 i - arr[i] 。 

 请你判断自己是否能够跳到对应元素值为 0 的 任一 下标处。 

 注意，不管是什么情况下，你都无法跳到数组之外。

1 <= arr.length <= 5 * 10^(4) 
 0 <= arr[i] < arr.length 
 0 <= start < arr.length

输入 `[[4,2,3,0,3,1,2],5]` → `true`

输入 `[[4,2,3,0,3,1,2],0]` → `true`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | BFS | 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组长度。 |
| Java 2 · Python 2 · C++ 2 | DFS | 时间复杂度：O(n)，其中 n 是 arr 的长度。图有 O(n) 个点，O(n) 条边，DFS 需要 O(n) 的时间。 空间复杂度：O(n)。 |
| Java 3 | 动态规划、递归 | 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。 |
| Python 3 · C++ 3 | 广度优先搜索、哈希集合 | 时间 O(n)，空间 O(n) |

### BFS

从 $start$ 每次跳到 $i \pm arr[i]$，询问能否到达值为 $0$ 的下标。 $n ≤ 5 × 10^4$，若对同一位置反复搜索，会在环上空转。每个下标最多进入一次队列即可判定可达性。 将问题看作有向图上的可达：出队时若值为 $0$ 则成功；否则把该格标为已访问（写入 $-1$），再把合法且未访问的两步入队。访问标记兼作剪枝，保证 $O(n)$。

```python
class Solution:
    def canReach(self, arr: list[int], start: int) -> bool:
        q = deque([start])
        while q:
            # 从队首取出待扩展状态；新发现的状态从队尾加入。
            i = q.popleft()
            if arr[i] == 0:
                return True
            x = arr[i]
            arr[i] = -1
            for j in (i + x, i - x):
                if 0 <= j < len(arr) and arr[j] >= 0:
                    q.append(j)
        return False
```

### DFS

用图论术语描述，问题等价于：

- 给你一个 $n$ 个节点的有向图，节点编号从 $0$ 到 $n-1$。图中的边为 $i\to i+arr[i]$ 和 $i\to i-arr[i]$（如果节点存在）。
- 判断能否从起点 $start$ 出发，到达任意一个满足 $arr[i]=0$ 的节点 $i$。

从 $start$ 开始，DFS（或者 BFS）访问这张图。找到 $arr[i]=0$ 的节点 $i$ 时，返回 $true$。

### 动态规划、递归

完整实现位于本题的 Java 文件。返回处 `return` 给出了这一版最终取值的位置。

### 广度优先搜索、哈希集合

用队列保存当前待处理的节点或状态，出队后再扩展下一批。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。

## 三语源码与本地验证

Java 类 `LT1306JumpGameIii`，包名 `com.shinnlove.springall.algorithm.leetcode.graph_07.traversal`。题目入口 `canReach`。每种语言的编号与上表一致。

`python3 run.py --id 1306 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [45 跳跃游戏 II](<../../15_贪心/01_局部选择与证明/LT_0045_贪心_跳跃游戏_II.md>) | 题面列出的相似题。对照「跳跃游戏 II」的贪心，观察输入条件与返回值的变化。 |
| [55 跳跃游戏](<../../15_贪心/01_局部选择与证明/LT_0055_贪心_跳跃游戏.md>) | 题面列出的相似题。对照「跳跃游戏」的贪心，观察输入条件与返回值的变化。 |
| [1871 跳跃游戏 VII](<../../03_滑动窗口/01_变长窗口/LT_1871_滑动窗口_跳跃游戏_VII.md>) | 题面列出的相似题。对照「跳跃游戏 VII」的前缀和 + 动态规划，观察输入条件与返回值的变化。 |
| [2297 跳跃游戏 VIII](<../../06_栈与队列/02_单调栈与队列/LT_2297_栈与队列_跳跃游戏_VIII.md>) | 题面列出的相似题。对照「跳跃游戏 VIII」的单调栈 + 动态规划，观察输入条件与返回值的变化。 |
| [2770 达到末尾下标所需的最大跳跃次数](<../../11_动态规划/01_线性递推/LT_2770_动态规划_达到末尾下标所需的最大跳跃次数.md>) | 题面列出的相似题。对照「达到末尾下标所需的最大跳跃次数」的记忆化搜索，观察输入条件与返回值的变化。 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/jump-game-iii/) · [美国站](https://leetcode.com/problems/jump-game-iii/) · [中文官方正文](https://leetcode.cn/problems/jump-game-iii/solutions/tiao-yue-you-xi-iii-by-leetcode-solution/)

官方正文列出 方法一：广度优先搜索。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1306.Jump%20Game%20III/README.md) · [C++2 / Java2 / Python2](https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/169/c/1306.md) · [Java3](https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1301_1400/s1306_jump_game_iii/Solution.java) · [C++3 / Python3](https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/jump-game-iii.cpp)

公司样本命中 Google、Amazon。F 频率 5.06，B 覆盖 6.60，C 官方清单 0，T 迁移 9，E 学习成本 4。

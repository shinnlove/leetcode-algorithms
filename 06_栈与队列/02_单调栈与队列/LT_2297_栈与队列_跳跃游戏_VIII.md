# LT_2297_栈与队列_跳跃游戏_VIII

[Java（2 解）](<java/LT2297JumpGameViii.java>) · [Python（2 解）](<python/lt2297_jump_game_viii.py>) · [C++（2 解）](<cpp/LT2297JumpGameViii.cpp>)

全局 **#1720 / 2000** · **20.65 分** · 中等 · 06_栈与队列 / 02_单调栈与队列

中国站 2297 · 美国站 2297 · Jump Game VIII · 栈、图、数组、动态规划、最短路、单调栈

[中国站](https://leetcode.cn/problems/jump-game-viii/) · [美国站](https://leetcode.com/problems/jump-game-viii/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给定一个长度为 n 的下标从 0 开始的整数数组 nums 。初始位置为下标 0 。当 i < j 时，你可以从下标 i 跳转到下标 j :

对于在 i < k < j 范围内的所有下标 k 有 nums[i] <= nums[j] 和 nums[k] < nums[i] , 或者
对于在 i < k < j 范围内的所有下标 k 有 nums[i] > nums[j] 和 nums[k] >= nums[i] 。

你还得到了一个长度为 n 的整数数组 costs ，其中 costs[i] 表示跳转 到 下标 i 的代价。

返回 跳转到 下标 n - 1 的最小代价。

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `nums = [3,2,4,4,1], costs = [3,7,6,4,2]` | `8` |
| 2 | `nums = [0,1,2], costs = [1,1,1]` | `2` |

这两个后继正是单调栈能在线性时间内求出的。

## 03 · 先想一个直接做法

从 $i$ 只能跳到「下一个 $≥ nums[i]$」或「下一个 $< nums[i]$」的位置，求到达终点的最小花费。

## 04 · 找到瓶颈

$n$ 较大时不能对每个 $i$ 向右扫描。

## 05 · 推导算法

<details>
<summary>查看推导 · 单调栈 + 动态规划</summary>

从 $i$ 只能跳到「下一个 $≥ nums[i]$」或「下一个 $< nums[i]$」的位置，求到达终点的最小花费。 $n$ 较大时不能对每个 $i$ 向右扫描。这两个后继正是单调栈能在线性时间内求出的。 从右往左分别维护严格递增、非严格递减的栈，得到邻接表 $g[i]$。再按 $i$ 从小到大松弛 $f[j] = min(f[j], f[i]+costs[j])$。边数 $O(n)$，最短路即一遍 DP。

**对照 Java 的关键语句**

1. 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
2. 样例 1 中，观察本行执行后 stk 的变化（节选）  [4] → [3] → [2,3] → [1,2,3]。
3. 写入 f[j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `nums = [3,2,4,4,1], costs = [3,7,6,4,2]`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `stk = []` | — | `stk=[]` |
| `stk.append(i)` | `i=4, stk=[]` | `stk=[4]` |
| `g[i].append(stk[-1])` | `stk[-1]=3, g={}, i=2` | `g[2]=[3]` |
| `g[i].append(stk[-1])` | `stk[-1]=2, g={2:[3],1:[2]}, i=0` | `g[0]=[2]` |
| `g[i].append(stk[-1])` | `stk[-1]=4, g={2:[3],1:[2],0:[2]}, i=3` | `g[3]=[4]` |
| `f = [inf] * n` | `n=5` | `f=[inf,inf,inf,inf,inf]` |
| `f[j] = min(f[j], f[i] + costs[j])` | `j=4, f[4]=9, f[2]=6` | `f[4]=8` |
| 返回 `f[n - 1]` | `nums=[3,2,4,4,1], costs=[3,7,6,4,2], f[4]=8` | `8` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

从右往左分别维护严格递增、非严格递减的栈，得到邻接表 $g[i]$。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **单调栈 + 动态规划**。

相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. stk、nums、i 满足什么条件时还有元素可处理？
2. 向 g[i] 写入本轮所需的元素，考虑 g、i、stk
3. 把当前需要保留的状态压入 stk，考虑 i
4. 从 stk 移除本轮不再需要的元素

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public long minCost(int[] nums, int[] costs) {
        int n = nums.length;
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        Deque<Integer> stk = new ArrayDeque<>();
        for (int i = n - 1; i >= 0; --i) {
            while (/* TODO 1 · stk、nums、i 满足什么条件时还有元素可处理？ */) {
                stk.pop();
            }
            if (!stk.isEmpty()) {
                /* TODO 2 · 向 g[i] 写入本轮所需的元素，考虑 g、i、stk */;
            }
            /* TODO 3 · 把当前需要保留的状态压入 stk，考虑 i */;
        }
        stk.clear();
        for (int i = n - 1; i >= 0; --i) {
            while (!stk.isEmpty() && nums[stk.peek()] >= nums[i]) {
                /* TODO 4 · 从 stk 移除本轮不再需要的元素 */;
            }
            if (!stk.isEmpty()) {
                g[i].add(stk.peek());
            }
            stk.push(i);
        }
        long[] f = new long[n];
        Arrays.fill(f, 1L << 60);
        f[0] = 0;
        for (int i = 0; i < n; ++i) {
            for (int j : g[i]) {
                f[j] = /* TODO 5 · 从 f、j、i、costs 构造候选并选取所需极值 */;
            }
        }
        return /* TODO 6 · 用 f、n 计算本题要求的返回值 */;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 单调栈 + 动态规划</summary>

```java
class Solution {
    public long minCost(int[] nums, int[] costs) {
        int n = nums.length;
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        Deque<Integer> stk = new ArrayDeque<>();
        for (int i = n - 1; i >= 0; --i) {
            while (!stk.isEmpty() && nums[stk.peek()] < nums[i]) {
                stk.pop();
            }
            if (!stk.isEmpty()) {
                g[i].add(stk.peek());
            }
            stk.push(i);
        }
        stk.clear();
        for (int i = n - 1; i >= 0; --i) {
            while (!stk.isEmpty() && nums[stk.peek()] >= nums[i]) {
                stk.pop();
            }
            if (!stk.isEmpty()) {
                g[i].add(stk.peek());
            }
            stk.push(i);
        }
        long[] f = new long[n];
        Arrays.fill(f, 1L << 60);
        f[0] = 0;
        for (int i = 0; i < n; ++i) {
            for (int j : g[i]) {
                f[j] = Math.min(f[j], f[i] + costs[j]);
            }
        }
        return f[n - 1];
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT2297JumpGameViii`，包名 `com.shinnlove.springall.algorithm.leetcode.stackqueue_06.monotonic`。题目入口 `minCost`。各语言的实现编号见第 11 节。

`python3 run.py --id 2297 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 2297 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

**改错一处会怎样？** 在 Python 解法 1 中，把 `min(f[j], f[i] + costs[j])` 改为 `max(f[j], f[i] + costs[j])`，这里需要保留较小的候选值。本地样例 2 的参数为 `[[0,1,2],[1,1,1]]`，修改后得到 `inf`，参考结果为 `2`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 单调栈 + 动态规划 | 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组长度。 |
| Java 2 · Python 2 · C++ 2 | 动态规划 | 时间 O(n)，空间 O(n) |

## 12 · 解法与取舍

先对照 **单调栈 + 动态规划** 与 **动态规划**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>单调栈 + 动态规划 · 补充实现</summary>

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

</details>

<details>
<summary>动态规划</summary>

完整实现位于本题的 Python 文件。返回处 `return dp[-1]` 给出了这一版最终取值的位置。

</details>

## 13 · 面试追问

**把条件换成「45 跳跃游戏 II」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

题面列出的相似题。对照「跳跃游戏 II」的贪心，观察输入条件与返回值的变化。

</details>

## 14 · 英文回答

> I’ll walk through one step of `minCost` using the Python version. With `nums=[3,2,4,4,1], costs=[3,7,6,4,2], f[4]=8`, the expression `f[n - 1]` returns `8`.

> I define a state for each smaller problem and start with the base cases. I choose the evaluation order so every dependency is ready before I use it.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [45 跳跃游戏 II](<../../15_贪心/01_局部选择与证明/LT_0045_贪心_跳跃游戏_II.md>) | 题面列出的相似题。对照「跳跃游戏 II」的贪心，观察输入条件与返回值的变化。 |
| [55 跳跃游戏](<../../15_贪心/01_局部选择与证明/LT_0055_贪心_跳跃游戏.md>) | 题面列出的相似题。对照「跳跃游戏」的贪心，观察输入条件与返回值的变化。 |
| [1306 跳跃游戏 III](<../../07_图与网格搜索/01_DFS与BFS/LT_1306_图与网格搜索_跳跃游戏_III.md>) | 题面列出的相似题。对照「跳跃游戏 III」的BFS，观察输入条件与返回值的变化。 |
| [1345 跳跃游戏 IV](<../../07_图与网格搜索/01_DFS与BFS/LT_1345_图与网格搜索_跳跃游戏_IV.md>) | 题面列出的相似题。对照「跳跃游戏 IV」的题解实现，观察输入条件与返回值的变化。 |
| [1340 跳跃游戏 V](<../../11_动态规划/01_线性递推/LT_1340_动态规划_跳跃游戏_V.md>) | 题面列出的相似题。对照「跳跃游戏 V」的记忆化搜索，观察输入条件与返回值的变化。 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/jump-game-viii/) · [美国站](https://leetcode.com/problems/jump-game-viii/) · [官方正文未核实](https://leetcode.com/problems/jump-game-viii/editorial/)

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2297.Jump%20Game%20VIII/README.md) · [C++2 / Java2 / Python2](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2297.%20Jump%20Game%20IX)

公司样本命中 Amazon。F 频率 4.35，B 覆盖 3.30，C 官方清单 0，T 迁移 9，E 学习成本 4。

</details>

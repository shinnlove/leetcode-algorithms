# LT_1306_图与网格搜索_跳跃游戏_III

[Java（3 解）](<java/LT1306JumpGameIii.java>) · [Python（3 解）](<python/lt1306_jump_game_iii.py>) · [C++（3 解）](<cpp/LT1306JumpGameIii.cpp>)

全局 **#1330 / 2000** · **24.66 分** · 中等 · 07_图与网格搜索 / 01_DFS与BFS

中国站 1306 · 美国站 1306 · Jump Game III · 深度优先搜索、广度优先搜索、数组

[中国站](https://leetcode.cn/problems/jump-game-iii/) · [美国站](https://leetcode.com/problems/jump-game-iii/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给定一个非负整数数组 arr ，你最开始位于该数组的起始下标 start 处。当你位于下标 i 处时，你可以跳到 i + arr[i] 或者 i - arr[i] 。

请你判断自己是否能够跳到对应元素值为 0 的 任一 下标处。

注意，不管是什么情况下，你都无法跳到数组之外。

1 <= arr.length <= 5 * 10^(4)
0 <= arr[i] < arr.length
0 <= start < arr.length

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `arr = [4,2,3,0,3,1,2], start = 5` | `true` |
| 2 | `arr = [4,2,3,0,3,1,2], start = 0` | `true` |

每个下标最多进入一次队列即可判定可达性。

## 03 · 先想一个直接做法

从 $start$ 每次跳到 $i \pm arr[i]$，询问能否到达值为 $0$ 的下标。

## 04 · 找到瓶颈

$n ≤ 5 × 10^4$，若对同一位置反复搜索，会在环上空转。

## 05 · 推导算法

<details>
<summary>查看推导 · BFS</summary>

从 $start$ 每次跳到 $i \pm arr[i]$，询问能否到达值为 $0$ 的下标。 $n ≤ 5 × 10^4$，若对同一位置反复搜索，会在环上空转。每个下标最多进入一次队列即可判定可达性。 将问题看作有向图上的可达：出队时若值为 $0$ 则成功；否则把该格标为已访问（写入 $-1$），再把合法且未访问的两步入队。访问标记兼作剪枝，保证 $O(n)$。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `arr = [4,2,3,0,3,1,2], start = 5`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `q = deque([start])` | `start=5` | `q=[5]` |
| `arr[i] = -1` | `i=5` | `arr[5]=-1` |
| `q.append(j)` | `j=6, q=[]` | `q=[6]` |
| `x = arr[i]` | `arr[6]=2, i=6` | `x=2` |
| 判断 `0 <= j < len(arr) and arr[j] >= 0` | `j=1, arr=[4,2,3,0,-1,-1,-1], arr[1]=2` | `True` |
| `q.append(j)` | `j=3, q=[1]` | `q=[1,3]` |
| 判断 `arr[i] == 0` | `arr[3]=0, i=3, start=5` | `True` |
| 返回 `True` | `arr=[4,-1,3,0,-1,-1,-1], start=5` | `True` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

将问题看作有向图上的可达：出队时若值为 $0$ 则成功；否则把该格标为已访问（写入 $-1$），再把合法且未访问的两步入队。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **BFS**。

访问标记兼作剪枝，保证 $O(n)$。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. arr、i 何时可直接判定成功？
2. j、arr 如何比较？注意等号归哪一侧
3. 向 q 放入下一个候选，考虑 j

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public boolean canReach(int[] arr, int start) {
        Deque<Integer> q = new ArrayDeque<>();
        q.offer(start);
        while (!q.isEmpty()) {
            int i = q.poll();
            if (/* TODO 1 · arr、i 何时可直接判定成功？ */) {
                return true;
            }
            int x = arr[i];
            arr[i] = -1;
            for (int j : List.of(i + x, i - x)) {
                if (/* TODO 2 · j、arr 如何比较？注意等号归哪一侧 */) {
                    /* TODO 3 · 向 q 放入下一个候选，考虑 j */;
                }
            }
        }
        return false;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · BFS</summary>

```java
class Solution {
    public boolean canReach(int[] arr, int start) {
        Deque<Integer> q = new ArrayDeque<>();
        q.offer(start);
        while (!q.isEmpty()) {
            int i = q.poll();
            if (arr[i] == 0) {
                return true;
            }
            int x = arr[i];
            arr[i] = -1;
            for (int j : List.of(i + x, i - x)) {
                if (j >= 0 && j < arr.length && arr[j] >= 0) {
                    q.offer(j);
                }
            }
        }
        return false;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT1306JumpGameIii`，包名 `com.shinnlove.springall.algorithm.leetcode.graph_07.traversal`。题目入口 `canReach`。各语言的实现编号见第 11 节。

`python3 run.py --id 1306 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

```sh
python3 run.py --id 1306 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

**Java 边界**　对照 `arr[i] == 0`，选一组让条件成立的输入和一组不成立的输入，检查返回值或状态更新。

**专题自测**　无权图按层搜索时，在入队时标记发现过的节点。等出队才标记，两条路径可能把同一节点重复放入队列。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | BFS | 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组长度。 |
| Java 2 · Python 2 · C++ 2 | DFS | 时间复杂度：O(n)，其中 n 是 arr 的长度。图有 O(n) 个点，O(n) 条边，DFS 需要 O(n) 的时间。 空间复杂度：O(n)。 |
| Java 3 | 动态规划、递归 | 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。 |
| Python 3 · C++ 3 | 广度优先搜索、哈希集合 | 时间 O(n)，空间 O(n) |

## 12 · 解法与取舍

先对照 **BFS** 与 **DFS**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>BFS · 补充实现</summary>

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

</details>

<details>
<summary>DFS</summary>

用图论术语描述，问题等价于：

- 给你一个 $n$ 个节点的有向图，节点编号从 $0$ 到 $n-1$。图中的边为 $i\to i+arr[i]$ 和 $i\to i-arr[i]$（如果节点存在）。
- 判断能否从起点 $start$ 出发，到达任意一个满足 $arr[i]=0$ 的节点 $i$。

从 $start$ 开始，DFS（或者 BFS）访问这张图。找到 $arr[i]=0$ 的节点 $i$ 时，返回 $true$。

</details>

<details>
<summary>动态规划、递归</summary>

完整实现位于本题的 Java 文件。返回处 `return` 给出了这一版最终取值的位置。

</details>

<details>
<summary>广度优先搜索、哈希集合</summary>

用队列保存当前待处理的节点或状态，出队后再扩展下一批。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。

</details>

## 13 · 面试追问

**把条件换成「45 跳跃游戏 II」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

题面列出的相似题。对照「跳跃游戏 II」的贪心，观察输入条件与返回值的变化。

</details>

## 14 · 英文回答

> I’ll walk through one step of `canReach` using the Python version. With `j=1, arr=[4,2,3,0,-1,-1,-1], arr[1]=2`, the condition `0 <= j < len(arr) and arr[j] >= 0` evaluates to `True`.

> I use a queue to explore reachable states in layers. I check when a state is first visited to avoid processing it twice.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [45 跳跃游戏 II](<../../15_贪心/01_局部选择与证明/LT_0045_贪心_跳跃游戏_II.md>) | 题面列出的相似题。对照「跳跃游戏 II」的贪心，观察输入条件与返回值的变化。 |
| [55 跳跃游戏](<../../15_贪心/01_局部选择与证明/LT_0055_贪心_跳跃游戏.md>) | 题面列出的相似题。对照「跳跃游戏」的贪心，观察输入条件与返回值的变化。 |
| [1871 跳跃游戏 VII](<../../03_滑动窗口/01_变长窗口/LT_1871_滑动窗口_跳跃游戏_VII.md>) | 题面列出的相似题。对照「跳跃游戏 VII」的前缀和 + 动态规划，观察输入条件与返回值的变化。 |
| [2297 跳跃游戏 VIII](<../../06_栈与队列/02_单调栈与队列/LT_2297_栈与队列_跳跃游戏_VIII.md>) | 题面列出的相似题。对照「跳跃游戏 VIII」的单调栈 + 动态规划，观察输入条件与返回值的变化。 |
| [2770 达到末尾下标所需的最大跳跃次数](<../../11_动态规划/01_线性递推/LT_2770_动态规划_达到末尾下标所需的最大跳跃次数.md>) | 题面列出的相似题。对照「达到末尾下标所需的最大跳跃次数」的记忆化搜索，观察输入条件与返回值的变化。 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/jump-game-iii/) · [美国站](https://leetcode.com/problems/jump-game-iii/) · [中文官方正文](https://leetcode.cn/problems/jump-game-iii/solutions/tiao-yue-you-xi-iii-by-leetcode-solution/)

官方正文列出 方法一：广度优先搜索。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1306.Jump%20Game%20III/README.md) · [C++2 / Java2 / Python2](https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/169/c/1306.md) · [Java3](https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1301_1400/s1306_jump_game_iii/Solution.java) · [C++3 / Python3](https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/jump-game-iii.cpp)

公司样本命中 Google、Amazon。F 频率 5.06，B 覆盖 6.60，C 官方清单 0，T 迁移 9，E 学习成本 4。

</details>

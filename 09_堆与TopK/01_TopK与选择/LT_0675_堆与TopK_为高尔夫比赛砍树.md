# LT_0675_堆与TopK_为高尔夫比赛砍树

[Java（2 解）](<LT0675CutOffTreesForGolfEvent.java>) · [Python（2 解）](<lt0675_cut_off_trees_for_golf_event.py>) · [C++（2 解）](<LT0675CutOffTreesForGolfEvent.cpp>)

全局 **#1855 / 2000** · **19.51 分** · 困难 · 09_堆与TopK / 01_TopK与选择

中国站 675 · 美国站 675 · Cut Off Trees for Golf Event · 广度优先搜索、数组、矩阵、堆（优先队列）

## 题意与边界

你被请来给一个要举办高尔夫比赛的树林砍树。树林由一个 m x n 的矩阵表示， 在这个矩阵中： 

 
 0 表示障碍，无法触碰 
 1 表示地面，可以行走 
 比 1 大的数 表示有树的单元格，可以行走，数值表示树的高度 
 

 每一步，你都可以向上、下、左、右四个方向之一移动一个单位，如果你站的地方有一棵树，那么你可以决定是否要砍倒它。 

 你需要按照树的高度从低向高砍掉所有的树，每砍过一颗树，该单元格的值变为 1 （即变为地面）。 

 你将从 (0, 0) 点开始工作，返回你砍完所有树需要走的最小步数。 如果你无法砍完所有的树，返回 -1 。 

 可以保证的是，没有两棵树的高度是相同的，并且你至少需要砍倒一棵树。

m == forest.length 
 n == forest[i].length 
 1 <= m, n <= 50 
 0 <= forest[i][j] <= 10^(9)

输入 `[[[1,2,3],[0,0,4],[7,6,5]]]` → `6`

输入 `[[[1,2,3],[0,0,0],[7,6,5]]]` → `-1`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | BFS + 优先队列（A\* 算法） | n 个格子、t 棵树。先排序 O(t log t)，随后做 t 段最短路。A* 堆搜索保守 O(tn log(n+1)) 时间，辅助 O(n+t)。 |
| Java 2 | 优先队列、队列 | 按操作计，时间 O(L+H log(M+1))。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。 |
| Python 2 · C++ 2 | 堆、广度优先搜索、哈希集合 | 时间 O(t * (logt + m * n)), t is the number of trees，空间 O(t + m * n) |

### BFS + 优先队列（A\* 算法）

必须按树高递增砍完，高度互异。总路程是相邻目标之间最短路之和。网格可达 $50× 50$，朴素 BFS 多次尚可，障碍多时可用估价加速。 先收集并按高度排序，再对相邻两点做 A*：堆键为已走路程加曼哈顿估价。终点首次出堆即最短；不可达返回 $-1$。

```python
class Solution:
    def cutOffTree(self, forest: list[list[int]]) -> int:
        def f(i, j, x, y):
            return abs(i - x) + abs(j - y)

        def bfs(i, j, x, y):
            q = [(f(i, j, x, y), i, j)]
            dist = {i * n + j: 0}
            while q:
                # 取出当前优先级最高的候选，后续更新可能产生新的候选。
                _, i, j = heappop(q)
                step = dist[i * n + j]
                if (i, j) == (x, y):
                    return step
                for a, b in [[0, -1], [0, 1], [-1, 0], [1, 0]]:
                    c, d = i + a, j + b
                    if 0 <= c < m and 0 <= d < n and forest[c][d] > 0:
                        if c * n + d not in dist or dist[c * n + d] > step + 1:
                            dist[c * n + d] = step + 1
                            heappush(q, (dist[c * n + d] + f(c, d, x, y), c, d))
            return -1

        m, n = len(forest), len(forest[0])
        trees = [
            (forest[i][j], i, j) for i in range(m) for j in range(n) if forest[i][j] > 1
        ]
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        trees.sort()
        i = j = 0
        ans = 0
        for _, x, y in trees:
            t = bfs(i, j, x, y)
            if t == -1:
                return -1
            ans += t
            i, j = x, y
        return ans
```

### 优先队列、队列

候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。

### 堆、广度优先搜索、哈希集合

候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。

## 三语源码与本地验证

Java 类 `LT0675CutOffTreesForGolfEvent`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.topk`。题目入口 `cutOffTree`。每种语言的编号与上表一致。

`python3 run.py --id 675 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [1337 矩阵中战斗力最弱的 K 行](<LT_1337_堆与TopK_矩阵中战斗力最弱的_K_行.md>) | 同一专题。比较「矩阵中战斗力最弱的 K 行」的题解实现与本题的BFS + 优先队列（A\* 算法）各自维护什么状态。 |
| [3462 提取至多 K 个元素的最大总和](<LT_3462_堆与TopK_提取至多_K_个元素的最大总和.md>) | 同一专题。比较「提取至多 K 个元素的最大总和」的贪心 + 优先队列（小根堆）与本题的BFS + 优先队列（A\* 算法）各自维护什么状态。 |
| [1738 找出第 K 大的异或坐标值](<LT_1738_堆与TopK_找出第_K_大的异或坐标值.md>) | 同一专题。比较「找出第 K 大的异或坐标值」的二维前缀异或 + 排序或快速选择与本题的BFS + 优先队列（A\* 算法）各自维护什么状态。 |
| [215 数组中的第K个最大元素](<LT_0215_堆与TopK_数组中的第K个最大元素.md>) | 同一专题。比较「数组中的第K个最大元素」的快速选择与本题的BFS + 优先队列（A\* 算法）各自维护什么状态。 |
| [347 前 K 个高频元素](<LT_0347_堆与TopK_前_K_个高频元素.md>) | 同一专题。比较「前 K 个高频元素」的哈希表 + 优先队列（小根堆）与本题的BFS + 优先队列（A\* 算法）各自维护什么状态。 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/cut-off-trees-for-golf-event/) · [美国站](https://leetcode.com/problems/cut-off-trees-for-golf-event/) · [中文官方正文](https://leetcode.cn/problems/cut-off-trees-for-golf-event/solutions/wei-gao-er-fu-bi-sai-kan-shu-by-leetcode-rlrc/)

官方正文列出 方法一：广度优先搜索、方法二：Dijkstra 算法、方法三：A 启发式搜索算法。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0675.Cut%20Off%20Trees%20for%20Golf%20Event/README.md) · [Java2](https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0601_0700/s0675_cut_off_trees_for_golf_event/Solution.java) · [C++2 / Python2](https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/cut-off-trees-for-golf-event.cpp)

公司样本命中 Amazon。F 频率 5.21，B 覆盖 3.30，C 官方清单 0，T 迁移 9，E 学习成本 2。

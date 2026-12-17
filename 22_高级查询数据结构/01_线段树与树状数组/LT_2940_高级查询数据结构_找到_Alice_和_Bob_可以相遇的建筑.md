# LT_2940_高级查询数据结构_找到_Alice_和_Bob_可以相遇的建筑

[Java（3 解）](<java/LT2940FindBuildingWhereAliceAndBobCanMeet.java>) · [Python（3 解）](<python/lt2940_find_building_where_alice_and_bob_can_meet.py>) · [C++（3 解）](<cpp/LT2940FindBuildingWhereAliceAndBobCanMeet.cpp>)

全局 **#1156 / 2000** · **26.98 分** · 困难 · 22_高级查询数据结构 / 01_线段树与树状数组

中国站 2940 · 美国站 2940 · Find Building Where Alice and Bob Can Meet · 栈、树状数组、线段树、数组、二分查找、单调栈、堆（优先队列）

[中国站](https://leetcode.cn/problems/find-building-where-alice-and-bob-can-meet/) · [美国站](https://leetcode.com/problems/find-building-where-alice-and-bob-can-meet/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给你一个下标从 0 开始的正整数数组 heights ，其中 heights[i] 表示第 i 栋建筑的高度。

如果一个人在建筑 i ，且存在 i < j 的建筑 j 满足 heights[i] < heights[j] ，那么这个人可以移动到建筑 j 。

给你另外一个数组 queries ，其中 queries[i] = [a i , b i ] 。第 i 个查询中，Alice 在建筑 a i ，Bob 在建筑 b i 。

请你能返回一个数组 ans ，其中 ans[i] 是第 i 个查询中，Alice 和 Bob 可以相遇的 最左边的建筑 。如果对于查询 i ，Alice 和 Bob 不能相遇，令 ans[i] 为 -1 。

1 <= heights.length <= 5 * 10^(4)
1 <= heights[i] <= 10^(9)
1 <= queries.length <= 5 * 10^(4)
queries[i] = [a i , b i ]
0 <= a i , b i <= heights.length - 1

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `heights = [6,4,8,5,2,7], queries = [[0,1],[0,3],[2,4],[3,4],[2,2]]` | `[2,5,-1,5,2]` |
| 2 | `heights = [5,3,8,2,6,1,4,6], queries = [[0,7],[3,5],[5,2],[3,0],[1,6]]` | `[7,6,-1,4,6]` |

将询问按右端点从大到小处理，指针 $j$ 把 $r$ 右侧的楼插入树状数组：下标为离散化后的「高度后缀」，值是最小下标。

## 03 · 先想一个直接做法

两人要走到某一栋 $j ≥ max(a,b)$ 且严格高于较矮者（若较矮者就在右侧且已更矮，则可直接在右侧会面）。

## 04 · 找到瓶颈

在线对每个询问扫右侧不可行， $q$ 与 $n$ 均为 $5 × 10^4$。

## 05 · 推导算法

<details>
<summary>查看推导 · 树状数组</summary>

两人要走到某一栋 $j ≥ max(a,b)$ 且严格高于较矮者（若较矮者就在右侧且已更矮，则可直接在右侧会面）。在线对每个询问扫右侧不可行， $q$ 与 $n$ 均为 $5 × 10^4$。 将询问按右端点从大到小处理，指针 $j$ 把 $r$ 右侧的楼插入树状数组：下标为离散化后的「高度后缀」，值是最小下标。查询「高度大于 $heights[l]$ 的最小下标」即为会面楼。

**对照 Java 的关键语句**

1. 最低有效位代表当前节点覆盖的段长，也决定跳往下一个节点的距离。
2. 给 mi 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
3. mi 是滚动维护的历史最小值。新候选 c[x] 不能改进时保留原值。
4. 样例 1 中，观察本行执行后 l 的变化（节选）  2 → 3 → 0 → 2。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `heights = [6,4,8,5,2,7], queries = [[0,1],[0,3],[2,4],[3,4],[2,2]]`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `queries[i] = [min(queries[i]), max(queries[i])]` | `i=0, queries[0]=[0,1]` | `queries[0]=[0,1]` |
| `queries[i] = [min(queries[i]), max(queries[i])]` | `i=1, queries[1]=[0,3]` | `queries[1]=[0,3]` |
| `ans = [-1] * m` | `m=5` | `ans=[-1,-1,-1,-1,-1]` |
| `x += x & -x` | `x=3` | `x=4` |
| `ans[i] = tree.query(k)` | `i=2, k=1` | `ans[2]=-1` |
| `ans[i] = r` | `i=4, r=2` | `ans[4]=2` |
| `ans[i] = tree.query(k)` | `i=0, k=3` | `ans[0]=2` |
| 返回 `ans` | `heights=[6,4,8,5,2,7], ans=[2,5,-1,5,2]` | `[2,5,-1,5,2]` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

查询「高度大于 $heights[l]$ 的最小下标」即为会面楼。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **树状数组**。

最低有效位代表当前节点覆盖的段长，也决定跳往下一个节点的距离。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 从 c、x、v 构造候选并选取所需极值
2. 从 mi、c、x 构造候选并选取所需极值
3. 区分两种返回情况，检查 mi、inf
4. 用 queries、i 选取正确的下标并计算本轮的值

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class BinaryIndexedTree {
    private final int inf = 1 << 30;
    private int n;
    private int[] c;

    public BinaryIndexedTree(int n) {
        this.n = n;
        c = new int[n + 1];
        Arrays.fill(c, inf);
    }

    public void update(int x, int v) {
        while (x <= n) {
            c[x] = /* TODO 1 · 从 c、x、v 构造候选并选取所需极值 */;
            x += x & -x;
        }
    }

    public int query(int x) {
        int mi = inf;
        while (x > 0) {
            mi = /* TODO 2 · 从 mi、c、x 构造候选并选取所需极值 */;
            x -= x & -x;
        }
        return /* TODO 3 · 区分两种返回情况，检查 mi、inf */;
    }
}

class Solution {
    public int[] leftmostBuildingQueries(int[] heights, int[][] queries) {
        int n = heights.length;
        int m = queries.length;
        for (int i = 0; i < m; ++i) {
            if (queries[i][0] > queries[i][1]) {
                queries[i] = /* TODO 4 · 用 queries、i 选取正确的下标并计算本轮的值 */;
            }
        }
        Integer[] idx = new Integer[m];
        for (int i = 0; i < m; ++i) {
            idx[i] = i;
        }

        /* TODO 5 · 为 idx 选择排序键和方向，考虑相等情况 */;
        int[] s = heights.clone();
        Arrays.sort(s);
        int[] ans = new int[m];
        int j = n - 1;
        BinaryIndexedTree tree = new BinaryIndexedTree(n);
        for (int i : idx) {
            int l = queries[i][0], r = queries[i][1];
            while (/* TODO 6 · j、r 满足什么边界关系才继续循环？ */) {
                int k = n - Arrays.binarySearch(s, heights[j]) + 1;
                /* TODO 7 · 补全 update 调用，确定 k、j 的传参方式 */;
                --j;
            }
            if (/* TODO 8 · l、r、heights 如何比较？注意等号归哪一侧 */) {
                ans[i] = r;
            } else {
                int k = n - Arrays.binarySearch(s, heights[l]);
                ans[i] = tree.query(k);
            }
        }
        return ans;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 树状数组</summary>

```java
class BinaryIndexedTree {
    private final int inf = 1 << 30;
    private int n;
    private int[] c;

    public BinaryIndexedTree(int n) {
        this.n = n;
        c = new int[n + 1];
        Arrays.fill(c, inf);
    }

    public void update(int x, int v) {
        while (x <= n) {
            c[x] = Math.min(c[x], v);
            x += x & -x;
        }
    }

    public int query(int x) {
        int mi = inf;
        while (x > 0) {
            mi = Math.min(mi, c[x]);
            x -= x & -x;
        }
        return mi == inf ? -1 : mi;
    }
}

class Solution {
    public int[] leftmostBuildingQueries(int[] heights, int[][] queries) {
        int n = heights.length;
        int m = queries.length;
        for (int i = 0; i < m; ++i) {
            if (queries[i][0] > queries[i][1]) {
                queries[i] = new int[] {queries[i][1], queries[i][0]};
            }
        }
        Integer[] idx = new Integer[m];
        for (int i = 0; i < m; ++i) {
            idx[i] = i;
        }

        Arrays.sort(idx, (i, j) -> queries[j][1] - queries[i][1]);
        int[] s = heights.clone();
        Arrays.sort(s);
        int[] ans = new int[m];
        int j = n - 1;
        BinaryIndexedTree tree = new BinaryIndexedTree(n);
        for (int i : idx) {
            int l = queries[i][0], r = queries[i][1];
            while (j > r) {
                int k = n - Arrays.binarySearch(s, heights[j]) + 1;
                tree.update(k, j);
                --j;
            }
            if (l == r || heights[l] < heights[r]) {
                ans[i] = r;
            } else {
                int k = n - Arrays.binarySearch(s, heights[l]);
                ans[i] = tree.query(k);
            }
        }
        return ans;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT2940FindBuildingWhereAliceAndBobCanMeet`，包名 `com.shinnlove.springall.algorithm.leetcode.advanced_22.segment`。题目入口 `leftmostBuildingQueries`。各语言的实现编号见第 11 节。

`python3 run.py --id 2940 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 2940 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

**改错一处会怎样？** 在 Python 解法 1 中，把 `bisect_left(s, heights[l])` 改为 `bisect_right(s, heights[l])`，相等项落在了插入点的另一侧。本地样例 1 的参数为 `[[6,4,8,5,2,7],[[0,1],[0,3],[2,4],[3,4],[2,2]]]`，修改后得到 `[2,-1,-1,5,2]`，参考结果为 `[2,5,-1,5,2]`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 树状数组 | 时间复杂度 O((n + m) log n + m log m)，空间复杂度 O(n + m)。其中 n 和 m 分别为 heights 和 queries 的长度。 |
| Java 2 · Python 2 · C++ 2 | 二分查找、排序、栈 | 时间 O(sort(q) + (q + n)log n)，空间 O(n + q) |
| Java 3 · Python 3 · C++ 3 | 离线+最小堆 | 时间复杂度：O(n + qlog q)，其中 n 为 heights 的长度，q 为 queries 的长度。 空间复杂度：O(n + q)。 |

## 12 · 解法与取舍

先对照 **树状数组** 与 **二分查找、排序、栈**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>树状数组 · 补充实现</summary>

```python
class BinaryIndexedTreeV1:
    __slots__ = ["n", "c"]

    def __init__(self, n: int):
        self.n = n
        self.c = [inf] * (n + 1)

    def update(self, x: int, v: int):
        while x <= self.n:
            self.c[x] = min(self.c[x], v)
            x += x & -x

    def query(self, x: int) -> int:
        mi = inf
        while x:
            mi = min(mi, self.c[x])
            x -= x & -x
        return -1 if mi == inf else mi

class Solution:
    def leftmostBuildingQueries(
        self, heights: list[int], queries: list[list[int]]
    ) -> list[int]:
        n, m = len(heights), len(queries)
        for i in range(m):
            queries[i] = [min(queries[i]), max(queries[i])]
        j = n - 1
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        s = sorted(set(heights))
        ans = [-1] * m
        tree = BinaryIndexedTreeV1(n)
        for i in sorted(range(m), key=lambda i: -queries[i][1]):
            l, r = queries[i]
            while j > r:
                # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
                k = n - bisect_left(s, heights[j]) + 1
                tree.update(k, j)
                j -= 1
            if l == r or heights[l] < heights[r]:
                ans[i] = r
            else:
                k = n - bisect_left(s, heights[l])
                ans[i] = tree.query(k)
        return ans
```

</details>

<details>
<summary>二分查找、排序、栈</summary>

搜索区间每轮缩短到一侧，核对源码中等号归属以及最终返回的是下标还是插入点。更新边界前先消费当前位置的贡献，并保持下一轮的候选区间有效。

</details>

<details>
<summary>离线+最小堆</summary>

下文把 $a_i$ 和 $b_i$ 简称为 $a$ 和 $b$。

不妨设 $a ≤ b$。

首先遍历 $queries$。如果 $a = b$ 或者 $heights[a] <heights[b]$，那么 Alice 可以直接跳到 Bob 的位置，即 $ans[i] = b$。

否则 $heights[a] ≥ heights[b]$，我们可以在位置 $b$ 记录「左边有个 $heights[a]$，它属于第 $i$ 个询问」，把数对 $(heights[a],i)$ 加到列表 $qs[b]$ 中。

然后遍历 $heights$，同时用一个最小堆维护上面说的记录：遍历到 $heights[i]$ 时，把 $qs[i]$ 中的数对全部加入最小堆中。

在加到最小堆之前，我们可以回答堆中所有满足 $heights[a] < heights[i]$ 的询问，由于 $heights[b]≤ heights[a] < heights[i]$，所以该询问的答案是 $i$。

算法涉及到三个位置，假定 $a ≤ b$，按照从左到右的顺序，它们分别是：

1. $a$：回答询问时，用其高度 $heights[a]$ 和当前高度 $heights[i]$ 比大小，如果 $heights[a] < heights[i]$ 则找到答案。
2.

</details>

## 13 · 面试追问

**把条件换成「1944 队列中可以看到的人数」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

题面列出的相似题。对照「队列中可以看到的人数」的单调栈，观察输入条件与返回值的变化。

</details>

## 14 · 英文回答

> I’ll walk through one step of `leftmostBuildingQueries` using the Python version. With `heights=[6,4,8,5,2,7], ans=[2,5,-1,5,2]`, the expression `ans` returns `[2,5,-1,5,2]`.

> I use a Fenwick tree to maintain prefix aggregates. An update touches only the ranges that contain the changed index.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [1944 队列中可以看到的人数](<../../06_栈与队列/02_单调栈与队列/LT_1944_栈与队列_队列中可以看到的人数.md>) | 题面列出的相似题。对照「队列中可以看到的人数」的单调栈，观察输入条件与返回值的变化。 |
| [1642 可以到达的最远建筑](<../../09_堆与TopK/04_堆辅助贪心/LT_1642_堆与TopK_可以到达的最远建筑.md>) | 题面列出的相似题。对照「可以到达的最远建筑」的贪心 + 优先队列（小根堆），观察输入条件与返回值的变化。 |
| [218 天际线问题](<LT_0218_高级查询数据结构_天际线问题.md>) | 同一专题。比较「天际线问题」的Merge 排序与本题的树状数组各自维护什么状态。 |
| [3161 物块放置查询](<LT_3161_高级查询数据结构_物块放置查询.md>) | 同一专题。比较「物块放置查询」的树状数组 + 有序集合与本题的树状数组各自维护什么状态。 |
| [2426 满足不等式的数对数目](<LT_2426_高级查询数据结构_满足不等式的数对数目.md>) | 同一专题。比较「满足不等式的数对数目」的树状数组与本题的树状数组各自维护什么状态。 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/find-building-where-alice-and-bob-can-meet/) · [美国站](https://leetcode.com/problems/find-building-where-alice-and-bob-can-meet/) · [中文官方正文](https://leetcode.cn/problems/find-building-where-alice-and-bob-can-meet/solutions/zhao-dao-alice-he-bob-ke-yi-xiang-yu-de-x5i0t/)

官方正文列出 方法一：线段树、方法二：离线 + 二分单调栈。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2940.Find%20Building%20Where%20Alice%20and%20Bob%20Can%20Meet/README.md) · [C++2 / Java2 / Python2](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2940.%20Find%20Building%20Where%20Alice%20and%20Bob%20Can%20Meet) · [C++3 / Java3 / Python3](https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/372/d/README.md)

公司样本命中 Google、Amazon、Meta。F 频率 6.08，B 覆盖 9.90，C 官方清单 0，T 迁移 9，E 学习成本 2。

</details>

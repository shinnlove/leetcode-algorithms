# LT_2050_图与网格搜索_并行课程_III

[Java（3 解）](<java/LT2050ParallelCoursesIII.java>) · [Python（3 解）](<python/lt2050_parallel_courses_iii.py>) · [C++（3 解）](<cpp/LT2050ParallelCoursesIII.cpp>)

全局 **#0886 / 2000** · **32.18 分** · 困难 · 07_图与网格搜索 / 02_拓扑排序

中国站 2050 · 美国站 2050 · Parallel Courses III · 图、拓扑排序、数组、动态规划、有向无环图

[中国站](https://leetcode.cn/problems/parallel-courses-iii/) · [美国站](https://leetcode.com/problems/parallel-courses-iii/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给你一个整数 n ，表示有 n 节课，课程编号从 1 到 n 。同时给你一个二维整数数组 relations ，其中 relations[j] = [prevCourse j , nextCourse j ] ，表示课程 prevCourse j 必须在课程 nextCourse j 之前 完成（先修课的关系）。同时给你一个下标从 0 开始的整数数组 time ，其中 time[i] 表示完成第 (i+1) 门课程需要花费的 月份 数。

请你根据以下规则算出完成所有课程所需要的 最少 月份数：

如果一门课的所有先修课都已经完成，你可以在 任意 时间开始这门课程。
你可以 同时 上 任意门课程 。

请你返回完成所有课程所需要的 最少 月份数。

注意： 测试数据保证一定可以完成所有课程（也就是先修课的关系构成一个有向无环图）。

1 <= n <= 5 * 10^(4)
0 <= relations.length <= min(n * (n - 1) / 2, 5 * 10^(4))
relations[j].length == 2
1 <= prevCourse j , nextCourse j <= n
prevCourse j != nextCourse j
所有的先修课程对 [prevCourse j , nextCourse j ] 都是 互不相同 的。
time.length == n
1 <= time[i] <= 10^(4)
先修课程图是一个有向无环图。

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `n = 3, relations = [[1,3],[2,3]], time = [3,2,5]` | `8` |
| 2 | `n = 5, relations = [[1,5],[2,5],[3,5],[3,4],[4,5]], time = [1,2,3,4,5]` | `12` |

入度为零的课可立即开始，其完成时间为自身学时。

## 03 · 先想一个直接做法

课程带先修关系与学时，完成时间为最长依赖链上的学时和。 先按定义递归求解，标出算过多次的子问题。

## 04 · 找到瓶颈

$n ≤ 5 × 10^4$，不能枚举路径。

## 05 · 推导算法

<details>
<summary>查看推导 · 拓扑排序 + 动态规划</summary>

课程带先修关系与学时，完成时间为最长依赖链上的学时和。 $n ≤ 5 × 10^4$，不能枚举路径。入度为零的课可立即开始，其完成时间为自身学时。
拓扑序下， $f[j] = max(f[j], f[i]+time[j])$，即所有先修都结束后再学 $j$。答案为所有 $f$ 的最大。
队列处理入度，保证每个点在先修齐全后更新一次。

我们首先根据给定的先修课程关系，构建出一个有向无环图，对该图进行拓扑排序，然后根据拓扑排序的结果，使用动态规划求出完成所有课程所需要的最少时间。

我们定义以下几个数据结构或变量：

- 邻接表 $g$ 存储有向无环图，同时使用一个数组 $indeg$ 存储每个节点的入度；
- 队列 $q$ 存储所有入度为 $0$ 的节点；
- 数组 $f$ 存储每个节点的最早完成时间，初始时 $f[i] = 0$；
- 变量 $ans$ 记录最终的答案，初始时 $ans = 0$；

当 $q$ 非空时，依次取出队首节点 $i$，遍历 $g[i]$ 中的每个节点 $j$，更新 $f[j] = max(f[j], f[i] + time[j])$，同时更新 $ans = max(ans, f[j])$，并将 $j$ 的入度减 $1$，如果此时 $j$ 的入度为 $0$，则将 $j$ 加入队列 $q$ 中；

**对照 Java 的关键语句**

1. 样例 1 中，观察本行执行后 q 的变化（节选）  [0] → [0,1]。
2. ans 是滚动维护的历史最大值。新候选 t 不能改进时保留原值。
3. 写入 f[j] 之前，先确认转移依赖已经计算完成。若改成滚动数组，旧值的读取次序不能颠倒。
4. 去掉一条已经满足的依赖。剩余入度减到零才说明所有前置条件都已完成。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `n = 3, relations = [[1,3],[2,3]], time = [3,2,5]`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `indeg = [0] * n` | `n=3` | `indeg=[0,0,0]` |
| `g[a - 1].append(b - 1)` | `b=3, g={}, a=1` | `g[0]=[2]` |
| `g[a - 1].append(b - 1)` | `b=3, g={0:[2]}, a=2` | `g[1]=[2]` |
| `f = [0] * n` | `n=3` | `f=[0,0,0]` |
| `ans = max(ans, t)` | `ans=0, t=3` | `ans=3` |
| `ans = max(ans, f[j])` | `ans=3, f[2]=8, j=2` | `ans=8` |
| `q.append(j)` | `j=2, q=[]` | `q=[2]` |
| 返回 `ans` | `n=3, relations=[[1,3],[2,3]], time=[3,2,5]` | `8` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

拓扑排序 + 动态规划：课程带先修关系与学时，完成时间为最长依赖链上的学时和。 n \le 5 \times 10^4，不能枚举路径。入度为零的课可立即开始，其完成时间为自身学时。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **拓扑排序 + 动态规划**。

样例 1 中，观察本行执行后 q 的变化（节选）  [0] → [0,1]。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 更新邻接表 g[a]，注意边的方向
2. 更新 indeg[b]，判断该处应增加还是减少
3. 向 q 放入下一个候选，考虑 i
4. 从 ans、t 构造候选并选取所需极值

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public int minimumTime(int n, int[][] relations, int[] time) {
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        int[] indeg = new int[n];
        for (int[] e : relations) {
            int a = e[0] - 1, b = e[1] - 1;
            /* TODO 1 · 更新邻接表 g[a]，注意边的方向 */;
            /* TODO 2 · 更新 indeg[b]，判断该处应增加还是减少 */;
        }
        Deque<Integer> q = new ArrayDeque<>();
        int[] f = new int[n];
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            int v = indeg[i], t = time[i];
            if (v == 0) {
                /* TODO 3 · 向 q 放入下一个候选，考虑 i */;
                f[i] = t;
                ans = /* TODO 4 · 从 ans、t 构造候选并选取所需极值 */;
            }
        }
        while (!q.isEmpty()) {
            int i = q.pollFirst();
            for (int j : g[i]) {
                f[j] = /* TODO 5 · 从 f、j、i、time 构造候选并选取所需极值 */;
                ans = /* TODO 6 · 从 ans、f、j 构造候选并选取所需极值 */;
                if (/* TODO 7 · 处理掉这条边后，哪个节点满足入队条件？ */) {
                    q.offer(j);
                }
            }
        }
        return ans;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 拓扑排序 + 动态规划</summary>

```java
class Solution {
    public int minimumTime(int n, int[][] relations, int[] time) {
        List<Integer>[] g = new List[n];
        Arrays.setAll(g, k -> new ArrayList<>());
        int[] indeg = new int[n];
        for (int[] e : relations) {
            int a = e[0] - 1, b = e[1] - 1;
            g[a].add(b);
            ++indeg[b];
        }
        Deque<Integer> q = new ArrayDeque<>();
        int[] f = new int[n];
        int ans = 0;
        for (int i = 0; i < n; ++i) {
            int v = indeg[i], t = time[i];
            if (v == 0) {
                q.offer(i);
                f[i] = t;
                ans = Math.max(ans, t);
            }
        }
        while (!q.isEmpty()) {
            int i = q.pollFirst();
            for (int j : g[i]) {
                f[j] = Math.max(f[j], f[i] + time[j]);
                ans = Math.max(ans, f[j]);
                if (--indeg[j] == 0) {
                    q.offer(j);
                }
            }
        }
        return ans;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT2050ParallelCoursesIII`，包名 `com.shinnlove.springall.algorithm.leetcode.graph_07.topological`。题目入口 `minimumTime`。各语言的实现编号见第 11 节。

`python3 run.py --id 2050 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 2050 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 拓扑排序 + 动态规划：课程带先修关系与学时，完成时间为最长依赖链上的学时和。 n \le 5 \times 10^4，不能枚举路径。入度为零的课可立即开始，其完成时间为自身学时。

**改错一处会怎样？** 在 Python 解法 1 中，把 `g[a - 1]` 改为 `g[a]`，下标偏移了一位。本地样例 1 的参数为 `[3,[[1,3],[2,3]],[3,2,5]]`，修改后得到 `7`，参考结果为 `8`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 拓扑排序 + 动态规划 | 时间复杂度 O(m + n)，空间复杂度 O(m + n)。其中 m 是数组 relations 的长度。 |
| Java 2 · Python 2 · C++ 2 | 深度优先搜索 | 时间: O(V + E) 空间: O(V + E) |
| Java 3 · Python 3 · C++ 3 | 迭代 DFS | 时间: O(V + E) 空间: O(V + E) |

## 12 · 解法与取舍

先对照 **拓扑排序 + 动态规划** 与 **深度优先搜索**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>拓扑排序 + 动态规划 · 补充实现</summary>

```python
class Solution:
    def minimumTime(self, n: int, relations: list[list[int]], time: list[int]) -> int:
        g = defaultdict(list)
        indeg = [0] * n
        for a, b in relations:
            g[a - 1].append(b - 1)
            indeg[b - 1] += 1
        q = deque()
        f = [0] * n
        ans = 0
        for i, (v, t) in enumerate(zip(indeg, time)):
            if v == 0:
                q.append(i)
                f[i] = t
                ans = max(ans, t)
        while q:
            # 从队首取出待扩展状态；新发现的状态从队尾加入。
            i = q.popleft()
            for j in g[i]:
                f[j] = max(f[j], f[i] + time[j])
                ans = max(ans, f[j])
                indeg[j] -= 1
                if indeg[j] == 0:
                    q.append(j)
        return ans
```

</details>

<details>
<summary>深度优先搜索</summary>

Each course has a duration, and we can take courses in parallel as long as prerequisites are satisfied. The minimum time to finish all courses equals the longest path in the dependency graph, where path length is the sum of course durations along that path.

For each course, we need to find the maximum time required to complete it and all its dependent courses. Using DFS with memoization, we compute the total time starting from each course by taking the maximum of all paths through its dependencies, plus the course's own duration.

</details>

<details>
<summary>迭代 DFS</summary>

The recursive DFS can be converted to an iterative version using an explicit stack. This avoids potential stack overflow for deep recursion and gives more control over the traversal order.

We use a two-phase approach: first push a node onto the stack, then when we pop it again after processing its children, we compute its final value. A "processed" flag distinguishes between these two phases.

</details>

## 13 · 面试追问

**队列清空后还有节点没处理，它们都属于环吗？**

<details>
<summary>展开参考思路</summary>

未处理部分必有环，但从环向外延伸的节点也可能被阻塞。例如 A 与 B 互相依赖，C 只依赖 B，C 也无法开始。

</details>

## 14 · 英文回答

> I’ll walk through one step of `minimumTime` using the Python version. With `n=3, relations=[[1,3],[2,3]], time=[3,2,5]`, the expression `ans` returns `8`.

> I define a state for each smaller problem and start with the base cases. I choose the evaluation order so every dependency is ready before I use it.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [1136 并行课程](<LT_1136_图与网格搜索_并行课程.md>) | 拓扑排序：学期数是有向图中最长的先修链，且同一学期只能修当前入度为 0 的课。按层做拓扑排序：每层同时修完队列中的课，层数即学期数。若结束后仍有课未修，则存在环，返回 -1 |
| [630 课程表 III](<../../09_堆与TopK/04_堆辅助贪心/LT_0630_堆与TopK_课程表_III.md>) | 贪心 + 优先队列（大根堆）：每门课有时长与截止日期，求最多能上几门。按组合搜索在课程数 n\le 10^4 时不可行。   按截止时间排序后尽量都上；若当前总时长超过截止，就丢掉已选中时长最大的一门（大根堆），为后面更紧的课腾出时间。堆中剩余即最优门数 |
| [1834 单线程 CPU](<../../09_堆与TopK/02_多路归并与调度/LT_1834_堆与TopK_单线程_CPU.md>) | 按到达时间排序，再按耗时和编号选任务 |
| [2192 有向无环图中一个节点的所有祖先](<LT_2192_图与网格搜索_有向无环图中一个节点的所有祖先.md>) | BFS：DAG 中求每个点的全部祖先，并按编号升序。若对每个点反向 DFS，重复走入边较多时偏慢，且还要去重排序。 n\le 1000，从每个点正向遍历子孙，把该点写入子孙的祖先列表， naturally 按起点编号有序 |
| [2115 从给定原材料中找到所有可以做出的菜](<LT_2115_图与网格搜索_从给定原材料中找到所有可以做出的菜.md>) | 从原材料启动拓扑释放：每种配料指向依赖它的菜，记录每道菜尚缺的配料数。把现有原材料入队，逐个释放依赖；缺料数变零的菜也成为可用原材料。依赖环不能凭空获得 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/parallel-courses-iii/) · [美国站](https://leetcode.com/problems/parallel-courses-iii/) · [中文官方正文](https://leetcode.cn/problems/parallel-courses-iii/solutions/bing-xing-ke-cheng-iii-by-leetcode-solut-aw43/)

官方正文列出 方法一：记忆化搜索。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2050.Parallel%20Courses%20III/README.md) · [C++2 / C++3 / Java2 / Java3 / Python2 / Python3](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/parallel-courses-iii.md)

公司样本命中 Google、Amazon、TikTok。F 频率 12.03，B 覆盖 9.15，C 官方清单 0.0，T 迁移 9.0，E 学习成本 2.0。

</details>

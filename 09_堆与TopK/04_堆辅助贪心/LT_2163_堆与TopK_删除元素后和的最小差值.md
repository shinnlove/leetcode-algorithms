# LT_2163_堆与TopK_删除元素后和的最小差值

[Java（3 解）](<java/LT2163MinimumDifferenceInSumsAfterRemovalOfElements.java>) · [Python（2 解）](<python/lt2163_minimum_difference_in_sums_after_removal_of_elements.py>) · [C++（1 解）](<cpp/LT2163MinimumDifferenceInSumsAfterRemovalOfElements.cpp>)

全局 **#0706 / 2000** · **35.59 分** · 困难 · 09_堆与TopK / 04_堆辅助贪心

中国站 2163 · 美国站 2163 · Minimum Difference in Sums After Removal of Elements · 数组、动态规划、堆（优先队列）

[中国站](https://leetcode.cn/problems/minimum-difference-in-sums-after-removal-of-elements/) · [美国站](https://leetcode.com/problems/minimum-difference-in-sums-after-removal-of-elements/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给你一个下标从 0 开始的整数数组 nums ，它包含 3 * n 个元素。

你可以从 nums 中删除 恰好 n 个元素，剩下的 2 * n 个元素将会被分成两个 相同大小 的部分。

前面 n 个元素属于第一部分，它们的和记为 sum first 。
后面 n 个元素属于第二部分，它们的和记为 sum second 。

两部分和的 差值 记为 sum first - sum second 。

比方说， sum first = 3 且 sum second = 2 ，它们的差值为 1 。
再比方， sum first = 2 且 sum second = 3 ，它们的差值为 -1 。

请你返回删除 n 个元素之后，剩下两部分和的 差值的最小值 是多少。

nums.length == 3 * n
1 <= n <= 10^(5)
1 <= nums[i] <= 10^(5)

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `nums = [3,1,2]` | `-1` |
| 2 | `nums = [7,9,5,8,1,3]` | `1` |

留意样例 1。第 10 节会用同一组输入，验证一处容易写错的细节。

## 03 · 先想一个直接做法

删去 $n$ 个元素后，前 $n$ 个之和与后 $n$ 个之和的差要最小。

## 04 · 找到瓶颈

等价于选一个分割点，左边保留最小的 $n$ 个，右边保留最大的 $n$ 个。

## 05 · 推导算法

<details>
<summary>查看推导 · 优先队列（大小根堆）+ 前后缀和 + 枚举分割点</summary>

删去 $n$ 个元素后，前 $n$ 个之和与后 $n$ 个之和的差要最小。等价于选一个分割点，左边保留最小的 $n$ 个，右边保留最大的 $n$ 个。枚举保留集合为组合数，不可行。
用大根堆维护前缀中最小 $n$ 元的和 $pre[i]$，用小根堆维护后缀中最大 $n$ 元的和 $suf[i]$。分割点 $i\in[n,2n]$ 处差为 $pre[i]-suf[i+1]$。
两边各扫一遍堆，再枚举分割点取最小差。

题目实际上等价于在 $nums$ 中找到一个分割点，将数组分成左右两部分，在前一部分中选取最小的 $n$ 个元素，在后一部分中选取最大的 $n$ 个元素，使得两部分和的差值最小。

我们可以用一个大根堆维护前缀中最小的 $n$ 个元素，用一个小根堆维护后缀中最大的 $n$ 个元素。我们定义 $pre[i]$ 表示在数组 $nums$ 的前 $i$ 个元素中选择最小的 $n$ 个元素的和，定义 $suf[i]$ 表示从数组第 $i$ 个元素到最后一个元素中选择最大的 $n$ 个元素的和。在维护大小根堆的过程中，更新 $pre[i]$ 和 $suf[i]$ 的值。

最后，我们在 $i \in [n, 2n]$ 的范围内枚举分割点，计算 $pre[i] - suf[i + 1]$ 的值，取最小值即可。

**对照 Java 的关键语句**

1. 本轮对 s 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
2. 样例 1 中，观察本行执行后 s 的变化（节选）  2 → 3。
3. ans 是滚动维护的历史最小值。新候选 pre[i] - suf[i + 1] 不能改进时保留原值。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `nums = [3,1,2]`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `pre = [0] * (m + 1)` | `m=3` | `pre=[0,0,0,0]` |
| `s += x` | `s=0, x=3` | `s=3` |
| `pre[i] = s` | `i=1, s=3` | `pre[1]=3` |
| `s -= -heappop(q1)` | `s=4, q1=[-3,-1]` | `s=1` |
| `x = nums[i - 1]` | `nums[2]=2, i=3` | `x=2` |
| `suf[i] = s` | `i=3, s=2` | `suf[3]=2` |
| `s -= heappop(q2)` | `s=3, q2=[1,2]` | `s=2` |
| 返回 `min((pre[i] - suf[i + 1] for i in range(n, n * 2 + 1)))` | `nums=[3,1,2], pre[2]=1, i=2` | `-1` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

假设前后两组的分界已经划好。为了让前组和减后组和尽量小，两边各想保留怎样的 n 个数？

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **优先队列（大小根堆）+ 前后缀和 + 枚举分割点**。

本轮对 s 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 设计优先队列的比较器，明确谁先出队
2. 用 nums、i 选取正确的下标并计算本轮的值
3. 向 pq 放入下一个候选，考虑 x
4. 从 pq 获取候选，判断是否同时移除

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public long minimumDifference(int[] nums) {
        int m = nums.length;
        int n = m / 3;
        long s = 0;
        long[] pre = new long[m + 1];
        PriorityQueue<Integer> pq = /* TODO 1 · 设计优先队列的比较器，明确谁先出队 */;
        for (int i = 1; i <= n * 2; ++i) {
            int x = /* TODO 2 · 用 nums、i 选取正确的下标并计算本轮的值 */;
            s += x;
            /* TODO 3 · 向 pq 放入下一个候选，考虑 x */;
            if (pq.size() > n) {
                s -= /* TODO 4 · 从 pq 获取候选，判断是否同时移除 */;
            }
            pre[i] = /* TODO 5 · 确定此处要保留的值，留意后续读写顺序 */;
        }
        s = 0;
        long[] suf = new long[m + 1];
        pq = new PriorityQueue<>();
        for (int i = m; i > n; --i) {
            int x = nums[i - 1];
            s += x;
            pq.offer(x);
            if (/* TODO 6 · pq、n 何时满足数量限制或触发边界处理？ */) {
                s -= pq.poll();
            }
            suf[i] = s;
        }
        long ans = 1L << 60;
        for (int i = n; i <= n * 2; ++i) {
            ans = /* TODO 7 · 从 ans、pre、i、suf 构造候选并选取所需极值 */;
        }
        return ans;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 优先队列（大小根堆）+ 前后缀和 + 枚举分割点</summary>

```java
class Solution {
    public long minimumDifference(int[] nums) {
        int m = nums.length;
        int n = m / 3;
        long s = 0;
        long[] pre = new long[m + 1];
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> b - a);
        for (int i = 1; i <= n * 2; ++i) {
            int x = nums[i - 1];
            s += x;
            pq.offer(x);
            if (pq.size() > n) {
                s -= pq.poll();
            }
            pre[i] = s;
        }
        s = 0;
        long[] suf = new long[m + 1];
        pq = new PriorityQueue<>();
        for (int i = m; i > n; --i) {
            int x = nums[i - 1];
            s += x;
            pq.offer(x);
            if (pq.size() > n) {
                s -= pq.poll();
            }
            suf[i] = s;
        }
        long ans = 1L << 60;
        for (int i = n; i <= n * 2; ++i) {
            ans = Math.min(ans, pre[i] - suf[i + 1]);
        }
        return ans;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT2163MinimumDifferenceInSumsAfterRemovalOfElements`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.greedy`。题目入口 `minimumDifference`。各语言的实现编号见第 11 节。

`python3 run.py --id 2163 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 2163 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 优先队列（大小根堆）+ 前后缀和 + 枚举分割点：删去 n 个元素后，前 n 个之和与后 n 个之和的差要最小。等价于选一个分割点，左边保留最小的 n 个，右边保留最大的 n 个。枚举保留集合为组合数，不可行。

**改错一处会怎样？** 在 Python 解法 1 中，把 `len(q1) > n` 改为 `len(q1) >= n`，两边相等时这个条件会从假变真。本地样例 1 的参数为 `[[3,1,2]]`，修改后得到 `-2`，参考结果为 `-1`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 优先队列（大小根堆）+ 前后缀和 + 枚举分割点 | 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。 |
| Java 2 | 堆 | 时间 O(nlog n)，空间 O(n) |
| Java 3 | 优先队列、队列 | 按操作计，时间 O(L+H log(M+1))。L 计其余扫描、键比较、复制与元素移动，H 为堆或有序索引操作数，M 为最大活跃规模；分块容器的块移动单计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。 |
| Python 2 | 堆, 前缀和 | 时间 O(nlogn)，空间 O(n) |

## 12 · 解法与取舍

先对照 **优先队列（大小根堆）+ 前后缀和 + 枚举分割点** 与 **堆**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>优先队列（大小根堆）+ 前后缀和 + 枚举分割点 · 补充实现</summary>

```python
class Solution:
    def minimumDifference(self, nums: list[int]) -> int:
        m = len(nums)
        n = m // 3

        s = 0
        pre = [0] * (m + 1)
        q1 = []
        for i, x in enumerate(nums[: n * 2], 1):
            s += x
            heappush(q1, -x)
            if len(q1) > n:
                # 取出当前优先级最高的候选，后续更新可能产生新的候选。
                s -= -heappop(q1)
            pre[i] = s

        s = 0
        suf = [0] * (m + 1)
        q2 = []
        for i in range(m, n, -1):
            x = nums[i - 1]
            s += x
            heappush(q2, x)
            if len(q2) > n:
                s -= heappop(q2)
            suf[i] = s

        return min(pre[i] - suf[i + 1] for i in range(n, n * 2 + 1))
```

</details>

<details>
<summary>堆</summary>

代码使用双端队列。与首解相比，省去位集合。 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。

</details>

<details>
<summary>优先队列、队列</summary>

与首解相比，省去位集合。 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。

</details>

<details>
<summary>堆, 前缀和</summary>

候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。

</details>

## 13 · 面试追问

**用堆快速找到局部最优，能证明最终全局最优吗？**

<details>
<summary>展开参考思路</summary>

堆只实现取候选的规则。还要说明局部选择可以替代某个最优解的选择，并保持剩余部分可行。

</details>

## 14 · 英文回答

> I’ll walk through one step of `minimumDifference` using the Python version. With `nums=[3,1,2], pre[2]=1, i=2`, the expression `min((pre[i] - suf[i + 1] for i in range(n, n * 2 + 1)))` returns `-1`.

> I define the candidate set first and verify each candidate against the constraints. I check that each valid choice is counted the required number of times.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [2099 找到和最大的长度为 K 的子序列](<../01_TopK与选择/LT_2099_堆与TopK_找到和最大的长度为_K_的子序列.md>) | 排序：要和最大且保持相对顺序。等价于选出值最大的 k 个下标，再按原下标排序。 n \le 1000，对下标按值排序即可。   取排序后的最后 k 个下标，再按位置升序读出元素 |
| [238 除了自身以外数组的乘积](<../../13_前后缀与差分/01_前后缀乘积/LT_0238_前后缀与差分_除了自身以外数组的乘积.md>) | 前缀乘积与后缀乘积相乘，避免除法且自然处理零 |
| [2551 将珠子放入背包中](<../01_TopK与选择/LT_2551_堆与TopK_将珠子放入背包中.md>) | 问题转化 + 排序：把大理石按顺序分成 k 段，一段代价是两端重量之和，求最大总分与最小总分之差。首尾两颗始终计入，中间每切一刀在相邻对 w_i+w_{i+1} 上加一次。   因此切点互不影响 |
| [3362 零数组变换 III](<LT_3362_堆与TopK_零数组变换_III.md>) | 贪心 + 差分数组 + 优先队列：与前两题不同，询问可任选子集，目标是尽量少用（即多剩）。每位 i 需要至少 nums[i] 次覆盖，否则无解。   按左端排序后扫描 i：把已开始的区间右端丢进最大堆。仅当当前覆盖不足时，才取出仍覆盖 i 的最晚结束区间 |
| [2462 雇佣 K 位工人的总代价](<../02_多路归并与调度/LT_2462_堆与TopK_雇佣_K_位工人的总代价.md>) | 优先队列（小根堆）：每次从两端各 candidates 人中选最便宜者，共 k 次， n \le 10^5。若两端覆盖整段，直接取全局最小的 k 个。   否则用堆同时放入左右候选（带下标以免跨界）。弹出一人后，从该侧尚未入堆的下一人补入。左右指针相遇则不再补充 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/minimum-difference-in-sums-after-removal-of-elements/) · [美国站](https://leetcode.com/problems/minimum-difference-in-sums-after-removal-of-elements/) · [中文官方正文](https://leetcode.cn/problems/minimum-difference-in-sums-after-removal-of-elements/solutions/shan-chu-yuan-su-hou-he-de-zui-xiao-chai-ah0j/)

官方正文列出 方法一：优先队列。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2163.Minimum%20Difference%20in%20Sums%20After%20Removal%20of%20Elements/README.md) · [Java2](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2163.%20Minimum%20Difference%20in%20Sums%20After%20Removal%20of%20Elements) · [Java3](https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g2101_2200/s2163_minimum_difference_in_sums_after_removal_of_elements/Solution.java) · [Python2](https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-difference-in-sums-after-removal-of-elements.cpp)

公司样本命中 Google、Amazon、Meta。F 频率 11.69，B 覆盖 9.90，C 官方清单 0.0，T 迁移 12.0，E 学习成本 2.0。

</details>

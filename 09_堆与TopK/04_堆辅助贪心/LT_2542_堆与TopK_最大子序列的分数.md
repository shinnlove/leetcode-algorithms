# LT_2542_堆与TopK_最大子序列的分数

[Java（3 解）](<java/LT2542MaximumSubsequenceScore.java>) · [Python（3 解）](<python/lt2542_maximum_subsequence_score.py>) · [C++（3 解）](<cpp/LT2542MaximumSubsequenceScore.cpp>)

全局 **#0479 / 2000** · **42.12 分** · 中等 · 09_堆与TopK / 04_堆辅助贪心

中国站 2542 · 美国站 2542 · Maximum Subsequence Score · 贪心、数组、排序、堆（优先队列）

[中国站](https://leetcode.cn/problems/maximum-subsequence-score/) · [美国站](https://leetcode.com/problems/maximum-subsequence-score/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给你两个下标从 0 开始的整数数组 nums1 和 nums2 ，两者长度都是 n ，再给你一个正整数 k 。你必须从 nums1 中选一个长度为 k 的 子序列 对应的下标。

对于选择的下标 i 0 ， i 1 ，...， i k - 1 ，你的 分数 定义如下：

nums1 中下标对应元素求和，乘以 nums2 中下标对应元素的 最小值 。
用公式表示： (nums1[i 0 ] + nums1[i 1 ] +...+ nums1[i k - 1 ]) * min(nums2[i 0 ] , nums2[i 1 ], ... ,nums2[i k - 1 ]) 。

请你返回 最大 可能的分数。

一个数组的 子序列 下标是集合 {0, 1, ..., n-1} 中删除若干元素得到的剩余集合，也可以不删除任何元素。

n == nums1.length == nums2.length
1 <= n <= 10^(5)
0 <= nums1[i], nums2[j] <= 10^(5)
1 <= k <= n

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `nums1 = [1,3,3,2], nums2 = [2,1,3,4], k = 3` | `12` |
| 2 | `nums1 = [4,2,3,1,1], nums2 = [7,5,10,9,6], k = 1` | `30` |

若最小值被定为某个 $a$，则只能在 $nums2≥ a$ 的位置中选 $k$ 个 $nums1$。

## 03 · 先想一个直接做法

从下标中选 $k$ 个，得分是 $nums1$ 所选之和乘以 $nums2$ 所选的最小值。

## 04 · 找到瓶颈

枚举全部 $k$ 元子集不可行。

## 05 · 推导算法

<details>
<summary>查看推导 · 排序 + 优先队列（小根堆）</summary>

从下标中选 $k$ 个，得分是 $nums1$ 所选之和乘以 $nums2$ 所选的最小值。枚举全部 $k$ 元子集不可行。
若最小值被定为某个 $a$，则只能在 $nums2≥ a$ 的位置中选 $k$ 个 $nums1$。按 $nums2$ 降序扫描时，最小值恰好是当前的 $a$，前面的候选都合法。小根堆保留最大的 $k$ 个 $nums1$，堆满时用和乘 $a$ 更新答案并弹出最小者，为后续腾出位置。

将 $nums2$ 与 $nums1$ 按照 $nums2$ 降序排序，然后从前往后遍历，维护一个小根堆，堆中存储 $nums1$ 中的元素，堆中元素个数不超过 $k$ 个，同时维护一个变量 $s$，表示堆中元素的和，遍历过程中不断更新答案。

**对照 Java 的关键语句**

1. 本轮对 s 的贡献是 nums[i][0]。手推时保留累加前后的两个值，检查是否多算了一次。
2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `nums1 = [1,3,3,2], nums2 = [2,1,3,4], k = 3`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `nums = sorted(zip(nums2, nums1), reverse=True)` | `nums2=[2,1,3,4], nums1=[1,3,3,2]` | `nums=[(4,2),(3,3),(2,1),(1,3)]` |
| `s += b` | `s=0, b=2` | `s=2` |
| `heappush(q, b)` | `q=[], b=2` | `q=[2]` |
| `heappush(q, b)` | `q=[2], b=3` | `q=[2,3]` |
| 判断 `len(q) == k` | `q=[1,3,2], k=3, nums1=[1,3,3,2]` | `True` |
| `ans = max(ans, s * a)` | `ans=0, s=6, a=2` | `ans=12` |
| `s -= heappop(q)` | `s=6, q=[1,3,2]` | `s=5` |
| 返回 `ans` | `nums1=[1,3,3,2], nums2=[2,1,3,4], k=3` | `12` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

固定当前最小第二分量，再维护第一分量的最大 K 个和。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **排序 + 优先队列（小根堆）**。

本轮对 s 的贡献是 nums[i][0]。手推时保留累加前后的两个值，检查是否多算了一次。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 用 nums1、i、nums2 选取正确的下标并计算本轮的值
2. 为 nums 选择排序键和方向，考虑相等情况
3. 从 ans、s、nums、i 构造候选并选取所需极值
4. 从 q 获取候选，判断是否同时移除

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public long maxScore(int[] nums1, int[] nums2, int k) {
        int n = nums1.length;
        int[][] nums = new int[n][2];
        for (int i = 0; i < n; ++i) {
            nums[i] = /* TODO 1 · 用 nums1、i、nums2 选取正确的下标并计算本轮的值 */;
        }

        /* TODO 2 · 为 nums 选择排序键和方向，考虑相等情况 */;
        long ans = 0, s = 0;
        PriorityQueue<Integer> q = new PriorityQueue<>();
        for (int i = 0; i < n; ++i) {
            s += nums[i][0];
            q.offer(nums[i][0]);
            if (q.size() == k) {
                ans = /* TODO 3 · 从 ans、s、nums、i 构造候选并选取所需极值 */;

                s -= /* TODO 4 · 从 q 获取候选，判断是否同时移除 */;
            }
        }
        return ans;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 排序 + 优先队列（小根堆）</summary>

```java
class Solution {
    public long maxScore(int[] nums1, int[] nums2, int k) {
        int n = nums1.length;
        int[][] nums = new int[n][2];
        for (int i = 0; i < n; ++i) {
            nums[i] = new int[] {nums1[i], nums2[i]};
        }

        Arrays.sort(nums, (a, b) -> b[1] - a[1]);
        long ans = 0, s = 0;
        PriorityQueue<Integer> q = new PriorityQueue<>();
        for (int i = 0; i < n; ++i) {
            s += nums[i][0];
            q.offer(nums[i][0]);
            if (q.size() == k) {
                ans = Math.max(ans, s * nums[i][1]);

                s -= q.poll();
            }
        }
        return ans;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT2542MaximumSubsequenceScore`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.greedy`。题目入口 `maxScore`。各语言的实现编号见第 11 节。

`python3 run.py --id 2542 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 2542 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 固定当前最小第二分量，再维护第一分量的最大 K 个和。
- 确认排序对象是否直接引用输入；若已克隆，则不会改变调用方的原数组。

**改错一处会怎样？** 在 Python 解法 1 中，把 `max(ans, s * a)` 改为 `min(ans, s * a)`，这里需要保留较大的候选值。本地样例 1 的参数为 `[[1,3,3,2],[2,1,3,4],3]`，修改后得到 `0`，参考结果为 `12`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 排序 + 优先队列（小根堆） | 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 nums1 的长度。 |
| Java 2 · Python 2 · C++ 2 | 枚举所有候选 (递归) | 时间: O(2 ^ n) 空间: O(n) for recursion stack. |
| Java 3 · Python 3 · C++ 3 | Min-堆 - II | 时间: O(n log n) 空间: O(n) |

## 12 · 解法与取舍

先对照 **排序 + 优先队列（小根堆）** 与 **枚举所有候选 (递归)**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>排序 + 优先队列（小根堆） · 补充实现</summary>

```python
class Solution:
    def maxScore(self, nums1: list[int], nums2: list[int], k: int) -> int:
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        nums = sorted(zip(nums2, nums1), reverse=True)
        q = []
        ans = s = 0
        for a, b in nums:
            s += b
            heappush(q, b)
            if len(q) == k:
                ans = max(ans, s * a)
                # 取出当前优先级最高的候选，后续更新可能产生新的候选。
                s -= heappop(q)
        return ans
```

</details>

<details>
<summary>枚举所有候选 (递归)</summary>

We need to select exactly `k` indices. The score is the sum of selected elements from `nums1` multiplied by the minimum of selected elements from `nums2`. Since we must choose exactly `k` elements, we can use recursion to try all combinations: for each index, either include it or skip it. When we include an element, we update the running sum and track the minimum from `nums2`.

</details>

<details>
<summary>Min-堆 - II</summary>

This is a space-optimized version that packs both values into a single 64-bit integer. Since the problem constraints allow values up to `10^5`, we can use bit shifting to combine `nums2` (upper bits) and `nums1` (lower bits). Sorting these combined values gives us the same ordering as sorting by `nums2`, and we can extract both values using bitwise operations.

</details>

## 13 · 面试追问

**把条件换成「1642 可以到达的最远建筑」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

梯子留给最大的高度差，用堆重新分配

</details>

## 14 · 英文回答

> I’ll walk through one step of `maxScore` using the Python version. With `q=[1,3,2], k=3, nums1=[1,3,3,2]`, the condition `len(q) == k` evaluates to `True`.

> I choose a sort key that puts related elements together. I check the tie rule and whether the original positions matter.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [1642 可以到达的最远建筑](<LT_1642_堆与TopK_可以到达的最远建筑.md>) | 梯子留给最大的高度差，用堆重新分配 |
| [767 重构字符串](<LT_0767_堆与TopK_重构字符串.md>) | 当前最高频字符不能与上一个相同，用堆或隔位填充 |
| [2163 删除元素后和的最小差值](<LT_2163_堆与TopK_删除元素后和的最小差值.md>) | 优先队列（大小根堆）+ 前后缀和 + 枚举分割点：删去 n 个元素后，前 n 个之和与后 n 个之和的差要最小。等价于选一个分割点，左边保留最小的 n 个，右边保留最大的 n 个。枚举保留集合为组合数，不可行 |
| [502 IPO](<LT_0502_堆与TopK_IPO.md>) | 按资本解锁项目，再贪心选最大利润 |
| [3362 零数组变换 III](<LT_3362_堆与TopK_零数组变换_III.md>) | 贪心 + 差分数组 + 优先队列：与前两题不同，询问可任选子集，目标是尽量少用（即多剩）。每位 i 需要至少 nums[i] 次覆盖，否则无解。   按左端排序后扫描 i：把已开始的区间右端丢进最大堆。仅当当前覆盖不足时，才取出仍覆盖 i 的最晚结束区间 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/maximum-subsequence-score/) · [美国站](https://leetcode.com/problems/maximum-subsequence-score/) · [官方正文未核实](https://leetcode.com/problems/maximum-subsequence-score/editorial/)

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2542.Maximum%20Subsequence%20Score/README.md) · [C++2 / C++3 / Java2 / Java3 / Python2 / Python3](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-subsequence-score.md)

公司样本命中 Google、Amazon。F 频率 5.52，B 覆盖 6.60，C 官方清单 14.0，T 迁移 12.0，E 学习成本 4.0。

</details>

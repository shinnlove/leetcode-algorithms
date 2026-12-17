# LT_2233_堆与TopK_K_次增加后的最大乘积

[Java（2 解）](<java/LT2233MaximumProductAfterKIncrements.java>) · [Python（2 解）](<python/lt2233_maximum_product_after_k_increments.py>) · [C++（3 解）](<cpp/LT2233MaximumProductAfterKIncrements.cpp>)

全局 **#1504 / 2000** · **22.34 分** · 中等 · 09_堆与TopK / 01_TopK与选择

中国站 2233 · 美国站 2233 · Maximum Product After K Increments · 贪心、数组、堆（优先队列）

[中国站](https://leetcode.cn/problems/maximum-product-after-k-increments/) · [美国站](https://leetcode.com/problems/maximum-product-after-k-increments/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给你一个非负整数数组 nums 和一个整数 k 。每次操作，你可以选择 nums 中 任一 元素并将它 增加 1 。

请你返回 至多 k 次操作后，能得到的 nums 的 最大乘积 。由于答案可能很大，请你将答案对 10^(9) + 7 取余后返回。

1 <= nums.length, k <= 10^(5)
0 <= nums[i] <= 10^(6)

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `nums = [0,4], k = 5` | `20` |
| 2 | `nums = [6,3,3,2], k = 2` | `216` |

对乘积而言，把增量给当前最小的数收益最大：在正数上， $\frac{x+1}{x}$ 随 $x$ 递减。

## 03 · 先想一个直接做法

每次把某个元素加一，做 $k$ 次后乘积最大。

## 04 · 找到瓶颈

$n,k ≤ 10^5$，不能搜索加在哪些位置。

## 05 · 推导算法

<details>
<summary>查看推导 · 贪心 + 优先队列（小根堆）</summary>

每次把某个元素加一，做 $k$ 次后乘积最大。 $n,k ≤ 10^5$，不能搜索加在哪些位置。对乘积而言，把增量给当前最小的数收益最大：在正数上， $\frac{x+1}{x}$ 随 $x$ 递减。 用小根堆维护数组，每次取出堆顶加一后放回，重复 $k$ 次，最后把堆中所有数乘起来取模。 $0$ 会被优先加一，从而避免整段乘积为 $0$。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。先遮住最右列，按执行顺序推算每一步的结果。

样例数据为 `nums = [0,4], k = 5`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `heapify(nums)` | `nums=[0,4]` | `nums=[0,4]` |
| `heapreplace(nums, nums[0] + 1)` | `nums=[0,4], nums[0]=0` | `nums=[1,4]` |
| `heapreplace(nums, nums[0] + 1)` | `nums=[1,4], nums[0]=1` | `nums=[2,4]` |
| `heapreplace(nums, nums[0] + 1)` | `nums=[2,4], nums[0]=2` | `nums=[3,4]` |
| `heapreplace(nums, nums[0] + 1)` | `nums=[3,4], nums[0]=3` | `nums=[4,4]` |
| `heapreplace(nums, nums[0] + 1)` | `nums=[4,4], nums[0]=4` | `nums=[4,5]` |
| `mod = 10 ** 9 + 7` | — | `mod=1000000007` |
| 返回 `reduce(lambda x, y: x * y % mod, nums)` | `nums=[4,5], k=5, mod=1000000007` | `20` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

用小根堆维护数组，每次取出堆顶加一后放回，重复 $k$ 次，最后把堆中所有数乘起来取模。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **贪心 + 优先队列（小根堆）**。

$0$ 会被优先加一，从而避免整段乘积为 $0$。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 向 pq 放入下一个候选，考虑 x
2. 用 ans、x、mod 计算余数，注意取模时机
3. 用 ans 计算本题要求的返回值

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public int maximumProduct(int[] nums, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int x : nums) {
            /* TODO 1 · 向 pq 放入下一个候选，考虑 x */;
        }
        while (k-- > 0) {
            pq.offer(pq.poll() + 1);
        }
        final int mod = (int) 1e9 + 7;
        long ans = 1;
        for (int x : pq) {
            ans = /* TODO 2 · 用 ans、x、mod 计算余数，注意取模时机 */;
        }
        return /* TODO 3 · 用 ans 计算本题要求的返回值 */;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 贪心 + 优先队列（小根堆）</summary>

```java
class Solution {
    public int maximumProduct(int[] nums, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int x : nums) {
            pq.offer(x);
        }
        while (k-- > 0) {
            pq.offer(pq.poll() + 1);
        }
        final int mod = (int) 1e9 + 7;
        long ans = 1;
        for (int x : pq) {
            ans = (ans * x) % mod;
        }
        return (int) ans;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT2233MaximumProductAfterKIncrements`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.topk`。题目入口 `maximumProduct`。各语言的实现编号见第 11 节。

`python3 run.py --id 2233 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 2233 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

**改错一处会怎样？** 在 Python 解法 1 中，把 `heapreplace(nums, nums[0] + 1)` 改为 `heapreplace(nums, nums[0])`，漏掉了一次偏移。本地样例 1 的参数为 `[[0,4],5]`，修改后得到 `0`，参考结果为 `20`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 贪心 + 优先队列（小根堆） | 时间复杂度 O(k log n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。 |
| Java 2 | 堆 | 时间 O(klog n + nlog n)，空间 O(n) |
| Python 2 · C++ 2 | 数学, 排序 | 时间 O(nlogn)，空间 O(1) |
| C++ 3 | 频数表 | 时间 O(n + k)，空间 O(n) |

## 12 · 解法与取舍

先对照 **贪心 + 优先队列（小根堆）** 与 **堆**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>贪心 + 优先队列（小根堆） · 补充实现</summary>

```python
class Solution:
    def maximumProduct(self, nums: list[int], k: int) -> int:
        heapify(nums)
        for _ in range(k):
            heapreplace(nums, nums[0] + 1)
        mod = 10**9 + 7
        return reduce(lambda x, y: x * y % mod, nums)
```

</details>

<details>
<summary>堆</summary>

代码使用双端队列。 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。

</details>

<details>
<summary>数学, 排序</summary>

先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。

</details>

<details>
<summary>频数表</summary>

表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。

</details>

## 13 · 面试追问

**把条件换成「209 长度最小的子数组」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

题面列出的相似题。对照「长度最小的子数组」的前缀和 + 二分查找，观察输入条件与返回值的变化。

</details>

## 14 · 英文回答

> I’ll walk through one step of `maximumProduct` using the Python version. With `nums=[4,5], k=5, mod=1000000007`, the expression `reduce(lambda x, y: x * y % mod, nums)` returns `20`.

> I would justify each local choice by showing that an optimal solution can make the same choice without losing anything.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [209 长度最小的子数组](<../../03_滑动窗口/01_变长窗口/LT_0209_滑动窗口_长度最小的子数组.md>) | 题面列出的相似题。对照「长度最小的子数组」的前缀和 + 二分查找，观察输入条件与返回值的变化。 |
| [945 使数组唯一的最小增量](<../../15_贪心/01_局部选择与证明/LT_0945_贪心_使数组唯一的最小增量.md>) | 题面列出的相似题。对照「使数组唯一的最小增量」的排序 + 贪心，观察输入条件与返回值的变化。 |
| [1827 最少操作使数组递增](<../../15_贪心/01_局部选择与证明/LT_1827_贪心_最少操作使数组递增.md>) | 题面列出的相似题。对照「最少操作使数组递增」的一次遍历，观察输入条件与返回值的变化。 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/maximum-product-after-k-increments/) · [美国站](https://leetcode.com/problems/maximum-product-after-k-increments/) · [中文官方正文](https://leetcode.cn/problems/maximum-product-after-k-increments/solutions/k-ci-zeng-jia-hou-de-zui-da-cheng-ji-by-0jnmm/)

官方正文列出 方法一：最小堆（优先队列）、方法二：数学、遍历数组，优化模拟更新的过程。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2233.Maximum%20Product%20After%20K%20Increments/README.md) · [Java2](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2233.%20Maximum%20Product%20After%20K%20Increments) · [C++2 / C++3 / Python2](https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-product-after-k-increments.cpp)

公司样本命中 Google、Meta。F 频率 2.74，B 覆盖 6.60，C 官方清单 0，T 迁移 9，E 学习成本 4。

</details>

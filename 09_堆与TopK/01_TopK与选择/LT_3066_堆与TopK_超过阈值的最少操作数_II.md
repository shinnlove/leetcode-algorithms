# LT_3066_堆与TopK_超过阈值的最少操作数_II

[Java（2 解）](<java/LT3066MinimumOperationsToExceedThresholdValueIi.java>) · [Python（1 解）](<python/lt3066_minimum_operations_to_exceed_threshold_value_ii.py>) · [C++（1 解）](<cpp/LT3066MinimumOperationsToExceedThresholdValueIi.cpp>)

全局 **#1253 / 2000** · **25.54 分** · 中等 · 09_堆与TopK / 01_TopK与选择

中国站 3066 · 美国站 3066 · Minimum Operations to Exceed Threshold Value II · 数组、模拟、堆（优先队列）

[中国站](https://leetcode.cn/problems/minimum-operations-to-exceed-threshold-value-ii/) · [美国站](https://leetcode.com/problems/minimum-operations-to-exceed-threshold-value-ii/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给你一个下标从 0 开始的整数数组 nums 和一个整数 k 。

你可以对 nums 执行一些操作，在一次操作中，你可以：

选择 nums 中 最小 的两个整数 x 和 y 。
将 x 和 y 从 nums 中删除。
将 min(x, y) * 2 + max(x, y) 添加到数组中的任意位置。

注意， 只有当 nums 至少 包含两个元素时，你才可以执行以上操作。

你需要使数组中的所有元素都 大于或等于 k ，请你返回需要的 最少 操作次数。

2 <= nums.length <= 2 * 10^(5)
1 <= nums[i] <= 10^(9)
1 <= k <= 10^(9)
输入保证答案一定存在，也就是说，在进行某些次数的操作后，数组中所有元素都大于等于 k 。

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `nums = [2,11,10,1,3], k = 10` | `2` |
| 2 | `nums = [1,1,2,4,9], k = 20` | `4` |

操作总是消耗当前最小的两个，用小根堆即可按定义模拟。

## 03 · 先想一个直接做法

每次取最小的两个数 $x ≤ y$，放入 $2x+y$，直到最小值 $≥ k$。

## 04 · 找到瓶颈

$n ≤ 2 × 10^5$，不能每次线性找最小。

## 05 · 推导算法

<details>
<summary>查看推导 · 优先队列（小根堆）</summary>

每次取最小的两个数 $x ≤ y$，放入 $2x+y$，直到最小值 $≥ k$。 $n ≤ 2 × 10^5$，不能每次线性找最小。 操作总是消耗当前最小的两个，用小根堆即可按定义模拟。 堆化后循环弹出两个、压入 $2x+y$，直到堆顶达到 $k$。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。先遮住最右列，按执行顺序推算每一步的结果。

样例数据为 `nums = [2,11,10,1,3], k = 10`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `heapify(nums)` | `nums=[2,11,10,1,3]` | `nums=[1,2,10,11,3]` |
| `ans = 0` | — | `ans=0` |
| `x, y = (heappop(nums), heappop(nums))` | `nums=[1,2,10,11,3]` | `x=1, y=2` |
| `heappush(nums, x * 2 + y)` | `nums=[3,11,10], x=1, y=2` | `nums=[3,4,10,11]` |
| `ans += 1` | `ans=0` | `ans=1` |
| `x, y = (heappop(nums), heappop(nums))` | `nums=[3,4,10,11]` | `x=3, y=4` |
| `heappush(nums, x * 2 + y)` | `nums=[10,11], x=3, y=4` | `nums=[10,11,10]` |
| `ans += 1` | `ans=1` | `ans=2` |
| 返回 `ans` | `nums=[10,11,10], k=10, ans=2` | `2` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

每次拿走最小的两个数后，还要放回一个新数。下一轮怎样才能快速知道现在最小的两个数是谁？

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **优先队列（小根堆）**。

堆化后循环弹出两个、压入 $2x+y$，直到堆顶达到 $k$。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 向 pq 放入下一个候选，考虑 x
2. 向 pq 放入下一个候选，考虑 x、y

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public int minOperations(int[] nums, int k) {
        PriorityQueue<Long> pq = new PriorityQueue<>();
        for (int x : nums) {
            /* TODO 1 · 向 pq 放入下一个候选，考虑 x */;
        }
        int ans = 0;
        for (; pq.size() > 1 && pq.peek() < k; ++ans) {
            long x = pq.poll(), y = pq.poll();
            /* TODO 2 · 向 pq 放入下一个候选，考虑 x、y */;
        }
        return ans;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 优先队列（小根堆）</summary>

```java
class Solution {
    public int minOperations(int[] nums, int k) {
        PriorityQueue<Long> pq = new PriorityQueue<>();
        for (int x : nums) {
            pq.offer((long) x);
        }
        int ans = 0;
        for (; pq.size() > 1 && pq.peek() < k; ++ans) {
            long x = pq.poll(), y = pq.poll();
            pq.offer(x * 2 + y);
        }
        return ans;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT3066MinimumOperationsToExceedThresholdValueIi`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.topk`。题目入口 `minOperations`。各语言的实现编号见第 11 节。

`python3 run.py --id 3066 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 3066 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

**改错一处会怎样？** 在 Python 解法 1 中，把 `ans = 0` 改为 `ans = 1`，这一个初值或标记值会影响后续处理。本地样例 2 的参数为 `[[1,1,2,4,9],20]`，修改后得到 `5`，参考结果为 `4`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 优先队列（小根堆） | 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组长度。 |
| Java 2 | 排序 | 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。 |

## 12 · 解法与取舍

先对照 **优先队列（小根堆）** 与 **排序**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>优先队列（小根堆） · 补充实现</summary>

```python
class Solution:
    def minOperations(self, nums: list[int], k: int) -> int:
        heapify(nums)
        ans = 0
        while len(nums) > 1 and nums[0] < k:
            # 取出当前优先级最高的候选，后续更新可能产生新的候选。
            x, y = heappop(nums), heappop(nums)
            heappush(nums, x * 2 + y)
            ans += 1
        return ans
```

</details>

<details>
<summary>排序</summary>

先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。

</details>

## 13 · 面试追问

**直接遍历优先队列能得到完整排名吗？**

<details>
<summary>展开参考思路</summary>

优先队列保证堆顶优先。要得到有序结果，可反复取出堆顶。若取出的是淘汰顺序，最后再将结果反转。

</details>

## 14 · 英文回答

> I’ll walk through one step of `minOperations` using the Python version. With `nums=[10,11,10], k=10, ans=2`, the expression `ans` returns `2`.

> I keep candidates in a priority queue. The comparator determines which candidate I can remove first.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [215 数组中的第K个最大元素](<LT_0215_堆与TopK_数组中的第K个最大元素.md>) | 同一专题。比较「数组中的第K个最大元素」的快速选择与本题的优先队列（小根堆）各自维护什么状态。 |
| [347 前 K 个高频元素](<LT_0347_堆与TopK_前_K_个高频元素.md>) | 同一专题。比较「前 K 个高频元素」的哈希表 + 优先队列（小根堆）与本题的优先队列（小根堆）各自维护什么状态。 |
| [973 最接近原点的 K 个点](<LT_0973_堆与TopK_最接近原点的_K_个点.md>) | 同一专题。比较「最接近原点的 K 个点」的自定义排序与本题的优先队列（小根堆）各自维护什么状态。 |
| [692 前K个高频单词](<LT_0692_堆与TopK_前K个高频单词.md>) | 同一专题。比较「前K个高频单词」的哈希表 + 排序与本题的优先队列（小根堆）各自维护什么状态。 |
| [2551 将珠子放入背包中](<LT_2551_堆与TopK_将珠子放入背包中.md>) | 同一专题。比较「将珠子放入背包中」的问题转化 + 排序与本题的优先队列（小根堆）各自维护什么状态。 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/minimum-operations-to-exceed-threshold-value-ii/) · [美国站](https://leetcode.com/problems/minimum-operations-to-exceed-threshold-value-ii/) · [中文官方正文](https://leetcode.cn/problems/minimum-operations-to-exceed-threshold-value-ii/solutions/chao-guo-yu-zhi-de-zui-shao-cao-zuo-shu-y7tgx/)

官方正文列出 方法一： 模拟。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3066.Minimum%20Operations%20to%20Exceed%20Threshold%20Value%20II/README.md) · [Java2](https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3001_3100/s3066_minimum_operations_to_exceed_threshold_value_ii/Solution.java)

公司样本命中 Google、Amazon、Meta。F 频率 5.64，B 覆盖 9.90，C 官方清单 0，T 迁移 6，E 学习成本 4。

</details>

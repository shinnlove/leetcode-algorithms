# LT_2386_堆与TopK_找出数组的第_K_大和

[Java（3 解）](<java/LT2386FindTheKSumOfAnArray.java>) · [Python（2 解）](<python/lt2386_find_the_k_sum_of_an_array.py>) · [C++（3 解）](<cpp/LT2386FindTheKSumOfAnArray.cpp>)

全局 **#1681 / 2000** · **21.03 分** · 困难 · 09_堆与TopK / 01_TopK与选择

中国站 2386 · 美国站 2386 · Find the K-Sum of an Array · 数组、排序、堆（优先队列）

[中国站](https://leetcode.cn/problems/find-the-k-sum-of-an-array/) · [美国站](https://leetcode.com/problems/find-the-k-sum-of-an-array/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给你一个整数数组 nums 和一个 正 整数 k 。你可以选择数组的任一 子序列 并且对其全部元素求和。

数组的 第 k 大和 定义为：可以获得的第 k 个 最大 子序列和（子序列和允许出现重复）

返回数组的 第 k 大和 。

子序列是一个可以由其他数组删除某些或不删除元素派生而来的数组，且派生过程不改变剩余元素的顺序。

注意： 空子序列的和视作 0 。

n == nums.length
1 <= n <= 10^(5)
-10^(9) <= nums[i] <= 10^(9)
1 <= k <= min(2000, 2^(n))

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `nums = [2,4,-2], k = 5` | `2` |
| 2 | `nums = [1,-2,3,4,-10,12], k = 16` | `10` |

把绝对值排序后，用小根堆按不降顺序展开子序列和：每次弹出 $(s,i)$，再压入「加上 $nums[i]$」与「用 $nums[i]$ 替换 $nums[i-1]$」。

## 03 · 先想一个直接做法

子序列和的第 $k$ 大。

## 04 · 找到瓶颈

最大和 $mx$ 是全体正数之和，其余和等于 $mx$ 减去某段绝对值子序列。

## 05 · 推导算法

<details>
<summary>查看推导 · 优先队列（小根堆）</summary>

子序列和的第 $k$ 大。最大和 $mx$ 是全体正数之和，其余和等于 $mx$ 减去某段绝对值子序列。 $n ≤ 10^5$ 且 $k ≤ 2000$，不能枚举 $2^n$。 把绝对值排序后，用小根堆按不降顺序展开子序列和：每次弹出 $(s,i)$，再压入「加上 $nums[i]$」与「用 $nums[i]$ 替换 $nums[i-1]$」。第 $k-1$ 次弹出后堆顶即第 $k$ 小的减去量。

**对照 Java 的关键语句**

1. 样例 1 中，观察本行执行后 mx 的变化（节选）  2 → 6。
2. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `nums = [2,4,-2], k = 5`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `mx += x` | `mx=0, x=2` | `mx=2` |
| `mx += x` | `mx=2, x=4` | `mx=6` |
| `nums[i] = -x` | `i=2, x=-2` | `nums[2]=2` |
| `nums.sort()` | `nums=[2,4,2]` | `nums=[2,2,4]` |
| `heappush(h, (s + nums[i], i + 1))` | `h=[], s=0, nums[0]=2` | `h=[(2,1)]` |
| `heappush(h, (s + nums[i] - nums[i - 1], i + 1))` | `h=[(4,2)], s=2, nums[1]=2` | `h=[(2,2),(4,2)]` |
| `heappush(h, (s + nums[i] - nums[i - 1], i + 1))` | `h=[(4,2),(6,3)], s=2, nums[2]=4` | `h=[(4,2),(6,3),(4,3)]` |
| 返回 `mx - h[0][0]` | `nums=[2,2,4], k=5, mx=6` | `2` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

第 $k-1$ 次弹出后堆顶即第 $k$ 小的减去量。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **优先队列（小根堆）**。

样例 1 中，观察本行执行后 mx 的变化（节选）  2 → 6。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. nums、i 如何比较？注意等号归哪一侧
2. 用 nums、i 计算这一轮的贡献
3. k 满足什么边界关系才继续循环？
4. 向 pq 放入下一个候选，考虑 s、nums、i

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public long kSum(int[] nums, int k) {
        long mx = 0;
        int n = nums.length;
        for (int i = 0; i < n; ++i) {
            if (/* TODO 1 · nums、i 如何比较？注意等号归哪一侧 */) {
                mx += /* TODO 2 · 用 nums、i 计算这一轮的贡献 */;
            } else {
                nums[i] *= -1;
            }
        }

        Arrays.sort(nums);
        PriorityQueue<Pair<Long, Integer>> pq
            = new PriorityQueue<>(Comparator.comparing(Pair::getKey));
        pq.offer(new Pair<>(0L, 0));
        while (/* TODO 3 · k 满足什么边界关系才继续循环？ */) {
            var p = pq.poll();
            long s = p.getKey();
            int i = p.getValue();
            if (i < n) {
                /* TODO 4 · 向 pq 放入下一个候选，考虑 s、nums、i */;
                if (i > 0) {
                    pq.offer(new Pair<>(s + nums[i] - nums[i - 1], i + 1));
                }
            }
        }
        return /* TODO 5 · 用 mx、pq 计算本题要求的返回值 */;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 优先队列（小根堆）</summary>

```java
class Solution {
    public long kSum(int[] nums, int k) {
        long mx = 0;
        int n = nums.length;
        for (int i = 0; i < n; ++i) {
            if (nums[i] > 0) {
                mx += nums[i];
            } else {
                nums[i] *= -1;
            }
        }

        Arrays.sort(nums);
        PriorityQueue<Pair<Long, Integer>> pq
            = new PriorityQueue<>(Comparator.comparing(Pair::getKey));
        pq.offer(new Pair<>(0L, 0));
        while (--k > 0) {
            var p = pq.poll();
            long s = p.getKey();
            int i = p.getValue();
            if (i < n) {
                pq.offer(new Pair<>(s + nums[i], i + 1));
                if (i > 0) {
                    pq.offer(new Pair<>(s + nums[i] - nums[i - 1], i + 1));
                }
            }
        }
        return mx - pq.peek().getKey();
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT2386FindTheKSumOfAnArray`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.topk`。题目入口 `kSum`。各语言的实现编号见第 11 节。

`python3 run.py --id 2386 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 2386 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

**改错一处会怎样？** 在 Python 解法 1 中，把 `range(k - 1)` 改为 `range(k)`，range 的停止位置不包含在内，这样会改变遍历边界。本地样例 1 的参数为 `[[2,4,-2],5]`，修改后得到 `0`，参考结果为 `2`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 优先队列（小根堆） | 时间复杂度 O(n log n + k log k)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。 |
| Java 2 · Python 2 · C++ 2 | 二分答案 + 暴搜 | 时间复杂度：O(nlog n + klog U)，其中 n 为 nums 的长度，U=Σ\limits_{i=0}^{n-1}／nums[i]／。注意 check 的时间复杂度取决于递归中 `cnt++` 的次数，这不超过 k-1。 空间复杂度：O(min(k,n))。空间复杂度取决于递归的栈开销，我们至多递归 min(k,n) 层。 |
| Java 3 · C++ 3 | 堆、排序 | 时间 O(max(sort(nums), klog k))，空间 O(n + k) |

## 12 · 解法与取舍

先对照 **优先队列（小根堆）** 与 **二分答案 + 暴搜**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>优先队列（小根堆） · 补充实现</summary>

```python
class Solution:
    def kSum(self, nums: list[int], k: int) -> int:
        mx = 0
        for i, x in enumerate(nums):
            if x > 0:
                mx += x
            else:
                nums[i] = -x
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        nums.sort()
        h = [(0, 0)]
        for _ in range(k - 1):
            # 取出当前优先级最高的候选，后续更新可能产生新的候选。
            s, i = heappop(h)
            if i < len(nums):
                heappush(h, (s + nums[i], i + 1))
                if i:
                    heappush(h, (s + nums[i] - nums[i - 1], i + 1))
        return mx - h[0][0]
```

</details>

<details>
<summary>二分答案 + 暴搜</summary>

计算 $nums$ 中所有非负数的和，记作 $sum$。

$nums$ 的任意一个子序列的元素和，都等价于从 $sum$ 中减去某些非负数 / 加上某些负数得到。

例如 $nums=[1,2,3,-4]$，其非负数的和为 $1+2+3=6$，我们可以从 $6$ 中减去 $2$ 得到 $nums$ 的子序列 $[1,3]$ 的和 $1+3=4$，也可以把 $6$ 和 $-4$ 相加，得到 $nums$ 的子序列 $[1,2,3,-4]$ 的和 $2$。

注意到，「减去非负数」和「加上负数」都相当于减去 $|nums[i]|$。

$sum$ 减去的数越小，$nums$ 的子序列和就越大。

现在要解决的问题是：

- 把每个 $nums[i]$ 取绝对值后，$nums$ 的第 $k$ 小的子序列和是多少？

1. 二分原理
2. 子集型回溯

二分答案，设当前二分的值为 $sumLimit$。

问题变成：判断是否有至少 $k$ 个子序列，其元素和 $s$ 不超过 $sumLimit$？

暴搜，从小到大考虑每个 $nums[i]$ 选或不选。

</details>

<details>
<summary>堆、排序</summary>

代码使用双端队列、递归调用。与首解相比，省去显式栈。 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。用队列保存当前待处理的节点或状态，出队后再扩展下一批。

</details>

## 13 · 面试追问

**直接遍历优先队列能得到完整排名吗？**

<details>
<summary>展开参考思路</summary>

优先队列保证堆顶优先。要得到有序结果，可反复取出堆顶。若取出的是淘汰顺序，最后再将结果反转。

</details>

## 14 · 英文回答

> I’ll walk through one step of `kSum` using the Python version. With `nums=[2,2,4], k=5, mx=6`, the expression `mx - h[0][0]` returns `2`.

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

[中国站](https://leetcode.cn/problems/find-the-k-sum-of-an-array/) · [美国站](https://leetcode.com/problems/find-the-k-sum-of-an-array/) · [中文官方正文](https://leetcode.cn/problems/find-the-k-sum-of-an-array/solutions/zhao-chu-shu-zu-de-di-k-da-he-by-leetcod-z5kq/)

官方正文列出 方法一：优先队列、方法二：二分。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2386.Find%20the%20K-Sum%20of%20an%20Array/README.md) · [C++2 / Java2 / Python2](https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/307/d/README.md) · [C++3 / Java3](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2386.%20Find%20the%20K-Sum%20of%20an%20Array)

公司样本命中 Google、Amazon。F 频率 6.43，B 覆盖 6.60，C 官方清单 0，T 迁移 6，E 学习成本 2。

</details>

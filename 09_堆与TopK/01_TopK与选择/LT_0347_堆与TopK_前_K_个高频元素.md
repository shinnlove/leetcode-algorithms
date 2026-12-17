# LT_0347_堆与TopK_前_K_个高频元素

[Java（3 解）](<java/LT0347TopKFrequentElements.java>) · [Python（3 解）](<python/lt0347_top_k_frequent_elements.py>) · [C++（3 解）](<cpp/LT0347TopKFrequentElements.cpp>)

全局 **#0015 / 2000** · **86.50 分** · 中等 · 09_堆与TopK / 01_TopK与选择

中国站 347 · 美国站 347 · Top K Frequent Elements · 数组、哈希表、分治、桶排序、计数、快速选择、排序、堆（优先队列）

[中国站](https://leetcode.cn/problems/top-k-frequent-elements/) · [美国站](https://leetcode.com/problems/top-k-frequent-elements/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给你一个整数数组 nums 和一个整数 k ，请你返回其中出现频率前 k 高的元素。你可以按 任意顺序 返回答案。

1 <= nums.length <= 10^(5)
-10^(4) <= nums[i] <= 10^(4)
k 的取值范围是 [1, 数组中不相同的元素的个数]
题目数据保证答案唯一，换句话说，数组中前 k 个高频元素的集合是唯一的

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `nums = [1,1,1,2,2,3], k = 2` | `[1,2]` |
| 2 | `nums = [1], k = 1` | `[1]` |

1、2、3 的频次分别为 3、2、1。保留两个词条时，频次为 1 的元素 3 被淘汰。返回 [1,2] 或 [2,1] 都符合要求。

## 03 · 先想一个直接做法

先用哈希表计数，再把所有不同元素按频次从高到低排序，截取前 k 个。

## 04 · 找到瓶颈

当不同值很多而 k 很小时，排序会给大量确定落选的元素也排出次序。只要随时能找出入选者中频次最低的一项，就能维护入选集合。

## 05 · 推导算法

<details>
<summary>查看推导 · 哈希表 + 优先队列（小根堆）</summary>

前 $k$ 个高频元素。全排序为 $O(n log n)$。只需前 $k$，用频次堆或选择即可。 先计数，再取频次最高的 $k$ 个。Python 直接调用 `Counter.most_common(k)`，Java 和 C++ 用大小受限的小根堆选择候选。

**对照 Java 的关键语句**

1. 堆顶要放入选者中频率最低的一项，超过 k 个候选时才能立即淘汰它。
2. 加入后再检查容量，新候选也可能立刻淘汰自己。

</details>

## 06 · 手动推演

这道题存在多种合法输出或不同的输出顺序。按题意检查结果，第 02 节只展示一种可能。

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。先遮住最右列，按执行顺序推算每一步的结果。

样例数据为 `nums = [1,1,1,2,2,3], k = 2`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| 计算 `Counter(nums)` | `nums=[1,1,1,2,2,3], k=2` | `{1:3,2:2,3:1}` |
| `cnt = Counter(nums)` | `nums=[1,1,1,2,2,3]` | `cnt={1:3,2:2,3:1}` |
| 逐项计算 `x` | `x=1, nums=[1,1,1,2,2,3], k=2` | `1` |
| 逐项计算 `x` | `x=2, nums=[1,1,1,2,2,3], k=2` | `2` |
| 返回 `[x for x, _ in cnt.most_common(k)]` | `nums=[1,1,1,2,2,3], k=2, cnt={1:3,2:2,3:1}` | `[1,2]` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

堆存储键值对，比较的是出现次数，返回的是原数值。先全部计数再入堆，这样堆内元素的比较依据不会中途改变。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **哈希表 + 优先队列（小根堆）**。

堆顶要放入选者中频率最低的一项，超过 k 个候选时才能立即淘汰它。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 首次出现记一次，再次出现如何递增频率？
2. 只保留最高频的 k 个，谁应该最先出堆？
3. 超过多少个候选才需要淘汰？
4. 移除边界上最不值得保留的元素

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> cnt = new HashMap<>();
        for (int x : nums) {
            /* TODO 1 · 首次出现记一次，再次出现如何递增频率？ */;
        }
        PriorityQueue<Map.Entry<Integer, Integer>> pq
            = /* TODO 2 · 只保留最高频的 k 个，谁应该最先出堆？ */;
        for (var e : cnt.entrySet()) {
            pq.offer(e);
            if (/* TODO 3 · 超过多少个候选才需要淘汰？ */) {
                /* TODO 4 · 移除边界上最不值得保留的元素 */;
            }
        }
        return /* TODO 5 · 只提取键，本题不要求按频次排列 */;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 哈希表 + 优先队列（小根堆）</summary>

```java
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> cnt = new HashMap<>();
        for (int x : nums) {
            cnt.merge(x, 1, Integer::sum);
        }
        PriorityQueue<Map.Entry<Integer, Integer>> pq
            = new PriorityQueue<>(Comparator.comparingInt(Map.Entry::getValue));
        for (var e : cnt.entrySet()) {
            pq.offer(e);
            if (pq.size() > k) {
                pq.poll();
            }
        }
        return pq.stream().mapToInt(Map.Entry::getKey).toArray();
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0347TopKFrequentElements`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.topk`。题目入口 `topKFrequent`。各语言的实现编号见第 11 节。

`python3 run.py --id 347 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

```sh
python3 run.py --id 347 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 频率排序的 TopK。

堆存储键值对，比较的是出现次数，返回的是原数值。先全部计数再入堆，这样堆内元素的比较依据不会中途改变。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 哈希表 + 优先队列（小根堆） | 设 m 为不同元素数。平均时间 O(n + m log(k+1))，频率表和候选合计占 O(m) 空间。 |
| Java 2 · Python 2 · C++ 2 | 按出现次数分桶 | 时间: O(n) 空间: O(n) |
| Java 3 · Python 3 · C++ 3 | 按频次全量排序 | 时间: O(n log n) 空间: O(n) |

## 12 · 解法与取舍

先对照 **哈希表 + 优先队列（小根堆）** 与 **按出现次数分桶**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>哈希表 + 优先队列（小根堆） · 补充实现</summary>

```python
class Solution:
    def topKFrequent(self, nums: list[int], k: int) -> list[int]:
        cnt = Counter(nums)
        return [x for x, _ in cnt.most_common(k)]
```

</details>

<details>
<summary>按出现次数分桶</summary>

Each number in the array appears a certain number of times, and the maximum possible frequency is the length of the array.
We can use this idea by creating a list where the index represents a frequency, and at each index we store all numbers that appear exactly that many times.

For example:

- All numbers that appear `1` time go into group `freq[1]`.
- All numbers that appear `2` times go into group `freq[2]`.
- And so on.

</details>

<details>
<summary>按频次全量排序</summary>

To find the `k` most frequent elements, we first need to know how often each number appears.
Once we count the frequencies, we can sort the unique numbers based on how many times they occur.
After sorting, the numbers with the highest frequencies will naturally appear at the end of the list.
By taking the last `k` entries, we get the `k` most frequent elements.

This approach is easy to reason about:
count the frequencies → sort by frequency → take the top `k`.

</details>

## 13 · 面试追问

**为什么这里可以直接遍历堆，而第 692 题要逐次弹出再翻转？**

<details>
<summary>展开参考思路</summary>

此题只要求正确的入选集合。第 692 题还要求严格展示顺序，堆的普通迭代器不保证有序，而且同频时还要在比较器中明确谁先被淘汰。

</details>

## 14 · 英文回答

> I count occurrences first, then keep at most k entries after each heap update. The least frequent entry is evicted first. The output can be in any order, so I only need the remaining keys.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [229 多数元素 II](<../../01_数组与哈希/01_查找与计数/LT_0229_数组与哈希_多数元素_II.md>) | 阈值改为三分之一，只需两个候选且必须验票 |
| [451 根据字符出现频率排序](<LT_0451_堆与TopK_根据字符出现频率排序.md>) | 输出对象改为完整频率排序字符串 |
| [215 数组中的第K个最大元素](<LT_0215_堆与TopK_数组中的第K个最大元素.md>) | 值的第 K 大，可小根堆或快速选择 |
| [3318 计算子数组的 x-sum I](<../../03_滑动窗口/01_变长窗口/LT_3318_滑动窗口_计算子数组的_x-sum_I.md>) | 哈希表 + 有序集合：n \le 50，每个窗口重算频率再取前 x 也可；为与更大规模的 II 共用结构，这里用有序集合维护「当前 top-x」与其余元素。   窗口滑动时，频率变化会使同一数值在两个集合之间移动。先按旧频率删除、更新计数、再按新频率插入，才能保持集合有序 |
| [1337 矩阵中战斗力最弱的 K 行](<LT_1337_堆与TopK_矩阵中战斗力最弱的_K_行.md>) | 行内二分与稳定排序：每行1在0之前，用二分定位首个0得到军人数。按军人数稳定排序原始行编号，频次相同自动保留较小行号，再取前k个 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/top-k-frequent-elements/) · [美国站](https://leetcode.com/problems/top-k-frequent-elements/) · [中文官方正文](https://leetcode.cn/problems/top-k-frequent-elements/solutions/qian-k-ge-gao-pin-yuan-su-by-leetcode-solution/)

官方正文列出 方法一：堆、方法二：基于快速排序。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0347.Top%20K%20Frequent%20Elements/README.md) · [C++2 / C++3 / Java2 / Java3 / Python2 / Python3](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/top-k-elements-in-list.md)

公司样本命中 Google、Amazon、Meta、eBay、TikTok、ByteDance、Huawei。F 频率 38.50，B 覆盖 15.00，C 官方清单 14.0，T 迁移 15.0，E 学习成本 4.0。

</details>

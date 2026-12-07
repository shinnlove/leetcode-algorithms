# LT_1046_堆与TopK_最后一块石头的重量

[Java（3 解）](<LT1046LastStoneWeight.java>) · [Python（3 解）](<lt1046_last_stone_weight.py>) · [C++（3 解）](<LT1046LastStoneWeight.cpp>)

全局 **#0438 / 2000** · **43.74 分** · 简单 · 09_堆与TopK / 05_优先队列模拟

中国站 1046 · 美国站 1046 · Last Stone Weight · 数组、堆（优先队列）

## 题意与边界

有一堆石头，每块石头的重量都是正整数。 

 每一回合，从中选出两块 最重的 石头，然后将它们一起粉碎。假设石头的重量分别为 x 和 y ，且 x <= y 。那么粉碎的可能结果如下： 

 
 如果 x == y ，那么两块石头都会被完全粉碎； 
 如果 x != y ，那么重量为 x 的石头将会完全粉碎，而重量为 y 的石头新重量为 y-x 。 
 

 最后，最多只会剩下一块石头。返回此石头的重量。如果没有石头剩下，就返回 0 。

1 <= stones.length <= 30 
 1 <= stones[i] <= 1000

输入 `[[2,7,4,1,8,1]]` → `1`

输入 `[[1]]` → `1`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 优先队列（大根堆） | 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 stones 的长度。 |
| Java 2 · Python 2 · C++ 2 | 排序 | 时间: O(n ^ 2 log n) 空间: O(1) or O(n) depending on the sorting algorithm. |
| Java 3 · Python 3 · C++ 3 | 二分查找 | 时间: O(n ^ 2) 空间: O(1) or O(n) depending on the sorting algorithm. |

### 优先队列（大根堆）

每次取最重的两块相撞， $n$ 不大但若每次扫描找最大则重复比较。优先队列能在对数时间内取出当前最大。
把所有重量取负后放入小根堆以模拟大根堆。弹出两个值 $y≥ x$，若不等则把 $y-x$ 压回，直到不足两块。
堆空返回 $0$，否则返回堆顶的相反数。

我们将数组 `stones` 所有元素放入大根堆，然后执行循环操作，每次弹出两个元素 $y$ 和 $x$，如果 $x \neq y$，将 $y - x$ 放入大根堆。当堆元素个数小于 $2$ 时，退出循环。

最后如果存在堆顶元素，则将其返回，否则返回 $0$。

```python
class Solution:
    def lastStoneWeight(self, stones: list[int]) -> int:
        h = [-x for x in stones]
        heapify(h)
        while len(h) > 1:
            # 取出当前优先级最高的候选，后续更新可能产生新的候选。
            y, x = -heappop(h), -heappop(h)
            if x != y:
                heappush(h, x - y)
        return 0 if not h else -h[0]
```

### 排序

You always need to smash the two heaviest stones together. 
A simple way to ensure this is:

1. Sort the list of stones so the heaviest stones are at the end.
2. Remove the last two stones (the largest values).
3. Smash them:
 - If they are equal → both disappear.
 - If they are different → the difference becomes a new stone.
4. Insert the new stone (if any) back into the list.
5. Repeat until at most one stone remains.

Sorting each time is not the most efficient approach, but it is straightforward and easy to implement.

### 二分查找

We always smash the two heaviest stones. 
If we keep the stones in sorted order, the two heaviest are at the end of the array, so we can pick them easily.

After smashing:

- We remove the two heaviest stones.
- If they are different, their difference becomes a new stone.
- To keep the array sorted, we need to insert this new stone at the correct position.

Instead of scanning linearly to find the position, we use binary search to quickly find where this new stone should go in the sorted list, and then shift elements to insert it there.

## 手写时容易漏掉

- 每轮取最大两块石头再放回差值。

## 三语源码与本地验证

Java 类 `LT1046LastStoneWeight`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.simulation`。题目入口 `lastStoneWeight`。每种语言的编号与上表一致。

`python3 run.py --id 1046 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [295 数据流的中位数](<../03_双堆与中位数/LT_0295_堆与TopK_数据流的中位数.md>) | 两堆维护左右半区和大小平衡 |
| [2336 无限集中的最小数字](<LT_2336_堆与TopK_无限集中的最小数字.md>) | 递增游标加回收小根堆与去重集合 |
| [2593 标记所有元素后数组的分数](<LT_2593_堆与TopK_标记所有元素后数组的分数.md>) | 优先队列（小根堆）：反复选出未标记的最小元素（并列取最左）加入分数，并标记它与左右邻居，直至全部标记。每次线性找最小是平方级。   小根堆按 (值,下标) 弹出全局最小未标记者。标记其邻域后，堆顶若已标记则继续弹出。每个元素至多入堆一次 |
| [373 查找和最小的 K 对数字](<../02_多路归并与调度/LT_0373_堆与TopK_查找和最小的_K_对数字.md>) | 两个有序数组的笛卡尔积，用堆懒扩展候选 |
| [2558 从数量最多的堆取走礼物](<LT_2558_堆与TopK_从数量最多的堆取走礼物.md>) | 优先队列（大根堆）：每次把当前最多的一堆礼物改成 \lfloor\sqrt{\,\cdot\,}\rfloor，共 k 次，求剩余总和。每次扫描找最大堆， k,n\le 10^3 尚可，但堆能直接给出当前最大。   大根堆弹出堆顶、压回其平方根（向下取整），重复 k 次后再求和 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/last-stone-weight/) · [美国站](https://leetcode.com/problems/last-stone-weight/) · [中文官方正文](https://leetcode.cn/problems/last-stone-weight/solutions/zui-hou-yi-kuai-shi-tou-de-zhong-liang-b-xgsx/)

官方正文列出 方法一：最大堆。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1046.Last%20Stone%20Weight/README.md) · [C++2 / C++3 / Java2 / Java3 / Python2 / Python3](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/last-stone-weight.md)

公司样本命中 Google、Amazon、Meta。F 频率 16.84，B 覆盖 9.90，C 官方清单 0.0，T 迁移 12.0，E 学习成本 5.0。

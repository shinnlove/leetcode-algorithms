# LT_2336_堆与TopK_无限集中的最小数字

[Java（1 解）](<LT2336SmallestNumberInInfiniteSet.java>) · [Python（1 解）](<lt2336_smallest_number_in_infinite_set.py>) · [C++（1 解）](<LT2336SmallestNumberInInfiniteSet.cpp>)

全局 **#0292 / 2000** · **50.90 分** · 中等 · 09_堆与TopK / 05_优先队列模拟

中国站 2336 · 美国站 2336 · Smallest Number in Infinite Set · 设计、哈希表、有序集合、堆（优先队列）

## 题意与边界

现有一个包含所有正整数的集合 [1, 2, 3, 4, 5, ...] 。 

 实现 SmallestInfiniteSet 类： 

 
 SmallestInfiniteSet() 初始化 SmallestInfiniteSet 对象以包含 所有 正整数。 
 int popSmallest() 移除 并返回该无限集中的最小整数。 
 void addBack(int num) 如果正整数 num 不 存在于无限集中，则将一个 num 添加 到该无限集中。

1 <= num <= 1000 
 最多调用 popSmallest 和 addBack 方法 共计 1000 次

输入 `[["SmallestInfiniteSet","addBack","popSmallest","popSmallest","popSmallest","addBack","popSmallest","popSmallest","popSmallest"],[[],[2],[],[],[],[1],[],[],[]]]` → `[null,null,1,2,3,null,1,4,5]`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 有序集合 + 模拟 | 我们在初始化时，将 [1, 1000] 中的所有元素加入有序集合中。时间复杂度 O(n log n)。 在 popSmallest 操作中，我们只需要弹出有序集合中的第一个元素即可。单次操作时间复杂度 O(log n)。 在 addBack 操作中，我们只需要将元素加入有序集合中即可。单次操作时间复杂度 O(log n)。 空间复杂度 O(n)。 |

### 有序集合 + 模拟

集合初值为全体正整数，但操作次数与数值均不超过 $1000$，实际只会触及 $[1,1000]$。
用有序集合存放当前仍在的数。弹出即删最小元，加回即插入；有序性保证每次 $O(log n)$ 取得最小值。

我们注意到，题目中集合的元素范围是 $[1, 1000]$，并且我们需要支持的操作有：

- `popSmallest`：弹出集合中的最小元素
- `addBack`：向集合中添加元素

因此，我们可以使用有序集合来模拟，不妨记有序集合为 $s$，集合中的元素为 $s_1, s_2, …, s_n$，其中 $n$ 为有序集合中的元素个数。本题中 $n ≤ 1000$。

```python
class SmallestInfiniteSetV1:
    def __init__(self):
        self.s = SortedSet(range(1, 1001))

    def popSmallest(self) -> int:
        x = self.s[0]
        self.s.remove(x)
        return x

    def addBack(self, num: int) -> None:
        self.s.add(num)


# Your SmallestInfiniteSetV1 object will be instantiated and called as such:
# obj = SmallestInfiniteSetV1()
# param_1 = obj.popSmallest()
# obj.addBack(num)
```

## 手写时容易漏掉

- 递增游标加回收小根堆与去重集合。

## 三语源码与本地验证

Java 类 `LT2336SmallestNumberInInfiniteSet`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.simulation`。题目入口 `SmallestInfiniteSet`。每种语言的编号与上表一致。

`python3 run.py --id 2336 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 1 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [1046 最后一块石头的重量](<LT_1046_堆与TopK_最后一块石头的重量.md>) | 每轮取最大两块石头再放回差值 |
| [295 数据流的中位数](<../03_双堆与中位数/LT_0295_堆与TopK_数据流的中位数.md>) | 两堆维护左右半区和大小平衡 |
| [2593 标记所有元素后数组的分数](<LT_2593_堆与TopK_标记所有元素后数组的分数.md>) | 优先队列（小根堆）：反复选出未标记的最小元素（并列取最左）加入分数，并标记它与左右邻居，直至全部标记。每次线性找最小是平方级。   小根堆按 (值,下标) 弹出全局最小未标记者。标记其邻域后，堆顶若已标记则继续弹出。每个元素至多入堆一次 |
| [373 查找和最小的 K 对数字](<../02_多路归并与调度/LT_0373_堆与TopK_查找和最小的_K_对数字.md>) | 两个有序数组的笛卡尔积，用堆懒扩展候选 |
| [2558 从数量最多的堆取走礼物](<LT_2558_堆与TopK_从数量最多的堆取走礼物.md>) | 优先队列（大根堆）：每次把当前最多的一堆礼物改成 \lfloor\sqrt{\,\cdot\,}\rfloor，共 k 次，求剩余总和。每次扫描找最大堆， k,n\le 10^3 尚可，但堆能直接给出当前最大。   大根堆弹出堆顶、压回其平方根（向下取整），重复 k 次后再求和 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/smallest-number-in-infinite-set/) · [美国站](https://leetcode.com/problems/smallest-number-in-infinite-set/) · [中文官方正文](https://leetcode.cn/problems/smallest-number-in-infinite-set/solutions/wu-xian-ji-zhong-de-zui-xiao-shu-zi-by-l-5mfr/)

官方正文列出 方法一：有序集合。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2336.Smallest%20Number%20in%20Infinite%20Set/README.md)

公司样本命中 Google、Amazon、Meta。F 频率 11.00，B 覆盖 9.90，C 官方清单 14.0，T 迁移 12.0，E 学习成本 4.0。

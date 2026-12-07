# LT_0295_堆与TopK_数据流的中位数

[Java（3 解）](<LT0295FindMedianFromDataStream.java>) · [Python（3 解）](<lt0295_find_median_from_data_stream.py>) · [C++（3 解）](<LT0295FindMedianFromDataStream.cpp>)

全局 **#0037 / 2000** · **81.70 分** · 困难 · 09_堆与TopK / 03_双堆与中位数

中国站 295 · 美国站 295 · Find Median from Data Stream · 设计、双指针、数据流、排序、堆（优先队列）

## 题意与边界

中位数 是有序整数列表中的中间值。如果列表的大小是偶数，则没有中间值，中位数是两个中间值的平均值。 

 
 例如 arr = [2,3,4] 的中位数是 3 。 
 例如 arr = [2,3] 的中位数是 (2 + 3) / 2 = 2.5 。 
 

 实现 MedianFinder 类: 

 
 
 MedianFinder() 初始化 MedianFinder 对象。 
 
 
 void addNum(int num) 将数据流中的整数 num 添加到数据结构中。 
 
 
 double findMedian() 返回到目前为止所有元素的中位数。与实际答案相差 10^(-5) 以内的答案将被接受。

-10^(5) <= num <= 10^(5) 
 在调用 findMedian 之前，数据结构中至少有一个元素 
 最多 5 * 10^(4) 次调用 addNum 和 findMedian

输入 `[["MedianFinder","addNum","addNum","findMedian","addNum","findMedian"],[[],[1],[2],[],[3],[]]]` → `[null,null,null,1.5,null,2.0]`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 大小根堆（优先队列） | 调用 addNum 方法时，我们首先将元素加入到大根堆 maxQ，然后将 maxQ 的堆顶元素弹出并加入到小根堆 minQ。如果此时 minQ 的大小与 maxQ 的大小差值大于 1，我们就将 minQ 的堆顶元素弹出并加入到 maxQ。时间复杂度为 O(log n)。 调用 findMedian 方法时，如果 minQ 的大小等于 maxQ 的大小，说明元素的总数为偶数，我们就可以返回 minQ 的堆顶元素与 maxQ 的堆顶元素的平均值；否则，我们返回 minQ 的堆顶元素。时间复杂度为 O(1)。 空间复杂度 O(n)。其中 n 为元素的个数。 |
| Java 2 · Python 2 · C++ 2 | 维护有序数组，插入时二分定位 | 插入 O(n)，查询 O(1)，空间 O(n)。 |
| Java 3 · Python 3 · C++ 3 | 追加写入，在查询时复制排序 | 插入均摊 O(1)，查询 O(n log n)，查询临时空间 O(n)。 |

### 大小根堆（优先队列）

动态求中位数若每次排序则过慢。用大根堆存较小一半、小根堆存较大一半，堆顶即可拼出中位数。
新元素先入大根堆再倒到小根堆，并保持小根堆大小至多大 $1$；偶数个取两顶平均，奇数个取小根堆顶。

我们可以使用两个堆来维护所有的元素，一个小根堆 $minQ$ 和一个大根堆 $maxQ$，其中小根堆 $minQ$ 存储较大的一半，大根堆 $maxQ$ 存储较小的一半。

```python
class MedianFinderV1:

    def __init__(self):
        self.minq = []
        self.maxq = []

    def addNum(self, num: int) -> None:
        heappush(self.minq, -heappushpop(self.maxq, -num))
        if len(self.minq) - len(self.maxq) > 1:
            # 取出当前优先级最高的候选，后续更新可能产生新的候选。
            heappush(self.maxq, -heappop(self.minq))

    def findMedian(self) -> float:
        if len(self.minq) == len(self.maxq):
            return (self.minq[0] - self.maxq[0]) / 2
        return self.minq[0]


# Your MedianFinderV1 object will be instantiated and called as such:
# obj = MedianFinderV1()
# obj.addNum(num)
# param_2 = obj.findMedian()
```

### 维护有序数组，插入时二分定位

中位数只依赖中间两个位置。有序数组把代价放在插入时的移动上，适合查询远多于写入的场景。

### 追加写入，在查询时复制排序

持续写入只在尾部追加。在查询发生时生成时间点快照，排序后读取中间值。适合大量写、很少查的对照场景。

## 手写时容易漏掉

- 两堆维护左右半区和大小平衡。

## 三语源码与本地验证

Java 类 `LT0295FindMedianFromDataStream`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.median`。题目入口 `MedianFinder`。每种语言的编号与上表一致。

`python3 run.py --id 295 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 1 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [373 查找和最小的 K 对数字](<../02_多路归并与调度/LT_0373_堆与TopK_查找和最小的_K_对数字.md>) | 两个有序数组的笛卡尔积，用堆懒扩展候选 |
| [1046 最后一块石头的重量](<../05_优先队列模拟/LT_1046_堆与TopK_最后一块石头的重量.md>) | 每轮取最大两块石头再放回差值 |
| [215 数组中的第K个最大元素](<../01_TopK与选择/LT_0215_堆与TopK_数组中的第K个最大元素.md>) | 值的第 K 大，可小根堆或快速选择 |
| [480 滑动窗口中位数](<../../03_滑动窗口/01_变长窗口/LT_0480_滑动窗口_滑动窗口中位数.md>) | 双优先队列（大小根堆） + 延迟删除：滑动窗口中位数。每次排序窗口是 O(nk \log k)。堆可以维护中位数，但堆不能任意删除离开窗口的元素。   对顶堆：大根堆存较小一半，小根堆存较大一半，另用哈希表延迟删除。加入、弹出后只在堆顶清理过期值，再平衡两边的有效大小 |
| [692 前K个高频单词](<../01_TopK与选择/LT_0692_堆与TopK_前K个高频单词.md>) | 频率相同时按字典序，比较器规则要相反匹配堆顶 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/find-median-from-data-stream/) · [美国站](https://leetcode.com/problems/find-median-from-data-stream/) · [中文官方正文](https://leetcode.cn/problems/find-median-from-data-stream/solutions/shu-ju-liu-de-zhong-wei-shu-by-leetcode-ktkst/)

官方正文列出 方法一：优先队列、方法二：有序集合 + 双指针、模拟双指针，当 num 小于 self.left 或 self.right 指向的元素时，num 的加入会导致对应指针向右移动一个位置。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0295.Find%20Median%20from%20Data%20Stream/README.md)

公司样本命中 Google、Amazon、Meta、eBay、TikTok。F 频率 33.45，B 覆盖 14.25，C 官方清单 17.0，T 迁移 15.0，E 学习成本 2.0。

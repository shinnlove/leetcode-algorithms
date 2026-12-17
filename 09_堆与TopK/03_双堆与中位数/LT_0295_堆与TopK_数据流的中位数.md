# LT_0295_堆与TopK_数据流的中位数

[Java（3 解）](<java/LT0295FindMedianFromDataStream.java>) · [Python（3 解）](<python/lt0295_find_median_from_data_stream.py>) · [C++（3 解）](<cpp/LT0295FindMedianFromDataStream.cpp>)

全局 **#0037 / 2000** · **81.70 分** · 困难 · 09_堆与TopK / 03_双堆与中位数

中国站 295 · 美国站 295 · Find Median from Data Stream · 设计、双指针、数据流、排序、堆（优先队列）

[中国站](https://leetcode.cn/problems/find-median-from-data-stream/) · [美国站](https://leetcode.com/problems/find-median-from-data-stream/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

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

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `调用 ["MedianFinder","addNum","addNum","findMedian","addNum","findMedian"]，参数 [[],[1],[2],[],[3],[]]` | `[null,null,null,1.5,null,2.0]` |

加入 1 和 2 后，较小一半的最大值是 1，较大一半的最小值是 2，中位数为 1.5。再加入 3，较大一半多一个元素，堆顶 2 就是中位数。

## 03 · 先想一个直接做法

每次插入都把数字追加到列表。查询时复制列表、排序，再按长度的奇偶性读出中间一项或两项。

## 04 · 找到瓶颈

只增加一个数字就重新排序全部数据，会反复计算两侧元素各自的次序。求中位数只需要两侧交界处的两个值。

## 05 · 推导算法

<details>
<summary>查看推导 · 大小根堆（优先队列）</summary>

动态求中位数若每次排序则过慢。用大根堆存较小一半、小根堆存较大一半，堆顶即可拼出中位数。
新元素先入大根堆再倒到小根堆，并保持小根堆大小至多大 $1$；偶数个取两顶平均，奇数个取小根堆顶。

我们可以使用两个堆来维护所有的元素，一个小根堆 $minQ$ 和一个大根堆 $maxQ$，其中小根堆 $minQ$ 存储较大的一半，大根堆 $maxQ$ 存储较小的一半。

**对照 Java 的关键语句**

1. 动态求中位数若每次排序则过慢。用大根堆存较小一半、小根堆存较大一半，堆顶即可拼出中位数。 新元素先入大根堆再倒到小根堆，并保持小根堆大小至多大 1；偶数个取两顶平均，奇数个取小根堆顶。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。按调用顺序观察对象状态和返回值，只列出部分操作与字段。

| 调用 | 调用后状态 | 返回值 |
|---|---|---|
| 初始化 `()` | `minq=[], maxq=[]` | — |
| `addNum(1)` | `minq=[1], maxq=[]` | — |
| `addNum(2)` | `minq=[2], maxq=[-1]` | — |
| `findMedian()` | `minq=[2], maxq=[-1]` | `1.5` |
| `addNum(3)` | `minq=[2,3], maxq=[-1]` | — |
| `findMedian()` | `minq=[2,3], maxq=[-1]` | `2` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

让 maxQ 保存较小的一半，minQ 保存较大的一半。新值先放入 maxQ，再把其中最大值送进 minQ。若 minQ 多出两项，再把它的最小值移回。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **大小根堆（优先队列）**。

动态求中位数若每次排序则过慢。用大根堆存较小一半、小根堆存较大一半，堆顶即可拼出中位数。 新元素先入大根堆再倒到小根堆，并保持小根堆大小至多大 1；偶数个取两顶平均，奇数个取小根堆顶。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 把较小一半的最大数转移到另一半
2. 两个堆的大小差何时超过允许范围？
3. 移回较大一半的最小值，恢复平衡
4. 区分奇偶数量，偶数时避免整数除法截断

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class MedianFinder {
    private PriorityQueue<Integer> minQ = new PriorityQueue<>();
    private PriorityQueue<Integer> maxQ = new PriorityQueue<>(Collections.reverseOrder());

    public MedianFinder() {
    }

    public void addNum(int num) {
        maxQ.offer(num);

        /* TODO 1 · 把较小一半的最大数转移到另一半 */;
        if (/* TODO 2 · 两个堆的大小差何时超过允许范围？ */) {
            /* TODO 3 · 移回较大一半的最小值，恢复平衡 */;
        }
    }

    public double findMedian() {
        return /* TODO 4 · 区分奇偶数量，偶数时避免整数除法截断 */;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 大小根堆（优先队列）</summary>

```java
class MedianFinder {
    private PriorityQueue<Integer> minQ = new PriorityQueue<>();
    private PriorityQueue<Integer> maxQ = new PriorityQueue<>(Collections.reverseOrder());

    public MedianFinder() {
    }

    public void addNum(int num) {
        maxQ.offer(num);

        minQ.offer(maxQ.poll());
        if (minQ.size() - maxQ.size() > 1) {
            maxQ.offer(minQ.poll());
        }
    }

    public double findMedian() {
        return minQ.size() == maxQ.size() ? (minQ.peek() + maxQ.peek()) / 2.0 : minQ.peek();
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0295FindMedianFromDataStream`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.median`。题目入口 `MedianFinder`。各语言的实现编号见第 11 节。

`python3 run.py --id 295 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 1 组本地用例。

```sh
python3 run.py --id 295 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 两堆维护左右半区和大小平衡。

让 maxQ 保存较小的一半，minQ 保存较大的一半。新值先放入 maxQ，再把其中最大值送进 minQ。若 minQ 多出两项，再把它的最小值移回。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 大小根堆（优先队列） | 调用 addNum 方法时，我们首先将元素加入到大根堆 maxQ，然后将 maxQ 的堆顶元素弹出并加入到小根堆 minQ。如果此时 minQ 的大小与 maxQ 的大小差值大于 1，我们就将 minQ 的堆顶元素弹出并加入到 maxQ。时间复杂度为 O(log n)。 调用 findMedian 方法时，如果 minQ 的大小等于 maxQ 的大小，说明元素的总数为偶数，我们就可以返回 minQ 的堆顶元素与 maxQ 的堆顶元素的平均值；否则，我们返回 minQ 的堆顶元素。时间复杂度为 O(1)。 空间复杂度 O(n)。其中 n 为元素的个数。 |
| Java 2 · Python 2 · C++ 2 | 维护有序数组，插入时二分定位 | 插入 O(n)，查询 O(1)，空间 O(n)。 |
| Java 3 · Python 3 · C++ 3 | 追加写入，在查询时复制排序 | 插入均摊 O(1)，查询 O(n log n)，查询临时空间 O(n)。 |

## 12 · 解法与取舍

先对照 **大小根堆（优先队列）** 与 **维护有序数组，插入时二分定位**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>大小根堆（优先队列） · 补充实现</summary>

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

</details>

<details>
<summary>维护有序数组，插入时二分定位</summary>

中位数只依赖中间两个位置。有序数组把代价放在插入时的移动上，适合查询远多于写入的场景。

</details>

<details>
<summary>追加写入，在查询时复制排序</summary>

持续写入只在尾部追加。在查询发生时生成时间点快照，排序后读取中间值。适合大量写、很少查的对照场景。

</details>

## 13 · 面试追问

**如果新值比当前所有数字都小，先搬一次堆顶还正确吗？**

<details>
<summary>展开参考思路</summary>

正确。新值留在较小一半，较小一半原先的最大值进入较大一半。若需要再平衡，移回的是较大一半的最小值，分界仍然有序。

</details>

## 14 · 英文回答

> I keep the lower half in a max-heap and the upper half in a min-heap. The upper heap may have one extra value. Its root gives the odd-length median, and for even lengths I average the two roots.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [373 查找和最小的 K 对数字](<../02_多路归并与调度/LT_0373_堆与TopK_查找和最小的_K_对数字.md>) | 两个有序数组的笛卡尔积，用堆懒扩展候选 |
| [1046 最后一块石头的重量](<../05_优先队列模拟/LT_1046_堆与TopK_最后一块石头的重量.md>) | 每轮取最大两块石头再放回差值 |
| [215 数组中的第K个最大元素](<../01_TopK与选择/LT_0215_堆与TopK_数组中的第K个最大元素.md>) | 值的第 K 大，可小根堆或快速选择 |
| [480 滑动窗口中位数](<../../03_滑动窗口/01_变长窗口/LT_0480_滑动窗口_滑动窗口中位数.md>) | 双优先队列（大小根堆） + 延迟删除：滑动窗口中位数。每次排序窗口是 O(nk \log k)。堆可以维护中位数，但堆不能任意删除离开窗口的元素。   对顶堆：大根堆存较小一半，小根堆存较大一半，另用哈希表延迟删除。加入、弹出后只在堆顶清理过期值，再平衡两边的有效大小 |
| [692 前K个高频单词](<../01_TopK与选择/LT_0692_堆与TopK_前K个高频单词.md>) | 频率相同时按字典序，比较器规则要相反匹配堆顶 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/find-median-from-data-stream/) · [美国站](https://leetcode.com/problems/find-median-from-data-stream/) · [中文官方正文](https://leetcode.cn/problems/find-median-from-data-stream/solutions/shu-ju-liu-de-zhong-wei-shu-by-leetcode-ktkst/)

官方正文列出 方法一：优先队列、方法二：有序集合 + 双指针、模拟双指针，当 num 小于 self.left 或 self.right 指向的元素时，num 的加入会导致对应指针向右移动一个位置。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0295.Find%20Median%20from%20Data%20Stream/README.md)

公司样本命中 Google、Amazon、Meta、eBay、TikTok。F 频率 33.45，B 覆盖 14.25，C 官方清单 17.0，T 迁移 15.0，E 学习成本 2.0。

</details>

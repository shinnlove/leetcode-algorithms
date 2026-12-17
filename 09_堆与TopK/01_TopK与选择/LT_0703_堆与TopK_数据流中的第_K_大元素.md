# LT_0703_堆与TopK_数据流中的第_K_大元素

[Java（1 解）](<java/LT0703KthLargestElementInAStream.java>) · [Python（1 解）](<python/lt0703_kth_largest_element_in_a_stream.py>) · [C++（1 解）](<cpp/LT0703KthLargestElementInAStream.cpp>)

全局 **#0348 / 2000** · **48.37 分** · 简单 · 09_堆与TopK / 01_TopK与选择

中国站 703 · 美国站 703 · Kth Largest Element in a Stream · 树、设计、二叉搜索树、二叉树、数据流、堆（优先队列）

[中国站](https://leetcode.cn/problems/kth-largest-element-in-a-stream/) · [美国站](https://leetcode.com/problems/kth-largest-element-in-a-stream/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

设计一个找到数据流中第 k 大元素的类（class）。注意是排序后的第 k 大元素，不是第 k 个不同的元素。

请实现 KthLargest 类：

KthLargest(int k, int[] nums) 使用整数 k 和整数流 nums 初始化对象。
int add(int val) 将 val 插入数据流 nums 后，返回当前数据流中第 k 大的元素。

0 <= nums.length <= 10^(4)
1 <= k <= nums.length + 1
-10^(4) <= nums[i] <= 10^(4)
-10^(4) <= val <= 10^(4)
最多调用 add 方法 10^(4) 次

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `调用 ["KthLargest","add","add","add","add","add"]，参数 [[3,[4,5,8,2]],[3],[5],[10],[9],[4]]` | `[null,4,5,5,8,8]` |
| 2 | `调用 ["KthLargest","add","add","add","add"]，参数 [[4,[7,7,7,7,8,3]],[2],[10],[9],[9]]` | `[null,7,7,7,8]` |

按调用顺序核对状态。第一个操作建立对象，后续操作共享同一个对象的内部数据。

## 03 · 先想一个直接做法

数据流中持续插入，并随时询问第 $k$ 大。若每次排序或扫描全部历史， $n$ 与询问次数均可到 $10^4$，总代价偏高。

## 04 · 找到瓶颈

第 $k$ 大只取决于当前最大的 $k$ 个数，更小的元素永远不会成为答案，不必长期保存。

## 05 · 推导算法

<details>
<summary>查看推导 · 优先队列（小根堆）</summary>

数据流中持续插入，并随时询问第 $k$ 大。若每次排序或扫描全部历史， $n$ 与询问次数均可到 $10^4$，总代价偏高。
第 $k$ 大只取决于当前最大的 $k$ 个数，更小的元素永远不会成为答案，不必长期保存。维护大小为 $k$ 的集合时，堆顶恰好是其中的最小值，也就是全体中的第 $k$ 大。
因此用小根堆保存这 $k$ 个数：新元素入堆，超过 $k$ 个则弹出堆顶。初始化把 $nums$ 依次加入即可，单次 $add$ 为 $O(log k)$。

我们维护一个优先队列（小根堆） $minQ$。

这样， $minQ$ 中的元素就是数组 $nums$ 中最大的 $k$ 个元素，堆顶元素就是第 $k$ 大的元素。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。按调用顺序观察对象状态和返回值，只列出部分操作与字段。

| 调用 | 调用后状态 | 返回值 |
|---|---|---|
| 初始化 `(3, [4,5,8,2])` | `k=3, min_q=[4,5,8]` | — |
| `add(3)` | `k=3, min_q=[4,5,8]` | `4` |
| `add(5)` | `k=3, min_q=[5,5,8]` | `5` |
| `add(10)` | `k=3, min_q=[5,10,8]` | `5` |
| `add(9)` | `k=3, min_q=[8,9,10]` | `8` |
| `add(4)` | `k=3, min_q=[8,9,10]` | `8` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

数据流持续到来，固定大小 K 的堆。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **优先队列（小根堆）**。

初始化把 $nums$ 依次加入即可，单次 $add$ 为 $O(log k)$。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. minQ、k 何时满足数量限制或触发边界处理？
2. 推导 add 的返回值，考虑 minQ

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class KthLargest {
    private PriorityQueue<Integer> minQ;
    private int k;

    public KthLargest(int k, int[] nums) {
        this.k = k;
        minQ = new PriorityQueue<>(k);
        for (int x : nums) {
            add(x);
        }
    }

    public int add(int val) {
        minQ.offer(val);
        if (/* TODO 1 · minQ、k 何时满足数量限制或触发边界处理？ */) {
            minQ.poll();
        }
        return /* TODO 2 · 推导 add 的返回值，考虑 minQ */;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 优先队列（小根堆）</summary>

```java
class KthLargest {
    private PriorityQueue<Integer> minQ;
    private int k;

    public KthLargest(int k, int[] nums) {
        this.k = k;
        minQ = new PriorityQueue<>(k);
        for (int x : nums) {
            add(x);
        }
    }

    public int add(int val) {
        minQ.offer(val);
        if (minQ.size() > k) {
            minQ.poll();
        }
        return minQ.peek();
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0703KthLargestElementInAStream`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.topk`。题目入口 `KthLargest`。各语言的实现编号见第 11 节。

`python3 run.py --id 703 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 703 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 数据流持续到来，固定大小 K 的堆。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 优先队列（小根堆） | 初始化时，我们将数组 nums 中的元素依次加入 minQ，并保持 minQ 的大小不超过 k。时间复杂度 O(n log k)。 每次加入一个新元素时，如果 minQ 的大小超过了 k，我们就将堆顶元素弹出，保证 minQ 的大小为 k。时间复杂度 O(log k)。 空间复杂度 O(k)。 |

## 12 · 解法与取舍

本题只有一组方法说明。可以将它与第 03 节的直接思路对照，再用同一组输入检查三种语言的状态表示。

<details>
<summary>优先队列（小根堆） · 补充实现</summary>

```python
class KthLargestV1:

    def __init__(self, k: int, nums: list[int]):
        self.k = k
        self.min_q = []
        for x in nums:
            self.add(x)

    def add(self, val: int) -> int:
        heappush(self.min_q, val)
        if len(self.min_q) > self.k:
            # 取出当前优先级最高的候选，后续更新可能产生新的候选。
            heappop(self.min_q)
        return self.min_q[0]

# Your KthLargestV1 object will be instantiated and called as such:
# obj = KthLargestV1(k, nums)
# param_1 = obj.add(val)
```

</details>

## 13 · 面试追问

**把条件换成「215 数组中的第K个最大元素」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

值的第 K 大，可小根堆或快速选择

</details>

## 14 · 英文回答

> I would trace `add` on one instance of `KthLargest`. Which fields have to survive the call? The next operation must see the updated state.

> I keep candidates in a priority queue. The comparator determines which candidate I can remove first.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [215 数组中的第K个最大元素](<LT_0215_堆与TopK_数组中的第K个最大元素.md>) | 值的第 K 大，可小根堆或快速选择 |
| [973 最接近原点的 K 个点](<LT_0973_堆与TopK_最接近原点的_K_个点.md>) | 按平方距离选 K 个点，不必开根号 |
| [451 根据字符出现频率排序](<LT_0451_堆与TopK_根据字符出现频率排序.md>) | 输出对象改为完整频率排序字符串 |
| [692 前K个高频单词](<LT_0692_堆与TopK_前K个高频单词.md>) | 频率相同时按字典序，比较器规则要相反匹配堆顶 |
| [347 前 K 个高频元素](<LT_0347_堆与TopK_前_K_个高频元素.md>) | 频率排序的 TopK |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/kth-largest-element-in-a-stream/) · [美国站](https://leetcode.com/problems/kth-largest-element-in-a-stream/) · [中文官方正文](https://leetcode.cn/problems/kth-largest-element-in-a-stream/solutions/shu-ju-liu-zhong-de-di-k-da-yuan-su-by-l-woz8/)

官方正文列出 方法一：优先队列。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0703.Kth%20Largest%20Element%20in%20a%20Stream/README.md)

公司样本命中 Google、Amazon、Meta。F 频率 21.47，B 覆盖 9.90，C 官方清单 0.0，T 迁移 12.0，E 学习成本 5.0。

</details>

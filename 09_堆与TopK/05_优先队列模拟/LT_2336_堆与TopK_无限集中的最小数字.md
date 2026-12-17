# LT_2336_堆与TopK_无限集中的最小数字

[Java（1 解）](<java/LT2336SmallestNumberInInfiniteSet.java>) · [Python（1 解）](<python/lt2336_smallest_number_in_infinite_set.py>) · [C++（1 解）](<cpp/LT2336SmallestNumberInInfiniteSet.cpp>)

全局 **#0292 / 2000** · **50.90 分** · 中等 · 09_堆与TopK / 05_优先队列模拟

中国站 2336 · 美国站 2336 · Smallest Number in Infinite Set · 设计、哈希表、有序集合、堆（优先队列）

[中国站](https://leetcode.cn/problems/smallest-number-in-infinite-set/) · [美国站](https://leetcode.com/problems/smallest-number-in-infinite-set/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

现有一个包含所有正整数的集合 [1, 2, 3, 4, 5, ...] 。

实现 SmallestInfiniteSet 类：

SmallestInfiniteSet() 初始化 SmallestInfiniteSet 对象以包含 所有 正整数。
int popSmallest() 移除 并返回该无限集中的最小整数。
void addBack(int num) 如果正整数 num 不 存在于无限集中，则将一个 num 添加 到该无限集中。

1 <= num <= 1000
最多调用 popSmallest 和 addBack 方法 共计 1000 次

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `调用 ["SmallestInfiniteSet","addBack","popSmallest","popSmallest","popSmallest","addBack","popSmallest","popSmallest","popSmallest"]，参数 [[],[2],[],[],[],[1],[],[],[]]` | `[null,null,1,2,3,null,1,4,5]` |

2 原本就在集合内，首次放回不会制造副本。依次取走 1、2、3 后，放回 1 就能再次取到它，再往后是 4、5。

## 03 · 先想一个直接做法

从 1 开始逐项检查哪些正整数尚未被取走，每次找到首个可用数就返回并标记。

## 04 · 找到瓶颈

连续弹出时要反复跳过越来越多的已取数字。若操作总数有界，可以直接维护足以覆盖所有查询的有序集合。

## 05 · 推导算法

<details>
<summary>查看推导 · 有序集合 + 模拟</summary>

集合初值为全体正整数，但操作次数与数值均不超过 $1000$，实际只会触及 $[1,1000]$。
用有序集合存放当前仍在的数。弹出即删最小元，加回即插入；有序性保证每次 $O(log n)$ 取得最小值。

我们注意到，题目中集合的元素范围是 $[1, 1000]$，并且我们需要支持的操作有：

- `popSmallest`：弹出集合中的最小元素
- `addBack`：向集合中添加元素

因此，我们可以使用有序集合来模拟，不妨记有序集合为 $s$，集合中的元素为 $s_1, s_2, …, s_n$，其中 $n$ 为有序集合中的元素个数。本题中 $n ≤ 1000$。

**对照 Java 的关键语句**

1. 集合初值为全体正整数，但操作次数与数值均不超过 1000，实际只会触及 [1,1000]。 用有序集合存放当前仍在的数。弹出即删最小元，加回即插入；有序性保证每次 O(\log n) 取得最小值。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。按调用顺序观察对象状态和返回值，只列出部分操作与字段。

| 调用 | 调用后状态 | 返回值 |
|---|---|---|
| 初始化 `()` | `s={1,2,3,4,5,6,7,8,9,…}` | — |
| `addBack(2)` | `s={1,2,3,4,5,6,7,8,9,…}` | — |
| `popSmallest()` | `s={2,3,4,5,6,7,8,9,10,…}` | `1` |
| `popSmallest()` | `s={3,4,5,6,7,8,9,10,11,…}` | `2` |
| `popSmallest()` | `s={4,5,6,7,8,9,10,11,12,…}` | `3` |
| `addBack(1)` | `s={1,4,5,6,7,8,9,10,11,…}` | — |
| `popSmallest()` | `s={4,5,6,7,8,9,10,11,12,…}` | `1` |
| `popSmallest()` | `s={5,6,7,8,9,10,11,12,13,…}` | `4` |
| `popSmallest()` | `s={6,7,8,9,10,11,12,13,14,…}` | `5` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

本题总共至多 1000 次操作。即使每次都在弹出，第一次需要返回 1001 至少是第几次？这说明首解为何能只预存前 1000 个正整数。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **有序集合 + 模拟**。

集合初值为全体正整数，但操作次数与数值均不超过 1000，实际只会触及 [1,1000]。 用有序集合存放当前仍在的数。弹出即删最小元，加回即插入；有序性保证每次 O(\log n) 取得最小值。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 推导 popSmallest 的返回值，考虑 s
2. 向 s 写入本轮所需的元素，考虑 num

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class SmallestInfiniteSet {
    private TreeSet<Integer> s = new TreeSet<>();

    public SmallestInfiniteSet() {
        for (int i = 1; i <= 1000; ++i) {
            s.add(i);
        }
    }

    public int popSmallest() {
        return /* TODO 1 · 推导 popSmallest 的返回值，考虑 s */;
    }

    public void addBack(int num) {
        /* TODO 2 · 向 s 写入本轮所需的元素，考虑 num */;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 有序集合 + 模拟</summary>

```java
class SmallestInfiniteSet {
    private TreeSet<Integer> s = new TreeSet<>();

    public SmallestInfiniteSet() {
        for (int i = 1; i <= 1000; ++i) {
            s.add(i);
        }
    }

    public int popSmallest() {
        return s.pollFirst();
    }

    public void addBack(int num) {
        s.add(num);
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT2336SmallestNumberInInfiniteSet`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.simulation`。题目入口 `SmallestInfiniteSet`。各语言的实现编号见第 11 节。

`python3 run.py --id 2336 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 1 组本地用例。

```sh
python3 run.py --id 2336 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 递增游标加回收小根堆与去重集合。

本题总共至多 1000 次操作。即使每次都在弹出，第一次需要返回 1001 至少是第几次？这说明首解为何能只预存前 1000 个正整数。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 有序集合 + 模拟 | 我们在初始化时，将 [1, 1000] 中的所有元素加入有序集合中。时间复杂度 O(n log n)。 在 popSmallest 操作中，我们只需要弹出有序集合中的第一个元素即可。单次操作时间复杂度 O(log n)。 在 addBack 操作中，我们只需要将元素加入有序集合中即可。单次操作时间复杂度 O(log n)。 空间复杂度 O(n)。 |

## 12 · 解法与取舍

本题只有一组方法说明。可以将它与第 03 节的直接思路对照，再用同一组输入检查三种语言的状态表示。

<details>
<summary>有序集合 + 模拟 · 补充实现</summary>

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

</details>

## 13 · 面试追问

**去掉操作次数上限后，怎样真正支持无限集合？**

<details>
<summary>展开参考思路</summary>

用一个游标代表最小的从未弹出过的正整数，另用有序集合记录比游标小的放回值。优先弹出集合最小项，集合为空时再取游标并递增。

</details>

## 14 · 英文回答

> At most one thousand operations are allowed, so a sorted set containing the first one thousand numbers covers every possible removal. Reinsertion naturally ignores duplicates.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [1046 最后一块石头的重量](<LT_1046_堆与TopK_最后一块石头的重量.md>) | 每轮取最大两块石头再放回差值 |
| [295 数据流的中位数](<../03_双堆与中位数/LT_0295_堆与TopK_数据流的中位数.md>) | 两堆维护左右半区和大小平衡 |
| [2593 标记所有元素后数组的分数](<LT_2593_堆与TopK_标记所有元素后数组的分数.md>) | 优先队列（小根堆）：反复选出未标记的最小元素（并列取最左）加入分数，并标记它与左右邻居，直至全部标记。每次线性找最小是平方级。   小根堆按 (值,下标) 弹出全局最小未标记者。标记其邻域后，堆顶若已标记则继续弹出。每个元素至多入堆一次 |
| [373 查找和最小的 K 对数字](<../02_多路归并与调度/LT_0373_堆与TopK_查找和最小的_K_对数字.md>) | 两个有序数组的笛卡尔积，用堆懒扩展候选 |
| [2558 从数量最多的堆取走礼物](<LT_2558_堆与TopK_从数量最多的堆取走礼物.md>) | 优先队列（大根堆）：每次把当前最多的一堆礼物改成 \lfloor\sqrt{\,\cdot\,}\rfloor，共 k 次，求剩余总和。每次扫描找最大堆， k,n\le 10^3 尚可，但堆能直接给出当前最大。   大根堆弹出堆顶、压回其平方根（向下取整），重复 k 次后再求和 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/smallest-number-in-infinite-set/) · [美国站](https://leetcode.com/problems/smallest-number-in-infinite-set/) · [中文官方正文](https://leetcode.cn/problems/smallest-number-in-infinite-set/solutions/wu-xian-ji-zhong-de-zui-xiao-shu-zi-by-l-5mfr/)

官方正文列出 方法一：有序集合。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2336.Smallest%20Number%20in%20Infinite%20Set/README.md)

公司样本命中 Google、Amazon、Meta。F 频率 11.00，B 覆盖 9.90，C 官方清单 14.0，T 迁移 12.0，E 学习成本 4.0。

</details>

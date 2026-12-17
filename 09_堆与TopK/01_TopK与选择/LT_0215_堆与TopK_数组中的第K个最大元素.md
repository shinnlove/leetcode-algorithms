# LT_0215_堆与TopK_数组中的第K个最大元素

[Java（3 解）](<java/LT0215KthLargestElementInAnArray.java>) · [Python（3 解）](<python/lt0215_kth_largest_element_in_an_array.py>) · [C++（3 解）](<cpp/LT0215KthLargestElementInAnArray.cpp>)

全局 **#0006 / 2000** · **89.83 分** · 中等 · 09_堆与TopK / 01_TopK与选择

中国站 215 · 美国站 215 · Kth Largest Element in an Array · 数组、分治、快速选择、排序、堆（优先队列）

[中国站](https://leetcode.cn/problems/kth-largest-element-in-an-array/) · [美国站](https://leetcode.com/problems/kth-largest-element-in-an-array/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给定整数数组 nums 和整数 k ，请返回数组中第 k 个最大的元素。

请注意，你需要找的是数组排序后的第 k 个最大的元素，而不是第 k 个不同的元素。

你必须设计并实现时间复杂度为 O(n) 的算法解决此问题。

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `nums = [3,2,1,5,6,4], k = 2` | `5` |
| 2 | `nums = [3,2,3,1,2,4,5,5,6], k = 4` | `4` |

数组升序排列会是 [1,2,3,4,5,6]。第 2 大对应从 0 开始的下标 6 − 2 = 4，目标值是 5。

## 03 · 先想一个直接做法

把数组从小到大排序后，返回下标 n − k 处的元素。重复值保留，每个位置都计入名次。

## 04 · 找到瓶颈

完整排序还会确定其余 n−1 个位置之间的顺序。若目标只落在分区的一侧，就没必要继续整理另一侧。

## 05 · 推导算法

<details>
<summary>查看推导 · 快速选择</summary>

全排序后取第 $k$ 大可行，但多做了对其余位置的排序。快速选择只关心第 $k$ 大所在的那一侧。
每次按基准划分后，仅递归包含目标名次的区间。第 $k$ 大对应升序数组中从 0 开始计数的下标 $n-k$。

快速选择算法是一种在未排序的数组中查找第 `k` 个最大元素或最小元素的算法。它的基本思想是每次选择一个基准元素，将数组分为两部分，左半段的元素不大于基准值，右半段的元素不小于基准值，然后根据分界位置，决定继续在左边还是右边查找，直到找到第 `k` 个最大元素。

**对照 Java 的关键语句**

1. 全排序后取第 k 大可行，但多做了对其余位置的排序。快速选择只关心第 k 大所在的那一侧。 每次按基准划分后，仅递归包含目标名次的区间。第 k 大对应升序数组中从 0 开始计数的下标 n-k。
2. 把从 1 起算的降序名次换成从 0 起算的升序下标。
3. 分界位置 j 不一定就是枢轴的最终位置。只在包含目标下标的那一段继续选择。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `nums = [3,2,1,5,6,4], k = 2`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `k = n - k` | `n=6, k=2` | `k=4` |
| `x = nums[l + r >> 1]` | `nums=[3,2,1,5,6,4], l=0, r=5` | `x=1` |
| `nums[i], nums[j] = (nums[j], nums[i])` | `nums[2]=1, j=2, nums[0]=3` | `nums[0]=1, nums[2]=3` |
| `i += 1` | `i=1` | `i=2` |
| `j -= 1` | `j=4` | `j=3` |
| 判断 `i < j` | `i=4, j=5, l=4` | `True` |
| 判断 `l == r` | `l=4, r=4` | `True` |
| 返回 `quick_sort(0, n - 1)` | `nums=[3,2,1,5,6,4], k=4, n=6` | `5` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

这里的 j 是两部分的分界，未必是基准值最终所在的下标。目标下标等于 j 时仍需保留左半段 [l,j]，不能直接返回 nums[j]。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **快速选择**。

全排序后取第 k 大可行，但多做了对其余位置的排序。快速选择只关心第 k 大所在的那一侧。 每次按基准划分后，仅递归包含目标名次的区间。第 k 大对应升序数组中从 0 开始计数的下标 n-k。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 第 k 大换算成从 0 开始的升序下标是多少？
2. 先推进左指针，找到应放右侧或等于基准的数
3. 对称地向左扫描，遇到与基准相等的值也要停
4. 左段最后一个下标是 j，目标何时落在右段？

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    private int[] nums;
    private int k;

    public int findKthLargest(int[] nums, int k) {
        this.nums = nums;
        this.k = /* TODO 1 · 第 k 大换算成从 0 开始的升序下标是多少？ */;
        return quickSort(0, nums.length - 1);
    }

    private int quickSort(int l, int r) {
        if (l == r) {
            return nums[l];
        }
        int i = l - 1, j = r + 1;
        int x = nums[(l + r) >>> 1];
        while (i < j) {
            while (/* TODO 2 · 先推进左指针，找到应放右侧或等于基准的数 */) {
            }
            while (/* TODO 3 · 对称地向左扫描，遇到与基准相等的值也要停 */) {
            }
            if (i < j) {
                int t = nums[i];
                nums[i] = nums[j];
                nums[j] = t;
            }
        }
        if (/* TODO 4 · 左段最后一个下标是 j，目标何时落在右段？ */) {
            return /* TODO 5 · 跳过左段，确保下一轮区间缩小 */;
        }
        return /* TODO 6 · 保留左段，注意 j 属于哪一段 */;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 快速选择</summary>

```java
class Solution {
    private int[] nums;
    private int k;

    public int findKthLargest(int[] nums, int k) {
        this.nums = nums;
        this.k = nums.length - k;
        return quickSort(0, nums.length - 1);
    }

    private int quickSort(int l, int r) {
        if (l == r) {
            return nums[l];
        }
        int i = l - 1, j = r + 1;
        int x = nums[(l + r) >>> 1];
        while (i < j) {
            while (nums[++i] < x) {
            }
            while (nums[--j] > x) {
            }
            if (i < j) {
                int t = nums[i];
                nums[i] = nums[j];
                nums[j] = t;
            }
        }
        if (j < k) {
            return quickSort(j + 1, r);
        }
        return quickSort(l, j);
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0215KthLargestElementInAnArray`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.topk`。题目入口 `findKthLargest`。各语言的实现编号见第 11 节。

`python3 run.py --id 215 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 34 组本地用例。

```sh
python3 run.py --id 215 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 值的第 K 大，可小根堆或快速选择。

**改错一处会怎样？** 在 Python 解法 1 中，把 `j < k` 改为 `j <= k`，两边相等时这个条件会从假变真。本地样例 5 的参数为 `[[5,-3,2],2]`，修改后得到 `5`，参考结果为 `2`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 快速选择 | 随机排列下平均时间 O(n)，平均递归栈 O(log n)。划分极不平衡时最坏时间 O(n²)，栈空间 O(n)。 |
| Java 2 · Python 2 · C++ 2 | 优先队列（小根堆） | 时间复杂度 O(n log k)，空间复杂度 O(k)。其中 n 为数组 nums 的长度。 |
| Java 3 · Python 3 · C++ 3 | 计数排序 | 时间复杂度 O(n + m)，空间复杂度 O(n)。其中 n 为数组 nums 的长度，而 m 为数组 nums 中元素的最大值。 |

## 12 · 解法与取舍

先对照 **快速选择** 与 **优先队列（小根堆）**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>快速选择 · 补充实现</summary>

```python
class Solution:
    def findKthLargest(self, nums: list[int], k: int) -> int:
        def quick_sort(l: int, r: int) -> int:
            if l == r:
                return nums[l]
            i, j = l - 1, r + 1
            x = nums[(l + r) >> 1]
            while i < j:
                while 1:
                    i += 1
                    if nums[i] >= x:
                        break
                while 1:
                    j -= 1
                    if nums[j] <= x:
                        break
                if i < j:
                    nums[i], nums[j] = nums[j], nums[i]
            if j < k:
                return quick_sort(j + 1, r)
            return quick_sort(l, j)

        n = len(nums)
        k = n - k
        return quick_sort(0, n - 1)
```

</details>

<details>
<summary>优先队列（小根堆）</summary>

快速选择平均线性，最坏可达平方。若只需第 $k$ 大，可维护大小为 $k$ 的小根堆。
扫过数组后堆中为最大的 $k$ 个数，堆顶即第 $k$ 大，时间为 $O(n log k)$。

我们可以维护一个大小为 $k$ 的小根堆 $minQ$，然后遍历数组 $nums$，将数组中的元素依次加入到小根堆中，当小根堆的大小超过 $k$ 时，我们将堆顶元素弹出，这样最终小根堆中的 $k$ 个元素就是数组中的 $k$ 个最大元素，堆顶元素就是第 $k$ 个最大元素。

</details>

<details>
<summary>计数排序</summary>

堆仍有对数因子。值域有界时，先统计每个值的出现次数，再从大到小累加次数，直到凑满 $k$。
时间与数组长度及值域上界成正比，无需比较排序。

我们可以使用计数排序的思想，统计数组 $nums$ 中每个元素出现的次数，记录在哈希表 $cnt$ 中，然后从大到小遍历元素 $i$，每次减去出现的次数 $cnt[i]$，直到 $k$ 小于等于 $0$，此时的元素 $i$ 就是数组中的第 $k$ 个最大元素。

</details>

## 13 · 面试追问

**每次选中间位置的数作为基准，能保证最坏时间是线性吗？**

<details>
<summary>展开参考思路</summary>

不能。中间位置的数未必接近中位数，反复分出极不均衡的两段会导致平方级时间。随机选择基准可以获得期望线性时间。

</details>

## 14 · 英文回答

> I convert the rank to a zero-based ascending index and partition the array. I keep only the side containing that index. The partition boundary is not necessarily the pivot’s final position.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [703 数据流中的第 K 大元素](<LT_0703_堆与TopK_数据流中的第_K_大元素.md>) | 数据流持续到来，固定大小 K 的堆 |
| [347 前 K 个高频元素](<LT_0347_堆与TopK_前_K_个高频元素.md>) | 频率排序的 TopK |
| [295 数据流的中位数](<../03_双堆与中位数/LT_0295_堆与TopK_数据流的中位数.md>) | 两堆维护左右半区和大小平衡 |
| [973 最接近原点的 K 个点](<LT_0973_堆与TopK_最接近原点的_K_个点.md>) | 按平方距离选 K 个点，不必开根号 |
| [451 根据字符出现频率排序](<LT_0451_堆与TopK_根据字符出现频率排序.md>) | 输出对象改为完整频率排序字符串 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/kth-largest-element-in-an-array/) · [美国站](https://leetcode.com/problems/kth-largest-element-in-an-array/) · [中文官方正文](https://leetcode.cn/problems/kth-largest-element-in-an-array/solutions/shu-zu-zhong-de-di-kge-zui-da-yuan-su-by-leetcod-2/)

官方正文列出 方法一：基于快速排序的选择方法、方法二：基于堆排序的选择方法。

[C++1 / C++2 / C++3 / Java1 / Java2 / Java3 / Python1 / Python2 / Python3](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0215.Kth%20Largest%20Element%20in%20an%20Array/README.md)

公司样本命中 Google、Amazon、Meta、eBay、TikTok、Alibaba。F 频率 35.83，B 覆盖 15.00，C 官方清单 20.0，T 迁移 15.0，E 学习成本 4.0。

</details>

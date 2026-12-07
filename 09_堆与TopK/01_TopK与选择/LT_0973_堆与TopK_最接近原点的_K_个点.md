# LT_0973_堆与TopK_最接近原点的_K_个点

[Java（3 解）](<LT0973KClosestPointsToOrigin.java>) · [Python（3 解）](<lt0973_k_closest_points_to_origin.py>) · [C++（3 解）](<LT0973KClosestPointsToOrigin.cpp>)

全局 **#0363 / 2000** · **47.77 分** · 中等 · 09_堆与TopK / 01_TopK与选择

中国站 973 · 美国站 973 · K Closest Points to Origin · 几何、数组、数学、分治、快速选择、排序、堆（优先队列）

## 题意与边界

给定一个数组 points ，其中 points[i] = [x i , y i ] 表示 X-Y 平面上的一个点，并且是一个整数 k ，返回离原点 (0,0) 最近的 k 个点。 

 这里，平面上两点之间的距离是 欧几里德距离 （ √(x 1 - x 2 )^(2) + (y 1 - y 2 )^(2) ）。 

 你可以按 任何顺序 返回答案。除了点坐标的顺序之外，答案 确保 是 唯一 的。

1 <= k <= points.length <= 10^(4) 
 -10^(4) < x i , y i < 10^(4)

输入 `[[[1,3],[-2,2]],1]` → `[[-2,2]]`

输入 `[[[3,3],[5,-1],[-2,4]],2]` → `[[3,3],[-2,4]]`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 自定义排序 | 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组 points 的长度。 |
| Java 2 · Python 2 · C++ 2 | 优先队列（大根堆） | 时间复杂度 O(n log k)，空间复杂度 O(k)。其中 n 为数组 points 的长度。 |
| Java 3 · Python 3 · C++ 3 | 二分查找 | 时间复杂度 O(n log M)，空间复杂度 O(n)。其中 n 为数组 points 的长度，而 M 为距离的最大值。 |

### 自定义排序

求距原点最近的 $k$ 个点。按欧氏距离排序后取前 $k$ 个即可， $n≤ 10^4$ 时 $O(n log n)$ 可接受。

我们将所有点按照与原点的距离从小到大排序，然后取前 $k$ 个点即可。

```python
class Solution:
    def kClosest(self, points: list[list[int]], k: int) -> list[list[int]]:
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        points.sort(key=lambda p: hypot(p[0], p[1]))
        return points[:k]
```

### 优先队列（大根堆）

全排序多做了后面 $n-k$ 个点的顺序。用大小为 $k$ 的大根堆只保留当前最近的 $k$ 个，时间 $O(n log k)$。

我们可以使用一个优先队列（大根堆）来维护距离原点最近的 $k$ 个点。

### 二分查找

堆仍有对数因子。距离越大则点数单调不减，可二分距离阈值，统计不超过该距离的点数是否达到 $k$，再收集所有距离 $≤$ 临界值的点。

我们注意到，随着距离的增大，点的数量是递增的。这存在一个临界值，使得在这个值之前的点的数量小于等于 $k$，而在这个值之后的点的数量大于 $k$。

因此，我们可以使用二分查找，枚举距离。每一次二分查找，我们统计出距离小于等于当前距离的点的数量，如果数量大于等于 $k$，则说明临界值在左侧，我们令右边界等于当前距离；否则，临界值在右侧，我们令左边界等于当前距禽加一。

二分查找结束后，我们只需要返回距离小于等于左边界的点即可。

## 手写时容易漏掉

- 按平方距离选 K 个点，不必开根号。

## 三语源码与本地验证

Java 类 `LT0973KClosestPointsToOrigin`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.topk`。题目入口 `kClosest`。每种语言的编号与上表一致。

`python3 run.py --id 973 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [703 数据流中的第 K 大元素](<LT_0703_堆与TopK_数据流中的第_K_大元素.md>) | 数据流持续到来，固定大小 K 的堆 |
| [692 前K个高频单词](<LT_0692_堆与TopK_前K个高频单词.md>) | 频率相同时按字典序，比较器规则要相反匹配堆顶 |
| [2099 找到和最大的长度为 K 的子序列](<LT_2099_堆与TopK_找到和最大的长度为_K_的子序列.md>) | 排序：要和最大且保持相对顺序。等价于选出值最大的 k 个下标，再按原下标排序。 n \le 1000，对下标按值排序即可。   取排序后的最后 k 个下标，再按位置升序读出元素 |
| [215 数组中的第K个最大元素](<LT_0215_堆与TopK_数组中的第K个最大元素.md>) | 值的第 K 大，可小根堆或快速选择 |
| [373 查找和最小的 K 对数字](<../02_多路归并与调度/LT_0373_堆与TopK_查找和最小的_K_对数字.md>) | 两个有序数组的笛卡尔积，用堆懒扩展候选 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/k-closest-points-to-origin/) · [美国站](https://leetcode.com/problems/k-closest-points-to-origin/) · [中文官方正文](https://leetcode.cn/problems/k-closest-points-to-origin/solutions/zui-jie-jin-yuan-dian-de-k-ge-dian-by-leetcode-sol/)

官方正文列出 方法一：排序、方法二：堆、方法三：快速选择（快速排序的思想）。

[C++1 / C++2 / C++3 / Java1 / Java2 / Java3 / Python1 / Python2 / Python3](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0973.K%20Closest%20Points%20to%20Origin/README.md)

公司样本命中 Google、Amazon、Meta。F 频率 21.87，B 覆盖 9.90，C 官方清单 0.0，T 迁移 12.0，E 学习成本 4.0。

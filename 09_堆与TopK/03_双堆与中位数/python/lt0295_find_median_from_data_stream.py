# LeetCode 295 · 数据流的中位数 / Find Median from Data Stream · Hard
# 09_堆与TopK / 03_双堆与中位数 · 全局 #37
# https://leetcode.cn/problems/find-median-from-data-stream/
# 大小根堆（优先队列）、维护有序数组，插入时二分定位、追加写入，在查询时复制排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0295.Find%20Median%20from%20Data%20Stream/README.md
# 本版依据题面条件独立编写
from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math, operator, random, re, string, sys, typing
from typing import *
from bisect import bisect_left, bisect_right, insort, insort_left, insort_right
from collections import Counter, defaultdict, deque, OrderedDict
from functools import cache, lru_cache, reduce, cmp_to_key
from heapq import heappush, heappop, heapify, heappushpop, heapreplace, nlargest, nsmallest, merge
from itertools import accumulate, chain, combinations, permutations, product, pairwise, groupby, zip_longest, repeat, count, combinations_with_replacement, islice
from math import inf, gcd, lcm, sqrt, isqrt, ceil, floor, log, log2, log10, factorial, comb, prod, atan2, pi, hypot, dist
from string import ascii_lowercase, ascii_uppercase, ascii_letters, digits
from operator import itemgetter, add, mul, xor, and_, or_

# 解法 1 · 大小根堆（优先队列）
# 动态求中位数若每次排序则过慢。用大根堆存较小一半、小根堆存较大一半，堆顶即可拼出中位数。 新元素先入大根堆再倒到小根堆，并保持小根堆大小至多大 $1$；偶数个取两顶平均，奇数个取小根堆顶。 我们可以使用两个堆来维护所有的元素，一个小根堆 $minQ$ 和一个大根堆 $maxQ$，其中小根堆 $minQ$ 存储较大的一半，大根堆 $maxQ$ 存储较小的一半。
# 调用 addNum 方法时，我们首先将元素加入到大根堆 maxQ，然后将 maxQ 的堆顶元素弹出并加入到小根堆 minQ。如果此时 minQ 的大小与 maxQ 的大小差值大于 1，我们就将 minQ 的堆顶元素弹出并加入到 maxQ。时间复杂度为 O(log n)。 调用 findMedian 方法时，如果 minQ 的大小等于 maxQ 的大小，说明元素的总数为偶数，我们就可以返回 minQ 的堆顶元素与 maxQ 的堆顶元素的平均值；否则，我们返回 minQ 的堆顶元素。时间复杂度为 O(1)。 空间复杂度 O(n)。其中 n 为元素的个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0295.Find%20Median%20from%20Data%20Stream/README.md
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

# 解法 2 · 维护有序数组，插入时二分定位
# 中位数只依赖中间两个位置。有序数组把代价放在插入时的移动上，适合查询远多于写入的场景。
# 插入 O(n)，查询 O(1)，空间 O(n)。
# 本版依据题面条件独立编写
class MedianFinderV2:
    def __init__(self): self.values=[]
    def addNum(self, num): insort(self.values,num)
    def findMedian(self):
        n=len(self.values)
        return (self.values[(n-1)//2]+self.values[n//2])/2

# 解法 3 · 追加写入，在查询时复制排序
# 持续写入只在尾部追加。在查询发生时生成时间点快照，排序后读取中间值。适合大量写、很少查的对照场景。
# 插入均摊 O(1)，查询 O(n log n)，查询临时空间 O(n)。
# 本版依据题面条件独立编写
class MedianFinderV3:
    def __init__(self): self.values=[]
    def addNum(self,num): self.values.append(num)
    def findMedian(self):
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        a=sorted(self.values); n=len(a)
        return (a[(n-1)//2]+a[n//2])/2

MedianFinder = MedianFinderV1

# LeetCode 480 · 滑动窗口中位数 / Sliding Window Median · Hard
# 配套笔记  ../LT_0480_滑动窗口_滑动窗口中位数.md
# 手算样例 1（参数列表 → 参考结果）  [[1,3,-1,-3,5,3,6,7],3] → [1.0,-1.0,-1.0,3.0,5.0,6.0]
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #524
# https://leetcode.cn/problems/sliding-window-median/
# 双优先队列（大小根堆） + 延迟删除、有序集合、枚举所有候选 (排序)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0480.Sliding%20Window%20Median/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sliding-window-median.md
from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math, operator, random, re, string, sys, typing
from random import choice, randint, randrange, shuffle, sample, uniform, getrandbits
from typing import *
from bisect import bisect_left, bisect_right, insort, insort_left, insort_right
from collections import Counter, defaultdict, deque, OrderedDict
from functools import cache, lru_cache, reduce, cmp_to_key
from heapq import heappush, heappop, heapify, heappushpop, heapreplace, nlargest, nsmallest, merge
from itertools import accumulate, chain, combinations, permutations, product, pairwise, groupby, zip_longest, repeat, count, combinations_with_replacement, islice
from math import inf, gcd, lcm, sqrt, isqrt, ceil, floor, log, log2, log10, factorial, comb, prod, atan2, pi, hypot, dist
from string import ascii_lowercase, ascii_uppercase, ascii_letters, digits
from operator import itemgetter, add, mul, xor, and_, or_
from sortedcontainers import SortedList, SortedDict, SortedSet

# 解法 1 · 双优先队列（大小根堆） + 延迟删除
# 滑动窗口中位数。每次排序窗口是 $O(nk log k)$。堆可以维护中位数，但堆不能任意删除离开窗口的元素。 对顶堆：大根堆存较小一半，小根堆存较大一半，另用哈希表延迟删除。加入、弹出后只在堆顶清理过期值，再平衡两边的有效大小。 延迟删除把「任意删」变成堆顶弹出；有效大小用计数维护，堆顶始终是当前中位数的候选。 我们可以使用两个优先队列（大小根堆）维护当前窗口中的元素，其中一个优先队列存储当前窗口中较小的一半元素，另一个优先队列存储当前窗口中较大的一半元素。这样，当前窗口的中位数就是两个优先队列的堆顶元素的平均值或其中的一个。 我们设计一个类 $MedianFinder$，用于维护当前窗口中的元素。该类包含以下方法： - `add_num(num)`：将 $num$ 加入当前窗口中。 - `find_median()`：返回当前窗口中元素的中位数。 - `remove_num(num)`：将 $num$ 从当前窗口中移除。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0480.Sliding%20Window%20Median/README.md
class MedianFinderV1:
    def __init__(self, k: int):
        # 样例 1 中的一步  k=3 → self.k=3。
        self.k = k
        self.small = []
        self.large = []
        self.delayed = defaultdict(int)
        self.small_size = 0
        self.large_size = 0

    def add_num(self, num: int):
        if not self.small or num <= -self.small[0]:
            heappush(self.small, -num)
            self.small_size += 1
        else:
            heappush(self.large, num)
            self.large_size += 1
        self.rebalance()

    def find_median(self) -> float:
        return -self.small[0] if self.k & 1 else (-self.small[0] + self.large[0]) / 2

    def remove_num(self, num: int):
        self.delayed[num] += 1
        if num <= -self.small[0]:
            self.small_size -= 1
            if num == -self.small[0]:
                self.prune(self.small)
        else:
            self.large_size -= 1
            if num == self.large[0]:
                self.prune(self.large)
        self.rebalance()

    def prune(self, pq: list[int]):
        sign = -1 if pq is self.small else 1
        while pq and sign * pq[0] in self.delayed:
            self.delayed[sign * pq[0]] -= 1
            if self.delayed[sign * pq[0]] == 0:
                self.delayed.pop(sign * pq[0])
            heappop(pq)

    def rebalance(self):
        if self.small_size > self.large_size + 1:
            heappush(self.large, -heappop(self.small))
            self.small_size -= 1
            self.large_size += 1
            self.prune(self.small)
        elif self.small_size < self.large_size:
            heappush(self.small, -heappop(self.large))
            self.large_size -= 1
            self.small_size += 1
            self.prune(self.large)


class SolutionV1:
    def medianSlidingWindow(self, nums: list[int], k: int) -> list[float]:
        finder = MedianFinderV1(k)
        for x in nums[:k]:
            finder.add_num(x)
        ans = [finder.find_median()]
        for i in range(k, len(nums)):
            finder.add_num(nums[i])
            finder.remove_num(nums[i - k])
            ans.append(finder.find_median())
        return ans

# 解法 2 · 有序集合
# 方法一的延迟删除实现较长。有序集合支持 $O(log k)$ 插入删除。左边集合存较小一半，右边存较大一半，每次先入右再把最小移到左并平衡。窗口满后读两端，再删滑出的值。 代码更短，代价是需要有序表结构。 我们可以用两个有序集合来维护当前窗口中的元素，其中有序集合 $l$ 存储当前窗口中较小的一半元素，有序集合 $r$ 存储当前窗口中较大的一半元素。 遍历数组 $nums$，对于每个元素 $x$，我们将其加入有序集合 $r$，然后将有序集合 $r$ 的最小值加入有序集合 $l$。如果有序集合 $l$ 的大小比有序集合 $r$ 的大小大于 $1$，我们将有序集合 $l$ 的最大值加入有序集合 $r$。 如果当前窗口元素总数为 $k$，大小为奇数，则有序集合 $l$ 的最大值就是中位数；如果当前窗口的大小为偶数，则有序集合 $l$ 的最大值和有序集合 $r$ 的最小值的平均值就是中位数。然后，我们将窗口的最左边元素移除，继续遍历数组。
# 时间复杂度 O(n log k)，空间复杂度 O(k)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0480.Sliding%20Window%20Median/README.md
class SolutionV2:
    def medianSlidingWindow(self, nums: list[int], k: int) -> list[float]:
        l = SortedList()
        r = SortedList()
        ans = []
        for i, x in enumerate(nums):
            r.add(x)
            l.add(r.pop(0))
            while len(l) - len(r) > 1:
                r.add(l.pop())
            j = i - k + 1
            # 边界自测  令 j 恰好等于 0，仍会进入这一分支。若改变比较符号，最小反例是什么？
            if j >= 0:
                ans.append(l[-1] if k & 1 else (l[-1] + r[0]) / 2)
                if nums[j] in l:
                    l.remove(nums[j])
                else:
                    r.remove(nums[j])
        return ans

# 解法 3 · 枚举所有候选 (排序)
# The simplest way to find the median of a window is to extract the elements, sort them, and pick the middle value(s). For each position of the sliding window, we create a copy of the current k elements, sort them, and compute the median based on whether k is odd or even.
# 时间: O(n * klog k) 空间:
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/sliding-window-median.md
class SolutionV3:
    def medianSlidingWindow(self, nums: List[int], k: int) -> List[float]:
        res = []
        for i in range(len(nums) - k + 1):
            tmp = nums[i:i + k][:]
            # 直接重排 tmp 会改变下标对应的元素。后面若需要原下标，必须另行保留。
            tmp.sort()
            if k & 1:
                res.append(tmp[k // 2])
            else:
                res.append((tmp[k // 2] + tmp[(k - 1) // 2]) / 2)
        return res

Solution = SolutionV1

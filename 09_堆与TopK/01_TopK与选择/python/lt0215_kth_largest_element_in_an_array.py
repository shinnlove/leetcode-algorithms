# LeetCode 215 · 数组中的第K个最大元素 / Kth Largest Element in an Array · Medium
# 配套笔记  ../LT_0215_堆与TopK_数组中的第K个最大元素.md
# 手算样例 1（参数列表 → 参考结果）  [[3,2,1,5,6,4],2] → 5
# 自测  [5,5,3] 的第二大仍为 5。重复元素各占一个名次，第 k 大在升序数组中的下标为 n−k。
# 09_堆与TopK / 01_TopK与选择 · 全局 #6
# https://leetcode.cn/problems/kth-largest-element-in-an-array/
# 快速选择、优先队列（小根堆）、计数排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0215.Kth%20Largest%20Element%20in%20an%20Array/README.md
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

# 解法 1 · 快速选择
# 全排序后取第 $k$ 大可行，但多做了对其余位置的排序。快速选择只关心第 $k$ 大所在的那一侧。 每次按基准划分后，仅递归包含目标名次的区间。第 $k$ 大对应升序数组中从 0 开始计数的下标 $n-k$。 快速选择算法是一种在未排序的数组中查找第 `k` 个最大元素或最小元素的算法。它的基本思想是每次选择一个基准元素，将数组分为两部分，左半段的元素不大于基准值，右半段的元素不小于基准值，然后根据分界位置，决定继续在左边还是右边查找，直到找到第 `k` 个最大元素。
# 随机排列下平均时间 O(n)，平均递归栈 O(log n)。划分极不平衡时最坏时间 O(n²)，栈空间 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0215.Kth%20Largest%20Element%20in%20an%20Array/README.md
class SolutionV1:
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
            # 1. 分界位置 j 不一定就是枢轴的最终位置。只在包含目标下标的那一段继续选择。
            if j < k:
                return quick_sort(j + 1, r)
            return quick_sort(l, j)

        n = len(nums)
        # 2. 把从 1 起算的降序名次换成从 0 起算的升序下标。
        k = n - k
        return quick_sort(0, n - 1)

# 解法 2 · 优先队列（小根堆）
# 快速选择平均线性，最坏可达平方。若只需第 $k$ 大，可维护大小为 $k$ 的小根堆。 扫过数组后堆中为最大的 $k$ 个数，堆顶即第 $k$ 大，时间为 $O(n log k)$。 我们可以维护一个大小为 $k$ 的小根堆 $minQ$，然后遍历数组 $nums$，将数组中的元素依次加入到小根堆中，当小根堆的大小超过 $k$ 时，我们将堆顶元素弹出，这样最终小根堆中的 $k$ 个元素就是数组中的 $k$ 个最大元素，堆顶元素就是第 $k$ 个最大元素。
# 时间复杂度 O(n log k)，空间复杂度 O(k)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0215.Kth%20Largest%20Element%20in%20an%20Array/README.md
class SolutionV2:
    def findKthLargest(self, nums: list[int], k: int) -> int:
        return nlargest(k, nums)[-1]

# 解法 3 · 计数排序
# 堆仍有对数因子。值域有界时，先统计每个值的出现次数，再从大到小累加次数，直到凑满 $k$。 时间与数组长度及值域上界成正比，无需比较排序。 我们可以使用计数排序的思想，统计数组 $nums$ 中每个元素出现的次数，记录在哈希表 $cnt$ 中，然后从大到小遍历元素 $i$，每次减去出现的次数 $cnt[i]$，直到 $k$ 小于等于 $0$，此时的元素 $i$ 就是数组中的第 $k$ 个最大元素。
# 时间复杂度 O(n + m)，空间复杂度 O(n)。其中 n 为数组 nums 的长度，而 m 为数组 nums 中元素的最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0215.Kth%20Largest%20Element%20in%20an%20Array/README.md
class SolutionV3:
    def findKthLargest(self, nums: list[int], k: int) -> int:
        cnt = Counter(nums)
        for i in count(max(cnt), -1):
            k -= cnt[i]
            # 边界自测  令 k 恰好等于 0，仍会进入这一分支。若改变比较符号，最小反例是什么？
            if k <= 0:
                return i

Solution = SolutionV1

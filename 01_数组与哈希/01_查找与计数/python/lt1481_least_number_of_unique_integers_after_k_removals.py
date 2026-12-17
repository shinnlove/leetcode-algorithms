# LeetCode 1481 · 不同整数的最少数目 / Least Number of Unique Integers after K Removals · Medium
# 配套笔记  ../LT_1481_数组与哈希_不同整数的最少数目.md
# 手算样例 1（参数列表 → 参考结果）  [[5,5,4],1] → 1
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1350
# https://leetcode.cn/problems/least-number-of-unique-integers-after-k-removals/
# 哈希表 + 排序、Min-堆、Bucket Sort
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1481.Least%20Number%20of%20Unique%20Integers%20after%20K%20Removals/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/least-number-of-unique-integers-after-k-removals.md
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

# 解法 1 · 哈希表 + 排序
# 去掉 $k$ 个数后希望剩下的不同整数尽量少，应优先删出现次数少的。计数后把频次升序，依次用 $k$ 抵消，无法抵消时剩余种类数为尚未删完的个数。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 arr 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1481.Least%20Number%20of%20Unique%20Integers%20after%20K%20Removals/README.md
class SolutionV1:
    def findLeastNumOfUniqueInts(self, arr: list[int], k: int) -> int:
        # 1. 样例 1 中的一步  arr=[5,5,4] → cnt={5:2,4:1}。
        cnt = Counter(arr)
        for i, v in enumerate(sorted(cnt.values())):
            k -= v
            # 2. 边界自测  令 k 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
            if k < 0:
                return len(cnt) - i
        return 0

# 解法 2 · Min-堆
# A min-heap naturally gives us access to the smallest frequency first. Instead of sorting all frequencies upfront, we can repeatedly extract the minimum frequency and try to remove that integer. This approach works similarly to sorting but uses a heap data structure for extraction.
# 时间: O(n log n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/least-number-of-unique-integers-after-k-removals.md
class SolutionV2:
    def findLeastNumOfUniqueInts(self, arr: List[int], k: int) -> int:
        freq = Counter(arr)
        heap = list(freq.values())
        heapq.heapify(heap)

        res = len(heap)
        while k > 0 and heap:
            f = heapq.heappop(heap)
            # 边界自测  令 k 恰好等于 f，仍会进入这一分支。若改变比较符号，最小反例是什么？
            if k >= f:
                k -= f
                res -= 1
        return res

# 解法 3 · Bucket Sort
# Since frequencies are bounded by the array length, we can use bucket sort to avoid comparison-based sorting. We create buckets where bucket `f` contains the count of integers with frequency `f`. Then we iterate through buckets from frequency `1` upward, removing as many complete integers as possible at each frequency level.
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/least-number-of-unique-integers-after-k-removals.md
class SolutionV3:
    def findLeastNumOfUniqueInts(self, arr: List[int], k: int) -> int:
        freq = Counter(arr)
        freq_list = [0] * (len(arr) + 1)

        for n, f in freq.items():
            # freq_list 以 f 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            freq_list[f] += 1

        res = len(freq)
        for f in range(1, len(freq_list)):
            remove = freq_list[f]
            if k >= f * remove:
                k -= f * remove
                res -= remove
            else:
                remove = k // f
                res -= remove
                break
        return res

Solution = SolutionV1

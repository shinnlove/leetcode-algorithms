# LeetCode 3092 · 最高频率的 ID / Most Frequent IDs · Medium
# 配套笔记  ../LT_3092_堆与TopK_最高频率的_ID.md
# 手算样例 1（参数列表 → 参考结果）  [[2,3,2,1],[3,2,-3,1]] → [3,3,2,2]
# 自测  检查 k 恰好为 1 以及两个候选优先级相同的情况，确认留下的是题目要求的候选。
# 09_堆与TopK / 01_TopK与选择 · 全局 #1631
# https://leetcode.cn/problems/most-frequent-ids/
# 哈希表 + 优先队列（大根堆）、哈希计数、有序集合
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3092.Most%20Frequent%20IDs/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3092.%20Most%20Frequent%20IDs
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

# 解法 1 · 哈希表 + 优先队列（大根堆）
# 动态维护每个 ID 的次数，每次操作后输出当前最大次数。 $n ≤ 10^5$，不能每次扫描。 次数可增可减，堆无法直接改旧值。把过期次数记入懒删除表，堆顶若已过期则弹出。 哈希表存真实次数，另一表记某次次数被作废的个数；每次把新次数压入大根堆并清理堆顶。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3092.Most%20Frequent%20IDs/README.md
class SolutionV1:
    def mostFrequentIDs(self, nums: list[int], freq: list[int]) -> list[int]:
        cnt = Counter()
        lazy = Counter()
        ans = []
        pq = []
        for x, f in zip(nums, freq):
            # 1. lazy 以 cnt[x] 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            lazy[cnt[x]] += 1
            cnt[x] += f
            heappush(pq, -cnt[x])
            while pq and lazy[-pq[0]] > 0:
                # 2. lazy 以 -pq[0] 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                lazy[-pq[0]] -= 1
                heappop(pq)
            # 3. 样例 1 中的一步  pq=[-3], pq[0]=-3, ans=[] → ans=[3]。
            ans.append(0 if not pq else -pq[0])
        return ans

# 解法 2 · 哈希计数、有序集合
# 时间 O(nlog n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3092.%20Most%20Frequent%20IDs
from sortedcontainers import SortedDict


class SolutionV2:
  def mostFrequentIDs(self, nums: list[int], freq: list[int]) -> list[int]:
    ans = []
    numCount = collections.Counter()  # {num: freq}
    freqCount = SortedDict()  # {num's freq: freq}

    for num, f in zip(nums, freq):
      if numCount[num] > 0:
        numFreq = numCount[num]
        # freqCount 以 numFreq 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
        freqCount[numFreq] -= 1
        if freqCount[numFreq] == 0:
          del freqCount[numFreq]
      newFreq = numCount[num] + f
      if newFreq == 0:
        del numCount[num]
      else:
        numCount[num] = newFreq
        freqCount[newFreq] = freqCount.get(newFreq, 0) + 1
      ans.append(freqCount.peekitem(-1)[0] if freqCount else 0)

    return ans

Solution = SolutionV1

from sortedcontainers import SortedDict, SortedSet, SortedList

# 解法 3 · 堆
# 时间 O(nlogn)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/most-frequent-ids.cpp
# Time:  O(nlogn)
# Space: O(n)

import collections
import itertools
import heapq


# heap
class SolutionV3(object):
    def mostFrequentIDs(self, nums, freq):
        """
        :type nums: List[int]
        :type freq: List[int]
        :rtype: List[int]
        """
        result = []
        cnt = collections.Counter()
        max_heap = []
        for x, f in zip(nums, freq):
            cnt[x] += f
            heapq.heappush(max_heap, (-cnt[x], x))
            while max_heap and -max_heap[0][0] != cnt[max_heap[0][1]]:
                heapq.heappop(max_heap)
            result.append(-max_heap[0][0] if max_heap else 0)
        return result


# Time:  O(nlogn)
# Space: O(n)
import collections
import itertools
from sortedcontainers import SortedList


# sorted list

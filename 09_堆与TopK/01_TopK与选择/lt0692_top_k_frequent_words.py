# LeetCode 692 · 前K个高频单词 / Top K Frequent Words · Medium
# 09_堆与TopK / 01_TopK与选择 · 全局 #383
# https://leetcode.cn/problems/top-k-frequent-words/
# 哈希表 + 排序、桶排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0692.Top%20K%20Frequent%20Words/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/692.%20Top%20K%20Frequent%20Words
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
# 要频率最高的 $k$ 个词，频率相同按字典序。堆可以 $O(n log k)$，词数不大时全排序更直接。 计数后按 $(-\text{次数}, \text{单词})$ 排序，取前 $k$ 个键。 我们可以用一个哈希表 $cnt$ 记录每一个单词出现的次数，然后对哈希表中的键值对按照值进行排序，如果值相同，按照键进行排序。 最后取出前 $k$ 个键即可。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为单词的个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0692.Top%20K%20Frequent%20Words/README.md
class SolutionV1:
    def topKFrequent(self, words: list[str], k: int) -> list[str]:
        cnt = Counter(words)
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        return sorted(cnt, key=lambda x: (-cnt[x], x))[:k]

# 解法 2 · 桶排序
# 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/692.%20Top%20K%20Frequent%20Words
from dataclasses import dataclass


@dataclass(frozen=True)
class TV2:
  word: str
  freq: int

  def __lt__(self, other):
    if self.freq == other.freq:
      return self.word > other.word
    return self.freq < other.freq


class SolutionV2:
  def topKFrequent(self, words: list[str], k: int) -> list[str]:
    ans = []
    heap = []

    for word, freq in collections.Counter(words).items():
      heapq.heappush(heap, TV2(word, freq))
      if len(heap) > k:
        # 取出当前优先级最高的候选，后续更新可能产生新的候选。
        heapq.heappop(heap)

    while heap:
      ans.append(heapq.heappop(heap).word)

    return ans[::-1]

Solution = SolutionV1



# 解法 3 · 桶排序 Solution
# 候选集合按堆顶顺序处理；每次弹出后，只把本轮新增的候选放回堆。先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
# 时间 O(n + klogk) ~ O(n + nlogn)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/top-k-frequent-words.cpp
import collections
import heapq
from random import randint
class SolutionV3(object):
    def topKFrequent(self, words, k):
        """
        :type words: List[str]
        :type k: int
        :rtype: List[str]
        """
        counts = collections.Counter(words)
        buckets = [[] for _ in range(len(words)+1)]
        for word, count in counts.items():
            buckets[count].append(word)
        pairs = []
        for i in reversed(range(len(words))):
            for word in buckets[i]:
                pairs.append((-i, word))
            if len(pairs) >= k:
                break
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        pairs.sort()
        return [pair[1] for pair in pairs[:k]]


# time: O(nlogn)
# space: O(n)

from collections import Counter



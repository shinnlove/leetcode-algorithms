# 学习笔记：../LT_0692_堆与TopK_前K个高频单词.md
# LeetCode 692 · 前K个高频单词 / Top K Frequent Words · Medium
# 09_堆与TopK / 01_TopK与选择 · 全局 #383
# https://leetcode.cn/problems/top-k-frequent-words/
# 哈希表 + 排序、哈希表 + 小顶堆、频次分桶 + 候选排序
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
# 统计次数后，按次数从多到少、同频按单词从小到大排列。
# 平均时间 O(n + U log U)，空间 O(U)，U 为不同词数，忽略词长。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0692.Top%20K%20Frequent%20Words/README.md
class SolutionV1:
    def topKFrequent(self, words: list[str], k: int) -> list[str]:
        # 1. 词是键，次数是值。计数完成后再按频率排序，保证比较过程中优先级不变。
        cnt = Counter(words)
        # 2. 只对不同的词排序。先比次数，越多越靠前。同频按单词升序。
        return sorted(cnt, key=lambda x: (-cnt[x], x))[:k]

# 解法 2 · 哈希表 + 小顶堆
# 堆中保留暂时领先的 k 个不同单词。每轮多放一个，再剔除频率最低、同频时字典序最大的词。
# 平均时间 O(n + U log(k + 1))，空间 O(U + k)，U 为不同词数，忽略词长。
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/692.%20Top%20K%20Frequent%20Words
from dataclasses import dataclass

@dataclass(frozen=True)
class TV2:
  word: str
  freq: int

  # 1. 先定义淘汰顺序。paris 与 shanghai 同频时，堆顶应当先取出 shanghai。
  def __lt__(self, other):
    if self.freq == other.freq:
      return self.word > other.word
    return self.freq < other.freq

class SolutionV2:
  def topKFrequent(self, words: list[str], k: int) -> list[str]:
    ans = []
    heap = []

    # 2. 每个不同单词只入堆一次。超过 k 个就移除最弱的一项，入选者始终不超过 k 个。
    for word, freq in collections.Counter(words).items():
      heapq.heappush(heap, TV2(word, freq))
      if len(heap) > k:
        heapq.heappop(heap)

    # 3. 每次取出的都是剩余候选中排名最低的单词，直接遍历堆不能得到相同顺序。
    while heap:
      ans.append(heapq.heappop(heap).word)

    # 4. 切片步长 −1 产生逆序的新列表。
    return ans[::-1]

Solution = SolutionV1

# 解法 3 · 频次分桶 + 候选排序
# 按频率分组，降序取整桶。凑够 k 个后排序候选，再从其中取前 k 名。
# 平均时间 O(n + B log B)，空间 O(n)，B 为含边界同频词的候选数，忽略词长。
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
        # 1. 词频取值为 1 到 n，分配 n+1 个桶，让下标等于词频。
        buckets = [[] for _ in range(len(words)+1)]
        for word, count in counts.items():
            buckets[count].append(word)
        pairs = []
        # 2. 从频率 n 开始，否则所有词相同时会跳过唯一的非空桶。跨过 k 的最后一桶要完整保留。
        for i in range(len(words), 0, -1):
            for word in buckets[i]:
                pairs.append((-i, word))
            if len(pairs) >= k:
                break
        # 3. 同频的边界可能落在桶内。以负频率和单词为排序键，再截取前 k 个。
        pairs.sort()
        return [pair[1] for pair in pairs[:k]]

from collections import Counter

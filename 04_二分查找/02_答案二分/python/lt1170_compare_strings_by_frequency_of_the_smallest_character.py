# LeetCode 1170 · 比较字符串最小字母出现频次 / Compare Strings by Frequency of the Smallest Character · Medium
# 配套笔记  ../LT_1170_二分查找_比较字符串最小字母出现频次.md
# 手算样例 1（参数列表 → 参考结果）  [["cbd"],["zaaaz"]] → [1]
# 自测  选两个相邻候选值检验可行性。判断从假到真还是从真到假，再决定最终取哪一侧的边界。
# 04_二分查找 / 02_答案二分 · 全局 #1788
# https://leetcode.cn/problems/compare-strings-by-frequency-of-the-smallest-character/
# 排序 + 二分查找、排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1170.Compare%20Strings%20by%20Frequency%20of%20the%20Smallest%20Character/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1170.%20Compare%20Strings%20by%20Frequency%20of%20the%20Smallest%20Character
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

# 解法 1 · 排序 + 二分查找
# 每个查询要数 $words$ 中 $f$ 值严格更大的个数。对每个查询扫描全部 $words$ 为 $O(qn)$。先把每个 $f(w)$ 算出并排序，查询时二分第一个大于 $f(q)$ 的位置，右侧长度即为答案。 $f$ 只依赖最小字母的次数，对短串线性可求。
# 时间复杂度 O((n + q)M)，空间复杂度 O(n)。其中 n 和 q 分别是数组 words 和 queries 的长度，而 M 是字符串的最大长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1170.Compare%20Strings%20by%20Frequency%20of%20the%20Smallest%20Character/README.md
class SolutionV1:
    def numSmallerByFrequency(self, queries: list[str], words: list[str]) -> list[int]:
        def f(s: str) -> int:
            # 样例 1 中的一步  s="zaaaz" → cnt={"z":2,"a":3}。
            cnt = Counter(s)
            return next(cnt[c] for c in ascii_lowercase if cnt[c])

        n = len(words)
        nums = sorted(f(w) for w in words)
        # 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
        return [n - bisect_right(nums, f(q)) for q in queries]

# 解法 2 · 排序
# 时间 O(sort)，空间 O(sort)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1170.%20Compare%20Strings%20by%20Frequency%20of%20the%20Smallest%20Character
class SolutionV2:
  def numSmallerByFrequency(
      self,
      queries: list[str],
      words: list[str],
  ) -> list[int]:
    ans = []
    wordsFreq = sorted([word.count(min(word)) for word in words])

    for q in queries:
      count = q.count(min(q))
      index = bisect.bisect(wordsFreq, count)
      ans.append(len(words) - index)

    return ans

Solution = SolutionV1



# 解法 3 · 二分查找、排序
# 与首解相比，省去散列表、递归调用。 搜索区间每轮缩短到一侧，核对源码中等号归属以及最终返回的是下标还是插入点。先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
# 时间 O((m + n)logn), m is the number of queries, n is the number of words，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/compare-strings-by-frequency-of-the-smallest-character.cpp
# Time:  O((m + n)logn), m is the number of queries, n is the number of words
# Space: O(n)

import bisect


class SolutionV3(object):
    def numSmallerByFrequency(self, queries, words):
        """
        :type queries: List[str]
        :type words: List[str]
        :rtype: List[int]
        """
        words_freq = sorted(word.count(min(word)) for word in words)
        # 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
        return [len(words)-bisect.bisect_right(words_freq, query.count(min(query))) \
                for query in queries]

# LeetCode 2190 · 数组中紧跟 key 之后出现最频繁的数字 / Most Frequent Number Following Key In an Array · Easy
# 01_数组与哈希 / 01_查找与计数 · 全局 #1918
# https://leetcode.cn/problems/most-frequent-number-following-key-in-an-array/
# 遍历计数
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2190.Most%20Frequent%20Number%20Following%20Key%20In%20an%20Array/README.md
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

# 解法 1 · 遍历计数
# 统计每个紧跟在 $key$ 之后的值出现次数，返回最频繁者（保证唯一）。一次扫描相邻对即可。 对 $nums$ 的相邻对，若左元等于 $key$ 则给右元计数，并维护当前最大值对应的答案。 哈希表大小不超过值域。
# 时间复杂度 O(n)，空间复杂度 O(M)。其中 n 和 M 分别为数组 nums 的长度和数组 nums 中元素的最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2190.Most%20Frequent%20Number%20Following%20Key%20In%20an%20Array/README.md
class SolutionV1:
    def mostFrequent(self, nums: list[int], key: int) -> int:
        cnt = Counter()
        ans = mx = 0
        for a, b in pairwise(nums):
            if a == key:
                cnt[b] += 1
                if mx < cnt[b]:
                    mx = cnt[b]
                    ans = b
        return ans

Solution = SolutionV1

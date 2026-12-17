# LeetCode 3781 · 二进制交换后的最大分数 / Maximum Score After Binary Swaps · Medium
# 配套笔记  ../LT_3781_堆与TopK_二进制交换后的最大分数.md
# 手算样例 1（参数列表 → 参考结果）  [[2,1,5,2,3],"01010"] → 7
# 自测  检查 k 恰好为 1 以及两个候选优先级相同的情况，确认留下的是题目要求的候选。
# 09_堆与TopK / 01_TopK与选择 · 全局 #1726
# https://leetcode.cn/problems/maximum-score-after-binary-swaps/
# 优先队列（大根堆）
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3781.Maximum%20Score%20After%20Binary%20Swaps/README.md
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

# 解法 1 · 优先队列（大根堆）
# `1` 只能与左边的 `0` 交换，因而每个 `1` 可以取到它出现时堆中尚未被取走的最大值。从左到右把 $nums[i]$ 放入大根堆，遇到 `1` 就取出当前堆顶加入答案。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3781.Maximum%20Score%20After%20Binary%20Swaps/README.md
class SolutionV1:
    def maximumScore(self, nums: list[int], s: str) -> int:
        ans = 0
        pq = []
        for x, c in zip(nums, s):
            # 样例 1 中的一步  pq=[], x=2 → pq=[-2]。
            heappush(pq, -x)
            if c == "1":
                ans -= heappop(pq)
        return ans

Solution = SolutionV1

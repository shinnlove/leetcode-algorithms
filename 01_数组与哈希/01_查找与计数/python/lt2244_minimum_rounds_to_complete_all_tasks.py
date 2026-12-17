# LeetCode 2244 · 完成所有任务需要的最少轮数 / Minimum Rounds to Complete All Tasks · Medium
# 配套笔记  ../LT_2244_数组与哈希_完成所有任务需要的最少轮数.md
# 手算样例 1（参数列表 → 参考结果）  [[2,2,3,3,2,4,4,4,4,4]] → 4
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1581
# https://leetcode.cn/problems/minimum-rounds-to-complete-all-tasks/
# 哈希表
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2244.Minimum%20Rounds%20to%20Complete%20All%20Tasks/README.md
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

# 解法 1 · 哈希表
# 每轮只能完成 $2$ 或 $3$ 个相同难度的任务，求最少轮数。不同难度互不影响，先按难度计数。某个难度出现 $1$ 次则无法完成。 出现 $v ≥ 2$ 次时，应尽量每轮做 $3$ 个： $⌊ v/3 ⌋$ 轮，若有余数再加一轮（余 $1$ 时把一组 $3$ 拆成两个 $2$）。对各难度求和。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 tasks 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2244.Minimum%20Rounds%20to%20Complete%20All%20Tasks/README.md
class SolutionV1:
    def minimumRounds(self, tasks: list[int]) -> int:
        cnt = Counter(tasks)
        ans = 0
        for v in cnt.values():
            if v == 1:
                return -1
            # 样例 1 中的一步  ans=0, v=3 → ans=1。
            ans += v // 3 + (v % 3 != 0)
        return ans

Solution = SolutionV1

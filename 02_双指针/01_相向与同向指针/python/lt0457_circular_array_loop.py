# LeetCode 457 · 环形数组是否存在循环 / Circular Array Loop · Medium
# 配套笔记  ../LT_0457_双指针_环形数组是否存在循环.md
# 手算样例 1（参数列表 → 参考结果）  [[2,-1,1,2,2]] → true
# 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
# 02_双指针 / 01_相向与同向指针 · 全局 #1184
# https://leetcode.cn/problems/circular-array-loop/
# 题解实现
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0457.Circular%20Array%20Loop/README.md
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

# 解法 1 · 逐项维护状态
# 在环形数组上按步长跳，求是否存在长度大于 $1$ 的同向环。记录整条路径集合需要额外空间，且 $n$ 不大但要排除自环与变向。 对每个起点快慢指针同向追逐：符号乘积为正保证同向。相遇后若下一步不是自身则找到环。沿途走过的位置置 $0$，之后不再作为起点。 置 $0$ 相当于染色，避免在无环链上反复出发；自环用 $slow\ne next(slow)$ 排除。
# 快慢指针沿同向边判环。标记已结算路径总 O(n)，辅助 O(1)；若不作消除标记，不同起点重走可达 O(n²)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0457.Circular%20Array%20Loop/README.md
class SolutionV1:
    def circularArrayLoop(self, nums: list[int]) -> bool:
        n = len(nums)

        def next(i):
            return (i + nums[i] % n + n) % n

        for i in range(n):
            if nums[i] == 0:
                continue
            slow, fast = i, next(i)
            while nums[slow] * nums[fast] > 0 and nums[slow] * nums[next(fast)] > 0:
                if slow == fast:
                    if slow != next(slow):
                        return True
                    break
                slow, fast = next(slow), next(next(fast))
            j = i
            while nums[j] * nums[next(j)] > 0:
                nums[j] = 0
                j = next(j)
        return False

Solution = SolutionV1

# LeetCode 1823 · 找出游戏的获胜者 / Find the Winner of the Circular Game · Medium
# 06_栈与队列 / 01_栈队列与解析 · 全局 #883
# https://leetcode.cn/problems/find-the-winner-of-the-circular-game/
# 题解实现
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1823.Find%20the%20Winner%20of%20the%20Circular%20Game/README.md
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

# 解法 1 · 约瑟夫问题递推
# $n$ 个人围成一圈，每次数 $k$ 个淘汰一人，求最后剩下的编号。 $n≤ 500$，直接模拟链表或队列可以通过，但每次数 $k$ 步的朴素实现偏慢，也未利用递推结构。 第 $n$ 轮的赢家可由 $n-1$ 人时的赢家推出：在剩下 $n-1$ 人的编号上加 $k$ 再对 $n$ 取模（模 $0$ 视为 $n$）。边界 $n=1$ 时答案为 $1$。按此递推或递归即可 $O(n)$ 求得。
# 约瑟夫递推 n 步，时间 O(n)，循环写法 O(1) 空间，递归写法占 O(n) 栈。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1823.Find%20the%20Winner%20of%20the%20Circular%20Game/README.md
class SolutionV1:
    def findTheWinner(self, n: int, k: int) -> int:
        if n == 1:
            return 1
        ans = (k + self.findTheWinner(n - 1, k)) % n
        return n if ans == 0 else ans

Solution = SolutionV1

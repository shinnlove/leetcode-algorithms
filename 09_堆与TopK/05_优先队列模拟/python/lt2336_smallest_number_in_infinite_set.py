# LeetCode 2336 · 无限集中的最小数字 / Smallest Number in Infinite Set · Medium
# 配套笔记  ../LT_2336_堆与TopK_无限集中的最小数字.md
# 递增游标加回收小根堆与去重集合。
# 自测  两个事件在同一时刻发生时，哪一步先执行？比较器需要覆盖题面规定的次级顺序。
# 09_堆与TopK / 05_优先队列模拟 · 全局 #292
# https://leetcode.cn/problems/smallest-number-in-infinite-set/
# 有序集合 + 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2336.Smallest%20Number%20in%20Infinite%20Set/README.md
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

# 解法 1 · 有序集合 + 模拟
# 集合初值为全体正整数，但操作次数与数值均不超过 $1000$，实际只会触及 $[1,1000]$。 用有序集合存放当前仍在的数。弹出即删最小元，加回即插入；有序性保证每次 $O(log n)$ 取得最小值。 我们注意到，题目中集合的元素范围是 $[1, 1000]$，并且我们需要支持的操作有： - `popSmallest`：弹出集合中的最小元素 - `addBack`：向集合中添加元素 因此，我们可以使用有序集合来模拟，不妨记有序集合为 $s$，集合中的元素为 $s_1, s_2, …, s_n$，其中 $n$ 为有序集合中的元素个数。本题中 $n ≤ 1000$。
# 我们在初始化时，将 [1, 1000] 中的所有元素加入有序集合中。时间复杂度 O(n log n)。 在 popSmallest 操作中，我们只需要弹出有序集合中的第一个元素即可。单次操作时间复杂度 O(log n)。 在 addBack 操作中，我们只需要将元素加入有序集合中即可。单次操作时间复杂度 O(log n)。 空间复杂度 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2336.Smallest%20Number%20in%20Infinite%20Set/README.md
class SmallestInfiniteSetV1:
    def __init__(self):
        self.s = SortedSet(range(1, 1001))

    def popSmallest(self) -> int:
        x = self.s[0]
        self.s.remove(x)
        return x

    def addBack(self, num: int) -> None:
        self.s.add(num)


# Your SmallestInfiniteSetV1 object will be instantiated and called as such:
# obj = SmallestInfiniteSetV1()
# param_1 = obj.popSmallest()
# obj.addBack(num)

SmallestInfiniteSet = SmallestInfiniteSetV1

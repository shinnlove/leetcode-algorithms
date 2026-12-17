# LeetCode 2211 · 统计道路上的碰撞次数 / Count Collisions on a Road · Medium
# 配套笔记  ../LT_2211_栈与队列_统计道路上的碰撞次数.md
# 手算样例 1（参数列表 → 参考结果）  ["RLRSLL"] → 5
# 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
# 06_栈与队列 / 01_栈队列与解析 · 全局 #1862
# https://leetcode.cn/problems/count-collisions-on-a-road/
# 脑筋急转弯
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2211.Count%20Collisions%20on%20a%20Road/README.md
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

# 解法 1 · 脑筋急转弯
# 相向而行记 $2$ 次碰撞，与静止车相撞记 $1$ 次，最终所有会相遇的车都停下。 $n ≤ 10^5$，不宜逐步模拟每对碰撞。 前缀中一直向左开的车左边没有障碍，后缀中一直向右开的车右边没有障碍，这两段永远不会撞上。去掉它们之后，中间剩下的每个非静止车最终都会停下来，各贡献 $1$。 因此先剥去前缀 $L$ 与后缀 $R$，再统计剩余串中非 $S$ 的个数。
# 时间复杂度 O(n)，空间复杂度 O(n) 或 O(1)。其中 n 是字符串 directions 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2211.Count%20Collisions%20on%20a%20Road/README.md
class SolutionV1:
    def countCollisions(self, directions: str) -> int:
        s = directions.lstrip("L").rstrip("R")
        return len(s) - s.count("S")

Solution = SolutionV1

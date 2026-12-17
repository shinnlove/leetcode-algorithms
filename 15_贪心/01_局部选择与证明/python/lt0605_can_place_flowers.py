# LeetCode 605 · 种花问题 / Can Place Flowers · Easy
# 配套笔记  ../LT_0605_贪心_种花问题.md
# 当前位置和两邻位都空才种花。
# 手算样例 1（参数列表 → 参考结果）  [[1,0,0,0,1],1] → true
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #151
# https://leetcode.cn/problems/can-place-flowers/
# 贪心
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0605.Can%20Place%20Flowers/README.md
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

# 解法 1 · 贪心
# 花不能与已有花相邻，且需判断能否放下 $n$ 朵。枚举所有放置子集时，花坛长度可达 $2× 10^4$，不可行。 能放则尽早放不会妨碍后面更多位置。两端补 $0$ 后，连续三位和为 $0$ 即可种下；种完看剩余 $n$ 是否非正。 我们直接遍历数组 $flowerbed$，对于每个位置 $i$，如果 $flowerbed[i]=0$，并且其左右相邻位置都为 $0$，则我们可以在该位置种花，否则不能。最后我们统计可以种下的花的数量，如果其不小于 $n$，则返回 $true$，否则返回 $false$。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 flowerbed 的长度。我们只需要遍历数组一次。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0600-0699/0605.Can%20Place%20Flowers/README.md
class SolutionV1:
    def canPlaceFlowers(self, flowerbed: list[int], n: int) -> bool:
        # 样例 1 中的一步  flowerbed=[1,0,0,0,1] → flowerbed=[0,1,0,0,0,1,0]。
        flowerbed = [0] + flowerbed + [0]
        for i in range(1, len(flowerbed) - 1):
            if sum(flowerbed[i - 1 : i + 2]) == 0:
                flowerbed[i] = 1
                n -= 1
        return n <= 0

Solution = SolutionV1

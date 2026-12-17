# LeetCode 1323 · 6 和 9 组成的最大数字 / Maximum 69 Number · Easy
# 配套笔记  ../LT_1323_贪心_6_和_9_组成的最大数字.md
# 手算样例 1（参数列表 → 参考结果）  [9669] → 9969
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #842
# https://leetcode.cn/problems/maximum-69-number/
# 贪心
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1323.Maximum%2069%20Number/README.md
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
# 只能把 $6$ 改成 $9$，改一处后要让数值最大。高位的提升大于低位，因此把最左边的 $6$ 换成 $9$ 即可；若没有 $6$，原数已是最大。字符串上只替换首次出现的 `'6'` 与这一观察一致。 我们将数组转换为字符串，然后从左到右遍历字符串，找到第一个出现的 $6$，将其替换为 $9$，然后返回转换后的字符串对应的整数即可。
# 时间复杂度 O(log num)，空间复杂度 O(log num)。其中 num 为给定的整数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1323.Maximum%2069%20Number/README.md
class SolutionV1:
    def maximum69Number(self, num: int) -> int:
        return int(str(num).replace("6", "9", 1))

Solution = SolutionV1

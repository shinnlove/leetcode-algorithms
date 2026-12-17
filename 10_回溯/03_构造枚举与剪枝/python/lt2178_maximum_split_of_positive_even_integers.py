# LeetCode 2178 · 拆分成最多数目的正偶数之和 / Maximum Split of Positive Even Integers · Medium
# 配套笔记  ../LT_2178_回溯_拆分成最多数目的正偶数之和.md
# 手算样例 1（参数列表 → 参考结果）  [12] → [2,4,6]
# 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
# 10_回溯 / 03_构造枚举与剪枝 · 全局 #1533
# https://leetcode.cn/problems/maximum-split-of-positive-even-integers/
# 贪心
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2178.Maximum%20Split%20of%20Positive%20Even%20Integers/README.md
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
# 把偶数和拆成尽可能多的互异正偶数。奇数和无法拆。若预留较大的数，会减少个数。 从 $2,4,6,\ldots$ 依次取出，直到剩余不足下一个偶数，把余数加到最后一项。最后一项因此可能变大，但仍与前面互异，因为余数小于下一个未取偶数。 奇数直接返回空列表。
# 时间复杂度 O(√{finalSum})，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2178.Maximum%20Split%20of%20Positive%20Even%20Integers/README.md
class SolutionV1:
    def maximumEvenSplit(self, finalSum: int) -> list[int]:
        if finalSum & 1:
            return []
        ans = []
        i = 2
        # 1. 边界自测  令 i 恰好等于 finalSum，仍会进入循环体。若改变比较符号，最小反例是什么？
        while i <= finalSum:
            finalSum -= i
            # 2. 样例 1 中的一步  i=2, ans=[] → ans=[2]。
            ans.append(i)
            i += 2
        ans[-1] += finalSum
        return ans

Solution = SolutionV1

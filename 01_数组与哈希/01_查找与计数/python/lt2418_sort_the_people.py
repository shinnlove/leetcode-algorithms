# LeetCode 2418 · 按身高排序 / Sort the People · Easy
# 配套笔记  ../LT_2418_数组与哈希_按身高排序.md
# 手算样例 1（参数列表 → 参考结果）  [["Mary","John","Emma"],[180,165,170]] → ["Mary","Emma","John"]
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #927
# https://leetcode.cn/problems/sort-the-people/
# 排序、题解实现
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2418.Sort%20the%20People/README.md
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

# 解法 1 · 排序
# $n ≤ 10^3$，按身高降序排列姓名即可。身高互不相同，排序关键字唯一。为保持姓名与身高对应，对下标按 $heights$ 降序排序，再按下标取姓名。 根据题目描述，我们可以创建一个长度为 $n$ 的下标数组 $idx$，其中 $idx[i]=i$。然后我们对 $idx$ 中的每个下标按照 $heights$ 中对应的身高降序排序，最后遍历排序后的 $idx$ 中的每个下标 $i$，将 $names[i]$ 加入答案数组即可。 我们也可以创建一个长度为 $n$ 的数组 $arr$，数组中每个元素是一个二元组 $(heights[i], i)$，然后我们对 $arr$ 按照身高降序排序。最后遍历排序后的 $arr$ 中的每个元素 $(heights[i], i)$，将 $names[i]$ 加入答案数组即可。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 names 和 heights 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2418.Sort%20the%20People/README.md
class SolutionV1:
    def sortPeople(self, names: list[str], heights: list[int]) -> list[str]:
        # 样例 1 中的一步  heights=[180,165,170] → idx=[0,1,2]。
        idx = list(range(len(heights)))
        idx.sort(key=lambda i: -heights[i])
        return [names[i] for i in idx]

# 解法 2 · 排序
# 方法一已用下标数组完成排序。也可以把身高与姓名绑成二元组后按身高降序排序，省去显式下标数组，语义相同。
# 排序主导 O(n log n) 时间，计数、结果缓冲与排序工作空间保守上界 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2400-2499/2418.Sort%20the%20People/README.md
class SolutionV2:
    def sortPeople(self, names: list[str], heights: list[int]) -> list[str]:
        return [name for _, name in sorted(zip(heights, names), reverse=True)]

Solution = SolutionV1

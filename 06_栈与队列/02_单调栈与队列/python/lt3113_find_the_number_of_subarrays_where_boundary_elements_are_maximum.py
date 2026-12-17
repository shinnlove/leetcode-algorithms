# LeetCode 3113 · 边界元素是最大值的子数组数目 / Find the Number of Subarrays Where Boundary Elements Are Maximum · Hard
# 配套笔记  ../LT_3113_栈与队列_边界元素是最大值的子数组数目.md
# 手算样例 1（参数列表 → 参考结果）  [[1,4,3,3,2]] → 6
# 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
# 06_栈与队列 / 02_单调栈与队列 · 全局 #1968
# https://leetcode.cn/problems/find-the-number-of-subarrays-where-boundary-elements-are-maximum/
# 单调栈
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3113.Find%20the%20Number%20of%20Subarrays%20Where%20Boundary%20Elements%20Are%20Maximum/README.md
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

# 解法 1 · 单调栈
# 合法子数组要求两端相等且为区间最大值。枚举两端再检查中间最大值，时间为 $O(n^2)$，在 $n$ 较大时偏慢。 以当前值 $x$ 为两端时，中间不能出现更大的数。从左扫描时，上一个更大元素会隔断所有以 $x$ 为右端的更长段。 维护单调递减栈，栈中记录值及其连续可延伸次数。弹出所有小于 $x$ 的段后，若栈顶等于 $x$ 则次数加一，否则新开一段。每次把栈顶次数加入答案，即统计了全部以 $x$ 为右边界的合法子数组。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3100-3199/3113.Find%20the%20Number%20of%20Subarrays%20Where%20Boundary%20Elements%20Are%20Maximum/README.md
class SolutionV1:
    def numberOfSubarrays(self, nums: list[int]) -> int:
        stk = []
        ans = 0
        for x in nums:
            # 1. 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
            while stk and stk[-1][0] < x:
                stk.pop()
            if not stk or stk[-1][0] > x:
                # 2. 样例 1 中的一步  x=1, stk=[] → stk=[[1,1]]。
                stk.append([x, 1])
            else:
                stk[-1][1] += 1
            ans += stk[-1][1]
        return ans

Solution = SolutionV1

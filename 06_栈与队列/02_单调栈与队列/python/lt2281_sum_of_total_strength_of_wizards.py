# LeetCode 2281 · 巫师的总力量和 / Sum of Total Strength of Wizards · Hard
# 配套笔记  ../LT_2281_栈与队列_巫师的总力量和.md
# 手算样例 1（参数列表 → 参考结果）  [[1,3,1,2]] → 44
# 自测  用两个相等元素检查出栈或出队条件。比较符号是否含等号会决定哪个下标继续作为候选。
# 06_栈与队列 / 02_单调栈与队列 · 全局 #1455
# https://leetcode.cn/problems/sum-of-total-strength-of-wizards/
# 单调栈 + 前缀和
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2281.Sum%20of%20Total%20Strength%20of%20Wizards/README.md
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

# 解法 1 · 单调栈 + 前缀和
# 子数组强度是「最小值乘上子数组和」，要求和。 $n ≤ 10^5$，枚举子数组不可行。把贡献按最小值位置拆开：对每个 $i$，找到它作为严格最小（左侧大于等于、右侧严格大于）的管辖区间 $[l,r]$，再乘上这些子数组的和的总和。 单调栈求出 $left[i]$、 $right[i]$。子数组和的区间求和可用前缀和的前缀和 $ss$ 在常数时间算：右侧各段和乘左段个数，减去左侧各段和乘右段个数。最后乘 $strength[i]$ 累加取模。
# 单调栈计算左右边界，双层前缀和累计区间贡献。时间和辅助空间 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2281.Sum%20of%20Total%20Strength%20of%20Wizards/README.md
class SolutionV1:
    def totalStrength(self, strength: list[int]) -> int:
        n = len(strength)
        # 1. 样例 1 中的一步  n=4 → left=[-1,-1,-1,-1]。
        left = [-1] * n
        right = [n] * n
        stk = []
        for i, v in enumerate(strength):
            # 2. 相等时是否移除旧候选由比较符号决定。把连续两个相等值代入这里自测。
            while stk and strength[stk[-1]] >= v:
                stk.pop()
            if stk:
                left[i] = stk[-1]
            stk.append(i)
        stk = []
        for i in range(n - 1, -1, -1):
            while stk and strength[stk[-1]] > strength[i]:
                stk.pop()
            if stk:
                right[i] = stk[-1]
            stk.append(i)

        ss = list(accumulate(list(accumulate(strength, initial=0)), initial=0))
        mod = int(1e9) + 7
        ans = 0
        for i, v in enumerate(strength):
            l, r = left[i] + 1, right[i] - 1
            a = (ss[r + 2] - ss[i + 1]) * (i - l + 1)
            b = (ss[i + 1] - ss[l]) * (r - i + 1)
            ans = (ans + (a - b) * v) % mod
        return ans

Solution = SolutionV1

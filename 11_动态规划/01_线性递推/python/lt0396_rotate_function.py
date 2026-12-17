# LeetCode 396 · 旋转函数 / Rotate Function · Medium
# 配套笔记  ../LT_0396_动态规划_旋转函数.md
# 手算样例 1（参数列表 → 参考结果）  [[4,3,2,6]] → 26
# 自测  把输入缩到只能发生一次转移，先写出最小状态，再核对第一轮依赖的下标。
# 11_动态规划 / 01_线性递推 · 全局 #621
# https://leetcode.cn/problems/rotate-function/
# 题解实现
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0396.Rotate%20Function/README.md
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

# 解法 1 · 由上次旋转值推下一次
# $F(k)=\sum i· nums[(i+k)\bmod n]$，求最大 $F$。每次旋转后重算为 $O(n^2)$。相邻 $F$ 有线性关系。 $F(k+1)=F(k)+\sum nums-n· nums[n-1-k]$。先算 $F(0)$，再滚 $n-1$ 次取最大。
# 先统计初始函数与总和，再枚举 n 次旋转。时间 O(n)，辅助 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0396.Rotate%20Function/README.md
class SolutionV1:
    def maxRotateFunction(self, nums: list[int]) -> int:
        f = sum(i * v for i, v in enumerate(nums))
        n, s = len(nums), sum(nums)
        # 1. 样例 1 中的一步  f=25 → ans=25。
        ans = f
        for i in range(1, n):
            f = f + s - n * nums[n - i]
            # 2. 把当前候选和历史最优值比较。最后一次遇到的候选不一定是最大的。
            ans = max(ans, f)
        return ans

Solution = SolutionV1

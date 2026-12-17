# LeetCode 1502 · 判断能否形成等差数列 / Can Make Arithmetic Progression From Sequence · Easy
# 配套笔记  ../LT_1502_排序与分治_判断能否形成等差数列.md
# 手算样例 1（参数列表 → 参考结果）  [[3,5,1]] → true
# 自测  排序会改变原来的位置，检查题目是否仍需要用原下标恢复结果。
# 21_排序与分治 / 03_排序应用与分治构造 · 全局 #459
# https://leetcode.cn/problems/can-make-arithmetic-progression-from-sequence/
# 排序 + 遍历、哈希表 + 数学、优化前
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1502.Can%20Make%20Arithmetic%20Progression%20From%20Sequence/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/196/a/1502.md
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

# 解法 1 · 排序 + 遍历
# 判断数组能否重排成等差数列，一种直接做法是枚举所有排列再检查公差，排列数为 $n!$，即便 $n$ 只有一千也会过大。重排后相邻差必须相同，因此只需确定一种规范顺序。 将数组排序后，公差只能是相邻两项之差。从左到右核验每一对相邻差是否等于首项差即可。排序代价可接受，随后一次线性扫描便能判定。
# 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组 arr 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1502.Can%20Make%20Arithmetic%20Progression%20From%20Sequence/README.md
class SolutionV1:
    def canMakeArithmeticProgression(self, arr: list[int]) -> bool:
        # 直接重排 arr 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        arr.sort()
        d = arr[1] - arr[0]
        return all(b - a == d for a, b in pairwise(arr))

# 解法 2 · 哈希表 + 数学
# 方法一依赖排序，时间为 $O(n log n)$。若等差数列存在，则公差由最小值 $a$ 与最大值 $b$ 唯一确定为 $d=(b-a)/(n-1)$，且须为整数。将元素放入哈希表后，只需检查 $a, a+d, \ldots, a+(n-1)d$ 是否均出现，从而在线性时间内完成判定。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 arr 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1502.Can%20Make%20Arithmetic%20Progression%20From%20Sequence/README.md
class SolutionV2:
    def canMakeArithmeticProgression(self, arr: list[int]) -> bool:
        a = min(arr)
        b = max(arr)
        n = len(arr)
        if (b - a) % (n - 1):
            return False
        d = (b - a) // (n - 1)
        s = set(arr)
        return all(a + d * i in s for i in range(n))

# 解法 3 · 优化前
# 对于等差数列 $$ m, m+d,m+2d,\ldots,M $$ 每个数可以看成 $m + k· d$。 如果 $k = 0,1,2,\ldots,n-1$ 各恰好出现一次，那么 $arr$ 可以重排成等差数列。 遍历 $arr$，如果 $arr[i] = m + k· d$，那么 $$ k = \dfrac{arr[i] - m}{d} $$ 所以 $arr[i] - m$ 必须是 $d$ 的倍数。 用一个长为 $n$ 的布尔数组记录每个 $k$ 是否遇到过，从而判断是否有重复的 $k$。
# 时间复杂度：O(n)，其中 n 是 arr 的长度。 空间复杂度：O(n)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/196/a/1502.md
class SolutionV3:
    def canMakeArithmeticProgression(self, arr: List[int]) -> bool:
        mn, mx = min(arr), max(arr)
        if mn == mx:  # 特殊情况：公差为 0 的等差数列
            return True

        n = len(arr)
        d, r = divmod(mx - mn, n - 1)
        if r:  # 公差 d 必须是整数
            return False

        has = [False] * n
        for x in arr:
            k, r = divmod(x - mn, d)
            if r or has[k]:  # k 不是整数或者之前遇到过
                return False
            has[k] = True
        return True

Solution = SolutionV1

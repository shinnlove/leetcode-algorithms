# LeetCode 60 · 排列序列 / Permutation Sequence · Hard
# 配套笔记  ../LT_0060_数学与数论_排列序列.md
# 阶乘数表示定位字典序第 K 个排列。
# 手算样例 1（参数列表 → 参考结果）  [3,3] → "213"
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #430
# https://leetcode.cn/problems/permutation-sequence/
# 枚举、枚举所有候选 (回溯)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0060.Permutation%20Sequence/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/permutation-sequence.md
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

# 解法 1 · 枚举
# 第 $k$ 个排列不必先列出前面的 $k-1$ 个。若生成全部 $n!$ 种排列再按下标取值， $n ≤ 9$ 时可以枚举完，但其余排列都用不上。 确定某一位后，剩余数字的排列恰好占 $(n-i-1)!$ 种。用 $k$ 与这个块大小比较，即可知道当前位应取第几个尚未使用的数字，并一次性跳过整块。 为此从左到右填每一位，用阶乘定位、用 $vis$ 记录已用数字，时间 $O(n^2)$。 我们知道，集合 $[1,2,..n]$ 一共有 $n!$ 种排列，如果我们确定首位，那剩余位能组成的排列数量为 $(n-1)!$。 因此，我们枚举每一位 $i$，如果此时 $k$ 大于当前位置确定后的排列数量，那么我们可以直接减去这个数量；否则，说明我们找到了当前位置的数。 对于每一位 $i$，其中 $0 ≤ i \lt n$，剩余位能组成的排列数量为 $(n-i-1)!$，我们记为 $fact$。过程中已使用的数记录在 $vis$ 中。
# 时间复杂度 O(n^2)，空间复杂度 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0060.Permutation%20Sequence/README.md
class SolutionV1:
    def getPermutation(self, n: int, k: int) -> str:
        ans = []
        # 1. 样例 1 中的一步  n=3 → vis=[False,False,False,False]。
        vis = [False] * (n + 1)
        for i in range(n):
            fact = 1
            for j in range(1, n - i):
                fact *= j
            for j in range(1, n + 1):
                if not vis[j]:
                    # 2. 边界自测  令 k 恰好等于 fact，不会进入这一分支。若改变比较符号，最小反例是什么？
                    if k > fact:
                        k -= fact
                    else:
                        ans.append(str(j))
                        vis[j] = True
                        break
        return ''.join(ans)

# 解法 2 · 枚举所有候选 (回溯)
# 时间: O(n! * n) in the worst case (k = n!). 空间: O(n) for the recursion stack, the `used` array and the current path.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/permutation-sequence.md
class SolutionV2:
    def getPermutation(self, n: int, k: int) -> str:
        used = [False] * (n + 1)
        path = []

        def dfs():
            nonlocal k
            if len(path) == n:
                k -= 1
                return k == 0
            for d in range(1, n + 1):
                if used[d]:
                    continue
                used[d] = True
                path.append(str(d))
                if dfs():
                    return True
                path.pop()
                used[d] = False
            return False

        dfs()
        return "".join(path)

Solution = SolutionV1

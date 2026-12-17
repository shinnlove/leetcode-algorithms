# LeetCode 1827 · 最少操作使数组递增 / Minimum Operations to Make the Array Increasing · Easy
# 配套笔记  ../LT_1827_贪心_最少操作使数组递增.md
# 手算样例 1（参数列表 → 参考结果）  [[1,1,1]] → 3
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #1228
# https://leetcode.cn/problems/minimum-operations-to-make-the-array-increasing/
# 一次遍历
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1827.Minimum%20Operations%20to%20Make%20the%20Array%20Increasing/README.md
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

# 解法 1 · 一次遍历
# 每次只能把某个元素加一，要使数组严格递增且操作尽量少。若对每个位置枚举最终取值，搜索空间过大。 从左到右，前缀的最大值已经确定了后一项的下界。记当前应为 $mx+1$，若 $v$ 不足则补到该值并计入差值，再把 $mx$ 更新为新的前缀最大。贪心一次扫描即可，因为多加只会抬高后续下界。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1827.Minimum%20Operations%20to%20Make%20the%20Array%20Increasing/README.md
class SolutionV1:
    def minOperations(self, nums: list[int]) -> int:
        ans = mx = 0
        for v in nums:
            # 样例 1 中的一步  ans=0, mx=0, v=1 → ans=0。
            ans += max(0, mx + 1 - v)
            mx = max(mx + 1, v)
        return ans

Solution = SolutionV1

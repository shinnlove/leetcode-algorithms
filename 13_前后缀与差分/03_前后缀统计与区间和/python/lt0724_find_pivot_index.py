# LeetCode 724 · 寻找数组的中心下标 / Find Pivot Index · Easy
# 配套笔记  ../LT_0724_前后缀与差分_寻找数组的中心下标.md
# 左和等于总和减前缀与当前值。
# 手算样例 1（参数列表 → 参考结果）  [[1,7,3,6,5,6]] → 3
# 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
# 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #159
# https://leetcode.cn/problems/find-pivot-index/
# 前缀和、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0724.Find%20Pivot%20Index/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-pivot-index.md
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

# 解法 1 · 前缀和
# 寻找左侧和等于右侧和的下标。 $n≤ 10^4$，对每个位置重算左右和为 $O(n^2)$，可以再压一档。 左右两侧之和的总和是固定的：若已知数组总和 $S$，则下标 $i$ 满足 $2·left+nums[i]=S$。从左扫一遍维护左侧和即可。 实现上令 $right$ 初值为总和，遇到 $x$ 先从右侧减去，再与 $left$ 比较，最后把 $x$ 加入左侧。额外空间 $O(1)$。 我们定义变量 $left$ 表示数组 $nums$ 中下标 $i$ 左侧元素之和，变量 $right$ 表示数组 $nums$ 中下标 $i$ 右侧元素之和。初始时 $left = 0$, $right = \sum_{i = 0}^{n - 1} nums[i]$。 遍历数组 $nums$，对于当前遍历到的数字 $x$，我们更新 $right = right - x$，此时如果 $left=right$，说明当前下标 $i$ 就是中间位置，直接返回即可。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0724.Find%20Pivot%20Index/README.md
class SolutionV1:
    def pivotIndex(self, nums: list[int]) -> int:
        left, right = 0, sum(nums)
        for i, x in enumerate(nums):
            # 样例 1 中的一步  right=28, x=1 → right=27。
            right -= x
            if left == right:
                return i
            left += x
        return -1

# 解法 2 · 枚举所有候选
# The pivot index is where the sum of elements to the left equals the sum of elements to the right. The most straightforward approach is to check each index by computing both sums from scratch. For every potential pivot, sum all elements before it and all elements after it, then compare.
# 时间: O(n ^ 2) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-pivot-index.md
class SolutionV2:
    def pivotIndex(self, nums: List[int]) -> int:
        n = len(nums)
        for i in range(n):
            leftSum = rightSum = 0
            for l in range(i):
                leftSum += nums[l]
            for r in range(i + 1, n):
                rightSum += nums[r]
            if leftSum == rightSum:
                return i
        return -1

Solution = SolutionV1

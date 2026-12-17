# LeetCode 1909 · 删除一个元素使数组严格递增 / Remove One Element to Make the Array Strictly Increasing · Easy
# 配套笔记  ../LT_1909_数组与哈希_删除一个元素使数组严格递增.md
# 遍历：枚举删除位置再检查严格递增需要 O(n^2)。 n 通常不超过 10^3 量级时尚可，但只需删除至多一个元素，破坏点至多一处。
# 手算样例 1（参数列表 → 参考结果）  [[1,2,10,5,7]] → true
# 自测  在第一次覆盖原数组之前，找出尚未读取的区间。检查覆盖后的旧值是否仍有用途。
# 01_数组与哈希 / 02_数组原地处理 · 全局 #1061
# https://leetcode.cn/problems/remove-one-element-to-make-the-array-strictly-increasing/
# 遍历
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1909.Remove%20One%20Element%20to%20Make%20the%20Array%20Strictly%20Increasing/README.md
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

# 解法 1 · 遍历
# 枚举删除位置再检查严格递增需要 $O(n^2)$。 $n$ 通常不超过 $10^3$ 量级时尚可，但只需删除至多一个元素，破坏点至多一处。 从左扫描第一个满足 $nums[i]≥ nums[i+1]$ 的下标 $i$，此后只需验证「删 $i$」或「删 $i+1$」之一能使全数组严格递增。 线性检查跳过被删下标即可，不必真的改写数组。若无破坏点，删除任一端点仍成立。 我们可以遍历数组，找到第一个不满足 $nums[i] < nums[i+1]$ 的位置 $i$，然后检查删除 $i$ 或者 $i+1$ 后的数组是否严格递增，如果是则返回 $true$，否则返回 $false$。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1909.Remove%20One%20Element%20to%20Make%20the%20Array%20Strictly%20Increasing/README.md
class SolutionV1:
    def canBeIncreasing(self, nums: list[int]) -> bool:
        def check(k: int) -> bool:
            pre = -inf
            for i, x in enumerate(nums):
                if i == k:
                    continue
                # 1. 边界自测  令 pre 恰好等于 x，仍会进入这一分支。若改变比较符号，最小反例是什么？
                if pre >= x:
                    return False
                pre = x
            return True

        i = 0
        while i + 1 < len(nums) and nums[i] < nums[i + 1]:
            # 2. 样例 1 中的一步  i=0 → i=1。
            i += 1
        return check(i) or check(i + 1)

Solution = SolutionV1

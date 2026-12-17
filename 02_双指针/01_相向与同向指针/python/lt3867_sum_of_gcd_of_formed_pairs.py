# LeetCode 3867 · 数对的最大公约数之和 / Sum of GCD of Formed Pairs · Medium
# 配套笔记  ../LT_3867_双指针_数对的最大公约数之和.md
# 手算样例 1（参数列表 → 参考结果）  [[2,6,4]] → 2
# 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
# 02_双指针 / 01_相向与同向指针 · 全局 #1237
# https://leetcode.cn/problems/sum-of-gcd-of-formed-pairs/
# 模拟、前缀和, 排序, 双指针
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3867.Sum%20of%20GCD%20of%20Formed%20Pairs/README.md
# https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/sum-of-gcd-of-formed-pairs.cpp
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

# 解法 1 · 模拟
# 先由前缀最大值构造 $prefixGcd$，排序后最小与最大配对应的 $\gcd$ 之和。 $n ≤ 10^5$，按定义做即可。 前缀最大值可在一次扫描中维护，同时算 $\gcd(nums[i],mx)$。 排序后第 $i$ 小与第 $i$ 大配对，奇数中间元丢弃。 配对次数为 $⌊ n/2 ⌋$。
# 时间复杂度 O(n log M + n log n)，空间复杂度 O(n)。其中 n 是数组的长度，而 M 是数组中整数的最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3800-3899/3867.Sum%20of%20GCD%20of%20Formed%20Pairs/README.md
class SolutionV1:
    def gcdSum(self, nums: list[int]) -> int:
        n = len(nums)
        # 1. 样例 1 中的一步  n=3 → prefix_gcd=[0,0,0]。
        prefix_gcd = [0] * n
        mx = 0
        for i, x in enumerate(nums):
            # 2. mx 是滚动维护的历史最大值。新候选 x 不能改进时保留原值。
            mx = max(mx, x)
            prefix_gcd[i] = gcd(x, mx)
        # 3. 先把 prefix_gcd 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
        prefix_gcd.sort()
        return sum(gcd(prefix_gcd[i], prefix_gcd[-i - 1]) for i in range(n // 2))

# 解法 2 · 前缀和, 排序, 双指针
# 时间 O(nlogr)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/sum-of-gcd-of-formed-pairs.cpp
# Time:  O(nlogr)
# Space: O(n)

# prefix sum, sort, two pointers
class SolutionV2(object):
    def gcdSum(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        def gcd(a, b):
            while b:
                a, b = b, a%b
            return a

        mx = 0
        prefix = []
        for x in nums:
            # 1. mx 是滚动维护的历史最大值。新候选 x 不能改进时保留原值。
            mx = max(mx, x)
            prefix.append(gcd(mx, x))
        # 2. 先把 prefix 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
        prefix.sort()
        result = 0
        left, right = 0, len(nums)-1
        while left < right:
            result += gcd(prefix[left], prefix[right])
            left += 1
            right -= 1
        return result

Solution = SolutionV1



# 解法 3 · 排序
# 题目怎么说，我们就怎么做。把题目要求翻译成代码即可。
# 时间复杂度：O(nlog U + nlog n)，其中 n 是 nums 的长度，U=max(nums)。计算一次 \gcd 需要 O(log U) 的时间。排序需要 O(nlog n) 的时间。 空间复杂度：O(n)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/biweekly/178/b/README.md
class SolutionV3:
    def gcdSum(self, nums: List[int]) -> int:
        n = len(nums)
        pre = [0] * n
        mx = 0
        for i, x in enumerate(nums):
            # 1. mx 是滚动维护的历史最大值。新候选 x 不能改进时保留原值。
            mx = max(mx, x)
            pre[i] = gcd(x, mx)

        # 2. 先把 pre 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
        pre.sort()
        return sum(gcd(pre[i], pre[-1 - i]) for i in range(n // 2))

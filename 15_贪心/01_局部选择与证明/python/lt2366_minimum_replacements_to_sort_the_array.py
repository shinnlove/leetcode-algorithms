# LeetCode 2366 · 将数组排序的最少替换次数 / Minimum Replacements to Sort the Array · Hard
# 配套笔记  ../LT_2366_贪心_将数组排序的最少替换次数.md
# 手算样例 1（参数列表 → 参考结果）  [[3,9,3]] → 2
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #1946
# https://leetcode.cn/problems/minimum-replacements-to-sort-the-array/
# 贪心
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2366.Minimum%20Replacements%20to%20Sort%20the%20Array/README.md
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

# 解法 1 · 贪心
# 把一个数拆成若干正整数之和，目标是最终非递减，且拆分次数最少。 $n ≤ 10^5$，须从右往左确定上界。 右侧已确定的最大值 $mx$ 不应再被拆小。若 $nums[i] ≤ mx$ 则更新 $mx$；否则拆成 $k=⌈ nums[i]/mx ⌉$ 段，次数加 $k-1$，并把新的上界改成 $⌊ nums[i]/k ⌋$，以便左侧仍尽量大。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2366.Minimum%20Replacements%20to%20Sort%20the%20Array/README.md
class SolutionV1:
    def minimumReplacement(self, nums: list[int]) -> int:
        ans = 0
        n = len(nums)
        # 1. 样例 1 中的一步  nums[-1]=3 → mx=3。
        mx = nums[-1]
        for i in range(n - 2, -1, -1):
            if nums[i] <= mx:
                mx = nums[i]
                continue
            k = (nums[i] + mx - 1) // mx
            # 2. 本轮对 ans 的贡献是 k - 1。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += k - 1
            mx = nums[i] // k
        return ans

Solution = SolutionV1



# 解法 2 · 贪心, 数学
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-replacements-to-sort-the-array.cpp
# Time:  O(n)
# Space: O(1)

# greedy, math
class SolutionV2(object):
    def minimumReplacement(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        def ceil_divide(a, b):
            return (a+b-1)//b

        result = 0
        curr = nums[-1]
        for x in reversed(nums):
            cnt = ceil_divide(x, curr)
            result += cnt-1
            curr = x//cnt
        return result

# LeetCode 3640 · 三段式数组 II / Trionic Array II · Hard
# 11_动态规划 / 06_多维状态与计数 · 全局 #861
# https://leetcode.cn/problems/trionic-array-ii/
# 分组循环
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3640.Trionic%20Array%20II/README.md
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

# 解法 1 · 分组循环
# 求权和最大的三段式子数组。枚举所有峰谷为平方级。相邻三段式会共享上升段，可用分组循环在线性时间内枚举极大三段。 指针依次切出升、降、升三段；中段或末段退化则跳过。极大段的和由中部固定部分、左升段向左的最大后缀、右升段向右的最大前缀组成。 第三段上升可作为下一段的第一段，故将指针回退到谷底 $q$。全程每个下标进出常数次。 我们可以遍历数组，寻找所有可能的极大三段式子数组，从而计算其和并更新最大值。 我们定义一个指针 $i$，初始时 $i = 0$，表示当前指向数组的第一个元素。我们将 $i$ 向右移动，直到找到第一个不满足严格递增的元素，即 $nums[i-1] ≥ nums[i]$。如果此时 $i = l + 1$，说明这一段只有一个元素，无法形成递增序列，因此继续下一个循环。 接下来，我们定义指针 $p$，表示当前递增段的结束位置。然后找出第二段严格递减的部分，如果这一段只有一个元素或者到达数组末尾，或者出现相等的元素，则继续下一个循环。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3640.Trionic%20Array%20II/README.md
class SolutionV1:
    def maxSumTrionic(self, nums: list[int]) -> int:
        n = len(nums)
        i = 0
        ans = -inf
        while i < n:
            l = i
            i += 1
            while i < n and nums[i - 1] < nums[i]:
                i += 1
            if i == l + 1:
                continue

            p = i - 1
            s = nums[p - 1] + nums[p]
            while i < n and nums[i - 1] > nums[i]:
                s += nums[i]
                i += 1
            if i == p + 1 or i == n or nums[i - 1] == nums[i]:
                continue

            q = i - 1
            s += nums[i]
            i += 1
            mx = t = 0
            while i < n and nums[i - 1] < nums[i]:
                t += nums[i]
                i += 1
                mx = max(mx, t)
            s += mx

            mx = t = 0
            for j in range(p - 2, l - 1, -1):
                t += nums[j]
                mx = max(mx, t)
            s += mx

            ans = max(ans, s)
            i = q
        return ans

Solution = SolutionV1



# 解法 2 · 双指针, 贪心
# 完整实现位于本题的 Python 文件。返回处 `return result` 给出了这一版最终取值的位置。
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/trionic-array-ii.cpp
# Time:  O(n)
# Space: O(1)

# two pointers, greedy
class SolutionV2(object):
    def maxSumTrionic(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        result = float("-inf")
        left = p = q = 0
        prefix = nums[0]
        for right in range(1, len(nums)):
            prefix += nums[right]
            if nums[right-1] > nums[right]:
                if right-2 >= 0 and nums[right-2] < nums[right-1]:
                    p = right-1
                    while left < q or (nums[left] < 0 and left+1 < p):
                        prefix -= nums[left]
                        left += 1
            elif nums[right-1] < nums[right]:
                if right-2 >= 0 and nums[right-2] > nums[right-1]:
                    q = right-1
                if left != p:
                    result = max(result, prefix)
            else:
                left = p = q = right
                prefix = nums[right]
        return result

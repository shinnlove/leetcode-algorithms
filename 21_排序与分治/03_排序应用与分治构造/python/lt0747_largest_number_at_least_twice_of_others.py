# LeetCode 747 · 至少是其他数字两倍的最大数 / Largest Number At Least Twice of Others · Easy
# 配套笔记  ../LT_0747_排序与分治_至少是其他数字两倍的最大数.md
# 手算样例 1（参数列表 → 参考结果）  [[3,6,1,0]] → 1
# 自测  排序会改变原来的位置，检查题目是否仍需要用原下标恢复结果。
# 21_排序与分治 / 03_排序应用与分治构造 · 全局 #1706
# https://leetcode.cn/problems/largest-number-at-least-twice-of-others/
# 遍历
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0747.Largest%20Number%20At%20Least%20Twice%20of%20Others/README.md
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
# 判断唯一最大值是否至少是其余元素的两倍。长度不超过 $50$，找出最大与次大比较即可。 最大值唯一，故只需 $x≥ 2y$。取最大的两个数，再用 $index$ 找回 $x$ 的下标。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0747.Largest%20Number%20At%20Least%20Twice%20of%20Others/README.md
class SolutionV1:
    def dominantIndex(self, nums: list[int]) -> int:
        # 样例 1 中的一步  nums=[3,6,1,0] → x=6, y=3。
        x, y = nlargest(2, nums)
        return nums.index(x) if x >= 2 * y else -1

Solution = SolutionV1



# 解法 2 · 排序
# 先排序，然后看最大是不是次大的二倍，这样也可以。不过排序会改变位置，所以先保存最大数字的位置。
# 排序主导，n 个元素的时间 O(n log(n+1))；计数、工作区或返回缓冲保守 O(n)。字符串比较另计字符数。
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/700-799/747.%20Largest%20Number%20At%20Least%20Twice%20of%20Others%20%E8%87%B3%E5%B0%91%E6%98%AF%E5%85%B6%E4%BB%96%E6%95%B0%E5%AD%97%E4%B8%A4%E5%80%8D%E7%9A%84%E6%9C%80%E5%A4%A7%E6%95%B0.md
class SolutionV2(object):
    def dominantIndex(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        if len(nums) == 1:
            return 0
        largest = max(nums)
        ind = nums.index(largest)
        # 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        nums.sort()
        if largest >= 2 * nums[-2]:
            return ind
        else:
            return -1

# 解法 3 · 大顶堆
# 使用大顶堆保存了数字和索引的映射，这样弹出来两个位置，便是最大和次大，在判断即可。
# 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/700-799/747.%20Largest%20Number%20At%20Least%20Twice%20of%20Others%20%E8%87%B3%E5%B0%91%E6%98%AF%E5%85%B6%E4%BB%96%E6%95%B0%E5%AD%97%E4%B8%A4%E5%80%8D%E7%9A%84%E6%9C%80%E5%A4%A7%E6%95%B0.md
class SolutionV3(object):
    def dominantIndex(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        if len(nums) == 1:
            return 0
        heap = [(-num, i) for i, num in enumerate(nums)]
        heapq.heapify(heap)
        largest, ind = heapq.heappop(heap)
        if largest <= 2 * heapq.heappop(heap)[0]:
            return ind
        return -1

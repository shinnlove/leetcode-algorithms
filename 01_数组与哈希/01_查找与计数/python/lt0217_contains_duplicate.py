# LeetCode 217 · 存在重复元素 / Contains Duplicate · Easy
# 配套笔记  ../LT_0217_数组与哈希_存在重复元素.md
# 判断是否有重复。
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,1]] → true
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #236
# https://leetcode.cn/problems/contains-duplicate/
# 排序、哈希表
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0217.Contains%20Duplicate/README.md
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

# 解法 1 · 排序
# 双重循环比较任意一对元素可行，但 $n$ 较大时偏慢。相等元素在排序后必然相邻。 为此先排序，再检查相邻两项是否相等。 我们先对数组 `nums` 进行排序。 然后遍历数组，如果存在相邻两个元素相同，说明数组中存在重复元素，直接返回 `true`。 否则，遍历结束，返回 `false`。
# 时间复杂度 O(n log n)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0217.Contains%20Duplicate/README.md
class SolutionV1:
    def containsDuplicate(self, nums: list[int]) -> bool:
        return any(a == b for a, b in pairwise(sorted(nums)))

# 解法 2 · 哈希表
# 排序改变相对次序且为 $O(n log n)$。只需判定是否出现过，哈希表一次扫描即可。 元素第二次进入集合则存在重复。 遍历数组，将出现过的元素记录在哈希表 $s$ 中。若元素第二次出现时，说明数组中存在重复元素，直接返回 `true`。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0217.Contains%20Duplicate/README.md
class SolutionV2:
    def containsDuplicate(self, nums: list[int]) -> bool:
        return len(set(nums)) < len(nums)

Solution = SolutionV1



# 解法 3 · 字典统计词频
# 使用HashMap：
# 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/200-299/217.%20Contains%20Duplicate%20%E5%AD%98%E5%9C%A8%E9%87%8D%E5%A4%8D%E5%85%83%E7%B4%A0.md
class SolutionV3(object):
    def containsDuplicate(self, nums):
        """
        :type nums: List[int]
        :rtype: bool
        """
        if not nums: return False
        count = collections.Counter(nums)
        return count.most_common(1)[0][1] > 1

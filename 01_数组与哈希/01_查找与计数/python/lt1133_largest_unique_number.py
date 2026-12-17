# LeetCode 1133 · 最大唯一数 / Largest Unique Number · Easy
# 配套笔记  ../LT_1133_数组与哈希_最大唯一数.md
# 手算样例 1（参数列表 → 参考结果）  [[5,7,3,9,4,9,8,3,1]] → 8
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1953
# https://leetcode.cn/problems/largest-unique-number/
# 计数 + 倒序遍历、排序、Sorted Map
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1133.Largest%20Unique%20Number/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/largest-unique-number.md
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

# 解法 1 · 计数 + 倒序遍历
# 只出现一次的数中取最大，没有则返回 $-1$。计数后筛选频次为 $1$ 的键并取最大即可。值域 $≤ 1000$ 时也可用定长数组从大到小扫，语义相同。
# 时间复杂度 O(n + M)，空间复杂度 O(M)。其中 n 为数组长度；而 M 为数组中出现的最大数字，本题中 M ≤ 1000。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1133.Largest%20Unique%20Number/README.md
class SolutionV1:
    def largestUniqueNumber(self, nums: list[int]) -> int:
        # 样例 1 中的一步  nums=[5,7,3,9,4,9,8,3,1] → cnt={5:1,7:1,3:2,9:2,4:1,8:1,1:1}。
        cnt = Counter(nums)
        return max((x for x, v in cnt.items() if v == 1), default=-1)

# 解法 2 · 排序
# After sorting in descending order, we can scan from largest to smallest. A number is unique if it differs from its neighbors. We skip over groups of duplicates and return the first number that appears exactly once.
# 时间: O(n · log n) 空间: O(S) Depends on the language of implementation
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/largest-unique-number.md
class SolutionV2:
    def largestUniqueNumber(self, nums: List[int]) -> int:
        n = len(nums)

        # If there's only one element, it's unique by default
        if n == 1:
            return nums[0]

        nums.sort(reverse=True)

        # Start from the beginning (largest numbers)
        currentIndex = 0

        # 边界自测  令 currentIndex 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？
        while currentIndex < n:
            # If it's the first element or different from the next one, it's unique
            if (
                currentIndex == n - 1
                or nums[currentIndex] != nums[currentIndex + 1]
            ):
                return nums[currentIndex]
            # Skip duplicates
            while (
                currentIndex < n - 1
                and nums[currentIndex] == nums[currentIndex + 1]
            ):
                currentIndex += 1
            # Move to the next unique number
            currentIndex += 1

        return -1

# 解法 3 · Sorted Map
# We can count the frequency of each number using a sorted map (tree map). Since the map maintains keys in sorted order, we iterate from the largest key downward and return the first key with frequency `1`.
# 时间: O(n · log n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/largest-unique-number.md
class SolutionV3:
    def largestUniqueNumber(self, nums: List[int]) -> int:
        # Create a frequency map
        frequency_map = {}
        for num in nums:
            frequency_map[num] = frequency_map.get(num, 0) + 1

        # Create a sorted OrderedDict
        sorted_map = OrderedDict(sorted(frequency_map.items(), reverse=True))

        # Find the largest unique number
        for num, freq in sorted_map.items():
            if freq == 1:
                return num

        return -1

Solution = SolutionV1

# LeetCode 760 · 找出变位映射 / Find Anagram Mappings · Easy
# 配套笔记  ../LT_0760_数组与哈希_找出变位映射.md
# 手算样例 1（参数列表 → 参考结果）  [[12,28,46,32,50],[50,12,32,46,28]] → [1,4,3,2,0]
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1977
# https://leetcode.cn/problems/find-anagram-mappings/
# 哈希表、位运算 + 排序、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0760.Find%20Anagram%20Mappings/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-anagram-mappings.md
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

# 解法 1 · 哈希表
# 两数组互为变位词，求 $nums1$ 各元素在 $nums2$ 中的一个下标。长度 $100$，对每个值扫描也可以，哈希一次即可 $O(n)$。 先记下 $nums2$ 中每个值的下标（后者覆盖前者即可），再按 $nums1$ 取值。题目允许任意合法映射。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0760.Find%20Anagram%20Mappings/README.md
class SolutionV1:
    def anagramMappings(self, nums1: list[int], nums2: list[int]) -> list[int]:
        # 样例 1 中的一步  nums2=[50,12,32,46,28] → d={50:0,12:1,32:2,46:3,28:4}。
        d = {x: i for i, x in enumerate(nums2)}
        return [d[x] for x in nums1]

# 解法 2 · 位运算 + 排序
# We can avoid using extra hash map space by encoding each element's original index directly into the element itself using bit manipulation. By left-shifting each value and adding its index, we preserve both pieces of information in a single integer. After sorting both arrays, elements with the same original value will align at the same positions, letting us extract and pair up their indices.
# 时间: O(N log N) 空间: O(log N)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-anagram-mappings.md
class SolutionV2:
    def anagramMappings(self, nums1: List[int], nums2: List[int]) -> List[int]:
        bitsToShift = 7
        numToGetLastBits = (1 << bitsToShift) - 1

        # Store the index within the integer itself.
        for i in range(len(nums1)):
            nums1[i] = (nums1[i] << bitsToShift) + i
            nums2[i] = (nums2[i] << bitsToShift) + i

        # Sort both lists so that the original integers end up at the same index.
        # 直接重排 nums1 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        nums1.sort()
        nums2.sort()

        # List to store the anagram mappings.
        mappings = [0] * len(nums1)

        for i in range(len(nums1)):
            # Store the index in the second list corresponding to the integer index in the first list.
            mappings[nums1[i] & numToGetLastBits] = (nums2[i] & numToGetLastBits)

        return mappings

# 解法 3 · 枚举所有候选
# The problem asks us to find, for each element in `nums1`, an index in `nums2` where that same value appears. The simplest approach is to check every position in `nums2` for each element in `nums1`. When we find a match, we record that index and move on. This guarantees correctness since we examine all possibilities.
# 时间: O(N^2) 空间: O(1) constant space
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-anagram-mappings.md
class SolutionV3:
    def anagramMappings(self, nums1: List[int], nums2: List[int]) -> List[int]:
        # List to store the anagram mappings.
        mappings = [0] * len(nums1)

        for i in range(len(nums1)):
            for j in range(len(nums2)):
                # Store the corresponding index of number in the second list.
                if nums1[i] == nums2[j]:
                    mappings[i] = j
                    break

        return mappings

Solution = SolutionV1

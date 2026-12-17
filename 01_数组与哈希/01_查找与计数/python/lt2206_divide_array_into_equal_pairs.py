# LeetCode 2206 · 将数组划分成相等数对 / Divide Array Into Equal Pairs · Easy
# 配套笔记  ../LT_2206_数组与哈希_将数组划分成相等数对.md
# 手算样例 1（参数列表 → 参考结果）  [[3,2,3,2,2,2]] → true
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1637
# https://leetcode.cn/problems/divide-array-into-equal-pairs/
# 计数、排序、哈希表
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2206.Divide%20Array%20Into%20Equal%20Pairs/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/divide-array-into-equal-pairs.md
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

# 解法 1 · 计数
# 长度为 $2n$ 的数组要分成 $n$ 对相等元素。配对方案不必输出，只需判断是否存在。若枚举所有配对， $n ≤ 500$ 仍会陷入组合搜索。 一对相等元素会消耗该值两次，因此每个值的出现次数必须为偶数。用计数器统计频率，检查是否全部为偶数即可。 $n$ 很小，哈希表一次遍历足够。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2206.Divide%20Array%20Into%20Equal%20Pairs/README.md
class SolutionV1:
    def divideArray(self, nums: list[int]) -> bool:
        # 样例 1 中的一步  nums=[3,2,3,2,2,2] → cnt={3:2,2:4}。
        cnt = Counter(nums)
        return all(v % 2 == 0 for v in cnt.values())

# 解法 2 · 排序
# For an array to be divisible into pairs of equal elements, every distinct value must appear an even number of times. By sorting the array, identical elements become adjacent. We can then scan through and count consecutive runs of equal values. If any run has an odd length, we cannot form valid pairs.
# 时间: O(n log n) 空间: O(1) or O(n) depending on the sorting algorithm.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/divide-array-into-equal-pairs.md
class SolutionV2:
    def divideArray(self, nums: List[int]) -> bool:
        N = len(nums)
        # 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        nums.sort()

        i = 0
        while i < N:
            j = i
            while j < N and nums[i] == nums[j]:
                j += 1

            if (j - i) % 2 != 0:
                return False

            i = j

        return True

# 解法 3 · 哈希表
# 先从 count[num] 的读写顺序入手，检查重复键再次出现时要保留什么信息。
# We can count the frequency of each element using a hash map. After counting, we check if every element appears an even number of times. If any element has an odd count, it cannot be fully paired, so we return `false`.
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/divide-array-into-equal-pairs.md
class SolutionV3:
    def divideArray(self, nums: List[int]) -> bool:
        count = {}
        for num in nums:
            if num not in count:
                count[num] = 0
            # count 以 num 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            count[num] += 1

        for cnt in count.values():
            if cnt % 2 == 1:
                return False

        return True

Solution = SolutionV1

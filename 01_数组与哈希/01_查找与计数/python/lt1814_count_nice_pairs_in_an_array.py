# LeetCode 1814 · 统计一个数组中好对子的数目 / Count Nice Pairs in an Array · Medium
# 配套笔记  ../LT_1814_数组与哈希_统计一个数组中好对子的数目.md
# 手算样例 1（参数列表 → 参考结果）  [[42,11,1,97]] → 2
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1812
# https://leetcode.cn/problems/count-nice-pairs-in-an-array/
# 式子变换 + 哈希表、题解实现
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1814.Count%20Nice%20Pairs%20in%20an%20Array/README.md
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

# 解法 1 · 式子变换 + 哈希表
# 好数对满足 $nums[i]+rev(nums[j])=nums[j]+rev(nums[i])$。直接枚举 $(i,j)$ 再计算翻转，时间为 $O(n^2 log M)$。 $n≤ 10^5$，无法通过。 移项后条件变为 $nums[i]-rev(nums[i])=nums[j]-rev(nums[j])$。对每个数计算该差值并计数，答案即各差值出现次数的组合数 $C(v,2)$，再对 $10^9+7$ 取模。
# 时间复杂度 O(n log M)，空间复杂度 O(n)。其中 n 和 M 分别是数组 nums 的长度和数组 nums 中的最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1814.Count%20Nice%20Pairs%20in%20an%20Array/README.md
class SolutionV1:
    def countNicePairs(self, nums: list[int]) -> int:
        def rev(x):
            y = 0
            while x:
                # 样例 1 中的一步  y=0, x=42 → y=2。
                y = y * 10 + x % 10
                x //= 10
            return y

        cnt = Counter(x - rev(x) for x in nums)
        mod = 10**9 + 7
        return sum(v * (v - 1) // 2 for v in cnt.values()) % mod

# 解法 2 · 哈希计数
# 方法一先完整计数再求组合数，需要两次遍历哈希表。本题只需无序对数目，可以在从左到右扫描时，用当前差值已经出现的次数累加答案，再把该差值写入表中，避免事后再算 $C(v,2)$。
# n 个整数逐位处理，设最大值 M。时间 O(n log₁₀(M+1))，散列表空间 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1814.Count%20Nice%20Pairs%20in%20an%20Array/README.md
class SolutionV2:
    def countNicePairs(self, nums: list[int]) -> int:
        def rev(x):
            y = 0
            while x:
                y = y * 10 + x % 10
                x //= 10
            return y

        ans = 0
        mod = 10**9 + 7
        cnt = Counter()
        for x in nums:
            y = x - rev(x)
            # 本轮对 ans 的贡献是 cnt[y]。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += cnt[y]
            cnt[y] += 1
        return ans % mod

Solution = SolutionV1



# 解法 3 · 哈希计数
# 时间 O(nlogm), m is max of nums，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/count-nice-pairs-in-an-array.cpp
# Time:  O(nlogm), m is max of nums
# Space: O(n)

import collections


class SolutionV3(object):
    def countNicePairs(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        MOD = 10**9 + 7

        def rev(x):
            result = 0
            while x:
                x, r = divmod(x, 10)
                result = result*10+r
            return result
        
        result = 0
        lookup = collections.defaultdict(int)
        for num in nums:
            result = (result + lookup[num-rev(num)])%MOD
            # lookup 以 num-rev(num) 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            lookup[num-rev(num)] += 1
        return result

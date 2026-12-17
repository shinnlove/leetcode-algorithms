# LeetCode 2176 · 统计数组中相等且可以被整除的数对 / Count Equal and Divisible Pairs in an Array · Easy
# 配套笔记  ../LT_2176_数组与哈希_统计数组中相等且可以被整除的数对.md
# 手算样例 1（参数列表 → 参考结果）  [[3,1,2,2,2,1,3],2] → 4
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1332
# https://leetcode.cn/problems/count-equal-and-divisible-pairs-in-an-array/
# 枚举、哈希计数
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2176.Count%20Equal%20and%20Divisible%20Pairs%20in%20an%20Array/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2176.%20Count%20Equal%20and%20Divisible%20Pairs%20in%20an%20Array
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

# 解法 1 · 枚举
# 统计 $i<j$、 $nums[i]=nums[j]$ 且 $i· j$ 能被 $k$ 整除的对数。 $n≤ 100$，二重枚举即可。 固定 $j$ 再扫前面的 $i$，同时检查值相等与乘积取模。 无需额外下标结构。
# 时间复杂度 O(n^2)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2100-2199/2176.Count%20Equal%20and%20Divisible%20Pairs%20in%20an%20Array/README.md
class SolutionV1:
    def countPairs(self, nums: list[int], k: int) -> int:
        ans = 0
        for j in range(1, len(nums)):
            for i, x in enumerate(nums[:j]):
                # 样例 1 中的一步  ans=0, x=3, nums[1]=1 → ans=0。
                ans += int(x == nums[j] and i * j % k == 0)
        return ans

# 解法 2 · 哈希计数
# 时间 O(n√{k})，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2176.%20Count%20Equal%20and%20Divisible%20Pairs%20in%20an%20Array
class SolutionV2:
  def countPairs(self, nums: list[int], k: int) -> int:
    ans = 0
    numToIndices = collections.defaultdict(list)

    for i, num in enumerate(nums):
      numToIndices[num].append(i)

    for indices in numToIndices.values():
      gcds = collections.Counter()
      for i in indices:
        gcd_i = math.gcd(i, k)
        for gcd_j, count in gcds.items():
          if gcd_i * gcd_j % k == 0:
            # 本轮对 ans 的贡献是 count。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += count
        gcds[gcd_i] += 1

    return ans

Solution = SolutionV1



# 解法 3 · 数学, 数论
# 时间 O(nlogk + n * sqrt(k)^2) = O(n * k)，空间 O(n * sqrt(k)), number of factors of k is at most sqrt(k)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/count-equal-and-divisible-pairs-in-an-array.cpp
import collections
class SolutionV3(object):
    def countPairs(self, nums, k):
        """
        :type nums: List[int]
        :type k: int
        :rtype: int
        """
        def gcd(x, y):
            while y:
                x, y = y, x%y
            return x
    
        cnts = collections.defaultdict(collections.Counter)
        for i, x in enumerate(nums):
            # cnts 以 x][gcd(i, k) 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnts[x][gcd(i, k)] += 1
        result = 0
        for cnt in cnts.values():
            for x in cnt.keys():
                for y in cnt.keys():
                    if x > y or x*y%k:
                        continue
                    result += cnt[x]*cnt[y] if x != y else cnt[x]*(cnt[x]-1)//2
        return result


# Time:  O(n^2)
# Space: O(n)
import collections


# brute force

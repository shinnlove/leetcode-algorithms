# LeetCode 3404 · 统计特殊子序列的数目 / Count Special Subsequences · Medium
# 配套笔记  ../LT_3404_数组与哈希_统计特殊子序列的数目.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,4,3,6,1]] → 1
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1903
# https://leetcode.cn/problems/count-special-subsequences/
# 题解实现、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3404.Count%20Special%20Subsequences/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3404.%20Count%20Special%20Subsequences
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

# 解法 1 · 哈希计数
# 特殊子序列要求下标满足间隔条件，且 $a/b=c/d$。直接四重枚举在 $n≤ 1000$ 时为 $O(n^4)$，不可行；即使枚举两对端点也需避免重复的比例判断。 比例相等等价于约分后的有序对相同。若先固定右侧对 $(c,d)$ 的约分结果，再查左侧对 $(a,b)$，则每次查询为 $O(1)$。 为此先统计所有合法 $(r,s)$ 的约分键 $(⌊ d/g⌋,⌊ c/g⌋)$。随后按 $q$ 从左向右扫描：用已有计数回答以 $q$ 为第二元的询问，再把将要越过的 $(c,d)$ 从计数中删去，保证 $p<q<r<s$ 的间隔。
# 按间隔顺序累计比例。枚举 O(n²) 对，若用 gcd 约分另乘 O(log M)，M 为最大输入值。散列表最多 O(n²) 项。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3404.Count%20Special%20Subsequences/README.md
class SolutionV1:
    def numberOfSubsequences(self, nums: list[int]) -> int:
        n = len(nums)
        cnt = defaultdict(int)
        for r in range(4, n - 2):
            # 1. 样例 1 中的一步  nums[4]=3, r=4 → c=3。
            c = nums[r]
            for s in range(r + 2, n):
                d = nums[s]
                g = gcd(c, d)
                # 2. cnt 以 (d // g, c // g) 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                cnt[(d // g, c // g)] += 1
        ans = 0
        for q in range(2, n - 4):
            b = nums[q]
            for p in range(q - 1):
                a = nums[p]
                g = gcd(a, b)
                ans += cnt[(a // g, b // g)]
            c = nums[q + 2]
            for s in range(q + 4, n):
                d = nums[s]
                g = gcd(c, d)
                # 3. cnt 以 (d // g, c // g) 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                cnt[(d // g, c // g)] -= 1
        return ans

# 解法 2 · 逐项维护状态
# 时间 O(n^2 · max(nums))，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3404.%20Count%20Special%20Subsequences
class SolutionV2:
  def numberOfSubsequences(self, nums: list[int]) -> int:
    n = len(nums)
    mx = max(nums)
    ans = 0
    count = [[0] * (mx + 1) for _ in range(mx + 1)]

    # nums[p] * nums[r] == nums[q] * nums[s]
    # nums[p] / nums[q] == nums[s] / nums[r]
    for r in range(4, n - 1 - 2 + 1):
      q = r - 2
      for p in range(0, q - 2 + 1):
        g = math.gcd(nums[p], nums[q])
        count[nums[p] // g][nums[q] // g] += 1
      for s in range(r + 2, n):
        g = math.gcd(nums[s], nums[r])
        ans += count[nums[s] // g][nums[r] // g]

    return ans

Solution = SolutionV1



# 解法 3 · 频数表, 数论
# 时间 O(n^2 * logr)，空间 O(n^2)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/count-special-subsequences.cpp
import collections
class SolutionV3(object):
    def numberOfSubsequences(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        def gcd(a, b):
            while b:
                a, b = b, a%b
            return a
    
        cnt = collections.defaultdict(int)
        result = 0
        for r in range(4, len(nums)-2):
            q = r-2
            for p in range((q-2)+1):
                g = gcd(nums[p], nums[q])
                # cnt 以 nums[p]//g, nums[q]//g 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                cnt[nums[p]//g, nums[q]//g] += 1
            for s in range(r+2, len(nums)):
                g = gcd(nums[s], nums[r])
                result += cnt[nums[s]//g, nums[r]//g]
        return result

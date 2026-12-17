# LeetCode 2845 · 统计趣味子数组的数目 / Count of Interesting Subarrays · Medium
# 配套笔记  ../LT_2845_前后缀与差分_统计趣味子数组的数目.md
# 手算样例 1（参数列表 → 参考结果）  [[3,2,4],2,1] → 3
# 自测  从下标 0 开始的区间没有非空的左前缀，检查空前缀的初值和查表时机。
# 13_前后缀与差分 / 02_前缀和与哈希 · 全局 #1406
# https://leetcode.cn/problems/count-of-interesting-subarrays/
# 哈希表 + 前缀和、哈希计数、前缀和、状态遍历
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2845.Count%20of%20Interesting%20Subarrays/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2845.%20Count%20of%20Interesting%20Subarrays
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/361/c/README.md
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

# 解法 1 · 哈希表 + 前缀和
# 子数组中满足 $nums[i]\bmod modulo=k$ 的下标个数再模 $modulo$ 后等于 $k$。把满足条件的位置看成 $1$，问题化为前缀和 $s$ 满足 $(s_r-s_{l-1})\bmod modulo=k$。哈希表统计前缀和模 $modulo$ 的出现次数，即可在扫描时累加配对。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2800-2899/2845.Count%20of%20Interesting%20Subarrays/README.md
class SolutionV1:
    def countInterestingSubarrays(self, nums: list[int], modulo: int, k: int) -> int:
        # 1. 样例 1 中的一步  modulo=2, k=1, nums=[3,2,4] → arr=[1,0,0]。
        arr = [int(x % modulo == k) for x in nums]
        cnt = Counter()
        cnt[0] = 1
        ans = s = 0
        for x in arr:
            # 2. 本轮对 s 的贡献是 x。手推时保留累加前后的两个值，检查是否多算了一次。
            s += x
            ans += cnt[(s - k) % modulo]
            # 3. cnt 以 s % modulo 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[s % modulo] += 1
        return ans

# 解法 2 · 哈希计数、前缀和
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2845.%20Count%20of%20Interesting%20Subarrays
class SolutionV2:
  def countInterestingSubarrays(
      self,
      nums: list[int],
      modulo: int,
      k: int,
  ) -> int:
    ans = 0
    prefix = 0  # (number of nums[i] % modulo == k so far) % modulo
    prefixCount = collections.Counter({0: 1})

    for num in nums:
      if num % modulo == k:
        prefix = (prefix + 1) % modulo
      ans += prefixCount[(prefix - k + modulo) % modulo]
      # prefixCount 以 prefix 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
      prefixCount[prefix] += 1

    return ans

# 解法 3 · 逐项维护状态
# 时间复杂度：O(n)，其中 n 为 nums 的长度。 空间复杂度：O(min(n,modulo))。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/361/c/README.md
class SolutionV3:
    def countInterestingSubarrays(self, nums: List[int], modulo: int, k: int) -> int:
        cnt = [0] * min(len(nums) + 1, modulo)
        cnt[0] = 1  # 单独统计 s[0]=0
        ans = s = 0
        for x in nums:
            if x % modulo == k:
                # 1. 本轮对 s 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                s += 1
            if s >= k:
                ans += cnt[(s - k) % modulo]
            # 2. cnt 以 s % modulo 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[s % modulo] += 1
        return ans

Solution = SolutionV1

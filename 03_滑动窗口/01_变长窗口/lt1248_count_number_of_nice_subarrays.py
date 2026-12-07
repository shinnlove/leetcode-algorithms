# LeetCode 1248 · 统计「优美子数组」 / Count Number of Nice Subarrays · Medium
# 03_滑动窗口 / 01_变长窗口 · 全局 #266
# https://leetcode.cn/problems/count-number-of-nice-subarrays/
# 前缀和 + 数组或哈希表、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1248.Count%20Number%20of%20Nice%20Subarrays/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1248.%20Count%20Number%20of%20Nice%20Subarrays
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

# 解法 1 · 前缀和 + 数组或哈希表
# 恰好 $k$ 个奇数的子数组， $n ≤ 5× 10^4$。奇数看成 $1$、偶数看成 $0$ 后，即前缀和之差为 $k$ 的区间个数。 扫描时维护奇数个数 $t$，用计数器查已出现的 $t-k$ 次，再登记当前 $t$。前缀和把「恰好 $k$ 个奇数」变成哈希表上的一次查询。 题目求子数组中恰好有 $k$ 个奇数的子数组个数，我们可以求出每个前缀数组中奇数的个数 $t$，记录在数组或哈希表 $cnt$ 中。对于每个前缀数组，我们只需要求出前缀数组中奇数个数为 $t-k$ 的前缀数组个数，即为以当前前缀数组结尾的子数组个数。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1248.Count%20Number%20of%20Nice%20Subarrays/README.md
class SolutionV1:
    def numberOfSubarrays(self, nums: list[int], k: int) -> int:
        cnt = Counter({0: 1})
        ans = t = 0
        for v in nums:
            t += v & 1
            ans += cnt[t - k]
            cnt[t] += 1
        return ans

# 解法 2 · 逐项维护状态
# 完整实现位于本题的 Python 文件。返回处 `return numberOfSubarraysAtMost(k) - numberOfSubarraysAtMost(k - 1)` 给出了这一版最终取值的位置。
# 同一前缀奇数计数的频率在线维护，哈希版期望 O(n) 时间、O(n) 空间；双窗口版 O(n) 时间、O(1) 空间。
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1248.%20Count%20Number%20of%20Nice%20Subarrays
class SolutionV2:
  def numberOfSubarrays(self, nums: list[int], k: int) -> int:
    def numberOfSubarraysAtMost(k: int) -> int:
      ans = 0
      l = 0
      r = 0

      while r <= len(nums):
        if k >= 0:
          ans += r - l
          if r == len(nums):
            break
          if nums[r] & 1:
            k -= 1
          r += 1
        else:
          if nums[l] & 1:
            k += 1
          l += 1
      return ans

    return numberOfSubarraysAtMost(k) - numberOfSubarraysAtMost(k - 1)

Solution = SolutionV1



# 解法 3 · 广度优先搜索
# 用队列保存当前待处理的节点或状态，出队后再扩展下一批。
# 时间 O(n)，空间 O(k)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/count-number-of-nice-subarrays.cpp

class SolutionV3(object):
    def numberOfSubarrays(self, nums, k):
        """
        :type nums: List[int]
        :type k: int
        :rtype: int
        """
        result = 0
        dq = collections.deque([-1])
        for i in range(len(nums)):
            if nums[i]%2:
                dq.append(i)
            if len(dq) > k+1:
                # 从队首取出待扩展状态；新发现的状态从队尾加入。
                dq.popleft()
            if len(dq) == k+1:
                result += dq[1]-dq[0]
        return result

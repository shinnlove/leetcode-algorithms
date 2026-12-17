# LeetCode 313 · 超级丑数 / Super Ugly Number · Medium
# 配套笔记  ../LT_0313_动态规划_超级丑数.md
# 手算样例 1（参数列表 → 参考结果）  [12,[2,7,13,19]] → 32
# 自测  若把两个状态的某一维合并，后续可选的转移是否仍一致？据此判断这一维能否省去。
# 11_动态规划 / 06_多维状态与计数 · 全局 #956
# https://leetcode.cn/problems/super-ugly-number/
# 优先队列（小根堆）、堆
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0313.Super%20Ugly%20Number/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/313.%20Super%20Ugly%20Number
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

# 解法 1 · 优先队列（小根堆）
# 超级丑数只含给定质因子。若从小到大枚举正整数并试除，当 $n$ 很大时线性扫描过慢。 从 $1$ 出发，每次弹出堆顶 $x$，再把 $x× p$ 压回（防止溢出）。遇 $x$ 能被当前 $p$ 整除则停止后续质数，相当于欧拉筛去重。弹出 $n$ 次即为第 $n$ 个。 我们用一个优先队列（小根堆）维护所有可能的超级丑数，初始时将 $1$ 放入队列中。 每次从队列中取出最小的超级丑数 $x$，将 $x$ 乘以数组 `primes` 中的每个数，将乘积放入队列中，然后重复上述操作 $n$ 次即可得到第 $n$ 个超级丑数。 由于题目保证第 $n$ 个超级丑数在 $32$ 位带符号整数范围内，因此，我们将乘积放入队列之前，可以先判断乘积是否超过 $2^{31} - 1$，如果超过，则不需要将乘积放入队列中。另外，可以使用欧拉筛优化。
# 时间复杂度 O(nm log (nm))，空间复杂度 O(nm)。其中 m 和 n 分别为数组 primes 的长度和给定的整数 n。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0313.Super%20Ugly%20Number/README.md
class SolutionV1:
    def nthSuperUglyNumber(self, n: int, primes: list[int]) -> int:
        q = [1]
        x = 0
        mx = (1 << 31) - 1
        for _ in range(n):
            x = heappop(q)
            for k in primes:
                if x <= mx // k:
                    # 样例 1 中的一步  q=[], k=2, x=1 → q=[2]。
                    heappush(q, k * x)
                if x % k == 0:
                    break
        return x

# 解法 2 · 堆
# 时间 O(nlog k)，空间 O(k)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/313.%20Super%20Ugly%20Number
class SolutionV2:
  def nthSuperUglyNumber(self, n: int, primes: list[int]) -> int:
    k = len(primes)
    nums = [1]
    indices = [0] * k

    while len(nums) < n:
      nexts = [0] * k
      for i in range(k):
        nexts[i] = nums[indices[i]] * primes[i]
      next = min(nexts)
      for i in range(k):
        if next == nexts[i]:
          indices[i] += 1
      nums.append(next)

    # 需要交出的状态是 nums[-1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
    return nums[-1]

Solution = SolutionV1



# 解法 3 · Similar to 264. Ugly Number II
# 时间 O(nk)，空间 O(k)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/313.%20Super%20Ugly%20Number
class UglyNumV3:
  def __init__(self, prime: int, index: int, value: int):
    self.prime = prime
    self.index = index  # Point the next index of uglyNums.
    self.value = value  # prime * uglyNums[index]


class SolutionV3:
  def nthSuperUglyNumber(self, n: int, primes: list[int]) -> int:
    minHeap = []  # (value, prime, index)
    uglyNums = [1]

    for prime in primes:
      heapq.heappush(minHeap, (prime * uglyNums[0], prime, 1))

    while len(uglyNums) < n:
      uglyNums.append(minHeap[0][0])
      while minHeap[0][0] == uglyNums[-1]:
        _, prime, index = heapq.heappop(minHeap)
        heapq.heappush(minHeap, (prime * uglyNums[index], prime, index + 1))

    # 需要交出的状态是 uglyNums[-1]。从这一格反推，检查最小输入时是否已经填入了正确初值。
    return uglyNums[-1]

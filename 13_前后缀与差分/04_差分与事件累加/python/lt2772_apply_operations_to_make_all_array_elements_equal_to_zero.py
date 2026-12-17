# LeetCode 2772 · 使数组中的所有元素都等于零 / Apply Operations to Make All Array Elements Equal to Zero · Medium
# 配套笔记  ../LT_2772_前后缀与差分_使数组中的所有元素都等于零.md
# 手算样例 1（参数列表 → 参考结果）  [[2,2,3,1,1,0],3] → true
# 自测  对照端点相等的两个区间，确认何时撤销前一段的影响，再计算当前点的总量。
# 13_前后缀与差分 / 04_差分与事件累加 · 全局 #1621
# https://leetcode.cn/problems/apply-operations-to-make-all-array-elements-equal-to-zero/
# 差分数组 + 前缀和、BFS
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2772.Apply%20Operations%20to%20Make%20All%20Array%20Elements%20Equal%20to%20Zero/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2772.%20Apply%20Operations%20to%20Make%20All%20Array%20Elements%20Equal%20to%20Zero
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

# 解法 1 · 差分数组 + 前缀和
# 每次把长度为 $k$ 的窗口同时减 $1$，问能否把数组减成全零。模拟每次减一会超时，且必须从左到右确定每个位置被减的次数。 最左的非零位置 $i$ 只能靠覆盖 $i$ 的窗口来消掉，次数即为当前值。差分数组记录这段区间减操作，扫描时用前缀和还原实际值；若变负或窗口越界则失败。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2700-2799/2772.Apply%20Operations%20to%20Make%20All%20Array%20Elements%20Equal%20to%20Zero/README.md
class SolutionV1:
    def checkArray(self, nums: list[int], k: int) -> bool:
        n = len(nums)
        # 1. 样例 1 中的一步  n=6 → d=[0,0,0,0,0,0,0]。
        d = [0] * (n + 1)
        s = 0
        for i, x in enumerate(nums):
            # 2. 本轮对 s 的贡献是 d[i]。手推时保留累加前后的两个值，检查是否多算了一次。
            s += d[i]
            x += s
            if x == 0:
                continue
            if x < 0 or i + k > n:
                return False
            s -= x
            d[i + k] += x
        return True

# 解法 2 · BFS
# 时间 O(n)，空间 O(k)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2772.%20Apply%20Operations%20to%20Make%20All%20Array%20Elements%20Equal%20to%20Zero
class SolutionV2:
  def checkArray(self, nums: list[int], k: int) -> bool:
    if k == 1:
      return True

    needDecrease = 0
    # Store nums[i - k + 1..i] with decreasing nums[i - k + 1].
    dq = collections.deque()

    for i, num in enumerate(nums):
      # 边界自测  令 i 恰好等于 k，仍会进入这一分支。若改变比较符号，最小反例是什么？
      if i >= k:
        needDecrease -= dq.popleft()
      if nums[i] < needDecrease:
        return False
      decreasedNum = nums[i] - needDecrease
      dq.append(decreasedNum)
      needDecrease += decreasedNum

    return dq[-1] == 0

Solution = SolutionV1

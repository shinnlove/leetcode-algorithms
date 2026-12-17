# LeetCode 414 · 第三大的数 / Third Maximum Number · Easy
# 配套笔记  ../LT_0414_排序与分治_第三大的数.md
# 维护三个不同的最大值，小心哨兵与 int 下界。
# 手算样例 1（参数列表 → 参考结果）  [[3,2,1]] → 1
# 自测  排序会改变原来的位置，检查题目是否仍需要用原下标恢复结果。
# 21_排序与分治 / 03_排序应用与分治构造 · 全局 #469
# https://leetcode.cn/problems/third-maximum-number/
# 一次遍历、$O(n)$
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0414.Third%20Maximum%20Number/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/414.%20Third%20Maximum%20Number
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

# 解法 1 · 一次遍历
# 求第三大且需去重。排序后去重再取下标可行，但题目希望线性时间、常数空间。 维护三个变量 $m_1>m_2>m_3$，遇到已记录的值跳过，插入时整体右移。遍历结束若 $m_3$ 仍为哨兵，说明不足三个不同值，返回最大值。 相等必须跳过，否则同一数字会占满三个槽位。 我们可以使用三个变量 $m_1$, $m_2$, $m_3$ 分别表示数组中的第一大、第二大和第三大的数。初始时，我们将这三个变量都赋值为负无穷大。 然后，我们遍历数组中的每个数，对于每个数，我们将其与 $m_1$, $m_2$, $m_3$ 进行比较，根据比较的结果更新这三个变量。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0414.Third%20Maximum%20Number/README.md
class SolutionV1:
    def thirdMax(self, nums: list[int]) -> int:
        m1 = m2 = m3 = -inf
        for num in nums:
            if num in [m1, m2, m3]:
                continue
            # 1. 边界自测  令 num 恰好等于 m1，不会进入这一分支。若改变比较符号，最小反例是什么？
            if num > m1:
                m3, m2, m1 = m2, m1, num
            elif num > m2:
                m3, m2 = m2, num
            elif num > m3:
                # 2. 样例 1 中的一步  num=1 → m3=1。
                m3 = num
        return m3 if m3 != -inf else m1

# 解法 2 · $O(n)$
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/414.%20Third%20Maximum%20Number
class SolutionV2:
  def thirdMax(self, nums: list[int]) -> int:
    minHeap = []
    seen = set()

    for num in nums:
      if num not in seen:
        seen.add(num)
        heapq.heappush(minHeap, num)
        if len(minHeap) > 3:
          heapq.heappop(minHeap)

    if len(minHeap) == 2:
      heapq.heappop(minHeap)

    return minHeap[0]

Solution = SolutionV1



# 解法 3 · 使用set
# 用set去算，set的时间复杂度是O(n)。set的remove()方法可以去除某个值，不过每次只能去除一个。
# 用set去算，set的时间复杂度是O(n)。set的remove()方法可以去除某个值，不过每次只能去除一个。
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/400-499/414.%20Third%20Maximum%20Number%20%E7%AC%AC%E4%B8%89%E5%A4%A7%E7%9A%84%E6%95%B0.md
class SolutionV3(object):
    def thirdMax(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        nums_set = set(nums)
        if len(nums_set) < 3:
            return max(nums_set)
        nums_set.remove(max(nums_set))
        nums_set.remove(max(nums_set))
        _max = max(nums_set)
        return _max

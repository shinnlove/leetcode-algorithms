# LeetCode 2926 · 平衡子序列的最大和 / Maximum Balanced Subsequence Sum · Hard
# 配套笔记  ../LT_2926_高级查询数据结构_平衡子序列的最大和.md
# 手算样例 1（参数列表 → 参考结果）  [[3,3,5,6]] → 14
# 自测  将查询缩为一个点，再扩展到整个范围，分别验证边界的包含关系和下标偏移。
# 22_高级查询数据结构 / 01_线段树与树状数组 · 全局 #1906
# https://leetcode.cn/problems/maximum-balanced-subsequence-sum/
# 动态规划 + 树状数组、排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2926.Maximum%20Balanced%20Subsequence%20Sum/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2926.%20Maximum%20Balanced%20Subsequence%20Sum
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

# 解法 1 · 动态规划 + 树状数组
# 平衡条件 $nums[i]-nums[j] ≥ i-j$ 可改写为 $nums[i]-i ≥ nums[j]-j$。于是在序列 $arr[t]=nums[t]-t$ 上选取非降下标，使对应 $nums$ 之和最大。朴素 $f[i]=nums[i]+max_{j<i, arr[j]≤ arr[i]} f[j]$（或只取 $nums[i]$）是 $O(n^2)$，而 $n ≤ 10^5$。 对 $arr$ 离散化后，树状数组维护「 $arr$ 值不超过某阈值时的最大 $f$」。按原下标扫描，查询后再插入，全局再取一次前缀最大即得答案。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2926.Maximum%20Balanced%20Subsequence%20Sum/README.md
class BinaryIndexedTreeV1:
    def __init__(self, n: int):
        self.n = n
        self.c = [-inf] * (n + 1)

    def update(self, x: int, v: int):
        while x <= self.n:
            self.c[x] = max(self.c[x], v)
            # 1. 最低有效位代表当前节点覆盖的段长，也决定跳往下一个节点的距离。
            x += x & -x

    def query(self, x: int) -> int:
        mx = -inf
        while x:
            # 2. mx 是滚动维护的历史最大值。新候选 self.c[x] 不能改进时保留原值。
            mx = max(mx, self.c[x])
            x -= x & -x
        return mx


class SolutionV1:
    def maxBalancedSubsequenceSum(self, nums: list[int]) -> int:
        # 3. 样例 1 中的一步  nums=[3,3,5,6] → arr=[3,2,3,3]。
        arr = [x - i for i, x in enumerate(nums)]
        s = sorted(set(arr))
        tree = BinaryIndexedTreeV1(len(s))
        for i, x in enumerate(nums):
            # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            j = bisect_left(s, x - i) + 1
            v = max(tree.query(j), 0) + x
            tree.update(j, v)
        return tree.query(len(s))

# 解法 2 · 排序
# 把前缀累计量保存在树状数组，查询和单点更新逐层跳转。先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
# 时间 O(nlog n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2926.%20Maximum%20Balanced%20Subsequence%20Sum
class FenwickTreeV2:
  def __init__(self, n: int):
    self.vals = [0] * (n + 1)

  def maximize(self, i: int, val: int) -> None:
    """Updates the maximum sum of subsequence ending in (i - 1) with `val`."""
    while i < len(self.vals):
      self.vals[i] = max(self.vals[i], val)
      i += FenwickTreeV2.lowbit(i)

  def get(self, i: int) -> int:
    """Returns the maximum sum of subsequence ending in (i - 1)."""
    res = 0
    while i > 0:
      # 1. res 是滚动维护的历史最大值。新候选 self.vals[i] 不能改进时保留原值。
      res = max(res, self.vals[i])
      i -= FenwickTreeV2.lowbit(i)
    return res

  @staticmethod
  def lowbit(i: int) -> int:
    # 2. 最低有效位代表当前节点覆盖的段长，也决定跳往下一个节点的距离。
    return i & -i


class SolutionV2:
  def maxBalancedSubsequenceSum(self, nums: list[int]) -> int:
    # Let's define maxSum[i] := subsequence with the maximum sum ending in i
    # By observation:
    #    nums[i] - nums[j] >= i - j
    # => nums[i] - i >= nums[j] - j
    # So, if nums[i] - i >= nums[j] - j, where i > j,
    # maxSum[i] = max(maxSum[i], maxSum[j] + nums[i])
    ans = -math.inf
    tree = FenwickTreeV2(len(nums))

    for _, i in sorted([(num - i, i) for i, num in enumerate(nums)]):
      subseqSum = tree.get(i) + nums[i]
      tree.maximize(i + 1, subseqSum)
      # 3. ans 是滚动维护的历史最大值。新候选 subseqSum 不能改进时保留原值。
      ans = max(ans, subseqSum)

    return ans

Solution = SolutionV1

from sortedcontainers import SortedDict, SortedSet, SortedList

# 解法 3 · bst, 二分查找, 单调栈
# 时间 O(nlogn)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-balanced-subsequence-sum.cpp
# Time:  O(nlogn)
# Space: O(n)

from sortedcontainers import SortedList


# sorted list, binary search, mono stack
class SolutionV3(object):
    def maxBalancedSubsequenceSum(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        NEG_INF = float("-inf")
        def query(sl, k):
            # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            j = sl.bisect_left((k,))
            return sl[j-1][1] if j-1 >= 0 else NEG_INF
    
        def update(sl, k, v):
            # 左侧只允许严格小于查找值的项。若全部偏小，得到的是区间末尾之后的插入位置。
            j = sl.bisect_left((k,))
            if j < len(sl) and sl[j][0] == k:
                if not (sl[j][1] < v):
                    return
                del sl[j]
            elif not (j-1 < 0 or sl[j-1][1] < v):
                return
            sl.add((k, v))
            while j+1 < len(sl) and sl[j+1][1] <= sl[j][1]:
                del sl[j+1]

        sl = SortedList()
        for i, x in enumerate(nums):
            v = max(query(sl, (x-i)+1), 0)+x
            update(sl, x-i, v)
        return sl[-1][1]



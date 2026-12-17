# LeetCode 1331 · 数组序号转换 / Rank Transform of an Array · Easy
# 配套笔记  ../LT_1331_数组与哈希_数组序号转换.md
# 离散化后输出排名。
# 手算样例 1（参数列表 → 参考结果）  [[40,10,20,30]] → [4,1,2,3]
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #454
# https://leetcode.cn/problems/rank-transform-of-an-array/
# 离散化、排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1331.Rank%20Transform%20of%20an%20Array/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1331.%20Rank%20Transform%20of%20an%20Array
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

# 解法 1 · 离散化
# 把每个值换成从 $1$ 起的名次，相等则同名。直接对原数组两两比较是平方级， $n ≤ 10^5$。名次只取决于去重后的有序位置：排序去重得到 $t$，再对每个 $x$ 二分其在 $t$ 中的秩。 我们先复制一个数组 $t$，然后对其进行排序并去重，得到一个长度为 $m$ 且严格单调递增的数组。 然后我们遍历原数组 $arr$，对于其中的每个元素 $x$，我们利用二分查找得到 $x$ 在 $t$ 中的位置，那么该位置加一就是 $x$ 的排名。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 arr 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1331.Rank%20Transform%20of%20an%20Array/README.md
class SolutionV1:
    def arrayRankTransform(self, arr: list[int]) -> list[int]:
        # 样例 1 中的一步  arr=[40,10,20,30] → t=[10,20,30,40]。
        t = sorted(set(arr))
        # 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
        return [bisect_right(t, x) for x in arr]

# 解法 2 · 排序
# 时间 O(nlog n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1331.%20Rank%20Transform%20of%20an%20Array
class SolutionV2:
  def arrayRankTransform(self, arr: list[int]) -> list[int]:
    rank = {}

    for a in sorted(arr):
      if a not in rank:
        rank[a] = len(rank) + 1

    return map(rank.get, arr)

Solution = SolutionV1



# 解法 3 · 排序、哈希集合
# 与首解相比，省去二分定位。 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
# 时间 O(nlogn)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/rank-transform-of-an-array.cpp
# Time:  O(nlogn)
# Space: O(n)

class SolutionV3(object):
    def arrayRankTransform(self, arr):
        """
        :type arr: List[int]
        :rtype: List[int]
        """
        return map({x: i+1 for i, x in enumerate(sorted(set(arr)))}.get, arr)

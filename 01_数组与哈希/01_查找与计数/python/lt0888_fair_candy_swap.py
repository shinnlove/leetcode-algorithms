# LeetCode 888 · 公平的糖果交换 / Fair Candy Swap · Easy
# 配套笔记  ../LT_0888_数组与哈希_公平的糖果交换.md
# 手算样例 1（参数列表 → 参考结果）  [[1,1],[2,2]] → [1,2]
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #727
# https://leetcode.cn/problems/fair-candy-swap/
# 哈希表、哈希集合
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0888.Fair%20Candy%20Swap/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/888.%20Fair%20Candy%20Swap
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

# 解法 1 · 哈希表
# 各换一盒使两人糖数相等。设爱丽丝拿出 $a$、鲍勃拿出 $b$，则 $a-b$ 等于总差的一半。 $n≤ 10^4$，对每个 $a$ 扫描鲍勃会平方。 把鲍勃的盒重放入集合，枚举 $a$ 查 $a-diff$ 是否存在。题目保证有解。 我们可以先计算出爱丽丝和鲍勃的糖果总数之差，除以二得到需要交换的糖果数之差 $diff$，用一个哈希表 $s$ 存储鲍勃的糖果盒中的糖果数，然后遍历爱丽丝的糖果盒，对于每个糖果数 $a$，我们判断 $a - diff$ 是否在哈希表 $s$ 中，如果存在，说明找到了一组答案，返回即可。
# 时间复杂度 O(m + n)，空间复杂度 O(n)。其中 m 和 n 分别是爱丽丝和鲍勃的糖果盒的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0888.Fair%20Candy%20Swap/README.md
class SolutionV1:
    def fairCandySwap(self, aliceSizes: list[int], bobSizes: list[int]) -> list[int]:
        diff = (sum(aliceSizes) - sum(bobSizes)) >> 1
        # 样例 1 中的一步  bobSizes=[2,2] → s={2}。
        s = set(bobSizes)
        for a in aliceSizes:
            if (b := (a - diff)) in s:
                return [a, b]

# 解法 2 · 哈希集合
# 期望 O(n) 时间，索引、频数或栈上最多保留 O(n) 项；按余数开数组时空间为 O(k)。
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/888.%20Fair%20Candy%20Swap
class SolutionV2:
  def fairCandySwap(
      self,
      aliceSizes: list[int],
      bobSizes: list[int],
  ) -> list[int]:
    diff = (sum(aliceSizes) - sum(bobSizes)) // 2
    bobSizesSet = set(bobSizes)

    for aliceSize in aliceSizes:
      target = aliceSize - diff
      if target in bobSizesSet:
        return [aliceSize, target]

Solution = SolutionV1

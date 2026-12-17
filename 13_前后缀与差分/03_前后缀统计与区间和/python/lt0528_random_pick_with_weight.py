# LeetCode 528 · 按权重随机选择 / Random Pick with Weight · Medium
# 配套笔记  ../LT_0528_前后缀与差分_按权重随机选择.md
# 权重前缀和映射随机区间，二分找所属项。
# 手算样例 1（参数列表 → 参考结果）  [["Solution","pickIndex"],[[[1]],[]]] → [null,0]
# 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
# 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #219
# https://leetcode.cn/problems/random-pick-with-weight/
# 题解实现、前缀和 + Linear Search、Built-in
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0528.Random%20Pick%20with%20Weight/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/random-pick-with-weight.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/528.%20Random%20Pick%20with%20Weight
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

# 解法 1 · 前缀权重与随机抽样
# 按权重 $w[i]$ 做离散抽样，调用次数很多，不能每次线性扫描累加。 前缀和把权重变成数轴上的区间，均匀随机一个 $[1, S]$ 中的整数后再二分定位所属区间。构造 $O(n)$，单次抽取 $O(log n)$。下标要减一，因为前缀和数组在开头垫了 $0$。
# 前缀权重初始化 O(n)，二分抽样每次 O(log n)，索引占 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0528.Random%20Pick%20with%20Weight/README.md
class SolutionV1:
    def __init__(self, w: list[int]):
        self.s = [0]
        for c in w:
            self.s.append(self.s[-1] + c)

    def pickIndex(self) -> int:
        x = random.randint(1, self.s[-1])
        left, right = 1, len(self.s) - 1
        # 当 left 和 right 指向同一位置，循环结束。检查这最后一个位置的结果如何确定。
        while left < right:
            mid = (left + right) >> 1
            if self.s[mid] >= x:
                right = mid
            else:
                left = mid + 1
        return left - 1


# Your SolutionV1 object will be instantiated and called as such:
# obj = SolutionV1(w)
# param_1 = obj.pickIndex()

# 解法 2 · 前缀和 + 线性扫描
# To pick an index with probability proportional to its weight, imagine laying all weights on a number line. A weight of `3` takes up `3` units, a weight of `1` takes up `1` unit, and so on. We pick a random point on this line, then find which weight's segment contains that point. The larger the weight, the more likely its segment gets hit.
# 时间: O(n) for initializing and O(n) for each pickIndex() function call. 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/random-pick-with-weight.md
class SolutionV2:

    def __init__(self, w: List[int]):
        self.w = w
        self.total = sum(w)

    def pickIndex(self) -> int:
        target = self.total * random.random()
        curSum = 0
        for i in range(len(self.w)):
            curSum += self.w[i]
            # 边界自测  令 curSum 恰好等于 target，不会进入这一分支。若改变比较符号，最小反例是什么？
            if curSum > target:
                return i

# 解法 3 · Built-in
# 时间 Constructor: O(n) pickIndex(): O(log n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/528.%20Random%20Pick%20with%20Weight
class SolutionV3:
  def __init__(self, w: list[int]):
    self.prefix = list(itertools.accumulate(w))

  def pickIndex(self) -> int:
    target = random.randint(0, self.prefix[-1] - 1)
    # 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
    return bisect.bisect_right(range(len(self.prefix)), target,
                               key=lambda m: self.prefix[m])

Solution = SolutionV1

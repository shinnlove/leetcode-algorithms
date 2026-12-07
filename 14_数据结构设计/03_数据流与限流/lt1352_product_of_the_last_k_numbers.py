# LeetCode 1352 · 最后 K 个数的乘积 / Product of the Last K Numbers · Medium
# 14_数据结构设计 / 03_数据流与限流 · 全局 #431
# https://leetcode.cn/problems/product-of-the-last-k-numbers/
# 前缀积、前缀和
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1352.Product%20of%20the%20Last%20K%20Numbers/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1352.%20Product%20of%20the%20Last%20K%20Numbers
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

# 解法 1 · 前缀积
# 动态追加数字并查询末尾 $k$ 个的积。每次重乘是 $O(k)$，调用可达 $4 × 10^4$。前缀积使区间积变成两次取值相除。遇到 $0$ 时其后任何含该 $0$ 的积都是 $0$，因此把前缀重置为 $[1]$，查询时若长度不足 $k$ 则说明窗口里有 $0$。 我们初始化一个数组 $s$，其中 $s[i]$ 表示前 $i$ 个数字的乘积。 当调用 `add(num)` 时，我们判断 `num` 是否为 $0$，若是，则将 $s$ 置为 `[1]`，否则将 $s$ 的最后一个元素乘以 `num`，并将结果添加到 $s$ 的末尾。 当调用 `getProduct(k)` 时，此时判断 $s$ 的长度是否小于等于 $k$，若是，则返回 $0$，否则返回 $s$ 的最后一个元素除以 $s$ 的倒数第 $k + 1$ 个元素。即 $s[-1] / s[-k - 1]$。
# 时间复杂度 O(1)，空间复杂度 O(n)。其中 n 为调用 add 的次数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1300-1399/1352.Product%20of%20the%20Last%20K%20Numbers/README.md
class ProductOfNumbersV1:
    def __init__(self):
        self.s = [1]

    def add(self, num: int) -> None:
        if num == 0:
            self.s = [1]
            return
        self.s.append(self.s[-1] * num)

    def getProduct(self, k: int) -> int:
        return 0 if len(self.s) <= k else self.s[-1] // self.s[-k - 1]


# Your ProductOfNumbersV1 object will be instantiated and called as such:
# obj = ProductOfNumbersV1()
# obj.add(num)
# param_2 = obj.getProduct(k)

# 解法 2 · 前缀和
# 完整实现位于本题的 Python 文件。返回处 `return 0 if k >= len(self.prefix) else self.prefix[-1] // self.prefix[len(self.prefix) - k - 1]` 给出了这一版最终取值的位置。
# 时间 Constructor: O(1) add(num: int): O(1) getProduct(k: int): O(1)，空间 O(／add()／)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1352.%20Product%20of%20the%20Last%20K%20Numbers
class ProductOfNumbersV2:
  def __init__(self):
    self.prefix = [1]

  def add(self, num: int) -> None:
    if num == 0:
      self.prefix = [1]
    else:
      self.prefix.append(self.prefix[-1] * num)

  def getProduct(self, k: int) -> int:
    return 0 if k >= len(self.prefix) else self.prefix[-1] // self.prefix[len(self.prefix) - k - 1]

ProductOfNumbers = ProductOfNumbersV1

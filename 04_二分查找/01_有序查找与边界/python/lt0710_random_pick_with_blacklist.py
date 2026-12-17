# LeetCode 710 · 黑名单中的随机数 / Random Pick with Blacklist · Hard
# 配套笔记  ../LT_0710_二分查找_黑名单中的随机数.md
# 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
# 04_二分查找 / 01_有序查找与边界 · 全局 #1975
# https://leetcode.cn/problems/random-pick-with-blacklist/
# 哈希表、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0710.Random%20Pick%20with%20Blacklist/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/710.%20Random%20Pick%20with%20Blacklist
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
# 要从 $[0, n)$ 中等概率抽取不在黑名单中的整数， $n$ 很大而黑名单相对较短，每次现场扫描或拒绝采样都可能反复撞上黑名单。 合法整数恰好有 $k=n-|B|$ 个。若能把 $[0, k)$ 中「被拉黑」的位置一一映射到 $[k, n)$ 中的白名单，则只需在 $[0, k)$ 上均匀取数，再按映射替换即可。 预处理时把黑名单放入集合，从 $i=k$ 起跳过黑名单，将每个小于 $k$ 的黑名单值映到下一个可用的大号。 $pick$ 时取 $x\in[0,k)$，查表得 $d.get(x,x)$。
# B 个黑名单项。哈希重映射预处理期望 O(B)，pick 期望 O(1)，存储 O(B)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0710.Random%20Pick%20with%20Blacklist/README.md
class SolutionV1:
    def __init__(self, n: int, blacklist: list[int]):
        self.k = n - len(blacklist)
        self.d = {}
        i = self.k
        black = set(blacklist)
        for b in blacklist:
            if b < self.k:
                while i in black:
                    i += 1
                self.d[b] = i
                i += 1

    def pick(self) -> int:
        x = randrange(self.k)
        return self.d.get(x, x)


# Your SolutionV1 object will be instantiated and called as such:
# obj = SolutionV1(n, blacklist)
# param_1 = obj.pick()

# 解法 2 · 逐项维护状态
# 时间 Constructor pick(): O(／blacklist／)，空间 O(／blacklist／)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/710.%20Random%20Pick%20with%20Blacklist
class SolutionV2:
  def __init__(self, n: int, blacklist: list[int]):
    self.validRange = n - len(blacklist)
    self.dict = {}

    maxAvailable = n - 1

    for b in blacklist:
      self.dict[b] = -1

    for b in blacklist:
      if b < self.validRange:
        # Find the slot that haven't been used.
        while maxAvailable in self.dict:
          maxAvailable -= 1
        self.dict[b] = maxAvailable
        maxAvailable -= 1

  def pick(self) -> int:
    value = random.randint(0, self.validRange - 1)

    if value in self.dict:
      return self.dict[value]

    return value

Solution = SolutionV1



# 解法 3 · 二分查找、排序
# 时间 ctor: O(blogb)，空间 O(b)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/random-pick-with-blacklist.cpp
import random
class SolutionV3(object):
    
    def __init__(self, N, blacklist):
        """
        :type N: int
        :type blacklist: List[int]
        """
        self.__n = N-len(blacklist)
        # 1. 先使 blacklist 有序，后面的二分才能根据中点判断整侧元素。
        blacklist.sort()
        self.__blacklist = blacklist
        
    def pick(self):
        """
        :rtype: int
        """
        index = random.randint(0, self.__n-1)
        left, right = 0, len(self.__blacklist)-1
        while left <= right:
            # 2. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            mid = left+(right-left)//2
            if index+mid < self.__blacklist[mid]:
                right = mid-1
            else:
                # 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                left = mid+1
        return index+left




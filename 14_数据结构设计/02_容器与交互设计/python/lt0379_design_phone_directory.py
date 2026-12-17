# LeetCode 379 · 电话目录管理系统 / Design Phone Directory · Medium
# 配套笔记  ../LT_0379_数据结构设计_电话目录管理系统.md
# 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
# 14_数据结构设计 / 02_容器与交互设计 · 全局 #1781
# https://leetcode.cn/problems/design-phone-directory/
# 哈希表、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0379.Design%20Phone%20Directory/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/379.%20Design%20Phone%20Directory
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
# 号码池：取号、查询空闲、归还，均须均摊常数。数组扫描找空号过慢。 哈希集合存未分配号码。`get` 弹出任一元素，`check` 查是否仍在集合，`release` 加回。空集合返回 $-1$。
# 调用 get 方法时，我们从 available 中取出一个未被分配的电话号码，如果 available 为空，则返回 `-1`。时间复杂度 O(1)。 调用 check 方法时，我们只需要判断 number 是否在 available 中即可。时间复杂度 O(1)。 调用 release 方法时，我们将 number 添加到 available 中。时间复杂度 O(1)。 空间复杂度 O(n)。其中 n 是 maxNumbers 的值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0379.Design%20Phone%20Directory/README.md
class PhoneDirectoryV1:

    def __init__(self, maxNumbers: int):
        self.available = set(range(maxNumbers))

    def get(self) -> int:
        if not self.available:
            return -1
        return self.available.pop()

    def check(self, number: int) -> bool:
        return number in self.available

    def release(self, number: int) -> None:
        self.available.add(number)


# Your PhoneDirectoryV1 object will be instantiated and called as such:
# obj = PhoneDirectoryV1(maxNumbers)
# param_1 = obj.get()
# param_2 = obj.check(number)
# obj.release(number)

# 解法 2 · 逐项维护状态
# 时间 O(1)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/379.%20Design%20Phone%20Directory
class PhoneDirectoryV2:
  def __init__(self, maxNumbers: int):
    # the next available numbers
    self.next = [i + 1 for i in range(maxNumbers - 1)] + [0]
    # the current possible available number
    self.number = 0

  def get(self) -> int:
    if self.next[self.number] == -1:
      return -1
    ans = self.number
    self.number = self.next[self.number]
    self.next[ans] = -1  # Mark as used.
    return ans

  def check(self, number: int) -> bool:
    return self.next[number] != -1

  def release(self, number: int) -> None:
    if self.next[number] != -1:
      return
    self.next[number] = self.number
    self.number = number

PhoneDirectory = PhoneDirectoryV1

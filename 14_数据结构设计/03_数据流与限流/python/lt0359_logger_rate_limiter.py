# LeetCode 359 · 日志速率限制器 / Logger Rate Limiter · Easy
# 配套笔记  ../LT_0359_数据结构设计_日志速率限制器.md
# 每条日志保存下一次可打印时间。
# 自测  让两个操作紧邻边界发生，检查旧记录何时失效，以及重复调用会不会累计两次。
# 14_数据结构设计 / 03_数据流与限流 · 全局 #344
# https://leetcode.cn/problems/logger-rate-limiter/
# 哈希表、Map (unrealistic)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0359.Logger%20Rate%20Limiter/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/359.%20Logger%20Rate%20Limiter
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
# 同一消息 $10$ 秒内只打印一次，时间戳单调不减。每次扫描历史记录过慢。 哈希表记下该消息下次可打印的时间。当前时间尚未到达则拒绝；否则把下次时间设为 $t+10$ 并允许打印。 我们用一个哈希表 $ts$ 来存储每个消息的下一个可打印时间戳。在调用 `shouldPrintMessage` 方法时，我们检查当前时间戳是否大于等于消息的下一个可打印时间戳，若是则更新该消息的下一个可打印时间戳为当前时间戳加 10，并返回 `true`，否则返回 `false`。
# 时间复杂度 O(1)，空间复杂度 O(m)。其中 m 是不同消息的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0359.Logger%20Rate%20Limiter/README.md
class LoggerV1:

    def __init__(self):
        self.ts = {}

    def shouldPrintMessage(self, timestamp: int, message: str) -> bool:
        t = self.ts.get(message, 0)
        # 边界自测  令 t 恰好等于 timestamp，不会进入这一分支。若改变比较符号，最小反例是什么？
        if t > timestamp:
            return False
        self.ts[message] = timestamp + 10
        return True


# Your LoggerV1 object will be instantiated and called as such:
# obj = LoggerV1()
# param_1 = obj.shouldPrintMessage(timestamp,message)

# 解法 2 · Map (unrealistic)
# 时间 Constructor: O(1) shouldPrintMessage(timestamp: int, message: str): O(1)，空间 O(／shouldPrintMessage()／)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/359.%20Logger%20Rate%20Limiter
class LoggerV2:
  def __init__(self):
    # [(timestamp, message)]
    self.messageQueue = collections.deque()
    self.messageSet = set()

  def shouldPrintMessage(self, timestamp: int, message: str) -> bool:
    # Remove the messages that are 10 seconds from the current timestamp.
    while self.messageQueue:
      headTimestamp, headMessage = self.messageQueue[0]
      if timestamp < headTimestamp + 10:
        break
      self.messageQueue.popleft()
      self.messageSet.remove(headMessage)

    if message in self.messageSet:
      return False

    self.messageQueue.append((timestamp, message))
    self.messageSet.add(message)
    return True

Logger = LoggerV1

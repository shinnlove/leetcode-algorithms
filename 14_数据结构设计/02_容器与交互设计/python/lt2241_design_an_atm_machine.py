# LeetCode 2241 · 设计一个 ATM 机器 / Design an ATM Machine · Medium
# 配套笔记  ../LT_2241_数据结构设计_设计一个_ATM_机器.md
# 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
# 14_数据结构设计 / 02_容器与交互设计 · 全局 #1594
# https://leetcode.cn/problems/design-an-atm-machine/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2241.Design%20an%20ATM%20Machine/README.md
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

# 解法 1 · 模拟
# 面额只有五种，存取调用合计 $5000$ 次，金额可达 $10^9$。按张模拟每一种组合不可行，题目要求尽量用大面额，这正是贪心取整。 用长度为 $5$ 的数组记下库存。存款按位累加。取款从 $500$ 到 $20$ 依次取 $min(⌊ amount/d_i ⌋, cnt[i])$ 张；若最后仍有余额则整笔失败且不改库存，否则再扣减。面额数是常数，单次 $O(1)$。
# 对于 deposit 操作，我们只需要将对应面额的钞票数量加上即可。时间复杂度 O(1)。 对于 withdraw 操作，我们从大到小枚举每种面额的钞票，取出尽可能多且不超过 amount 的钞票，然后将 amount 减去取出的钞票面额之和，如果最后 amount 仍大于 0，说明无法取出 amount 的钞票，返回 -1 即可。否则，返回取出的钞票数量即可。时间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2241.Design%20an%20ATM%20Machine/README.md
class ATMV1:
    def __init__(self):
        self.d = [20, 50, 100, 200, 500]
        self.m = len(self.d)
        self.cnt = [0] * self.m

    def deposit(self, banknotesCount: list[int]) -> None:
        for i, x in enumerate(banknotesCount):
            self.cnt[i] += x

    def withdraw(self, amount: int) -> list[int]:
        ans = [0] * self.m
        for i in reversed(range(self.m)):
            ans[i] = min(amount // self.d[i], self.cnt[i])
            amount -= ans[i] * self.d[i]
        # 边界自测  令 amount 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
        if amount > 0:
            return [-1]
        for i, x in enumerate(ans):
            self.cnt[i] -= x
        return ans


# Your ATMV1 object will be instantiated and called as such:
# obj = ATMV1()
# obj.deposit(banknotesCount)
# param_2 = obj.withdraw(amount)

ATM = ATMV1

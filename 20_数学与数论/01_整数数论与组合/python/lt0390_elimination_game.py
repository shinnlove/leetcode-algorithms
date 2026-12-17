# LeetCode 390 · 消除游戏 / Elimination Game · Medium
# 配套笔记  ../LT_0390_数学与数论_消除游戏.md
# 手算样例 1（参数列表 → 参考结果）  [9] → 6
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #1590
# https://leetcode.cn/problems/elimination-game/
# 题解实现、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0390.Elimination%20Game/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/390.%20Elimination%20Game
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

# 解法 1 · 按消去方向更新首项与步长
# 从 $1\ldots n$ 交替从左、从右每隔一个删除，求最后剩下的数。模拟链表为 $O(n)$，而 $n$ 达 $10^9$。每轮长度减半，首尾与步长有闭式。 维护当前区间首 $a1$、尾 $an$、步长与剩余个数。从左删则首一定右移；从右删且长度为奇时首也右移。尾对称更新。剩一个时返回 $a1$。
# n 每轮减半，O(log(n+1)) 时间；迭代版辅助 O(1)，递归版 O(log(n+1))。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0390.Elimination%20Game/README.md
class SolutionV1:
    def lastRemaining(self, n: int) -> int:
        a1, an = 1, n
        i, step, cnt = 0, 1, n
        # 1. 边界自测  令 cnt 恰好等于 1，不会进入循环体。若改变比较符号，最小反例是什么？
        while cnt > 1:
            if i % 2:
                an -= step
                if cnt % 2:
                    a1 += step
            else:
                a1 += step
                if cnt % 2:
                    an -= step
            cnt >>= 1
            step <<= 1
            # 2. 样例 1 中的一步  i=0 → i=1。
            i += 1
        return a1

# 解法 2 · 逐项维护状态
# 时间 O(log n)，空间 O(log n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/390.%20Elimination%20Game
class SolutionV2:
  def lastRemaining(self, n: int) -> int:
    return 1 if n == 1 else 2 * (1 + n // 2 - self.lastRemaining(n // 2))


Solution = SolutionV1

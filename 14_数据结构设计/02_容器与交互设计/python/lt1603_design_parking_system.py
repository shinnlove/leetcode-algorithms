# LeetCode 1603 · 设计停车系统 / Design Parking System · Easy
# 配套笔记  ../LT_1603_数据结构设计_设计停车系统.md
# 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
# 14_数据结构设计 / 02_容器与交互设计 · 全局 #666
# https://leetcode.cn/problems/design-parking-system/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1603.Design%20Parking%20System/README.md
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
# 车型只有大、中、小三类，且 $addCar$ 至多调用 $1000$ 次，用三个计数器记录剩余车位即可在常数时间内判定。 每次到来一辆车，只需查看对应车型是否还有空位：若无则拒绝，否则减一并接受。 用长度为 $4$ 的数组 $cnt$ 按下标 $1,2,3$ 存放三类余量，避免分支上的重复逻辑。
# 时间复杂度 O(1)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1603.Design%20Parking%20System/README.md
class ParkingSystemV1:
    def __init__(self, big: int, medium: int, small: int):
        self.cnt = [0, big, medium, small]

    def addCar(self, carType: int) -> bool:
        if self.cnt[carType] == 0:
            return False
        self.cnt[carType] -= 1
        return True


# Your ParkingSystemV1 object will be instantiated and called as such:
# obj = ParkingSystemV1(big, medium, small)
# param_1 = obj.addCar(carType)

ParkingSystem = ParkingSystemV1

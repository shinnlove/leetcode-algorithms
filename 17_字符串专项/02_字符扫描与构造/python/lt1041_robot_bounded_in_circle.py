# LeetCode 1041 · 困于环中的机器人 / Robot Bounded In Circle · Medium
# 配套笔记  ../LT_1041_字符串专项_困于环中的机器人.md
# 手算样例 1（参数列表 → 参考结果）  ["GGLLGG"] → true
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #1252
# https://leetcode.cn/problems/robot-bounded-in-circle/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1041.Robot%20Bounded%20In%20Circle/README.md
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
# 指令可无限重复，不能真的走无限步。一轮之后机器人的位移与朝向完全决定以后是否循环：若已回到原点，或朝向不再向北，则反复执行会在平面上转圈。 用 $k\in[0,3]$ 表示北南西东，数组 $dist$ 记录四个方向走了多少步。左加一、右加三，前进累加当前方向。 一轮结束时南北相等且东西相等，或 $k\neq 0$，即判定为有界。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为指令字符串 instructions 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1041.Robot%20Bounded%20In%20Circle/README.md
class SolutionV1:
    def isRobotBounded(self, instructions: str) -> bool:
        k = 0
        dist = [0] * 4
        for c in instructions:
            if c == 'L':
                # 1. 样例 1 中的一步  k=1 → k=2。
                k = (k + 1) % 4
            elif c == 'R':
                k = (k + 3) % 4
            else:
                # 2. dist 以 k 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                dist[k] += 1
        return (dist[0] == dist[2] and dist[1] == dist[3]) or k != 0

Solution = SolutionV1

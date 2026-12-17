# LeetCode 2013 · 检测正方形 / Detect Squares · Medium
# 配套笔记  ../LT_2013_数据结构设计_检测正方形.md
# 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
# 14_数据结构设计 / 02_容器与交互设计 · 全局 #712
# https://leetcode.cn/problems/detect-squares/
# 哈希表
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2013.Detect%20Squares/README.md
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
# 总调用 $≤ 5000$，坐标在 $[0,1000]$。每次 $count$ 若枚举全部三点组合，最坏偏慢且实现繁琐。轴对齐正方形由一条水平边唯一确定另外两点。 用 $cnt[x][y]$ 记录重点。对查询 $(x_1,y_1)$，枚举已有横坐标 $x_2 \ne x_1$，边长 $d=x_2-x_1$，则上下两个正方形的另外两点坐标随之确定。 方案数为对应三个位置计数的乘积。 $add$ 为 $O(1)$， $count$ 对横坐标线性。 我们可以用一个哈希表 $cnt$ 维护所有点的信息，其中 $cnt[x][y]$ 表示点 $(x, y)$ 的个数。 当调用 $add(x, y)$ 方法时，我们将 $cnt[x][y]$ 的值加 $1$。 当调用 $count(x_1, y_1)$ 方法时，我们需要获取另外的三个点，构成一个轴对齐正方形。
# 时间复杂度方面，调用 add(x, y) 方法的时间复杂度为 O(1)，调用 count(x_1, y_1) 方法的时间复杂度为 O(n)；空间复杂度为 O(n)。其中 n 为数据流中的点的个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2013.Detect%20Squares/README.md
class DetectSquaresV1:
    def __init__(self):
        self.cnt = defaultdict(Counter)

    def add(self, point: list[int]) -> None:
        x, y = point
        self.cnt[x][y] += 1

    def count(self, point: list[int]) -> int:
        x1, y1 = point
        if x1 not in self.cnt:
            return 0
        ans = 0
        for x2 in self.cnt.keys():
            if x2 != x1:
                d = x2 - x1
                ans += self.cnt[x2][y1] * self.cnt[x1][y1 + d] * self.cnt[x2][y1 + d]
                ans += self.cnt[x2][y1] * self.cnt[x1][y1 - d] * self.cnt[x2][y1 - d]
        return ans


# Your DetectSquaresV1 object will be instantiated and called as such:
# obj = DetectSquaresV1()
# obj.add(point)
# param_2 = obj.count(point)

DetectSquares = DetectSquaresV1

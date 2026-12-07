# LeetCode 1826 · 有缺陷的传感器 / Faulty Sensor · Easy
# 02_双指针 / 01_相向与同向指针 · 全局 #1901
# https://leetcode.cn/problems/faulty-sensor/
# 遍历、双指针、双指针 (单次扫描)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1826.Faulty%20Sensor/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/faulty-sensor.md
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

# 解法 1 · 遍历
# 一个传感器会丢掉某个值并把后续数据前移，另一个保持正确。需要判断哪一个损坏，或无法区分。两数组只在错位后不同，暴力对齐所有丢弃位置为 $O(n^2)$，而 $n$ 虽不大，结构上只需一次错位比较。 先找到第一个不同下标 $i$，此后把 $sensor1[i+1:]$ 与 $sensor2[i:]$、以及反过来的一对比较。哪一侧无法对齐，即对应传感器丢失了数据；两边都能对齐则无法判定。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1800-1899/1826.Faulty%20Sensor/README.md
class SolutionV1:
    def badSensor(self, sensor1: list[int], sensor2: list[int]) -> int:
        i, n = 0, len(sensor1)
        while i < n - 1:
            if sensor1[i] != sensor2[i]:
                break
            i += 1
        while i < n - 1:
            if sensor1[i + 1] != sensor2[i]:
                return 1
            if sensor1[i] != sensor2[i + 1]:
                return 2
            i += 1
        return -1

# 解法 2 · 双指针
# 完整实现位于本题的 Python 文件。返回处 `return 1 if one else 2` 给出了这一版最终取值的位置。
# 时间: O(n) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/faulty-sensor.md
class SolutionV2:
    def badSensor(self, sensor1: List[int], sensor2: List[int]) -> int:
        n = len(sensor1)
        i = 0
        while i < n and sensor1[i] == sensor2[i]:
            i += 1

        one = two = True
        for j in range(i, n - 1):
            if sensor1[j] != sensor2[j + 1]:
                one = False
            if sensor2[j] != sensor1[j + 1]:
                two = False

        if one == two:
            return -1
        return 1 if one else 2

# 解法 3 · 双指针 (单次扫描)
# 完整实现位于本题的 Python 文件。返回处 `return 1 if sensor1[i] == sensor2[i + 1] else 2` 给出了这一版最终取值的位置。
# 时间: O(n) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/faulty-sensor.md
class SolutionV3:
    def badSensor(self, sensor1: List[int], sensor2: List[int]) -> int:
        n = len(sensor1)
        i = 0
        while i < n and sensor1[i] == sensor2[i]:
            i += 1
        while i + 1 < n and sensor1[i] == sensor2[i + 1] and sensor1[i + 1] == sensor2[i]:
            i += 1

        if i >= n - 1:
            return -1
        return 1 if sensor1[i] == sensor2[i + 1] else 2

Solution = SolutionV1

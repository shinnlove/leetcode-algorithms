# LeetCode 2337 · 移动片段得到字符串 / Move Pieces to Obtain a String · Medium
# 配套笔记  ../LT_2337_双指针_移动片段得到字符串.md
# 手算样例 1（参数列表 → 参考结果）  ["_L__R__R_","L______RR"] → true
# 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
# 02_双指针 / 01_相向与同向指针 · 全局 #513
# https://leetcode.cn/problems/move-pieces-to-obtain-a-string/
# 双指针、题解实现、Queue
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2337.Move%20Pieces%20to%20Obtain%20a%20String/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/move-pieces-to-obtain-a-string.md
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

# 解法 1 · 双指针
# `L` 只能左移、`R` 只能右移，且二者不能穿过对方。 $n ≤ 10^5$，模拟逐步移动过慢。去掉空位后，两串的字母序列必须相同。 抽出非 `_` 字符及其下标。对应字母不同则失败；`L` 的起点不能在目标右侧，`R` 不能在目标左侧。 替换操作实际上是将 `L` 往左移动（`L` 左边为 `_` 时才能移动），`R` 往右移动（`R` 右边是 `_` 时才能移动），但 `L` 无法穿过 `R`。所以，如果去掉 `start` 和 `target` 中的所有 `_`，剩下的字符应该是相同的，否则返回 `false`。 我们使用双指针 $i$ 和 $j$ 从头到尾遍历 `start` 和 `target`： - 如果当前字符为 `L` 且 $i\lt j$，那么这个 `L` 无法向右移动，返回 `false`； - 如果当前字符为 `R` 且 $i\gt j$，那么这个 `R` 无法向左移动，返回 `false`。
# 时间复杂度 O(n)。其中 n 表示字符串 start 或 target 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2337.Move%20Pieces%20to%20Obtain%20a%20String/README.md
class SolutionV1:
    def canChange(self, start: str, target: str) -> bool:
        # 样例 1 中的一步  start="_L__R__R_" → a=[("L",1),("R",4),("R",7)]。
        a = [(v, i) for i, v in enumerate(start) if v != '_']
        b = [(v, i) for i, v in enumerate(target) if v != '_']
        if len(a) != len(b):
            return False
        for (c, i), (d, j) in zip(a, b):
            if c != d:
                return False
            if c == 'L' and i < j:
                return False
            if c == 'R' and i > j:
                return False
        return True

# 解法 2 · 逐项维护状态
# 方法一先物化两份位置列表。双指针同步跳过 `_`，在原串上做同一组下标比较，省去额外数组，逻辑不变。
# 两条读指针单调前进。时间 O(n+m)，辅助 O(1)，n、m 是两路输入规模。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2300-2399/2337.Move%20Pieces%20to%20Obtain%20a%20String/README.md
class SolutionV2:
    def canChange(self, start: str, target: str) -> bool:
        n = len(start)
        i = j = 0
        while 1:
            while i < n and start[i] == '_':
                i += 1
            while j < n and target[j] == '_':
                j += 1
            if i >= n and j >= n:
                return True
            if i >= n or j >= n or start[i] != target[j]:
                return False
            if start[i] == 'L' and i < j:
                return False
            if start[i] == 'R' and i > j:
                return False
            i, j = i + 1, j + 1

# 解法 3 · Queue
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/move-pieces-to-obtain-a-string.md
class SolutionV3:
    def canChange(self, start: str, target: str) -> bool:
        n = len(start)
        startQ, targetQ = deque(), deque()
        for i in range(n):
            if start[i] != '_':
                startQ.append(i)
            if target[i] != '_':
                targetQ.append(i)

        if len(startQ) != len(targetQ):
            return False

        while startQ:
            i = startQ.popleft()
            j = targetQ.popleft()
            if start[i] != target[j]:
                return False
            if start[i] == 'L' and i < j:
                return False
            if start[i] == 'R' and i > j:
                return False
        return True

Solution = SolutionV1

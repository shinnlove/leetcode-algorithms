# LeetCode 1404 · 将二进制表示减到 1 的步骤数 / Number of Steps to Reduce a Number in Binary Representation to One · Medium
# 配套笔记  ../LT_1404_位运算_将二进制表示减到_1_的步骤数.md
# 手算样例 1（参数列表 → 参考结果）  ["1101"] → 6
# 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
# 19_位运算 / 01_异或位掩码与统计 · 全局 #971
# https://leetcode.cn/problems/number-of-steps-to-reduce-a-number-in-binary-representation-to-one/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1404.Number%20of%20Steps%20to%20Reduce%20a%20Number%20in%20Binary%20Representation%20to%20One/README.md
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
# 按题意反复对整数做「奇数加一、偶数右移」， $s$ 最长 $500$，若每次在二进制串上做加法并处理进位，最坏每次加一可能扫过整串。 从最低位向前看：当前位为 $0$ 时只需一次右移；为 $1$ 时先加一变成偶数再右移，加一产生的进位会向高位传播。因此不必改写字符串，用布尔 $carry$ 记录尚未消化的加一即可。 自右向左扫描 $s[1:]$（最高位单独处理），遇 $1$ 则步数加二并置位进位，遇 $0$ 则步数加一。扫描结束后若进位仍在，最高位还需再计一步。 我们模拟操作 $1$ 和 $2$，同时维护一个进位 $carry$ 来表示当前是否有进位，初始时 $carry = false$。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1404.Number%20of%20Steps%20to%20Reduce%20a%20Number%20in%20Binary%20Representation%20to%20One/README.md
class SolutionV1:
    def numSteps(self, s: str) -> int:
        carry = False
        ans = 0
        for c in s[:0:-1]:
            if carry:
                if c == '0':
                    c = '1'
                    carry = False
                else:
                    c = '0'
            if c == '1':
                # 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                ans += 1
                carry = True
            ans += 1
        if carry:
            ans += 1
        return ans

Solution = SolutionV1

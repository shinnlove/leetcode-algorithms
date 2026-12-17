# LeetCode 537 · 复数乘法 / Complex Number Multiplication · Medium
# 配套笔记  ../LT_0537_字符串专项_复数乘法.md
# 手算样例 1（参数列表 → 参考结果）  ["1+1i","1+1i"] → "0+2i"
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #1465
# https://leetcode.cn/problems/complex-number-multiplication/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0537.Complex%20Number%20Multiplication/README.md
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
# 复数乘法有闭式 $(a+bi)(c+di)=(ac-bd)+(ad+bc)i$。输入已是 `a+bi` 形式，拆出四个整数即可套公式。 去掉末尾 `i` 再按 `+` 分割，得到实部虚部；按公式计算后格式化回去。无需模拟多项式展开。
# 时间复杂度 O(1)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0537.Complex%20Number%20Multiplication/README.md
class SolutionV1:
    def complexNumberMultiply(self, num1: str, num2: str) -> str:
        a1, b1 = map(int, num1[:-1].split("+"))
        a2, b2 = map(int, num2[:-1].split("+"))
        return f"{a1 * a2 - b1 * b2}+{a1 * b2 + a2 * b1}i"

Solution = SolutionV1



# 解法 2 · 递归调用实现
# 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/537.%20Complex%20Number%20Multiplication
class SolutionV2:
  def complexNumberMultiply(self, num1: str, num2: str) -> str:
    a0, a1 = self._getReala0ndImag(num1)
    b0, b1 = self._getReala0ndImag(num2)
    return str(a0 * b0 - a1 * b1) + '+' + str(a0 * b1 + a1 * b0) + 'i'

  def _getReala0ndImag(self, s: str) -> tuple:
    return int(s[:s.index('+')]), int(s[s.index('+') + 1:-1])

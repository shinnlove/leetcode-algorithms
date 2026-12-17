# LeetCode 8 · 字符串转换整数 (atoi) / String to Integer (atoi) · Medium
# 配套笔记  ../LT_0008_字符串专项_字符串转换整数_(atoi).md
# 跳空格符号后解析数字，溢出要在乘十之前判断。
# 手算样例 1（参数列表 → 参考结果）  ["42"] → 42
# 自测  跟踪下一个尚未解析的字符位置。每完成一个片段后，检查是否还需要消费分隔符。
# 17_字符串专项 / 03_解析与编码 · 全局 #274
# https://leetcode.cn/problems/string-to-integer-atoi/
# 遍历字符串
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0008.String%20to%20Integer%20%28atoi%29/README.md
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

# 解法 1 · 遍历字符串
# 转换规则只需从左到右扫描一遍，时间复杂度为 $O(n)$， $n ≤ 200$ 可以接受。顺序不可颠倒：符号出现在数字之前，数字必须连续，一旦遇到非数字就应停止；最后还要把结果限制在 $32$ 位整数范围内。 若不允许使用 $64$ 位整数，则不能先算出完整结果再截断。我们累加绝对值，每次乘 $10$ 之前与 $⌊ (2^{31}-1)/10 ⌋$ 比较，一旦越界则按符号分别返回 $2^{31}-1$ 或 $-2^{31}$。正负情形共用同一上界，最后再乘以 $sign$；空串或全空格没有数字，返回 $0$。 我们首先判断字符串是否为空，如果是，直接返回 $0$。 否则，我们需要遍历字符串，跳过前导空格，判断第一个非空格字符是否为正负号。 接着遍历后面的字符，如果是数字，我们判断添加该数字是否会导致整数溢出，如果会，我们根据正负号返回结果。否则我们将数字添加到结果中。继续遍历后面的字符，直到遇到非数字字符或者遍历结束。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串的长度。我们只需要依次处理所有字符。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0008.String%20to%20Integer%20%28atoi%29/README.md
class SolutionV1:
    def myAtoi(self, s: str) -> int:
        if not s:
            return 0
        n = len(s)
        if n == 0:
            return 0
        i = 0
        while s[i] == ' ':
            i += 1
            if i == n:
                return 0
        # 1. 样例 1 中的一步  s[0]="4", i=0 → sign=1。
        sign = -1 if s[i] == '-' else 1
        if s[i] in ['-', '+']:
            i += 1
        res, flag = 0, (2**31 - 1) // 10
        while i < n:
            if not s[i].isdigit():
                break
            c = int(s[i])
            if res > flag or (res == flag and c > 7):
                return 2**31 - 1 if sign > 0 else -(2**31)
            # 2. res 中已有的十进制数字先左移一位，再把读到的新数字放进个位。
            res = res * 10 + c
            i += 1
        return sign * res

Solution = SolutionV1



# 解法 2 · 正则匹配实现
# Python代码如下。
# 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/1-99/8.%20String%20to%20Integer%20%28atoi%29%20%E5%AD%97%E7%AC%A6%E4%B8%B2%E8%BD%AC%E6%8D%A2%E6%95%B4%E6%95%B0%20%28atoi%29.md
import re
class SolutionV2(object):
    def myAtoi(self, num):
        """
        :type str: str
        :rtype: int
        """
        num = num.strip()
        if not num:
            return 0
        res = re.findall(r"^[+-]?\d+", num)
        if not res:
            return 0
        res = int(res[0])
        return max(min(res, 2 ** 31 - 1), -2 ** 31)

# LeetCode 12 · 整数转罗马数字 / Integer to Roman · Medium
# 配套笔记  ../LT_0012_数学与数论_整数转罗马数字.md
# 按数值从大到小贪心拼罗马数字。
# 手算样例 1（参数列表 → 参考结果）  [3749] → "MMMDCCXLIX"
# 自测  先把最小合法输入代入公式，再估计最大中间值。特别检查整除时是否丢掉了需要保留的余数。
# 20_数学与数论 / 01_整数数论与组合 · 全局 #108
# https://leetcode.cn/problems/integer-to-roman/
# 贪心
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0012.Integer%20to%20Roman/README.md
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

# 解法 1 · 贪心
# 按千、百、十、个分别查表，再单独处理 $4$、 $9$ 的减法写法，在 $1 ≤ num ≤ 3999$ 的范围内可以接受，但普通累加与减法形式要分成两套规则，分支多、容易遗漏。 注意到，若把 $CM=900$、 $CD=400$、 $XC=90$ 等也视为独立面额，罗马数字就变成一组从大到小的固定面值。题目保证表示唯一，因此每次选取还能放下的最大面额一定合法。我们按面额从大到小扫描，当前剩余值不小于该面额时便减去并拼接对应符号。 我们可以先将所有可能的符号 $cs$ 和对应的数值 $vs$ 列出来，然后从大到小枚举每个数值 $vs[i]$，每次尽可能多地使用该数值对应的符号 $cs[i]$，直到数字 $num$ 变为 $0$。
# 时间复杂度 O(m)，空间复杂度 O(m)。其中 m 为符号的个数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0012.Integer%20to%20Roman/README.md
class SolutionV1:
    def intToRoman(self, num: int) -> str:
        cs = ('M', 'CM', 'D', 'CD', 'C', 'XC', 'L', 'XL', 'X', 'IX', 'V', 'IV', 'I')
        vs = (1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1)
        ans = []
        for c, v in zip(cs, vs):
            # 1. 边界自测  令 num 恰好等于 v，仍会进入循环体。若改变比较符号，最小反例是什么？
            while num >= v:
                num -= v
                # 2. 样例 1 中的一步  c="M", ans=[] → ans=["M"]。
                ans.append(c)
        return ''.join(ans)

Solution = SolutionV1



# 解法 2 · 排序
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/integer-to-roman.cpp
# Time:  O(n)
# Space: O(1)

class SolutionV2(object):
    def intToRoman(self, num):
        """
        :type num: int
        :rtype: str
        """
        numeral_map = {1: "I", 4: "IV", 5: "V", 9: "IX", \
                       10: "X", 40: "XL", 50: "L", 90: "XC", \
                       100: "C", 400: "CD", 500: "D", 900: "CM", \
                       1000: "M"}
        keyset, result = sorted(numeral_map.keys()), []

        # 边界自测  令 num 恰好等于 0，不会进入循环体。若改变比较符号，最小反例是什么？
        while num > 0:
            for key in reversed(keyset):
                while num // key > 0:
                    num -= key
                    result += numeral_map[key]

        return "".join(result)



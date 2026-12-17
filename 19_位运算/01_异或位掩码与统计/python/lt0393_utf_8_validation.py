# LeetCode 393 · UTF-8 编码验证 / UTF-8 Validation · Medium
# 配套笔记  ../LT_0393_位运算_UTF-8_编码验证.md
# 手算样例 1（参数列表 → 参考结果）  [[197,130,1]] → true
# 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
# 19_位运算 / 01_异或位掩码与统计 · 全局 #1278
# https://leetcode.cn/problems/utf-8-validation/
# 一次遍历
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0393.UTF-8%20Validation/README.md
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

# 解法 1 · 一次遍历
# 校验整数数组是否为合法 UTF-8 字节流。需按首字节的前缀确定后续 $10$ 开头的个数。一次扫描即可。 $cnt$ 为仍待匹配的续字节。续字节须 `10xxxxxx`；否则按前缀判 $1$– $4$ 字节首部并设置 $cnt$。结束时 $cnt$ 须为 $0$，中途不符则失败。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为数组 data 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0393.UTF-8%20Validation/README.md
class SolutionV1:
    def validUtf8(self, data: list[int]) -> bool:
        cnt = 0
        for v in data:
            # 1. 边界自测  令 cnt 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
            if cnt > 0:
                if v >> 6 != 0b10:
                    return False
                # 2. 样例 1 中的一步  cnt=1 → cnt=0。
                cnt -= 1
            elif v >> 7 == 0:
                cnt = 0
            elif v >> 5 == 0b110:
                cnt = 1
            elif v >> 4 == 0b1110:
                cnt = 2
            elif v >> 3 == 0b11110:
                cnt = 3
            else:
                return False
        return cnt == 0

Solution = SolutionV1

# LeetCode 3606 · 优惠券校验器 / Coupon Code Validator · Easy
# 配套笔记  ../LT_3606_字符串专项_优惠券校验器.md
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #1679
# https://leetcode.cn/problems/coupon-code-validator/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3606.Coupon%20Code%20Validator/README.md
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
# $n≤ 100$，直接按规则过滤即可，无需更复杂的索引结构。有效券须标识符非空且仅含字母、数字与下划线，业务属于给定四类，且处于激活状态。 先收集满足条件的下标，再按 $(businessLine,code)$ 排序，最后按下标取出标识符。排序键与题目的类别优先级、字典序要求一致。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是优惠券的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3600-3699/3606.Coupon%20Code%20Validator/README.md
class SolutionV1:
    def validateCoupons(
        self, code: list[str], businessLine: list[str], isActive: list[bool]
    ) -> list[str]:
        def check(s: str) -> bool:
            if not s:
                return False
            for c in s:
                if not (c.isalpha() or c.isdigit() or c == "_"):
                    return False
            return True

        idx = []
        bs = {"electronics", "grocery", "pharmacy", "restaurant"}
        for i, (c, b, a) in enumerate(zip(code, businessLine, isActive)):
            if a and b in bs and check(c):
                # 样例 1 中的一步  i=0, idx=[] → idx=[0]。
                idx.append(i)
        idx.sort(key=lambda i: (businessLine[i], code[i]))
        return [code[i] for i in idx]

Solution = SolutionV1



# 解法 2 · 哈希表, 排序
# 与首解相比，省去递归调用。 先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。
# 时间 O(l * nlogn)，空间 O(n * l)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/coupon-code-validator.cpp
# Time:  O(l * nlogn)
# Space: O(n * l)

import itertools


# hash table, sort
class SolutionV2(object):
    def validateCoupons(self, code, businessLine, isActive):
        """
        :type code: List[str]
        :type businessLine: List[str]
        :type isActive: List[bool]
        :rtype: List[str]
        """
        LOOKUP = {"electronics":0, "grocery":1, "pharmacy":2, "restaurant":3}
        sorted_codes = []
        for c, b, a in zip(code, businessLine, isActive):
            if a and c and b in LOOKUP and all(x.isalnum() or x == '_' for x in c):
                sorted_codes.append((LOOKUP[b], c))
        # 直接重排 sorted_codes 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        sorted_codes.sort()
        return [c for _, c in sorted_codes]

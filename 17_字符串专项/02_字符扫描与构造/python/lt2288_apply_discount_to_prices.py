# LeetCode 2288 · 价格减免 / Apply Discount to Prices · Medium
# 配套笔记  ../LT_2288_字符串专项_价格减免.md
# 手算样例 2（参数列表 → 参考结果）  ["1 2 $3 4 $5 $6 7 8$ $9 $10$",100] → "1 2 $0.00 4 $0.00 $0.00 7 8$ $0.00 $10$"
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #1707
# https://leetcode.cn/problems/apply-discount-to-prices/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2288.Apply%20Discount%20to%20Prices/README.md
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
# 句子中形如 $\$$ 加正整数的单词视为价格，打完折后保留两位小数。长度 $10^5$，按空格拆词后逐个判断即可。 首字符为 $\$$ 且其余全是数字则改写为折扣后的金额，再拼回句子。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 sentence 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2288.Apply%20Discount%20to%20Prices/README.md
class SolutionV1:
    def discountPrices(self, sentence: str, discount: int) -> str:
        ans = []
        for w in sentence.split():
            if w[0] == '$' and w[1:].isdigit():
                w = f'${int(w[1:]) * (1 - discount / 100):.2f}'
            # 样例 1 中的一步  w="there", ans=[] → ans=["there"]。
            ans.append(w)
        return ' '.join(ans)

Solution = SolutionV1



# 解法 2 · string
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/apply-discount-to-prices.cpp

class SolutionV2(object):
    def discountPrices(self, sentence, discount):
        """
        :type sentence: str
        :type discount: int
        :rtype: str
        """
        def format(discount, x):
            return "${:d}.{:02d}".format(*divmod(int(x[1:])*(100-discount), 100)) if x[0] == '$' and x[1:].isdigit() else x

        return " ".join(format(discount, x) for x in sentence.split())

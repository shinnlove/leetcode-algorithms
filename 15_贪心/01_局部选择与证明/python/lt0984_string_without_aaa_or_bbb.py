# LeetCode 984 · 不含 AAA 或 BBB 的字符串 / String Without AAA or BBB · Medium
# 配套笔记  ../LT_0984_贪心_不含_AAA_或_BBB_的字符串.md
# 手算样例 1（参数列表 → 参考结果）  [1,2] → "abb"
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #1702
# https://leetcode.cn/problems/string-without-aaa-or-bbb/
# 贪心 + 构造
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0984.String%20Without%20AAA%20or%20BBB/README.md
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

# 解法 1 · 贪心 + 构造
# 用 $a$ 个 `'a'` 与 $b$ 个 `'b'` 构造不含 `aaa`/`bbb` 的串。较多的字母应优先成对输出并夹一个较少的，以免局部堆积。 $a>b$ 时放 `aab`， $b>a$ 时放 `bba`，相等放 `ab`，最后把剩余单字母接上。
# 时间复杂度 O(a+b)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0984.String%20Without%20AAA%20or%20BBB/README.md
class SolutionV1:
    def strWithout3a3b(self, a: int, b: int) -> str:
        ans = []
        while a and b:
            # 1. 边界自测  令 a 恰好等于 b，不会进入这一分支。若改变比较符号，最小反例是什么？
            if a > b:
                ans.append('aab')
                a, b = a - 2, b - 1
            elif a < b:
                # 2. 样例 1 中的一步  ans=[] → ans=["bba"]。
                ans.append('bba')
                a, b = a - 1, b - 2
            else:
                ans.append('ab')
                a, b = a - 1, b - 1
        if a:
            ans.append('a' * a)
        if b:
            ans.append('b' * b)
        return ''.join(ans)

Solution = SolutionV1

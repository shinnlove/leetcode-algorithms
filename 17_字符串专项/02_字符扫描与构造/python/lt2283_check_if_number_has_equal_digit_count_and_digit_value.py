# LeetCode 2283 · 判断一个数的数字计数是否等于数位的值 / Check if Number Has Equal Digit Count and Digit Value · Easy
# 配套笔记  ../LT_2283_字符串专项_判断一个数的数字计数是否等于数位的值.md
# 手算样例 1（参数列表 → 参考结果）  ["1210"] → true
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #1919
# https://leetcode.cn/problems/check-if-number-has-equal-digit-count-and-digit-value/
# 计数 + 枚举
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2283.Check%20if%20Number%20Has%20Equal%20Digit%20Count%20and%20Digit%20Value/README.md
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

# 解法 1 · 计数 + 枚举
# 要求 $num[i]$ 等于数字 $i$ 在串中的出现次数。长度至多 $10$，先计数再按下标核对即可。 $Counter$ 统计各位，再检查 $cnt[i]$ 是否等于 $num[i]$。
# 时间复杂度 O(n)，空间复杂度 O(／\Sigma／)。其中 n 是字符串 num 的长度，而 ／\Sigma／ 是数字的取值范围，即 10。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2283.Check%20if%20Number%20Has%20Equal%20Digit%20Count%20and%20Digit%20Value/README.md
class SolutionV1:
    def digitCount(self, num: str) -> bool:
        cnt = Counter(int(x) for x in num)
        return all(cnt[i] == int(x) for i, x in enumerate(num))

Solution = SolutionV1

# LeetCode 761 · 特殊的二进制字符串 / Special Binary String · Hard
# 配套笔记  ../LT_0761_字符串专项_特殊的二进制字符串.md
# 手算样例 1（参数列表 → 参考结果）  ["11011000"] → "11100100"
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #1512
# https://leetcode.cn/problems/special-binary-string/
# 递归 + 排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0761.Special%20Binary%20String/README.md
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

# 解法 1 · 递归 + 排序
# 特殊二进制串与合法括号串同构： $1$ 配 $0$。交换相邻特殊子串可使字典序变大，长度仅 $50$，但应利用递归结构而非枚举交换。 整串由若干并列的「 $1+$ 特殊串 $+0$」组成，内部仍是特殊串。要最大，应把各段内部先最大化，再按字典序从大到小拼接。 用计数找到每个平衡段，对去掉外壳后的内部递归，得到的列表逆序排序后连接。
# 时间复杂度 O(n^2)，空间复杂度 O(n)。其中 n 是字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0761.Special%20Binary%20String/README.md
class SolutionV1:
    def makeLargestSpecial(self, s: str) -> str:
        if s == '':
            return ''
        ans = []
        cnt = 0
        i = j = 0
        while i < len(s):
            # 样例 1 中的一步  cnt=0, s[0]="1", i=0 → cnt=1。
            cnt += 1 if s[i] == '1' else -1
            if cnt == 0:
                ans.append('1' + self.makeLargestSpecial(s[j + 1 : i]) + '0')
                j = i + 1
            i += 1
        ans.sort(reverse=True)
        return ''.join(ans)

Solution = SolutionV1

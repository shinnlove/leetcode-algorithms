# LeetCode 434 · 字符串中的单词数 / Number of Segments in a String · Easy
# 配套笔记  ../LT_0434_字符串专项_字符串中的单词数.md
# 手算样例 1（参数列表 → 参考结果）  ["Hello, my name is John"] → 5
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #1551
# https://leetcode.cn/problems/number-of-segments-in-a-string/
# 字符串分割、模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0434.Number%20of%20Segments%20in%20a%20String/README.md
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

# 解法 1 · 字符串分割
# 段由空格分隔。手写扫描要处理首尾与连续空格； $split$ 默认按空白切开并丢掉空段，直接得到段数。 语言库一次遍历即可，适合作为第一解。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0434.Number%20of%20Segments%20in%20a%20String/README.md
class SolutionV1:
    def countSegments(self, s: str) -> int:
        return len(s.split())

# 解法 2 · 模拟
# 方法一分配了单词列表。若只计数，遇到「非空格且前一格是空格（或位于开头）」即新段开始，额外空间降为常数。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0434.Number%20of%20Segments%20in%20a%20String/README.md
class SolutionV2:
    def countSegments(self, s: str) -> int:
        ans = 0
        for i, c in enumerate(s):
            if c != ' ' and (i == 0 or s[i - 1] == ' '):
                ans += 1
        return ans

Solution = SolutionV1



# 解法 3 · 正则表达式
# 正则``\s``表示匹配空格，``+``表示匹配一次或者任意多次。所以有以下代码。
# 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/400-499/434.%20Number%20of%20Segments%20in%20a%20String%20%E5%AD%97%E7%AC%A6%E4%B8%B2%E4%B8%AD%E7%9A%84%E5%8D%95%E8%AF%8D%E6%95%B0.md
class SolutionV3(object):
    def countSegments(self, s):
        """
        :type s: str
        :rtype: int
        """
        s = re.sub(r"\s+", " ", s)
        s = s.strip()
        if not s: return 0
        return len(s.split(" "))

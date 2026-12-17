# LeetCode 13 · 罗马数字转整数 / Roman to Integer · Easy
# 配套笔记  ../LT_0013_字符串专项_罗马数字转整数.md
# 较小数字在较大数字左侧时相减。
# 手算样例 1（参数列表 → 参考结果）  ["III"] → 3
# 自测  跟踪下一个尚未解析的字符位置。每完成一个片段后，检查是否还需要消费分隔符。
# 17_字符串专项 / 03_解析与编码 · 全局 #84
# https://leetcode.cn/problems/roman-to-integer/
# 哈希表 + 模拟、优先消费六个减法双字符、按千百十个位的合法串贪心消耗
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0013.Roman%20to%20Integer/README.md
# 本版依据题面独立实现
from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math, operator, random, re, string, sys, typing
from typing import *
from bisect import bisect_left, bisect_right, insort, insort_left, insort_right
from collections import Counter, defaultdict, deque, OrderedDict
from functools import cache, lru_cache, reduce, cmp_to_key
from heapq import heappush, heappop, heapify, heappushpop, heapreplace, nlargest, nsmallest, merge
from itertools import accumulate, chain, combinations, permutations, product, pairwise, groupby, zip_longest, repeat, count, combinations_with_replacement, islice
from math import inf, gcd, lcm, sqrt, isqrt, ceil, floor, log, log2, log10, factorial, comb, prod, atan2, pi, hypot, dist
from string import ascii_lowercase, ascii_uppercase, ascii_letters, digits
from operator import itemgetter, add, mul, xor, and_, or_

# 解法 1 · 哈希表 + 模拟
# 从左到右扫描，遇到 $IV$、 $IX$ 等六种减法组合再特殊处理，其余字符直接累加，在 $|s| ≤ 15$ 的范围内可以接受，但特例容易遗漏。 一个字符应当减去，当且仅当它比右侧相邻字符小；末位永远是加。因此不必枚举那六种组合。我们可以用哈希表记录每个字符的数值，从左到右比较相邻两位以决定正负，最后补上末位即可。 我们先用哈希表 $d$ 记录每个字符对应的数值，然后从左到右遍历字符串 $s$，如果当前字符对应的数值小于右边字符对应的数值，则减去当前字符对应的数值，否则加上当前字符对应的数值。
# 时间复杂度 O(n)，空间复杂度 O(m)。其中 n 和 m 分别为字符串 s 的长度和字符集的大小。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0013.Roman%20to%20Integer/README.md
class SolutionV1:
    def romanToInt(self, s: str) -> int:
        d = {'I': 1, 'V': 5, 'X': 10, 'L': 50, 'C': 100, 'D': 500, 'M': 1000}
        return sum((-1 if d[a] < d[b] else 1) * d[a] for a, b in pairwise(s)) + d[s[-1]]

# 解法 2 · 优先消费六个减法双字符
# 从左到右先检查 IV、IX、XL、XC、CD、CM，有匹配就一次消费两字符。其余位置按单字符计值。
# 时间 O(n)，辅助 O(1)，规则表大小固定。
# 本版依据题面独立实现
class SolutionV2:
    def romanToInt(self,s):
        value=dict(I=1,V=5,X=10,L=50,C=100,D=500,M=1000,IV=4,IX=9,XL=40,XC=90,CD=400,CM=900)
        i=total=0
        while i<len(s):
            token=s[i:i+2]
            if len(token)==2 and token in value: i+=2
            else: token=s[i]; i+=1
            total+=value[token]
        return total

# 解法 3 · 按千百十个位的合法串贪心消耗
# 题面保证输入合法。按 M、CM、D 等从大到小匹配前缀，消耗一个前缀就累加对应值。规则顺序保证每次匹配最长的当前数位。
# 时间 O(13n)，辅助 O(1)，13 是固定的符号数。
# 本版依据题面独立实现
class SolutionV3:
    def romanToInt(self,s):
        tokens=("M","CM","D","CD","C","XC","L","XL","X","IX","V","IV","I")
        values=(1000,900,500,400,100,90,50,40,10,9,5,4,1)
        at=total=0
        for word,v in zip(tokens,values):
            while s.startswith(word,at):
                at+=len(word); total+=v
        return total

Solution = SolutionV1

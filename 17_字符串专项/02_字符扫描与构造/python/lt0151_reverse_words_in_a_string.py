# LeetCode 151 · 反转字符串中的单词 / Reverse Words in a String · Medium
# 配套笔记  ../LT_0151_字符串专项_反转字符串中的单词.md
# 反转单词顺序并规范空格。
# 手算样例 1（参数列表 → 参考结果）  ["the sky is blue"] → "blue is sky the"
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #63
# https://leetcode.cn/problems/reverse-words-in-a-string/
# 单词边界切分后逆序输出、从右向左扫描，直接按目标顺序拼接、整串反转，再逐词反转并压紧空格
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0151.Reverse%20Words%20in%20a%20String/README.md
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

# 解法 1 · 单词边界切分后逆序输出
# 要反转单词顺序并挤掉多余空格。 $n≤ 10^4$。用双指针扫描，跳过空格后截出每个单词，收集后再整体反转拼接，首尾与词间空格自然消失。 我们可以使用双指针 $i$ 和 $j$，每次找到一个单词，将其添加到结果列表中，最后将结果列表反转，再拼接成字符串即可。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0151.Reverse%20Words%20in%20a%20String/README.md
class SolutionV1:
    def reverseWords(self, s: str) -> str:
        words = []
        i, n = 0, len(s)
        # 1. 边界自测  令 i 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？
        while i < n:
            while i < n and s[i] == " ":
                i += 1
            if i < n:
                j = i
                while j < n and s[j] != " ":
                    # 2. 样例 1 中的一步  j=0 → j=1。
                    j += 1
                words.append(s[i:j])
                i = j
        return " ".join(words[::-1])

# 解法 2 · 从右向左扫描，直接按目标顺序拼接
# 从右端跳过空格，向左找到单词开头后直接写入输出。写词之前按是否已有输出决定要不要加一个空格。
# 时间 O(n)，结果缓冲 O(n)。
# 本版依据题面独立实现
class SolutionV2:
    def reverseWords(self,s):
        right=len(s)
        words=[]
        while right:
            while right and s[right-1]==" ": right-=1
            if not right: break
            left=right
            while left and s[left-1]!=" ": left-=1
            words.append(s[left:right]); right=left
        return " ".join(words)

# 解法 3 · 整串反转，再逐词反转并压紧空格
# 整串反转后，词的次序已经正确，只有内部字符方向和多余空格需要修复。写入游标始终不超过读取游标。
# 时间 O(n)。C++ 在值参数缓冲区原地处理，Java/Python 的可变字符副本占 O(n)。
# 本版依据题面独立实现
class SolutionV3:
    def reverseWords(self,s):
        a=list(reversed(s)); i=write=0
        while i<len(a):
            while i<len(a) and a[i]==" ": i+=1
            if i==len(a): break
            if write: a[write]=" "; write+=1
            start=write
            while i<len(a) and a[i]!=" ":
                a[write]=a[i];write+=1;i+=1
            a[start:write]=reversed(a[start:write])
        return "".join(a[:write])

Solution = SolutionV1

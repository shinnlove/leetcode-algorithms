# LeetCode 890 · 查找和替换模式 / Find and Replace Pattern · Medium
# 配套笔记  ../LT_0890_数组与哈希_查找和替换模式.md
# 哈希表：每个单词与pattern建立一一映射，正向一致还不够，不同源字符不能都映到同一个目标字符。逐位置验证，两张映射共同约束。
# 手算样例 1（参数列表 → 参考结果）  [["abc","deq","mee","aqq","dkd","ccc"],"abb"] → ["mee","aqq"]
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #859
# https://leetcode.cn/problems/find-and-replace-pattern/
# 哈希表、哈希集合
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0890.Find%20and%20Replace%20Pattern/README.md
# https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-and-replace-pattern.cpp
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

# 解法 1 · 哈希表
# 每个单词与pattern建立一一映射，正向一致还不够，不同源字符不能都映到同一个目标字符。逐位置验证，两张映射共同约束。
# 总输入字符数S，平均时间O(S)，辅助空间O(字符集大小)，返回匹配单词引用的列表另计。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0890.Find%20and%20Replace%20Pattern/README.md
class SolutionV1:
    def findAndReplacePattern(self, words: list[str], pattern: str) -> list[str]:
        def match(s, t):
            m1, m2 = [0] * 128, [0] * 128
            for i, (a, b) in enumerate(zip(s, t), 1):
                if m1[ord(a)] != m2[ord(b)]:
                    return False
                m1[ord(a)] = m2[ord(b)] = i
            return True

        return [word for word in words if match(word, pattern)]

# 解法 2 · 哈希集合
# 时间 O(n * l)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-and-replace-pattern.cpp
# Time:  O(n * l)
# Space: O(1)

import itertools


class SolutionV2(object):
    def findAndReplacePattern(self, words, pattern):
        """
        :type words: List[str]
        :type pattern: str
        :rtype: List[str]
        """
        def match(word):
            lookup = {}
            for x, y in zip(pattern, word):
                if lookup.setdefault(x, y) != y:
                    return False
            return len(set(lookup.values())) == len(lookup.values())

        return filter(match, words)

Solution = SolutionV1



# 解法 3 · 单字典
# 如果使用单字典，需要判断word向pattern的映射和pattern向word的映射。这个代码就没有什么好说的了。 Python代码如下：
# L 为所有输入字符总数。字符频次或映射的处理通常期望 O(L)，辅助最多 O(L)；对每条字符串排序的实现可用 O(L log(L+1)) 作上界。
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/800-899/890.%20Find%20and%20Replace%20Pattern%20%E6%9F%A5%E6%89%BE%E5%92%8C%E6%9B%BF%E6%8D%A2%E6%A8%A1%E5%BC%8F.md
class SolutionV3(object):
    def findAndReplacePattern(self, words, pattern):
        """
        :type words: List[str]
        :type pattern: str
        :rtype: List[str]
        """
        res = []
        for word in words:
            if len(word) != len(pattern): continue
            d = dict()
            isMatch = True
            for i, c in enumerate(pattern):
                if c in d:
                    if d[c] != word[i]:
                        isMatch = False
                        break
                d[c] = word[i]
            d = dict()
            for i, c in enumerate(word):
                if c in d:
                    if d[c] != pattern[i]:
                        isMatch = False
                        break
                d[c] = pattern[i]
            if isMatch:
                res.append(word)
        return res

# LeetCode 819 · 最常见的单词 / Most Common Word · Easy
# 配套笔记  ../LT_0819_数组与哈希_最常见的单词.md
# 正则匹配/双指针 + 哈希表：正则只取连续字母，先转小写，标点作为分隔符而不是简单删除。跳过禁用词，统计剩余词频并选最大者。
# 手算样例 1（参数列表 → 参考结果）  ["Bob hit a ball, the hit BALL flew far after it was hit.",["hit"]] → "ball"
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #720
# https://leetcode.cn/problems/most-common-word/
# 正则匹配/双指针 + 哈希表
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0819.Most%20Common%20Word/README.md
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

# 解法 1 · 正则匹配/双指针 + 哈希表
# 正则只取连续字母，先转小写，标点作为分隔符而不是简单删除。跳过禁用词，统计剩余词频并选最大者。 正则匹配（或双指针）找出所有单词，用哈希表统计每个单词出现的频率，找到出现未在 banned 中出现且频率最大的单词。
# 段落字符数n、禁用词总字符数b：平均时间O(n+b)，辅助空间O(n+b)，含小写副本和保存的词。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0819.Most%20Common%20Word/README.md
class SolutionV1:
    def mostCommonWord(self, paragraph: str, banned: list[str]) -> str:
        # 样例 1 中的一步  banned=["hit"] → s={"hit"}。
        s = set(banned)
        p = Counter(re.findall('[a-z]+', paragraph.lower()))
        return next(word for word, _ in p.most_common() if word not in s)

Solution = SolutionV1



# 解法 2 · 正则+统计
# 字符串问题都不是问题。 因为要过滤掉标点，所以可以使用很多次的replace函数，但这样太蠢了。直接正则搞定，使用sub函数可以实现替换，即把出现过的标点符号替换成空格`" "`。并且把字符串转成小写。 例如对于case：
# 设 n 为输入中被读入的元素或字符总数。逐项扫描与栈/索引操作合计 O(n)，哈希操作按期望常数计。含缓冲的辅助空间上界 O(n)。
# 参考 https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/800-899/819.%20Most%20Common%20Word%20%E6%9C%80%E5%B8%B8%E8%A7%81%E7%9A%84%E5%8D%95%E8%AF%8D.md
class SolutionV2:
    def mostCommonWord(self, paragraph, banned):
        """
        :type paragraph: str
        :type banned: List[str]
        :rtype: str
        """
        p = re.compile(r"[!?',;.]")
        sub_para = p.sub(' ', paragraph.lower())
        words = sub_para.split(' ')
        words = [word for word in words if word and word not in banned]
        count = collections.Counter(words)
        return count.most_common(1)[0][0]



# 解法 3 · 哈希计数、哈希集合
# 与首解相比，省去正则匹配。 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
# 时间 O(m + n), m is the size of banned, n is the size of paragraph，空间 O(m + n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/most-common-word.cpp
# Time:  O(m + n), m is the size of banned, n is the size of paragraph
# Space: O(m + n)

import collections


class SolutionV3(object):
    def mostCommonWord(self, paragraph, banned):
        """
        :type paragraph: str
        :type banned: List[str]
        :rtype: str
        """
        lookup = set(banned)
        counts = collections.Counter(word.strip("!?',.")
                                     for word in paragraph.lower().split())

        result = ''
        for word in counts:
            if (not result or counts[word] > counts[result]) and \
               word not in lookup:
                result = word
        return result


# LeetCode 30 · 串联所有单词的子串 / Substring with Concatenation of All Words · Hard
# 配套笔记  ../LT_0030_滑动窗口_串联所有单词的子串.md
# 按单词长度分组扫描，按词统计频次而非按字符。
# 手算样例 1（参数列表 → 参考结果）  ["barfoothefoobarman",["foo","bar"]] → [0,9]
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #174
# https://leetcode.cn/problems/substring-with-concatenation-of-all-words/
# 哈希表 + 滑动窗口
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0030.Substring%20with%20Concatenation%20of%20All%20Words/README.md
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

# 解法 1 · 哈希表 + 滑动窗口
# 串联子串的长度固定为 $n· k$。若枚举 $s$ 的每个起点再判断该窗口是否为 $words$ 的某个排列，每个窗口还需切成 $n$ 段，时间约为 $O(mnk)$。在 $m ≤ 10^4$、 $n ≤ 5000$、 $k ≤ 30$ 的范围下无法通过。 单词等长，合法窗口的起点必然落在模 $k$ 的同一剩余类中，且相邻窗口只相差一个单词。因此词频可以用哈希表沿窗口差分维护，而不必每个起点重新统计。对齐方式只有 $k$ 种。 为此对每个余数 $i \in [0, k)$ 维护一个滑动窗口：右端每次纳入一个长为 $k$ 的词；词不在 $cnt$ 中则整窗作废；某词次数过多则收缩左端；窗口恰好含 $n$ 个词时记下左端。每个字符进出窗口常数次，总时间 $O(mk)$。 我们用哈希表 $cnt$ 统计 $words$ 中每个单词出现的次数，用哈希表 $cnt1$ 统计当前滑动窗口中每个单词出现的次数。
# 时间复杂度 O(mk)，空间复杂度 O(nk)。其中 m 和 n 分别是字符串 s 和字符串数组 words 的长度，而 k 是字符串数组 words 中单词的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0030.Substring%20with%20Concatenation%20of%20All%20Words/README.md
class SolutionV1:
    def findSubstring(self, s: str, words: list[str]) -> list[int]:
        # 1. 样例 1 中的一步  words=["foo","bar"] → cnt={"foo":1,"bar":1}。
        cnt = Counter(words)
        m, n = len(s), len(words)
        k = len(words[0])
        ans = []
        for i in range(k):
            l = r = i
            cnt1 = Counter()
            # 2. 注意一次移出未必足够。每次移动边界后，都要让窗口内的统计量同步变化。
            while r + k <= m:
                t = s[r : r + k]
                r += k
                if cnt[t] == 0:
                    l = r
                    cnt1.clear()
                    continue
                # 3. cnt1 以 t 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                cnt1[t] += 1
                while cnt1[t] > cnt[t]:
                    rem = s[l : l + k]
                    l += k
                    # 4. cnt1 以 rem 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                    cnt1[rem] -= 1
                if r - l == n * k:
                    ans.append(l)
        return ans

Solution = SolutionV1



# 解法 2 · 哈希计数
# 时间 O((m + n) * k), m is the length of the string,，空间 O(n * k)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/substring-with-concatenation-of-all-words.cpp
# Time:  O((m + n) * k), where m is string length, n is dictionary size, k is word length
# Space: O(n * k)

import collections


class SolutionV2(object):
    def findSubstring(self, s, words):
        """
        :type s: str
        :type words: List[str]
        :rtype: List[int]
        """
        if not words:
            return []

        result, m, n, k = [], len(s), len(words), len(words[0])
        if m < n*k:
            return result

        lookup = collections.defaultdict(int)
        for i in words:
            lookup[i] += 1                # Space: O(n * k)

        for i in range(k):               # Time:  O(k)
            left, count = i, 0
            tmp = collections.defaultdict(int)
            for j in range(i, m-k+1, k): # Time:  O(m / k)
                s1 = s[j:j+k]             # Time:  O(k)
                if s1 in lookup:
                    # 1. tmp 以 s1 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    tmp[s1] += 1
                    count += 1
                    while tmp[s1] > lookup[s1]:
                        # 2. tmp 以 s[left:left+k] 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                        tmp[s[left:left+k]] -= 1
                        count -= 1
                        left += k
                    if count == n:
                        result.append(left)
                else:
                    tmp = collections.defaultdict(int)
                    count = 0
                    left = j+k
        return result



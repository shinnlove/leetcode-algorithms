# LeetCode 2273 · 移除字母异位词后的结果数组 / Find Resultant Array After Removing Anagrams · Easy
# 配套笔记  ../LT_2273_字符串专项_移除字母异位词后的结果数组.md
# 手算样例 1（参数列表 → 参考结果）  [["abba","baba","bbaa","cd","cd"]] → ["abba","cd"]
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #1363
# https://leetcode.cn/problems/find-resultant-array-after-removing-anagrams/
# 模拟
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2273.Find%20Resultant%20Array%20After%20Removing%20Anagrams/README.md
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
# 反复删除与前一个词互为字母异位词的词，直到相邻都不是。词数与词长都很小，一次从左到右保留「与答案末尾不是异位词」的词即可，因为删除不影响更早已经合法的相邻对。 先放入 $words[0]$，其后仅当 $check(s,t)$ 判定不是异位词时追加。 $check$ 用计数数组比较，长度不同则一定保留。
# 时间复杂度 O(L)，空间复杂度 O(／\Sigma／)。其中 L 是数组 words 的长度，而 \Sigma 是字符集，这里是小写英文字母，所以 ／\Sigma／ = 26。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2273.Find%20Resultant%20Array%20After%20Removing%20Anagrams/README.md
class SolutionV1:
    def removeAnagrams(self, words: list[str]) -> list[str]:
        def check(s: str, t: str) -> bool:
            if len(s) != len(t):
                return True
            # 1. 样例 1 中的一步  s="abba" → cnt={"a":2,"b":2}。
            cnt = Counter(s)
            for c in t:
                # 2. cnt 以 c 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                cnt[c] -= 1
                if cnt[c] < 0:
                    return True
            return False

        return [words[0]] + [t for s, t in pairwise(words) if check(s, t)]

Solution = SolutionV1



# 解法 2 · 排序
# 时间 O(n * llogl)，空间 O(l)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-resultant-array-after-removing-anagrams.cpp
import collections
class SolutionV2(object):
    def removeAnagrams(self, words):
        """
        :type words: List[str]
        :rtype: List[str]
        """
        result = []
        prev = None
        for x in words:
            s = sorted(x)
            if prev and prev == s:
                continue
            prev = s
            result.append(x)
        return result


# Time:  O(n * llogl)
# Space: O(l)
import collections


# sort



# 解法 3 · 哈希计数
# 与首解相比，省去递归调用。 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。
# 时间复杂度：O(nL) 或者 O(nLlog L)，其中 n 是 words 的长度，L≤ 10 是 words[i] 的最大长度。 空间复杂度：O(L)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/293/a/2273.md
class SolutionV3:
    def removeAnagrams(self, words: List[str]) -> List[str]:
        k = 1
        for s, t in pairwise(words):
            if Counter(s) != Counter(t):
                words[k] = t
                k += 1
        del words[k:]
        return words

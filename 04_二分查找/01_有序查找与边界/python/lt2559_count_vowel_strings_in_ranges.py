# LeetCode 2559 · 统计范围内的元音字符串数 / Count Vowel Strings in Ranges · Medium
# 配套笔记  ../LT_2559_二分查找_统计范围内的元音字符串数.md
# 手算样例 1（参数列表 → 参考结果）  [["aba","bcb","ece","aa","e"],[[0,2],[1,4],[1,1]]] → [2,3,0]
# 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
# 04_二分查找 / 01_有序查找与边界 · 全局 #1208
# https://leetcode.cn/problems/count-vowel-strings-in-ranges/
# 预处理 + 二分查找、前缀和、前缀和 + Bitmask
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2559.Count%20Vowel%20Strings%20in%20Ranges/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-vowel-strings-in-ranges.md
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

# 解法 1 · 预处理 + 二分查找
# 若干区间查询：有多少单词首尾都是元音。每次现场判断区间内每个单词， $q$ 与 $n$ 达 $10^5$ 时过慢。 预处理出所有满足条件的下标，有序存放。一次查询变成“有多少下标落在 $[l,r]$”，两次二分之差即可。
# 时间复杂度 O(n + m log n)，空间复杂度 O(n)。其中 n 和 m 分别是数组 words 和 queries 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2559.Count%20Vowel%20Strings%20in%20Ranges/README.md
class SolutionV1:
    def vowelStrings(self, words: list[str], queries: list[list[int]]) -> list[int]:
        vowels = set("aeiou")
        # 样例 1 中的一步  words=["aba","bcb","ece","aa","e"] → nums=[0,2,3,4]。
        nums = [i for i, w in enumerate(words) if w[0] in vowels and w[-1] in vowels]
        # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
        return [bisect_right(nums, r) - bisect_left(nums, l) for l, r in queries]

# 解法 2 · 前缀和
# 方法一每次查询仍需对数开销。把是否为元音串写成 $0/1$ 前缀和后，区间计数就是 $s[r+1]-s[l]$，单次 $O(1)$。
# 时间复杂度 O(n + m)，空间复杂度 O(n)。其中 n 和 m 分别是数组 words 和 queries 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2500-2599/2559.Count%20Vowel%20Strings%20in%20Ranges/README.md
class SolutionV2:
    def vowelStrings(self, words: list[str], queries: list[list[int]]) -> list[int]:
        vowels = set("aeiou")
        s = list(
            accumulate(
                (int(w[0] in vowels and w[-1] in vowels) for w in words), initial=0
            )
        )
        return [s[r + 1] - s[l] for l, r in queries]

# 解法 3 · 前缀和 + Bitmask
# Instead of using a hash set to check vowels, we can use a bitmask. Since there are only 5 vowels and 26 letters, we can represent which characters are vowels using a single integer where bit `i` is set if the character at position `i` (`'a' + i`) is a vowel. Checking if a character is a vowel becomes a simple bitwise AND operation.
# 时间: O(n + m) 空间:
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/count-vowel-strings-in-ranges.md
class SolutionV3:
    def vowelStrings(self, words: List[str], queries: List[List[int]]) -> List[int]:
        vowels = sum(1 << (ord(c) - ord('a')) for c in "aeiou")
        prefix = [0]
        for w in words:
            prefix.append(prefix[-1])
            if (1 << (ord(w[0]) - ord('a'))) & vowels and (1 << (ord(w[-1]) - ord('a'))) & vowels:
                prefix[-1] += 1
        return [prefix[r + 1] - prefix[l] for l, r in queries]

Solution = SolutionV1

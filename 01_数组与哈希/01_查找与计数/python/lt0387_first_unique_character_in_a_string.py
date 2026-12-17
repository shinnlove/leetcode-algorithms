# LeetCode 387 · 字符串中的第一个唯一字符 / First Unique Character in a String · Easy
# 配套笔记  ../LT_0387_数组与哈希_字符串中的第一个唯一字符.md
# 找首个频数为一的位置。
# 手算样例 1（参数列表 → 参考结果）  ["leetcode"] → 0
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #268
# https://leetcode.cn/problems/first-unique-character-in-a-string/
# 计数、Iteration、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0387.First%20Unique%20Character%20in%20a%20String/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/first-unique-character-in-a-string.md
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

# 解法 1 · 计数
# 第一个只出现一次的字符下标。一次扫描无法同时知道后面是否还会出现。 先计数，再从左找频次为 $1$ 的位置；没有则 $-1$。两遍线性，空间为字母表大小。 我们用一个哈希表或者一个长度为 $26$ 的数组 $cnt$ 来存储每个字符出现的次数，然后从头开始遍历每个字符 $s[i]$，如果 $cnt[s[i]]$ 为 $1$，则返回 $i$。 遍历结束后，如果没有找到符合条件的字符，返回 $-1$。
# 时间复杂度 O(n)，空间复杂度 O(／\Sigma／)。其中 n 是字符串的长度，而 \Sigma 是字符集，本题中字符集为小写字母，所以 ／\Sigma／=26。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0387.First%20Unique%20Character%20in%20a%20String/README.md
class SolutionV1:
    def firstUniqChar(self, s: str) -> int:
        # 样例 1 中的一步  s="leetcode" → cnt={"l":1,"e":3,"t":1,"c":1,"o":1,"d":1}。
        cnt = Counter(s)
        for i, c in enumerate(s):
            if cnt[c] == 1:
                return i
        return -1

# 解法 2 · 逐项维护状态
# Since the string contains only lowercase letters, we can iterate through all 26 characters and find the first occurrence of each. If a character's first and last occurrence are the same index, it appears exactly once. We track the minimum such index across all characters.
# 时间: O(26 * n) since we have at most 26 different characters. 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/first-unique-character-in-a-string.md
class SolutionV2:
    def firstUniqChar(self, s: str) -> int:
        res = n = len(s)
        for ch in range(ord('a'), ord('z') + 1):
            index = s.find(chr(ch))
            if index != -1 and s.rfind(chr(ch)) == index:
                # res 是滚动维护的历史最小值。新候选 index 不能改进时保留原值。
                res = min(res, index)

        return -1 if res == n else res

# 解法 3 · 枚举所有候选
# For each character in the string, we check if it appears anywhere else. If a character has no duplicate, it is unique. The first such character we find (going left to right) is our answer.
# 时间: O(n ^ 2) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/first-unique-character-in-a-string.md
class SolutionV3:
    def firstUniqChar(self, s: str) -> int:
        for i in range(len(s)):
            flag = True
            for j in range(len(s)):
                if i == j:
                    continue
                if s[i] == s[j]:
                    flag = False
                    break
            if flag:
                return i
        return -1

Solution = SolutionV1

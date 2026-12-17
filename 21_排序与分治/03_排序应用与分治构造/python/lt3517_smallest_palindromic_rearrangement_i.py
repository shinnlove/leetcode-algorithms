# LeetCode 3517 · 最小回文排列 I / Smallest Palindromic Rearrangement I · Medium
# 配套笔记  ../LT_3517_排序与分治_最小回文排列_I.md
# 手算样例 1（参数列表 → 参考结果）  ["z"] → "z"
# 自测  排序会改变原来的位置，检查题目是否仍需要用原下标恢复结果。
# 21_排序与分治 / 03_排序应用与分治构造 · 全局 #711
# https://leetcode.cn/problems/smallest-palindromic-rearrangement-i/
# 计数、排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3517.Smallest%20Palindromic%20Rearrangement%20I/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3517.%20Smallest%20Palindromic%20Rearrangement%20I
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
# $s$ 已是回文，重排后仍须回文，故只需决定前半部分的字符多重集。统计频次后，每个字符一半排在左侧，至多一个奇数次字符居中，右侧镜像。 为使字典序最小，左侧应按字母表从小到大放置。一次计数即可构造。 我们首先统计字符串中每个字符的出现次数，记录在哈希表或数组 $cnt$ 中。由于字符串是回文字符串，因此每个字符的出现次数要么是偶数次，要么有且仅有一个字符出现奇数次。 接下来，我们从字典序最小的字符开始，依次将每个字符的一半次数添加到结果字符串的前半部分 $t$ 中。如果某个字符出现了奇数次，我们将该字符记录为中间字符 $ch$。最后，我们将 $t$、 $ch$ 和 $t$ 的反转拼接起来，得到最终的按字典序排列的最小回文排列。
# 时间复杂度 O(n)，空间复杂度 O(／\Sigma／)。其中 n 是字符串的长度，而 ／\Sigma／ 是字符集的大小，本题中 ／\Sigma／=26。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3500-3599/3517.Smallest%20Palindromic%20Rearrangement%20I/README.md
class SolutionV1:
    def smallestPalindrome(self, s: str) -> str:
        # 样例 1 中的一步  s="z" → cnt={"z":1}。
        cnt = Counter(s)
        t = []
        ch = ""
        for c in ascii_lowercase:
            v = cnt[c] // 2
            t.append(c * v)
            cnt[c] -= v * 2
            if cnt[c] == 1:
                ch = c
        ans = "".join(t)
        ans = ans + ch + ans[::-1]
        return ans

# 解法 2 · 排序
# 时间 O(sort)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3517.%20Smallest%20Palindromic%20Rearrangement%20I
class SolutionV2:
  def smallestPalindrome(self, s: str) -> str:
    n = len(s)
    sortedHalf = sorted(s[:n // 2])
    return ''.join(sortedHalf +
                   ([s[n // 2]] if n % 2 else []) +
                   sortedHalf[::-1])

Solution = SolutionV1



# 解法 3 · 频数表, 计数排序, 贪心
# 与首解相比，省去散列表。 完整实现位于本题的 Python 文件。返回处 `return "".join(result)` 给出了这一版最终取值的位置。
# 时间 O(n + 26)，空间 O(26)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/smallest-palindromic-rearrangement-i.cpp
# Time:  O(n + 26)
# Space: O(26)

# freq table, counting sort, greedy
class SolutionV3(object):
    def smallestPalindrome(self, s):
        """
        :type s: str
        :rtype: str
        """
        cnt = [0]*26
        for i in range(len(s)//2):
            # cnt 以 ord(s[i])-ord('a') 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[ord(s[i])-ord('a')] += 1
        result = [chr(ord('a')+i)*c for i, c in enumerate(cnt)]
        if len(s)%2:
            result.append(s[len(s)//2])
        result.extend((result[i] for i in reversed(range(len(result)-len(s)%2))))
        return "".join(result)

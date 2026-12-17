# LeetCode 567 · 字符串的排列 / Permutation in String · Medium
# 配套笔记  ../LT_0567_滑动窗口_字符串的排列.md
# 从返回全部位置改为只判断存在。
# 手算样例 1（参数列表 → 参考结果）  ["ab","eidbaooo"] → true
# 自测  首个完整窗口只需要加入元素。下一次滑动时，离开窗口的是哪一项？
# 03_滑动窗口 / 02_定长窗口 · 全局 #287
# https://leetcode.cn/problems/permutation-in-string/
# 滑动窗口、Hash Table、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0567.Permutation%20in%20String/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/permutation-string.md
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

# 解法 1 · 滑动窗口
# 判断 $s2$ 是否包含 $s1$ 的某个排列，即是否存在长度 $|s1|$ 的窗口与 $s1$ 字母计数相同。枚举窗口再排序比较偏慢。 滑动窗口维护与 $s1$ 的差额计数，并用 $need$ 记录尚有多少字符未对齐。右端纳入、左端滑出，当 $need=0$ 即找到排列。窗口长度固定，一次扫描完成。 我们用一个数组 $cnt$ 记录当前需要匹配的字符及其个数，用一个变量 $need$ 记录当前还需要匹配的字符种类数，初始时 $cnt$ 为字符串 $s1$ 中各字符出现次数，而 $need$ 为 $s1$ 中不同字符的个数。 然后我们遍历字符串 $s2$，对于每个字符，我们将其在 $cnt$ 中的对应值减一，如果减一后的值等于 $0$，说明当前字符在 $s1$ 中出现次数已经满足要求，我们将 $need$ 减一。
# 时间复杂度 O(m + n)，空间复杂度 O(／\Sigma／)。其中 m 和 n 分别是字符串 s1 和 s2 的长度，而 \Sigma 是字符集，这道题中字符集为小写字母，所以空间复杂度是常数级别的。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0567.Permutation%20in%20String/README.md
class SolutionV1:
    def checkInclusion(self, s1: str, s2: str) -> bool:
        # 1. 样例 1 中的一步  s1="ab" → cnt={"a":1,"b":1}。
        cnt = Counter(s1)
        need = len(cnt)
        m = len(s1)
        for i, c in enumerate(s2):
            # 2. cnt 以 c 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
            cnt[c] -= 1
            if cnt[c] == 0:
                need -= 1
            if i >= m:
                # 3. cnt 以 s2[i - m] 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                cnt[s2[i - m]] += 1
                if cnt[s2[i - m]] == 1:
                    need += 1
            if need == 0:
                return True
        return False

# 解法 2 · Hash Table
# We first count the characters in `s1`, since any valid substring in `s2` must match these exact frequencies. Then, for every starting point in `s2`, we build a frequency map as we extend the substring. If we ever exceed the needed count for a character, we stop early because the substring can no longer be a valid permutation. If all character counts match exactly, we have found a valid permutation. This method is much clean…
# 时间: O(n * m) 空间: O(1) since we have at most 26 different characters.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/permutation-string.md
class SolutionV2:
    def checkInclusion(self, s1: str, s2: str) -> bool:
        count1 = {}
        for c in s1:
            count1[c] = 1 + count1.get(c, 0)

        need = len(count1)
        for i in range(len(s2)):
            count2, cur = {}, 0
            for j in range(i, len(s2)):
                count2[s2[j]] = 1 + count2.get(s2[j], 0)
                if count1.get(s2[j], 0) < count2[s2[j]]:
                    break
                if count1.get(s2[j], 0) == count2[s2[j]]:
                    # 本轮对 cur 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                    cur += 1
                if cur == need:
                    return True
        return False

# 解法 3 · 枚举所有候选
# The brute-force approach tries every possible substring of `s2` and checks whether it is a permutation of `s1`. To do this, we sort `s1` once, and then for each substring of `s2`, we sort it and compare. If the sorted substring matches the sorted `s1`, it means the substring contains exactly the same characters. This method is simple to understand but very slow because it examines all substrings and sorts each one.
# 时间: O(n ^ 3 log n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/permutation-string.md
class SolutionV3:
    def checkInclusion(self, s1: str, s2: str) -> bool:
        s1 = sorted(s1)

        for i in range(len(s2)):
            for j in range(i, len(s2)):
                subStr = s2[i : j + 1]
                subStr = sorted(subStr)
                if subStr == s1:
                    return True
        return False

Solution = SolutionV1

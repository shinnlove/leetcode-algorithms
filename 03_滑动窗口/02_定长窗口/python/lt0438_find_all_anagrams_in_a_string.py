# LeetCode 438 · 找到字符串中所有字母异位词 / Find All Anagrams in a String · Medium
# 配套笔记  ../LT_0438_滑动窗口_找到字符串中所有字母异位词.md
# 固定长度比较字符需求。
# 手算样例 1（参数列表 → 参考结果）  ["cbaebabacd","abc"] → [0,6]
# 自测  首个完整窗口只需要加入元素。下一次滑动时，离开窗口的是哪一项？
# 03_滑动窗口 / 02_定长窗口 · 全局 #112
# https://leetcode.cn/problems/find-all-anagrams-in-a-string/
# 滑动窗口、双指针（滑动窗口优化）、Prefix Count + 滑动窗口
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0438.Find%20All%20Anagrams%20in%20a%20String/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-all-anagrams-in-a-string.md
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
# 异位词是字母计数相同的等长子串。枚举每个起点再排序比较过慢。 固定长度 $n=|p|$ 的窗口，维护窗口计数与 $p$ 的计数，相等则记录左端。先放入前 $n-1$ 个字符，右端每进一步比较并弹出左端。 窗口长度始终为 $n$，只需比较两个长度为 $26$ 的计数。 我们不妨设字符串 $s$ 的长度为 $m$，字符串 $p$ 的长度为 $n$。 如果 $m \lt n$，那么 $s$ 中不可能存在任何一个子串同 $p$ 为异位词，返回空列表即可。 当 $m ≥ n$ 时，我们可以使用一个固定长度为 $n$ 的滑动窗口来维护 $s$ 的子串。为了判断子串是否为 $p$ 的异位词，我们可以用一个固定长度为 $26$ 的数组 $cnt1$ 记录 $p$ 中每个字母的出现次数，再用另一个数组 $cnt2$ 记录当前滑动窗口中每个字母的出现次数，如果这两个数组相同，那么当前滑动窗口的子串就是 $p$ 的异位词，我们记录下起始位置。
# 时间复杂度 O(m × C)，空间复杂度 O(C)。其中 m 是字符串 s 的长度；而 C 是字符集大小，在本题中字符集为所有小写字母，所以 C = 26。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0438.Find%20All%20Anagrams%20in%20a%20String/README.md
class SolutionV1:
    def findAnagrams(self, s: str, p: str) -> list[int]:
        m, n = len(s), len(p)
        ans = []
        if m < n:
            return ans
        cnt1 = Counter(p)
        cnt2 = Counter(s[: n - 1])
        for i in range(n - 1, m):
            # 1. cnt2 以 s[i] 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt2[s[i]] += 1
            if cnt1 == cnt2:
                ans.append(i - n + 1)
            # 2. cnt2 以 s[i - n + 1] 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
            cnt2[s[i - n + 1]] -= 1
        return ans

# 解法 2 · 双指针（滑动窗口优化）
# 方法一每次比较整个计数数组。改为右端加入后，若某字母超出 $p$ 的配额则左端收缩，窗口内每字母都不超额。此时长度恰为 $n$ 即异位词。 比较从 $O(|\Sigma|)$ 变成检查长度，滑动过程仍是线性。 我们可以对方法一进行优化，与方法一类似，我们用一个固定长度为 $26$ 的数组 $cnt1$ 记录 $p$ 中每个字母的出现次数，用另一个数组 $cnt2$ 记录当前滑动窗口中每个字母的出现次数，用指针 $i$ 和 $j$ 分别指向滑动窗口的左右边界。每一次移动指针 $j$，将 $cnt2[s[j]]$ 的值加 $1$，如果当前 $cnt2[s[j]]$ 的值大于 $cnt1[s[j]]$，则将指针 $i$ 不断右移，直到 $cnt2[s[j]]$ 的值不大于 $cnt1[s[j]]$。此时，如果滑动窗口的长度等于 $p$ 的长度，我们就找到了一个异位词，将起始位置加入答案。
# 时间复杂度 O(m + n)，空间复杂度 O(C)。其中 m 和 n 分别是字符串 s 和 p 的长度；而 C 是字符集大小，在本题中字符集为所有小写字母，所以 C = 26。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0438.Find%20All%20Anagrams%20in%20a%20String/README.md
class SolutionV2:
    def findAnagrams(self, s: str, p: str) -> list[int]:
        m, n = len(s), len(p)
        ans = []
        if m < n:
            return ans
        cnt1 = Counter(p)
        cnt2 = Counter()
        j = 0
        for i, c in enumerate(s):
            # 1. cnt2 以 c 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt2[c] += 1
            while cnt2[c] > cnt1[c]:
                # 2. cnt2 以 s[j] 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                cnt2[s[j]] -= 1
                j += 1
            if i - j + 1 == n:
                ans.append(j)
        return ans

# 解法 3 · Prefix Count + 滑动窗口
# Instead of sorting substrings repeatedly, we can precompute character frequencies using prefix sums. For each position in `s`, we maintain a cumulative count of each character seen so far. To get the character frequencies for any window, we subtract the prefix count at the start from the prefix count at the end. If the window's character counts match `p`'s counts, we found an anagram.
# 时间: O(n + m) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/find-all-anagrams-in-a-string.md
class SolutionV3:
    def findAnagrams(self, s: str, p: str) -> List[int]:
        n, m = len(s), len(p)
        if m > n:
            return []
        pCount = [0] * 26
        for c in p:
            # 1. pCount 以 ord(c) - ord('a') 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            pCount[ord(c) - ord('a')] += 1

        prefix = [[0] * 26 for _ in range(n + 1)]
        for i in range(1, n + 1):
            for j in range(26):
                prefix[i][j] = prefix[i - 1][j]
            prefix[i][ord(s[i - 1]) - ord('a')] += 1

        i, j = 0, m - 1
        res = []
        # 2. 注意一次移出未必足够。每次移动边界后，都要让窗口内的统计量同步变化。
        while j < n:
            isValid = True
            for c in range(26):
                if prefix[j + 1][c] - prefix[i][c] != pCount[c]:
                    isValid = False
                    break
            if isValid:
                res.append(i)
            i += 1
            j += 1

        return res

Solution = SolutionV1

# LeetCode 424 · 替换后的最长重复字符 / Longest Repeating Character Replacement · Medium
# 03_滑动窗口 / 01_变长窗口 · 全局 #201
# https://leetcode.cn/problems/longest-repeating-character-replacement/
# 双指针、滑动窗口、滑动窗口 (优化)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0424.Longest%20Repeating%20Character%20Replacement/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-repeating-substring-with-replacement.md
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

# 解法 1 · 双指针
# 窗口内最多修改 $k$ 个字符使之全相同，即「窗口长度减去众数次数 $≤ k$」。枚举左右端点是 $O(n^2)$， $n≤ 10^4$ 偏紧。 右指针扩张并维护窗口内最大频次 $mx$；当 $r-l+1-mx>k$ 时左端右移一格。只需最大合法窗口，答案为 $n-l$。 左移时不必减小 $mx$：窗口只关心最大长度，偏大的 $mx$ 只会使判定更严，不会漏掉更长的合法段。 我们使用一个哈希表 `cnt` 统计字符串中每个字符出现的次数，使用双指针 `l` 和 `r` 维护一个滑动窗口，使得窗口的大小减去出现次数最多的字符的次数，结果不超过 $k$。 我们遍历字符串，每次更新窗口的右边界 `r`，并更新窗口内的字符出现次数，同时更新出现过的字符的最大出现次数 `mx`。当窗口的大小减去 `mx` 大于 $k$ 时，我们需要缩小窗口的左边界 `l`，同时更新窗口内的字符出现次数，直到窗口的大小减去 `mx` 不大于 $k$。
# 时间复杂度 O(n)，空间复杂度 O(／\Sigma／)。其中 n 为字符串的长度，而 ／\Sigma／ 为字符集的大小，本题中字符集为大写英文字母，所以 ／\Sigma／ = 26。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0424.Longest%20Repeating%20Character%20Replacement/README.md
class SolutionV1:
    def characterReplacement(self, s: str, k: int) -> int:
        cnt = Counter()
        l = mx = 0
        for r, c in enumerate(s):
            cnt[c] += 1
            mx = max(mx, cnt[c])
            if r - l + 1 - mx > k:
                cnt[s[l]] -= 1
                l += 1
        return len(s) - l

# 解法 2 · 滑动窗口
# We try to make a valid window where all characters become the same, but instead of checking every substring, we fix a target character `c` and ask: "How long can the window be if we want the entire window to become `c` using at most `k` replacements?" We slide a window across the string and count how many characters inside it already match `c`. If the number of characters that don't match `c` is more than `k`, the window is…
# 时间: O(m * n) 空间: O(m)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-repeating-substring-with-replacement.md
class SolutionV2:
    def characterReplacement(self, s: str, k: int) -> int:
        res = 0
        charSet = set(s)

        for c in charSet:
            count = l = 0
            for r in range(len(s)):
                if s[r] == c:
                    count += 1

                while (r - l + 1) - count > k:
                    if s[l] == c:
                        count -= 1
                    l += 1

                res = max(res, r - l + 1)
        return res

# 解法 3 · 滑动窗口 (优化)
# We want the longest window where we can make all characters the same using at most `k` replacements. Using the true current maximum frequency, the window is valid as long as: window size – count of the most frequent character ≤ k Why? Because the characters that _aren't_ the most frequent are the ones we would need to replace. So while expanding the window, we track: - the frequency of each character, - the highest frequenc…
# 时间: O(n) 空间: O(m)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/longest-repeating-substring-with-replacement.md
class SolutionV3:
    def characterReplacement(self, s: str, k: int) -> int:
        count = {}
        res = 0

        l = 0
        maxf = 0
        for r in range(len(s)):
            count[s[r]] = 1 + count.get(s[r], 0)
            maxf = max(maxf, count[s[r]])

            while (r - l + 1) - maxf > k:
                count[s[l]] -= 1
                l += 1
            res = max(res, r - l + 1)

        return res

Solution = SolutionV1

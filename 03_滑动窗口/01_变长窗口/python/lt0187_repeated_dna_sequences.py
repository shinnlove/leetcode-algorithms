# LeetCode 187 · 重复的DNA序列 / Repeated DNA Sequences · Medium
# 配套笔记  ../LT_0187_滑动窗口_重复的DNA序列.md
# 固定 10 字符窗口，记录重复编码。
# 手算样例 1（参数列表 → 参考结果）  ["AAAAACCCCCAAAAACCCCCCAAAAAGGGTTT"] → ["AAAAACCCCC","CCCCCAAAAA"]
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #445
# https://leetcode.cn/problems/repeated-dna-sequences/
# 哈希表、哈希集合、Rabin-Karp Algorithm (Double Hashing)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0187.Repeated%20DNA%20Sequences/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/repeated-dna-sequences.md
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
# 长度为 $10$ 且出现至少两次的子串。 $n≤ 10^5$，枚举全部子串再两两比较不可行。滑过每个 $s[i..i+9]$，哈希表计数，第二次出现时写入答案，之后不再重复加入。 我们定义一个哈希表 $cnt$，用于存储所有长度为 $10$ 的子字符串出现的次数。 遍历字符串 $s$ 的所有长度为 $10$ 的子字符串，对于当前子字符串 $t$，我们更新其在哈希表中对应的计数。如果 $t$ 的计数为 $2$，我们就将它加入答案。 遍历结束后，返回答案数组即可。
# 时间复杂度 O(10n)，空间复杂度 O(10n)。其中 n 是字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0187.Repeated%20DNA%20Sequences/README.md
class SolutionV1:
    def findRepeatedDnaSequences(self, s: str) -> list[str]:
        cnt = Counter()
        ans = []
        for i in range(len(s) - 10 + 1):
            t = s[i : i + 10]
            # 1. cnt 以 t 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[t] += 1
            if cnt[t] == 2:
                # 2. 样例 1 中的一步  t="AAAAACCCCC", ans=[] → ans=["AAAAACCCCC"]。
                ans.append(t)
        return ans

# 解法 2 · 哈希集合
# We need to find all 10-letter sequences that appear more than once. A hash set naturally tracks what we have seen before. As we slide a window of length 10 across the string with index `l`, we check if the current substring `cur` was already encountered. If so, it is a repeated sequence. Using two sets (one for `seen` sequences and one for `res` results) avoids adding duplicates to our answer.
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/repeated-dna-sequences.md
class SolutionV2:
    def findRepeatedDnaSequences(self, s: str) -> List[str]:
        seen, res = set(), set()

        for l in range(len(s) - 9):
            cur = s[l: l + 10]
            if cur in seen:
                res.add(cur)
            seen.add(cur)
        return list(res)

# 解法 3 · Rabin-Karp Algorithm (Double Hashing)
# Storing full 10-character strings as keys can be memory intensive. The Rabin-Karp algorithm computes a rolling hash for each window, allowing us to represent each sequence as a number instead. Double hashing (using two different hash bases) minimizes collision probability, making numeric comparisons reliable. As the window slides with index `i`, we efficiently update the hashes `hash1` and `hash2` by removing the contributi…
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/repeated-dna-sequences.md
class SolutionV3:
    def findRepeatedDnaSequences(self, s: str) -> List[str]:
        n = len(s)
        if n < 10:
            return []

        cnt = defaultdict(int)
        res = []
        base1, base2 = 31, 37
        hash1 = hash2 = 0
        power1, power2 = 1, 1
        MOD1, MOD2 = 685683731, 768258391

        for i in range(9):
            power1 *= base1
            power2 *= base2
            power1 %= MOD1
            power2 %= MOD2

        for i in range(n):
            hash1 = (hash1 * base1 + ord(s[i])) % MOD1
            hash2 = (hash2 * base2 + ord(s[i])) % MOD2

            if i >= 9:
                key = (hash1 << 31) | hash2
                # cnt 以 key 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                cnt[key] += 1
                if cnt[key] == 2:
                    res.append(s[i - 9 : i + 1])

                hash1 = (hash1 - power1 * ord(s[i - 9]) % MOD1 + MOD1) % MOD1
                hash2 = (hash2 - power2 * ord(s[i - 9]) % MOD2 + MOD2)

        return res

Solution = SolutionV1

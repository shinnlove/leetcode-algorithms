# LeetCode 1297 · 子串的最大出现次数 / Maximum Number of Occurrences of a Substring · Medium
# 配套笔记  ../LT_1297_滑动窗口_子串的最大出现次数.md
# 手算样例 1（参数列表 → 参考结果）  ["aababcaab",2,3,4] → 2
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #1084
# https://leetcode.cn/problems/maximum-number-of-occurrences-of-a-substring/
# 哈希表 + 枚举、滑动窗口 + 字符串哈希
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1297.Maximum%20Number%20of%20Occurrences%20of%20a%20Substring/README.md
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

# 解法 1 · 哈希表 + 枚举
# 满足字母种类与长度约束的子串中，出现次数最大者。更长的合法串若出现 $t$ 次，其长度为 $minSize$ 的前缀也至少出现 $t$ 次，故只需统计长度为 $minSize$ 且字母种类不超过 $maxLetters$ 的子串。 $n ≤ 10^5$、 $minSize ≤ 26$，枚举所有该长窗口并用集合判种类，哈希表计数取最大。
# 时间复杂度 O(nm)，空间复杂度 O(nm)。其中 n 和 m 分别为字符串 s 的长度以及 minSize 的大小。本题中 m 不超过 26。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1297.Maximum%20Number%20of%20Occurrences%20of%20a%20Substring/README.md
class SolutionV1:
    def maxFreq(self, s: str, maxLetters: int, minSize: int, maxSize: int) -> int:
        ans = 0
        cnt = Counter()
        for i in range(len(s) - minSize + 1):
            t = s[i : i + minSize]
            ss = set(t)
            if len(ss) <= maxLetters:
                # cnt 以 t 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                cnt[t] += 1
                ans = max(ans, cnt[t])
        return ans

# 解法 2 · 滑动窗口 + 字符串哈希
# 方法一以字符串为键，每窗口 $O(minSize)$ 建串。滑动窗口维护种类数，字符串哈希使子串键变成 $O(1)$ 整数，总时间线性。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1297.Maximum%20Number%20of%20Occurrences%20of%20a%20Substring/README.md
class HashingV2:
    __slots__ = ["mod", "h", "p"]

    def __init__(
        self, s: Union[str, list[str]], base: int = 13331, mod: int = 998244353
    ):
        self.mod = mod
        self.h = [0] * (len(s) + 1)
        self.p = [1] * (len(s) + 1)
        for i in range(1, len(s) + 1):
            self.h[i] = (self.h[i - 1] * base + ord(s[i - 1])) % mod
            self.p[i] = (self.p[i - 1] * base) % mod

    def query(self, l: int, r: int) -> int:
        # 1. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
        return (self.h[r] - self.h[l - 1] * self.p[r - l + 1]) % self.mod


class SolutionV2:
    def maxFreq(self, s: str, maxLetters: int, minSize: int, maxSize: int) -> int:
        freq = Counter()
        hashing = HashingV2(s)
        cnt = Counter()
        ans = k = 0
        for i, c in enumerate(s, 1):
            # 2. freq 以 c 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            freq[c] += 1
            if freq[c] == 1:
                k += 1
            if i >= minSize:
                if k <= maxLetters:
                    x = hashing.query(i - minSize + 1, i)
                    # 3. cnt 以 x 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                    cnt[x] += 1
                    ans = max(ans, cnt[x])
                j = i - minSize
                freq[s[j]] -= 1
                if freq[s[j]] == 0:
                    k -= 1
        return ans

Solution = SolutionV1



# 解法 3 · 哈希计数
# 子串越短，包含的不同字母个数越少，越能满足 $≤ maxLetters$ 的要求。 子串越短，子串在 $s$ 中的出现次数也越多。 结合上面两个性质，我们只需考虑长度恰好等于 $minSize$ 的子串（$maxSize$ 是多余的）。 这可以用 定长滑动窗口 解决。 题目保证 $minSize≤ 26$，这很小，可以直接用哈希表统计子串出现次数。（如果不保证 $minSize≤ 26$，需要用字典树加速。） 统计不同字母的数目可以用哈希表。 也可以用数组，效率更高： - 当字母进入窗口时，增加字母的出现次数。如果增加之前，这个字母的出现次数等于 $0$，那么不同字母的数目加一。 - 当字母离开窗口时，减少字母的出现次数。如果减少之后，这个字母的出现次数等于 $0$，那么不同字母的数目减一。
# 时间复杂度：O((n - minSize)· minSize)，其中 n 是 s 的长度。 空间复杂度：O((n - minSize)· minSize)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/168/c/1297.md
class SolutionV3:
    def maxFreq(self, s: str, maxLetters: int, minSize: int, _) -> int:
        str_cnt = defaultdict(int)
        char_cnt = defaultdict(int)

        for i, ch in enumerate(s):
            # 1. 进入窗口
            char_cnt[ch] += 1

            left = i - minSize + 1
            if left < 0:  # 窗口大小不足 minSize
                continue

            # 2. 更新统计量
            if len(char_cnt) <= maxLetters:
                # 1. str_cnt 以 s[left: i + 1] 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                str_cnt[s[left: i + 1]] += 1

            # 3. 离开窗口，为下一个循环做准备
            out = s[left]
            # 2. char_cnt 以 out 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
            char_cnt[out] -= 1
            if char_cnt[out] == 0:
                del char_cnt[out]

        return max(str_cnt.values(), default=0)

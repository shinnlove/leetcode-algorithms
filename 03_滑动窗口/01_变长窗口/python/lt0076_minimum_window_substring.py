# LeetCode 76 · 最小覆盖子串 / Minimum Window Substring · Hard
# 配套笔记  ../LT_0076_滑动窗口_最小覆盖子串.md
# 维护需求覆盖，满足后尽量缩小。
# 手算样例 1（参数列表 → 参考结果）  ["ADOBECODEBANC","ABC"] → "BANC"
# 自测  区分加入、移出、取答案三个时点。窗口刚失去合法性时，想清楚哪些起点还可以计入答案。
# 03_滑动窗口 / 01_变长窗口 · 全局 #51
# https://leetcode.cn/problems/minimum-window-substring/
# 计数 + 双指针、滑动窗口、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0076.Minimum%20Window%20Substring/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-window-with-characters.md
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

# 解法 1 · 计数 + 双指针
# 若枚举 $s$ 的所有子串再检查是否覆盖 $t$，窗口有 $O(m^2)$ 个， $m ≤ 10^5$ 无法通过。进阶要求 $O(m+n)$。 覆盖一旦成立，左端多余字符可以移出窗口；尚未覆盖则只能继续右扩。因此维护 $t$ 的字符配额 $need$、窗口计数 $window$，并用 $cnt$ 记录已经凑齐的必要出现次数，判断覆盖只需常数时间。右指针扫描 $s$，窗口合法时尽量收缩左端并记录最短区间。 我们用一个哈希表或数组 $need$ 统计字符串 $t$ 中每个字符出现的次数，用另一个哈希表或数组 $window$ 统计滑动窗口中每个字符出现的次数。另外，定义两个指针 $l$ 和 $r$ 分别指向窗口的左右边界，变量 $cnt$ 表示窗口中已经包含了 $t$ 中的多少个字符，变量 $k$ 和 $mi$ 分别表示最小覆盖子串的起始位置和长度。
# 时间复杂度 O(m + n)，空间复杂度 O(／\Sigma／)。其中 m 和 n 分别是字符串 s 和 t 的长度；而 ／\Sigma／ 是字符集的大小，本题中 ／\Sigma／ = 128。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0076.Minimum%20Window%20Substring/README.md
class SolutionV1:
    def minWindow(self, s: str, t: str) -> str:
        # 1. 样例 1 中的一步  t="ABC" → need={"A":1,"B":1,"C":1}。
        need = Counter(t)
        window = Counter()
        cnt = l = 0
        k, mi = -1, inf
        for r, c in enumerate(s):
            # 2. window 以 c 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            window[c] += 1
            if need[c] >= window[c]:
                # 3. 本轮对 cnt 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                cnt += 1
            while cnt == len(t):
                # 4. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
                if r - l + 1 < mi:
                    mi = r - l + 1
                    k = l
                if need[s[l]] >= window[s[l]]:
                    cnt -= 1
                window[s[l]] -= 1
                l += 1
        return "" if k < 0 else s[k : k + mi]

# 解法 2 · 滑动窗口
# We want the smallest window in `s` that contains all characters of `t` (with the right counts). Instead of checking all substrings, we use a sliding window: - Expand the window by moving the right pointer `r` and adding characters into a `window` map. - Once the window has all required characters (i.e., it "covers" `t`), we try to shrink it from the left with pointer `l` to make it as small as possible while still valid.
# 时间: O(n + m) 空间: O(k)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-window-with-characters.md
class SolutionV2:
    def minWindow(self, s: str, t: str) -> str:
        if t == "":
            return ""

        countT, window = {}, {}
        for c in t:
            countT[c] = 1 + countT.get(c, 0)

        have, need = 0, len(countT)
        res, resLen = [-1, -1], float("infinity")
        l = 0
        for r in range(len(s)):
            c = s[r]
            window[c] = 1 + window.get(c, 0)

            if c in countT and window[c] == countT[c]:
                have += 1

            # 1. 注意一次移出未必足够。每次移动边界后，都要让窗口内的统计量同步变化。
            while have == need:
                if (r - l + 1) < resLen:
                    res = [l, r]
                    # 2. 这里左右两个端点都算入窗口。令左右相等，窗口长度应当是 1。
                    resLen = r - l + 1

                # 3. window 以 s[l] 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                window[s[l]] -= 1
                if s[l] in countT and window[s[l]] < countT[s[l]]:
                    have -= 1
                l += 1
        l, r = res
        return s[l : r + 1] if resLen != float("infinity") else ""

# 解法 3 · 枚举所有候选
# We want the smallest substring of `s` that contains all characters of `t` (with the right counts). The brute-force way is to try every possible substring of `s` and check whether it covers all the characters in `t`. For each starting index, we expand the end index and keep a frequency map for the current substring. Whenever the substring has all required characters, we see if it's the smallest one so far. This is simple to …
# 时间: O(m + n ^ 2 * u) 空间: O(k)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-window-with-characters.md
class SolutionV3:
    def minWindow(self, s: str, t: str) -> str:
        if t == "":
            return ""

        countT = {}
        for c in t:
            countT[c] = 1 + countT.get(c, 0)

        res, resLen = [-1, -1], float("infinity")
        for i in range(len(s)):
            countS = {}
            for j in range(i, len(s)):
                countS[s[j]] = 1 + countS.get(s[j], 0)

                flag = True
                for c in countT:
                    if countT[c] > countS.get(c, 0):
                        flag = False
                        break

                if flag and (j - i + 1) < resLen:
                    resLen = j - i + 1
                    res = [i, j]

        l, r = res
        return s[l : r + 1] if resLen != float("infinity") else ""

Solution = SolutionV1

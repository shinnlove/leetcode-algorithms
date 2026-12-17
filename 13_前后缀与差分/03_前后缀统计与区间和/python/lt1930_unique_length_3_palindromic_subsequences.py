# LeetCode 1930 · 长度为 3 的不同回文子序列 / Unique Length-3 Palindromic Subsequences · Medium
# 配套笔记  ../LT_1930_前后缀与差分_长度为_3_的不同回文子序列.md
# 手算样例 1（参数列表 → 参考结果）  ["aabca"] → 3
# 自测  将区间起点取为数组开头，核对前缀长度与元素下标相差的那一位。
# 13_前后缀与差分 / 03_前后缀统计与区间和 · 全局 #608
# https://leetcode.cn/problems/unique-length-3-palindromic-subsequences/
# 枚举两端字符 + 哈希表、Sequential Matching for Each Palindrome、Iterate On Middle Characters
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1930.Unique%20Length-3%20Palindromic%20Subsequences/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/unique-length-3-palindromic-subsequences.md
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

# 解法 1 · 枚举两端字符 + 哈希表
# 长度为 $3$ 的回文子序列形如 $c\_c$，中间字符任意。 $n≤ 10^5$，枚举全部三元组不可行。 字母仅 $26$ 种，两端字符可枚举。对固定 $c$，取其首次与末次出现之间的不同字符个数，即为以 $c$ 为两端的不同回文个数。 $find/rfind$ 定位两端，中间用集合去重，总时间 $O(n|\Sigma|)$。 由于字符串中只包含小写字母，因此我们可以直接枚举所有的两端字符。对于每一对两端字符 $c$，我们找出它们在字符串中第一次和最后一次出现的位置 $l$ 和 $r$，如果 $r - l > 1$，说明找到了满足条件的回文序列，我们将 $[l+1,..r-1]$ 之间的字符去重后统计个数，即为以 $c$ 为两端字符的回文序列个数，加入答案中。 枚举结束后，即可得到答案。
# 时间复杂度 O(n／\Sigma／)，空间复杂度 O(／\Sigma／) 或 O(1)。其中 n 为字符串长度，而 \Sigma 为字符集大小，本题中 ／\Sigma／ = 26。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1930.Unique%20Length-3%20Palindromic%20Subsequences/README.md
class SolutionV1:
    def countPalindromicSubsequence(self, s: str) -> int:
        ans = 0
        for c in ascii_lowercase:
            l, r = s.find(c), s.rfind(c)
            if r - l > 1:
                ans += len(set(s[l + 1 : r]))
        return ans

# 解法 2 · Sequential Matching for Each Palindrome
# Since we only have 26 lowercase letters, there are at most 26 \* 26 = 676 possible palindromes of length 3 (26 choices for the end characters, 26 for the middle). We can check each potential palindrome by scanning the string once to see if it exists as a subsequence.
# 时间: O(n * m) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/unique-length-3-palindromic-subsequences.md
class SolutionV2:
    def countPalindromicSubsequence(self, s: str) -> int:
        res = 0
        for ends in range(ord('a'), ord('z') + 1):
            for mid in range(ord('a'), ord('z') + 1):
                seq = chr(ends) + chr(mid) + chr(ends)
                idx, found = 0, 0
                for c in s:
                    if seq[idx] == c:
                        idx += 1
                        if idx == 3:
                            found = 1
                            break
                # 本轮对 res 的贡献是 found。手推时保留累加前后的两个值，检查是否多算了一次。
                res += found
        return res

# 解法 3 · Iterate On Middle Characters
# Instead of checking all possible palindromes, we can iterate through the string and treat each position as a potential middle character. For each middle position, we need to know which characters appear both before and after it. A palindrome exists if the same character appears on both sides.
# 时间: O(26 * n) 空间: O(m)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/unique-length-3-palindromic-subsequences.md
class SolutionV3:
    def countPalindromicSubsequence(self, s: str) -> int:
        res = set()
        left = set()
        right = collections.Counter(s)

        for i in range(len(s)):
            # right 以 s[i] 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
            right[s[i]] -= 1
            if right[s[i]] == 0:
                right.pop(s[i])

            for j in range(26):
                c = chr(ord('a') + j)
                if c in left and c in right:
                    res.add((s[i], c))
            left.add(s[i])

        return len(res)

Solution = SolutionV1

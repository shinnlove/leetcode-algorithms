# LeetCode 3016 · 输入单词需要的最少按键次数 II / Minimum Number of Pushes to Type Word II · Medium
# 配套笔记  ../LT_3016_贪心_输入单词需要的最少按键次数_II.md
# 手算样例 1（参数列表 → 参考结果）  ["abcde"] → 5
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #1143
# https://leetcode.cn/problems/minimum-number-of-pushes-to-type-word-ii/
# 贪心 + 排序
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3016.Minimum%20Number%20of%20Pushes%20to%20Type%20Word%20II/README.md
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

# 解法 1 · 贪心 + 排序
# 与 I 不同，字母可重复且 $n ≤ 10^5$。同一字母必须放在同一键上，代价等于其频次乘以该键上的按压档位。 高频字母应占用更靠前的档位。先统计 $26$ 个频次，从大到小排序后，第 $i$ 个字母的档位为 $⌊ i/8 ⌋ + 1$。 排序后按这一公式加权求和即可。
# 时间复杂度 O(n + ／\Sigma／ log ／\Sigma／)，空间复杂度 O(／\Sigma／)。其中 n 是字符串 word 的长度，而 \Sigma 是字符串 word 中出现的字母集合。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3016.Minimum%20Number%20of%20Pushes%20to%20Type%20Word%20II/README.md
class SolutionV1:
    def minimumPushes(self, word: str) -> int:
        # 样例 1 中的一步  word="abcde" → cnt={"a":1,"b":1,"c":1,"d":1,"e":1}。
        cnt = Counter(word)
        ans = 0
        for i, x in enumerate(sorted(cnt.values(), reverse=True)):
            ans += (i // 8 + 1) * x
        return ans

Solution = SolutionV1



# 解法 2 · 频数表, 贪心
# 时间 O(n)，空间 O(26)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/minimum-number-of-pushes-to-type-word-ii.cpp
# Time:  O(n)
# Space: O(26)

import collections


# freq table, greedy
class SolutionV2(object):
    def minimumPushes(self, word):
        """
        :type word: str
        :rtype: int
        """
        return sum(x*(i//(9-2+1)+1) for i, x in enumerate(sorted(collections.Counter(word).values(), reverse=True)))

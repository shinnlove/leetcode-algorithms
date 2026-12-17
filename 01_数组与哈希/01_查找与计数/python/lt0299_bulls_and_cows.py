# LeetCode 299 · 猜数字游戏 / Bulls and Cows · Medium
# 配套笔记  ../LT_0299_数组与哈希_猜数字游戏.md
# 手算样例 1（参数列表 → 参考结果）  ["1807","7810"] → "1A3B"
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #592
# https://leetcode.cn/problems/bulls-and-cows/
# 计数、哈希集合
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0299.Bulls%20and%20Cows/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/299.%20Bulls%20and%20Cows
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
# 公牛是同位置同数字，母牛是数字出现但位置不同。先统计同位置匹配数 $x$，对其余位置分别计数。 每个数字对母牛的贡献为两侧计数的最小值，求和得 $y$。 我们创建两个计数器 $cnt1$ 和 $cnt2$，分别用来统计秘密数字和朋友猜测的数字中每个数字出现的次数。同时，我们创建一个变量 $x$ 来统计公牛的数量。 然后我们遍历秘密数字和朋友猜测的数字，如果当前数字相同，我们就将 $x$ 加一。否则，我们分别将秘密数字和朋友猜测的数字中的当前数字的计数加一。 最后，我们遍历 $cnt1$ 中的每个数字，取 $cnt1$ 和 $cnt2$ 中当前数字的计数的最小值，然后将这个最小值加到变量 $y$ 中。 最后，我们返回 $x$ 和 $y$ 的值。
# 时间复杂度 O(n)，空间复杂度 O(／\Sigma／)。其中 n 是秘密数字和朋友猜测的数字的长度，而 ／\Sigma／ 是字符集的大小，本题中字符集为数字，所以 ／\Sigma／ = 10。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0299.Bulls%20and%20Cows/README.md
class SolutionV1:
    def getHint(self, secret: str, guess: str) -> str:
        cnt1, cnt2 = Counter(), Counter()
        x = 0
        for a, b in zip(secret, guess):
            if a == b:
                # 1. 样例 1 中的一步  x=0 → x=1。
                x += 1
            else:
                # 2. cnt1 以 a 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                cnt1[a] += 1
                cnt2[b] += 1
        y = sum(min(cnt1[c], cnt2[c]) for c in cnt1)
        return f"{x}A{y}B"

# 解法 2 · 哈希集合
# 时间 O(n)，空间 O(10)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/299.%20Bulls%20and%20Cows
class SolutionV2:
  def getHint(self, secret: str, guess: str) -> str:
    bulls = sum(map(operator.eq, secret, guess))
    bovine = sum(min(secret.count(x), guess.count(x)) for x in set(guess))
    return '%dA%dB' % (bulls, bovine - bulls)

Solution = SolutionV1



# 解法 3 · 哈希计数
# 时间 O(n)，空间 O(10) = O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/bulls-and-cows.cpp
# Time:  O(n)
# Space: O(10) = O(1)

import operator


# One pass solution.
from collections import defaultdict, Counter


class SolutionV3(object):
    def getHint(self, secret, guess):
        """
        :type secret: str
        :type guess: str
        :rtype: str
        """
        A, B = 0, 0
        lookup = defaultdict(int)
        for s, g in zip(secret, guess):
            if s == g:
                A += 1
            else:
                B += int(lookup[s] < 0) + int(lookup[g] > 0)
                # lookup 以 s 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                lookup[s] += 1
                lookup[g] -= 1
        return "%dA%dB" % (A, B)


# Two pass solution.

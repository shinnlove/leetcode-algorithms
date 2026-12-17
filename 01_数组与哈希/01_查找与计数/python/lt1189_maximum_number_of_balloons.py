# LeetCode 1189 · “气球” 的最大数量 / Maximum Number of Balloons · Easy
# 配套笔记  ../LT_1189_数组与哈希_“气球”_的最大数量.md
# 手算样例 1（参数列表 → 参考结果）  ["nlaebolko"] → 1
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #929
# https://leetcode.cn/problems/maximum-number-of-balloons/
# 计数、哈希表 - I、哈希表 - II
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1189.Maximum%20Number%20of%20Balloons/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-number-of-balloons.md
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
# `balloon` 各字母需求为 $b,a,l× 2,o× 2,n$。统计 `text` 频次后把 $l$、 $o$ 折半，再在 $b,a,l,o,n$ 上取最小，即最多能拼出的单词数。不必反复从串中删除。 我们统计字符串 `text` 中每个字母出现的次数，然后将其中字母 `'o'` 和 `'l'` 的出现次数分别除以 2，这是因为单词 `balloon` 中字母 `'o'` 和 `'l'` 都出现了 2 次。 接着，我们遍历单词 `balon` 中的每个字母，统计每个字母在字符串 `text` 中出现的次数的最小值，这个最小值就是单词 `balloon` 在字符串 `text` 中出现的最大次数。
# 时间复杂度 O(n)，空间复杂度 O(C)。其中 n 为字符串 text 的长度；而 C 为字符集大小，本题中 C = 26。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1189.Maximum%20Number%20of%20Balloons/README.md
class SolutionV1:
    def maxNumberOfBalloons(self, text: str) -> int:
        # 样例 1 中的一步  text="nlaebolko" → cnt={"n":1,"l":2,"a":1,"e":1,"b":1,"o":2,"k":1}。
        cnt = Counter(text)
        cnt['o'] >>= 1
        cnt['l'] >>= 1
        return min(cnt[c] for c in 'balon')

# 解法 2 · 哈希表 - I
# To form the word "balloon", we need specific counts of each letter: one each of 'b', 'a', 'n', and two each of 'l' and 'o'. The number of times we can spell "balloon" is limited by whichever required letter runs out first. By counting all letters in the text and then dividing by the required amounts, we find how many complete words we can form.
# 时间: O(n) 空间: O(1) since we have at most 26 different characters.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-number-of-balloons.md
class SolutionV2:
    def maxNumberOfBalloons(self, text: str) -> int:
        countText = Counter(text)
        balloon = Counter("balloon")

        res = len(text)
        for c in balloon:
            # res 是滚动维护的历史最小值。新候选 countText[c] // balloon[c] 不能改进时保留原值。
            res = min(res, countText[c] // balloon[c])
        return res

# 解法 3 · 哈希表 - II
# We can optimize by only counting the five relevant characters ('b', 'a', 'l', 'o', 'n') instead of all 26 letters. After counting, we adjust for 'l' and 'o' by dividing their counts by 2 since each "balloon" requires two of each. The minimum count then gives our answer directly.
# 时间: O(n) 空间: O(1) since balloon has 5 different characters.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-number-of-balloons.md
class SolutionV3:
    def maxNumberOfBalloons(self, text: str) -> int:
        mp = defaultdict(int)
        for c in text:
            if c in "balon":
                # mp 以 c 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                mp[c] += 1

        if len(mp) < 5:
            return 0

        mp['l'] //= 2
        mp['o'] //= 2
        return min(mp.values())

Solution = SolutionV1

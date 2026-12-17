# LeetCode 916 · 单词子集 / Word Subsets · Medium
# 配套笔记  ../LT_0916_数组与哈希_单词子集.md
# 手算样例 1（参数列表 → 参考结果）  [["amazon","apple","facebook","google","leetcode"],["e","o"]] → ["facebook","google","leetcode"]
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #748
# https://leetcode.cn/problems/word-subsets/
# 计数、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0916.Word%20Subsets/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/word-subsets.md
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
# $a$ 要覆盖 $words2$ 中每一个词的字母需求。对每个 $a$ 逐个检查每个 $b$ 仍可，但 $b$ 之间的约束可以合并：每个字母取 $words2$ 中的最大需求，得到一份总约束 $cnt$，再对 $a$ 做一次计数比较即可。 遍历 $words2$ 中的每个单词 `b`，统计每个字母出现的最大次数，记为 $cnt$。 然后遍历 `words1` 中的每个单词 `a`，统计每个字母出现的次数，记为 `t`。如果 $cnt$ 中的每个字母的出现次数都不大于 `t` 中的出现次数，则 `a` 是通用单词，将其加入答案。
# 时间复杂度 O(L)。其中 L 为 words1 和 words2 中所有单词的长度之和。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0916.Word%20Subsets/README.md
class SolutionV1:
    def wordSubsets(self, words1: list[str], words2: list[str]) -> list[str]:
        cnt = Counter()
        for b in words2:
            # 样例 1 中的一步  b="e" → t={"e":1}。
            t = Counter(b)
            for c, v in t.items():
                cnt[c] = max(cnt[c], v)
        ans = []
        for a in words1:
            t = Counter(a)
            if all(v <= t[c] for c, v in cnt.items()):
                ans.append(a)
        return ans

# 解法 2 · 枚举所有候选
# A word from `words1` is "universal" if every word in `words2` is a subset of it. For a word to be a subset of another, every character must appear at least as many times in the target word. The straightforward approach is to check each word in `words1` against all words in `words2`, comparing character frequencies to determine if all `words2` words are subsets of `words1`.
# 时间: O(N * n + N * M * m) 空间:
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/word-subsets.md
class SolutionV2:
    def wordSubsets(self, words1: List[str], words2: List[str]) -> List[str]:
        res = []
        for w1 in words1:
            count1 = Counter(w1)
            is_subset = True

            for w2 in words2:
                count2 = Counter(w2)
                for c in count2:
                    if count2[c] > count1[c]:
                        is_subset = False
                        break

                if not is_subset: break

            if is_subset:
                res.append(w1)

        return res

Solution = SolutionV1

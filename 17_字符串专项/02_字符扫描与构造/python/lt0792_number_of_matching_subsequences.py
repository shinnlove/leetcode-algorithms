# LeetCode 792 · 匹配子序列的单词数 / Number of Matching Subsequences · Medium
# 配套笔记  ../LT_0792_字符串专项_匹配子序列的单词数.md
# 手算样例 1（参数列表 → 参考结果）  ["abcde",["a","bb","acd","ace"]] → 3
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #542
# https://leetcode.cn/problems/number-of-matching-subsequences/
# 分桶、分桶（下标指针）、二分查找
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0792.Number%20of%20Matching%20Subsequences/README.md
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

# 解法 1 · 分桶
# $s$ 长 $5× 10^4$，对每个词在 $s$ 上双指针可能反复扫 $s$。把词按「下一个待匹配字母」分到 $26$ 个桶，扫 $s$ 时只推进当前字母的桶。 词匹配完则计数，否则把剩余后缀丢进新首字母的桶。每个词的每个字符只处理一次。 题目中字符串 $s$ 的数据规模最高达到 $5 × 10^4$，如果暴力枚举 $words$ 中的每个字符串 $w$，判断其是否为 $s$ 的子序列，很有可能会超时。 我们不妨将 $words$ 中的所有单词根据首字母来分桶，即：把所有单词按照首字母分到 $26$ 个桶中，每个桶中存储的是所有以该字母开头的所有单词。 比如对于 `words = ["a", "bb", "acd", "ace"]`，我们得到以下的分桶结果：
# 时间复杂度 O(n + Σ_{i=0}^{m-1} ／w_i／)，空间复杂度 O(m)。其中 n 和 m 分别为 s 和 words 的长度，而 ／w_i／ 为 words[i] 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0792.Number%20of%20Matching%20Subsequences/README.md
class SolutionV1:
    def numMatchingSubseq(self, s: str, words: list[str]) -> int:
        d = defaultdict(deque)
        for w in words:
            # 样例 1 中的一步  w="a", d={}, w[0]="a" → d["a"]=["a"]。
            d[w[0]].append(w)
        ans = 0
        for c in s:
            for _ in range(len(d[c])):
                t = d[c].popleft()
                if len(t) == 1:
                    ans += 1
                else:
                    d[t[1]].append(t[1:])
        return ans

# 解法 2 · 分桶（下标指针）
# 方法一切片后缀会产生新串。改为存 $(\text{词下标},\text{已匹配长度})$，语义相同、少分配。 按当前待匹配字符把单词下标放进队列，扫 $s$ 时推进指针。
# 时间复杂度 O(log n Σ_{i=0}^{m-1} ／w_i／)，空间复杂度 O(m)。其中 n 和 m 分别为 s 和 words 的长度，而 ／w_i／ 为 words[i] 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0792.Number%20of%20Matching%20Subsequences/README.md
class SolutionV2:
    def numMatchingSubseq(self, s: str, words: list[str]) -> int:
        d = defaultdict(deque)
        for i, w in enumerate(words):
            d[w[0]].append((i, 0))
        ans = 0
        for c in s:
            for _ in range(len(d[c])):
                i, j = d[c].popleft()
                j += 1
                if j == len(words[i]):
                    ans += 1
                else:
                    d[words[i][j]].append((i, j))
        return ans

# 解法 3 · 二分查找
# 分桶要同时挂起所有词。也可预处理 $s$ 中每个字母的下标列表，对每个词在列表上二分找下一个更大下标。 单次判断 $O(|w| log n)$，实现更简单，不必维护队列。 先用数组或哈希表 $d$ 存放字符串 $s$ 每个字符的下标，即 $d[c]$ 为 $s$ 中所有字符 $c$ 的下标组成的数组。 然后我们遍历 $words$ 中的每个单词 $w$，通过二分查找判断 $w$ 是否为 $s$ 的子序列，是则答案加 $1$。判断逻辑如下： 1. 定义指针 $i$ 表示当前指向字符串 $s$ 的第 $i$ 个字符，初始化为 $-1$。 1. 遍历字符串 $w$ 中的每个字符 $c$，在 $d[c]$ 中二分查找第一个大于 $i$ 的位置 $j$，如果不存在，则说明 $w$ 不是 $s$ 的子序列，直接跳出循环；否则，将 $i$ 更新为 $d[c][j]$，继续遍历下一个字符。
# 时间复杂度 O(log n Σ_{i=0}^{m-1} ／w_i／)，空间复杂度 O(m)。其中 n 和 m 分别为 s 和 words 的长度，而 ／w_i／ 为 words[i] 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0792.Number%20of%20Matching%20Subsequences/README.md
class SolutionV3:
    def numMatchingSubseq(self, s: str, words: list[str]) -> int:
        def check(w):
            i = -1
            for c in w:
                # 定位第一个严格大于目标值的位置，相等元素会被归到左侧。
                j = bisect_right(d[c], i)
                if j == len(d[c]):
                    return False
                i = d[c][j]
            return True

        d = defaultdict(list)
        for i, c in enumerate(s):
            d[c].append(i)
        return sum(check(w) for w in words)

Solution = SolutionV1

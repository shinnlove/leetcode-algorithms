# LeetCode 953 · 验证外星语词典 / Verifying an Alien Dictionary · Easy
# 配套笔记  ../LT_0953_图与网格搜索_验证外星语词典.md
# 手算样例 1（参数列表 → 参考结果）  [["hello","leetcode"],"hlabcdefgijkmnopqrstuvwxyz"] → true
# 自测  从同一位置沿两条路径到达另一位置，分析第二次到达时应当复用、更新还是跳过这个状态。
# 07_图与网格搜索 / 01_DFS与BFS · 全局 #580
# https://leetcode.cn/problems/verifying-an-alien-dictionary/
# 题解实现
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0953.Verifying%20an%20Alien%20Dictionary/README.md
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

# 解法 1 · 按外星字母顺序比较
# 按外星字母序判断单词是否非降。逐对比较相邻词当然可以，按位扫描也能一次判定：第 $i$ 位的外星序必须非降，且较短词在该位视为更小。若某一列所有相邻位都严格上升，则后续列不必再看。
# 设 L 为所有单词总长度。按自定义序比较相邻词 O(L)；若实际实现排序，保守上界 O(N log N·最大词长)。辅助最多 O(L+字母表大小)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0900-0999/0953.Verifying%20an%20Alien%20Dictionary/README.md
class SolutionV1:
    def isAlienSorted(self, words: list[str], order: str) -> bool:
        m = {c: i for i, c in enumerate(order)}
        for i in range(20):
            prev = -1
            valid = True
            for x in words:
                curr = -1 if i >= len(x) else m[x[i]]
                # 边界自测  令 prev 恰好等于 curr，不会进入这一分支。若改变比较符号，最小反例是什么？
                if prev > curr:
                    return False
                if prev == curr:
                    valid = False
                prev = curr
            if valid:
                return True
        return True

Solution = SolutionV1



# 解法 2 · 排序
# If the words are sorted according to the alien dictionary order, they should remain in the same order after sorting. The key insight is that we can create a mapping from each character to its position in the alien alphabet, then use this mapping to define a custom comparator for sorting.
# 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/verifying-an-alien-dictionary.md
class SolutionV2:
    def isAlienSorted(self, words: List[str], order: str) -> bool:
        order_index = {c: i for i, c in enumerate(order)}

        def compare(word):
            return [order_index[c] for c in word]

        return words == sorted(words, key=compare)

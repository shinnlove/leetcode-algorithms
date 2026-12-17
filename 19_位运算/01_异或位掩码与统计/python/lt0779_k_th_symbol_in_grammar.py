# LeetCode 779 · 第K个语法符号 / K-th Symbol in Grammar · Medium
# 配套笔记  ../LT_0779_位运算_第K个语法符号.md
# 递归：每一层由0→01、1→10扩展。第k位可回溯父位置并判断是否翻转；等价地统计k-1的二进制1数量的奇偶性。
# 手算样例 1（参数列表 → 参考结果）  [1,1] → 0
# 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
# 19_位运算 / 01_异或位掩码与统计 · 全局 #772
# https://leetcode.cn/problems/k-th-symbol-in-grammar/
# 递归、位运算 + 脑筋急转弯、Binary Tree Traversal (Iteration)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0779.K-th%20Symbol%20in%20Grammar/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/k-th-symbol-in-grammar.md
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

# 解法 1 · 递归
# 每一层由0→01、1→10扩展。第k位可回溯父位置并判断是否翻转；等价地统计k-1的二进制1数量的奇偶性。 我们先来看一下前几行的规律：
# 时间复杂度 O(n)，空间复杂度 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0779.K-th%20Symbol%20in%20Grammar/README.md
class SolutionV1:
    def kthGrammar(self, n: int, k: int) -> int:
        if n == 1:
            return 0
        if k <= (1 << (n - 2)):
            return self.kthGrammar(n - 1, k)
        return self.kthGrammar(n - 1, k - (1 << (n - 2))) ^ 1

# 解法 2 · 位运算 + 脑筋急转弯
# 每一层由0→01、1→10扩展。第k位可回溯父位置并判断是否翻转；等价地统计k-1的二进制1数量的奇偶性。 题目中索引从 $1$ 开始，我们将 $k$ 改成 $k-1$，将索引转换为从 $0$ 开始。在接下来的讨论中，索引均从 $0$ 开始。 仔细观察，一行中的第 $i$ 个字符，会在第 $2i$ 和第 $2i+1$ 个位置产生两个字符。
# 时间复杂度 O(log k)，空间复杂度 O(1)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0779.K-th%20Symbol%20in%20Grammar/README.md
class SolutionV2:
    def kthGrammar(self, n: int, k: int) -> int:
        return (k - 1).bit_count() & 1

# 解法 3 · Binary Tree Traversal (迭代推进)
# This is the iterative version of the binary tree approach. Instead of recursion, we use a loop to perform binary search on the position. We maintain a range `[left, right]` representing the current segment and track whether the value flips as we narrow down to position `k`. Each iteration halves the search space until we've processed all `n - 1` levels.
# 时间: O(n) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/k-th-symbol-in-grammar.md
class SolutionV3:
    def kthGrammar(self, n: int, k: int) -> int:
        cur = 0
        left, right = 1, 2 ** (n - 1)

        for _ in range(n - 1):
            mid = (left + right) // 2
            # 边界自测  令 k 恰好等于 mid，仍会进入这一分支。若改变比较符号，最小反例是什么？
            if k <= mid:
                right = mid
            else:
                left = mid + 1
                cur = 0 if cur else 1

        return cur

Solution = SolutionV1

# LeetCode 1055 · 形成字符串的最短路径 / Shortest Way to Form String · Medium
# 配套笔记  ../LT_1055_图与网格搜索_形成字符串的最短路径.md
# 手算样例 1（参数列表 → 参考结果）  ["abc","abcbc"] → 2
# 自测  同一节点可能先经长路径到达，再由较短路径改写。检查第一次发现和最终确定距离的时机。
# 07_图与网格搜索 / 03_最短路 · 全局 #1784
# https://leetcode.cn/problems/shortest-way-to-form-string/
# 双指针、Concatenate until Subsequence、Inverted Index and 二分查找
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1055.Shortest%20Way%20to%20Form%20String/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/shortest-way-to-form-string.md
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

# 解法 1 · 双指针
# 把 $target$ 拆成最少段，每段都是 $source$ 的子序列。 $m,n≤ 1000$，可对每一段在 $source$ 上走一遍双指针。 从 $target$ 的当前位置 $j$ 出发，在 $source$ 上尽量多匹配；若一轮结束后 $j$ 没有前进，则 $source$ 缺少某个字符，无解。否则段数加一，继续。 直到 $j$ 走到 $n$。
# 时间复杂度 O(mn)，空间复杂度 O(1)。其中 m 和 n 分别为字符串 source 和 target 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1055.Shortest%20Way%20to%20Form%20String/README.md
class SolutionV1:
    def shortestWay(self, source: str, target: str) -> int:
        def f(i, j):
            while i < m and j < n:
                if source[i] == target[j]:
                    # 1. 样例 1 中的一步  j=0 → j=1。
                    j += 1
                i += 1
            return j

        m, n = len(source), len(target)
        ans = j = 0
        while j < n:
            k = f(0, j)
            if k == j:
                return -1
            j = k
            # 2. 本轮对 ans 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
            ans += 1
        return ans

# 解法 2 · Concatenate until Subsequence
# The most straightforward approach is to literally concatenate copies of `source` until `target` becomes a subsequence of the concatenated string. We first check if all characters in `target` exist in `source`; if not, it is impossible. Then we keep appending `source` to itself and check after each concatenation whether `target` is now a subsequence. The number of concatenations gives us our answer.
# 时间: O(T^2 · S) 空间: O(TS)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/shortest-way-to-form-string.md
class SolutionV2:
    def shortestWay(self, source: str, target: str) -> int:

        # To check if to_check is subsequence of in_string
        def is_subsequence(to_check, in_string):
            i = j = 0
            while i < len(to_check) and j < len(in_string):
                if to_check[i] == in_string[j]:
                    i += 1
                j += 1

            return i == len(to_check)

        # Set of all characters of the source. We could use a boolean array as well.
        source_chars = set(source)

        # Check if all characters of the target are present in the source
        # If any character is not present, return -1
        for char in target:
            if char not in source_chars:
                return -1

        # Concatenate source until the target is a subsequence
        # of the concatenated string
        concatenated_source = source
        count = 1
        while not is_subsequence(target, concatenated_source):
            concatenated_source += source
            # 本轮对 count 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
            count += 1

        # Number of concatenations done
        return count

# 解法 3 · Inverted Index and 二分查找
# The two-pointer approach scans through `source` linearly for each character in `target`, which can be slow. We can speed this up by precomputing the positions of each character in `source`. For any character we need to find, we use binary search to quickly locate the next occurrence at or after our current position. If no such occurrence exists, we wrap to the beginning of `source` and start a new subsequence.
# 时间: O(S + T log(S)) 空间: O(S)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/shortest-way-to-form-string.md
import bisect


class SolutionV3:
    def shortestWay(self, source: str, target: str) -> int:
        # List of indices for all characters in source
        char_to_indices = defaultdict(list)
        for i, c in enumerate(source):
            char_to_indices[c].append(i)

        # Pointer for source
        source_iterator = 0

        # Number of times we need to iterate through source
        count = 1

        # Find all characters of target in source
        for c in target:
            # If the character is not in the source, return -1
            if c not in char_to_indices:
                return -1

            # Binary search to find the index of the character in source
            # next to the source iterator
            indices = char_to_indices[c]
            # 定位第一个不小于目标值的位置，插入点可以等于区间右端。
            index = bisect.bisect_left(indices, source_iterator)

            # If we have reached the end of the list, we need to iterate
            # through source again, hence first index of character in source.
            if index == len(indices):
                # 本轮对 count 的贡献是 1。手推时保留累加前后的两个值，检查是否多算了一次。
                count += 1
                source_iterator = indices[0] + 1
            else:
                source_iterator = indices[index] + 1

        # Return the number of times we need to iterate through source
        return count

Solution = SolutionV1

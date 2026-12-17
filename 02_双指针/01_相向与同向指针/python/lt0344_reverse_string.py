# LeetCode 344 · 反转字符串 / Reverse String · Easy
# 配套笔记  ../LT_0344_双指针_反转字符串.md
# 原地反转全部字符。
# 手算样例 1（参数列表 → 参考结果）  [["h","e","l","l","o"]] → ["o","l","l","e","h"]
# 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
# 02_双指针 / 01_相向与同向指针 · 全局 #263
# https://leetcode.cn/problems/reverse-string/
# 双指针、Array、递归
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0344.Reverse%20String/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/reverse-string.md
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
# 原地反转字符数组。额外数组再写回需 $O(n)$ 空间。首尾交换即可。 双指针 $i,j$ 分别从两端逼近，交换后相向移动直至相遇。一次扫描、常数空间。 我们用两个指针 $i$ 和 $j$，初始时分别指向数组的首尾，每次将 $i$ 和 $j$ 对应的元素交换，然后 $i$ 向后移动， $j$ 向前移动，直到 $i$ 和 $j$ 相遇。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是数组的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0344.Reverse%20String/README.md
class SolutionV1:
    def reverseString(self, s: list[str]) -> None:
        i, j = 0, len(s) - 1
        # 当 i 和 j 指向同一位置，循环结束。检查这最后一个位置的结果如何确定。
        while i < j:
            s[i], s[j] = s[j], s[i]
            i, j = i + 1, j - 1

# 解法 2 · Array
# The simplest approach is to build the reversed string in a separate array. We iterate through the original array from the end to the beginning, collecting characters in a new temporary array. Then we copy the reversed characters back to the original array. This works because reading backward gives us characters in reverse order.
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/reverse-string.md
class SolutionV2:
    def reverseString(self, s: List[str]) -> None:
        """
        Do not return anything, modify s in-place instead.
        """
        tmp = []
        for i in range(len(s) - 1, -1, -1):
            tmp.append(s[i])
        for i in range(len(s)):
            s[i] = tmp[i]

# 解法 3 · 递归
# We can reverse a string recursively by thinking of it as swapping the outermost characters, then reversing the inner substring. If we have pointers at both ends (`l` and `r`), we first recurse to handle the inner portion, then swap the current pair on the way back up. This naturally reverses the array through the call stack.
# 时间: O(n) 空间: O(n) for recursion stack.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/reverse-string.md
class SolutionV3:
    def reverseString(self, s: List[str]) -> None:
        """
        Do not return anything, modify s in-place instead.
        """
        def reverse(l, r):
            # 边界自测  令 l 恰好等于 r，不会进入这一分支。若改变比较符号，最小反例是什么？
            if l < r:
                reverse(l + 1, r - 1)
                s[l], s[r] = s[r], s[l]

        reverse(0, len(s) - 1)

Solution = SolutionV1

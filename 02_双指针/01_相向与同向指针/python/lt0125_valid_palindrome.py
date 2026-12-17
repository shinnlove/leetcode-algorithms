# LeetCode 125 · 验证回文串 / Valid Palindrome · Easy
# 配套笔记  ../LT_0125_双指针_验证回文串.md
# 跳过非字母数字并忽略大小写。
# 手算样例 1（参数列表 → 参考结果）  ["A man, a plan, a canal: Panama"] → true
# 自测  对照相等与不等两种情形，说明本轮移动后丢弃了哪些候选，以及为什么它们不再有用。
# 02_双指针 / 01_相向与同向指针 · 全局 #58
# https://leetcode.cn/problems/valid-palindrome/
# 双指针、过滤并反转后整体比较、用显式栈比较过滤后的前后半段
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0125.Valid%20Palindrome/README.md
# 本版依据题面独立实现
from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math, operator, random, re, string, sys, typing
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
# 判断忽略大小写与非字母数字后的串是否回文。先筛出合法字符再反转比较， $n ≤ 2× 10^5$ 时间可以，但要额外 $O(n)$ 空间。 回文只需对称位置相等。两端指针同时向中间走：遇到非法字符就跳过，合法字符则忽略大小写比较。一次扫描、常数空间即可。 我们用双指针 $i$ 和 $j$ 分别指向字符串 $s$ 的两端，接下来循环以下过程，直至 $i ≥ j$： 1. 如果 $s[i]$ 不是字母或数字，指针 $i$ 右移一位，继续下一次循环； 1. 如果 $s[j]$ 不是字母或数字，指针 $j$ 左移一位，继续下一次循环； 1. 如果 $s[i]$ 和 $s[j]$ 的小写形式不相等，返回 `false`； 1. 否则，指针 $i$ 右移一位，指针 $j$ 左移一位，继续下一次循环。 循环结束，返回 `true`。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0125.Valid%20Palindrome/README.md
class SolutionV1:
    def isPalindrome(self, s: str) -> bool:
        i, j = 0, len(s) - 1
        # 1. 当 i 和 j 指向同一位置，循环结束。检查这最后一个位置的结果如何确定。
        while i < j:
            if not s[i].isalnum():
                # 2. 样例 1 中的一步  i=1 → i=2。
                i += 1
            elif not s[j].isalnum():
                j -= 1
            elif s[i].lower() != s[j].lower():
                return False
            else:
                i, j = i + 1, j - 1
        return True

# 解法 2 · 过滤并反转后整体比较
# 一次过滤出字母数字并折叠为小写。对照反序列，保留中间字符串便于调试。
# 时间 O(n)，辅助 O(n)。
# 本版依据题面独立实现
class SolutionV2:
    def isPalindrome(self, s):
        a = ''.join(c.lower() for c in s if c.isalnum())
        return a == a[::-1]

# 解法 3 · 用显式栈比较过滤后的前后半段
# 先统计有效字符数，再顺序扫描。前半段入栈，奇数长度跳过正中间的有效字符，后半段逐个与栈顶核对。
# 时间 O(n)，辅助 O(n)。
# 本版依据题面独立实现
class SolutionV3:
    def isPalindrome(self, s):
        n = sum(c.isalnum() for c in s)
        stack = []
        for i, c in enumerate(c.lower() for c in s if c.isalnum()):
            if i < n // 2: stack.append(c)
            elif i >= (n+1)//2 and stack.pop() != c: return False
        return True

Solution = SolutionV1

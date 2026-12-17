# LeetCode 557 · 反转字符串中的单词 III / Reverse Words in a String III · Easy
# 配套笔记  ../LT_0557_字符串专项_反转字符串中的单词_III.md
# 保持单词顺序，只反转单词内部。
# 手算样例 1（参数列表 → 参考结果）  ["Let's take LeetCode contest"] → "s'teL ekat edoCteeL tsetnoc"
# 自测  用最后一个字符刚好触发状态变化的输入自测。确认读完字符串时最后一段是否需要单独处理。
# 17_字符串专项 / 02_字符扫描与构造 · 全局 #503
# https://leetcode.cn/problems/reverse-words-in-a-string-iii/
# 模拟、双指针 - I、双指针 - II
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0557.Reverse%20Words%20in%20a%20String%20III/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/reverse-words-in-a-string-iii.md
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

# 解法 1 · 模拟
# 要反转每个单词，单词之间的空格保留。按空格切开、逐词反转再拼回即可。 `split` 得到单词数组，每个单词 `[::-1]` 后用空格连接。不必自己维护双指针，除非题目禁止库函数。 我们可以将字符串 $s$ 按照空格分割成单词数组 $words$，然后将每个单词反转后再拼接成字符串。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0557.Reverse%20Words%20in%20a%20String%20III/README.md
class SolutionV1:
    def reverseWords(self, s: str) -> str:
        return " ".join(t[::-1] for t in s.split())

# 解法 2 · 双指针 - I
# We can reverse each word in place by identifying word boundaries and using two pointers to swap characters within each word. As we scan through the string, we track where each word starts. When we encounter a space or reach the end, we know the word boundaries and can reverse that segment. This approach modifies a character array copy of the string directly.
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/reverse-words-in-a-string-iii.md
class SolutionV2:
    def reverseWords(self, s: str) -> str:
        s = list(s)
        l = 0
        for r in range(len(s)):
            if s[r] == " " or r == len(s) - 1:
                temp_l, temp_r = l, r - 1 if s[r] == " " else r
                # 边界自测  令 temp_l 恰好等于 temp_r，不会进入循环体。若改变比较符号，最小反例是什么？
                while temp_l < temp_r:
                    s[temp_l], s[temp_r] = s[temp_r], s[temp_l]
                    temp_l += 1
                    temp_r -= 1
                l = r + 1
        return "".join(s)

# 解法 3 · 双指针 - II
# This is a cleaner variation of the two-pointer approach. Instead of checking for word boundaries at every position, we explicitly find each word by scanning for non-space characters. Once we locate a word's start, we scan to find its end, reverse the word in place, then jump to the next word. This makes the logic more explicit and easier to follow.
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/reverse-words-in-a-string-iii.md
class SolutionV3:
    def reverseWords(self, s: str) -> str:
        def reverse(i, j):
            # 当 i 和 j 指向同一位置，循环结束。检查这最后一个位置的结果如何确定。
            while i < j:
                s[i], s[j] = s[j], s[i]
                i += 1
                j -= 1

        s = list(s)
        i = 0
        while i < len(s):
            if s[i] != ' ':
                j = i
                while j < len(s) and s[j] != ' ':
                    j += 1
                reverse(i, j - 1)
                i = j + 1
        return ''.join(s)

Solution = SolutionV1

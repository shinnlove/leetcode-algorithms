# LeetCode 20 · 有效的括号 / Valid Parentheses · Easy
# 配套笔记  ../LT_0020_栈与队列_有效的括号.md
# 手算样例 1（参数列表 → 参考结果）  ["()"] → true
# 自测  ([)] 的左右括号数量相同，顺序却不合法。配对时必须先闭合最近打开的那一层。
# 06_栈与队列 / 01_栈队列与解析 · 全局 #5
# https://leetcode.cn/problems/valid-parentheses/
# 栈、逐轮消去相邻匹配括号、最长合法后缀动态规划
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0020.Valid%20Parentheses/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/validate-parentheses.md
# 本版依据题面条件独立编写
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

# 解法 1 · 栈
# 把已经相邻的 $()$、 $[]$ 和 $\{\}$ 反复从字符串中删去，直到不能再删，结果是正确的。每一轮都要重新扫描， $n ≤ 10^4$ 时最坏会退化成 $O(n^2)$，括号层层嵌套时也容易超时。 瓶颈在于配对并不只看相邻的两个字符。后出现的左括号必须先被闭合，更早的左括号还要留在原处；像 $([)]$ 这种交错，局部删除已经无法把字符串消成空串。 于是匹配是后进先出的：当前右括号唯一合法的对象，就是最近一个尚未闭合的左括号。栈用来记录这些尚未完成的匹配。读到左括号时，把与之对应的右括号压入栈顶，也就是把下一次允许出现的右括号放在最上面；读到右括号时只和栈顶比较。不相等说明类型或顺序已经错了。扫完之后栈里还有元素，则说明仍有左括号没有闭合。 用哈希表 $d$ 记录每种左括号对应的右括号，用栈 $stk$ 保存尚未匹配的右括号。从左到右扫描字符串 $s$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 s 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0020.Valid%20Parentheses/README.md
class SolutionV1:
    def isValid(self, s: str) -> bool:
        stk = []
        d = {'(': ')', '[': ']', '{': '}'}
        for c in s:
            if c in d:
                # 1. 压入的是期望遇到的右括号。读到左括号 ( 时，栈里记下 )。
                stk.append(d[c])
            # 2. 不能只比较左右括号数量，当前右括号必须匹配刚刚打开的一层。
            elif not stk or stk.pop() != c:
                return False
        # 3. 剩余的待匹配项代表缺少右括号。
        return not stk

# 解法 2 · 逐轮消去相邻匹配括号
# The idea is simple: valid parentheses must always appear in matching pairs like `"()"`, `"{}"`, or `"[]"`. So if the string is valid, we can repeatedly remove these matching pairs until nothing is left. If, after removing all possible pairs, the string becomes empty, then the parentheses were properly matched. Otherwise, some unmatched characters remain, meaning the string is invalid.
# 时间: O(n ^ 2) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/validate-parentheses.md
class SolutionV2:
    def isValid(self, s: str) -> bool:
        while '()' in s or '{}' in s or '[]' in s:
            s = s.replace('()', '')
            s = s.replace('{}', '')
            s = s.replace('[]', '')
        return s == ''

# 解法 3 · 最长合法后缀动态规划
# 遇到右括号时，先跳过前一位置已完整匹配的后缀。若停留位置的开括号匹配，可再拼上开括号之前的合法后缀。最后一段的长度必须覆盖整个输入。
# 时间 O(n)，辅助 O(n)。
# 本版依据题面条件独立编写
class SolutionV3:
    def isValid(self, s):
        ends = [0] * (len(s) + 1)
        for i, ch in enumerate(s, 1):
            j = i - 2 - ends[i - 1]
            if j >= 0 and (s[j], ch) in [('(', ')'), ('[', ']'), ('{', '}')]:
                ends[i] = ends[i - 1] + 2 + ends[j]
        return ends[-1] == len(s)

Solution = SolutionV1

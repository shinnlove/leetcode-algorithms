# LeetCode 1111 · 有效括号的嵌套深度 / Maximum Nesting Depth of Two Valid Parentheses Strings · Medium
# 配套笔记  ../LT_1111_栈与队列_有效括号的嵌套深度.md
# 手算样例 1（参数列表 → 参考结果）  ["(()())"] → [0,1,1,1,1,0]
# 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
# 06_栈与队列 / 01_栈队列与解析 · 全局 #936
# https://leetcode.cn/problems/maximum-nesting-depth-of-two-valid-parentheses-strings/
# 贪心
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1111.Maximum%20Nesting%20Depth%20of%20Two%20Valid%20Parentheses%20Strings/README.md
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

# 解法 1 · 贪心
# 每个括号都要指定组别，再检查两组是否都合法。 $n ≤ 10^4$，把每个位置的组别枚举一遍并不现实。改成贪心也可以：左括号分给当前较浅的一组，右括号跟回同一组。这样做是对的，但扫描时要同时记下两组的深度。 深度是沿嵌套一层层加上去的。一条深度为 $d$ 的链有 $d$ 层，分给两组之后，其中一组至少分到 $⌈ d/2 ⌉$ 层。把相邻层交错开，两组的深度就分别是 $⌈ d/2 ⌉$ 和 $⌊ d/2 ⌋$。 组号取层号的奇偶就够了，只留一个平衡度 $x$。左括号落在即将进入的那一层，要看加深之前的 $x$；右括号得跟着配对的左括号走，要看回退之后的 $x$。同一对括号读到的奇偶相同，拆出来的两个子序列仍然合法。 我们用变量 $x$ 记录当前的平衡度，也就是尚未匹配的左括号个数，它同时也是当前位置的嵌套深度。 从左到右扫描 $seq$。遇到左括号，先把 $x$ 的奇偶写入答案，偶数为 $0$、奇数为 $1$，然后 $x$ 加一。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串 seq 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1100-1199/1111.Maximum%20Nesting%20Depth%20of%20Two%20Valid%20Parentheses%20Strings/README.md
class SolutionV1:
    def maxDepthAfterSplit(self, seq: str) -> list[int]:
        # 样例 1 中的一步  seq="(()())" → ans=[0,0,0,0,0,0]。
        ans = [0] * len(seq)
        x = 0
        for i, c in enumerate(seq):
            if c == "(":
                ans[i] = x & 1
                x += 1
            else:
                x -= 1
                ans[i] = x & 1
        return ans

Solution = SolutionV1

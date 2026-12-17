# LeetCode 856 · 括号的分数 / Score of Parentheses · Medium
# 配套笔记  ../LT_0856_栈与队列_括号的分数.md
# 按嵌套与相邻规则计算分数。
# 手算样例 1（参数列表 → 参考结果）  ["()"] → 1
# 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
# 06_栈与队列 / 01_栈队列与解析 · 全局 #376
# https://leetcode.cn/problems/score-of-parentheses/
# 计数、递归、栈
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0856.Score%20of%20Parentheses/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/score-of-parentheses.md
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
# 分值按嵌套深度以 $2$ 为底累加：最内层 $()$ 为 $1$，每多一层翻倍。不必建树或用栈模拟完整求值。 扫描时用 $d$ 记录当前深度，遇到 $()$ 这一对时把 $1\ll d$ 加入答案。其余右括号只回退深度。 我们通过观察发现，`()` 是唯一贡献分数的结构，外括号只是为该结构添加了一些乘数。所以我们只需要关心 `()`。 我们用 $d$ 维护当前括号的深度，对于每个 `(`，我们将深度加一，对于每个 `)`，我们将深度减一。当我们遇到 `()` 时，我们将 $2^d$ 加到答案中。 我们举个实际的例子，以 `(()(()))` 为例，我们首先找到内部两个闭合括号 `()`，然后将分数加上对应的 $2^d$。实际上，我们是在计算 `(()) + ((()))` 的分数。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0856.Score%20of%20Parentheses/README.md
class SolutionV1:
    def scoreOfParentheses(self, s: str) -> int:
        ans = d = 0
        for i, c in enumerate(s):
            if c == '(':
                # 样例 1 中的一步  d=0 → d=1。
                d += 1
            else:
                d -= 1
                if s[i - 1] == '(':
                    ans += 1 << d
        return ans

# 解法 2 · 递归
# 以 dfs(l, r) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 时间: O(n ^ 2) 空间: O(n) for recursion stack.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/score-of-parentheses.md
class SolutionV2:
    def scoreOfParentheses(self, s: str) -> int:
        def dfs(l, r):
            res = bal = 0
            start = l
            for i in range(l, r):
                if s[i] == '(':
                    bal += 1
                else:
                    bal -= 1
                if bal == 0:
                    if i - start == 1:
                        res += 1
                    else:
                        res += 2 * dfs(start + 1, i)
                    start = i + 1
            return res

        return dfs(0, len(s))

# 解法 3 · 栈
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/score-of-parentheses.md
class SolutionV3:
    def scoreOfParentheses(self, s: str) -> int:
        stack = [0]
        for c in s:
            if c == '(':
                stack.append(0)
            else:
                cur = stack.pop()
                stack[-1] += max(2 * cur, 1)
        return stack[-1]

Solution = SolutionV1

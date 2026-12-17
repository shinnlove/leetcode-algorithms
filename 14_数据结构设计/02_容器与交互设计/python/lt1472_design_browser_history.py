# LeetCode 1472 · 设计浏览器历史记录 / Design Browser History · Medium
# 配套笔记  ../LT_1472_数据结构设计_设计浏览器历史记录.md
# 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
# 14_数据结构设计 / 02_容器与交互设计 · 全局 #763
# https://leetcode.cn/problems/design-browser-history/
# 双栈
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1472.Design%20Browser%20History/README.md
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

# 解法 1 · 双栈
# $visit$ 会丢掉前进历史， $back$/$forward$ 在一条时间线上移动。用栈 $stk1$ 保存到当前页的路径， $stk2$ 保存前进页。访问新页时压入 $stk1$ 并清空 $stk2$；后退把页弹到 $stk2$，前进则反向弹回。 我们可以使用两个栈 $stk1$ 和 $stk2$ 分别存储浏览后退页面和前进页面。初始时 $stk1$ 包含 $homepage$，而 $stk2$ 为空。
# 调用 visit(url) 时，我们将 url 加入 stk1，并清空 stk2。时间复杂度 O(1)。 调用 back(steps) 时，我们将 stk1 的栈顶元素弹出并加入 stk2，重复这一操作 steps 次，直到 stk1 的长度为 1 或者 steps 为 0。最后返回 stk1 的栈顶元素。时间复杂度 O(steps)。 调用 forward(steps) 时，我们将 stk2 的栈顶元素弹出并加入 stk1，重复这一操作 steps 次，直到 stk2 为空或者 steps 为 0。最后返回 stk1 的栈顶元素。时间复杂度 O(steps)。 空间复杂度 O(n)。其中 n 是浏览历史记录的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1472.Design%20Browser%20History/README.md
class BrowserHistoryV1:
    def __init__(self, homepage: str):
        self.stk1 = []
        self.stk2 = []
        self.visit(homepage)

    def visit(self, url: str) -> None:
        self.stk1.append(url)
        self.stk2.clear()

    def back(self, steps: int) -> str:
        while steps and len(self.stk1) > 1:
            self.stk2.append(self.stk1.pop())
            steps -= 1
        return self.stk1[-1]

    def forward(self, steps: int) -> str:
        while steps and self.stk2:
            self.stk1.append(self.stk2.pop())
            steps -= 1
        return self.stk1[-1]


# Your BrowserHistoryV1 object will be instantiated and called as such:
# obj = BrowserHistoryV1(homepage)
# obj.visit(url)
# param_2 = obj.back(steps)
# param_3 = obj.forward(steps)

BrowserHistory = BrowserHistoryV1

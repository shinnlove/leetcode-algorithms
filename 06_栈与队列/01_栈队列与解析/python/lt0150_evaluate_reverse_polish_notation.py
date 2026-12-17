# LeetCode 150 · 逆波兰表达式求值 / Evaluate Reverse Polish Notation · Medium
# 配套笔记  ../LT_0150_栈与队列_逆波兰表达式求值.md
# 逆波兰表达式直接用数值栈，注意减除操作数顺序。
# 手算样例 1（参数列表 → 参考结果）  [["2","1","+","3","*"]] → 9
# 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
# 06_栈与队列 / 01_栈队列与解析 · 全局 #158
# https://leetcode.cn/problems/evaluate-reverse-polish-notation/
# 题解实现、递归、栈
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0150.Evaluate%20Reverse%20Polish%20Notation/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/evaluate-reverse-polish-notation.md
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

# 解法 1 · 操作数栈求值
# 逆波兰式把运算符写在操作数后面，求值顺序已经确定，不必处理括号与优先级。 $n≤ 10^4$。遇到数字入栈，遇到运算符弹出两个操作数计算再压回，栈中始终是尚未消费的中间结果，最后只剩答案。
# 每个元素至多入栈和出栈各一次。时间 O(n)，辅助 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0150.Evaluate%20Reverse%20Polish%20Notation/README.md
import operator


class SolutionV1:
    def evalRPN(self, tokens: list[str]) -> int:
        opt = {
            "+": operator.add,
            "-": operator.sub,
            "*": operator.mul,
            "/": operator.truediv,
        }
        s = []
        for token in tokens:
            if token in opt:
                s.append(int(opt[token](s.pop(-2), s.pop(-1))))
            else:
                # 样例 1 中的一步  token="2", s=[] → s=[2]。
                s.append(int(token))
        return s[0]

# 解法 2 · 递归
# Reverse Polish Notation works naturally with recursion because every operator applies to the two most recent values that come before it. If we process the expression from the end, every time we see: - a number → it is simply returned as a value - an operator → we recursively evaluate the two values that belong to it This creates a natural evaluation tree: - Each operator becomes a recursive call, - Each number becomes a bas…
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/evaluate-reverse-polish-notation.md
class SolutionV2:
    def evalRPN(self, tokens: List[str]) -> int:
        def dfs():
            token = tokens.pop()
            if token not in "+-*/":
                return int(token)

            right = dfs()
            left = dfs()

            if token == '+':
                return left + right
            elif token == '-':
                return left - right
            elif token == '*':
                return left * right
            elif token == '/':
                return int(left / right)

        return dfs()

# 解法 3 · 栈
# A stack fits Reverse Polish Notation perfectly because the most recent numbers are always the ones used next. As we scan the tokens: - When we see a number, we push it onto the stack. - When we see an operator, we pop the top two numbers, apply the operation, and push the result back. This way, the stack always holds the intermediate results, and the final remaining value is the answer. It is clean, efficient, and directly …
# 时间: O(n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/evaluate-reverse-polish-notation.md
class SolutionV3:
    def evalRPN(self, tokens: List[str]) -> int:
        stack = []
        for c in tokens:
            if c == "+":
                stack.append(stack.pop() + stack.pop())
            elif c == "-":
                a, b = stack.pop(), stack.pop()
                stack.append(b - a)
            elif c == "*":
                stack.append(stack.pop() * stack.pop())
            elif c == "/":
                a, b = stack.pop(), stack.pop()
                stack.append(int(float(b) / a))
            else:
                stack.append(int(c))
        return stack[0]

Solution = SolutionV1

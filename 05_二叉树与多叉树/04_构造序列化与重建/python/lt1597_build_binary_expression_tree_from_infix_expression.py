# LeetCode 1597 · 根据中缀表达式构造二叉表达式树 / Build Binary Expression Tree From Infix Expression · Hard
# 配套笔记  ../LT_1597_二叉树与多叉树_根据中缀表达式构造二叉表达式树.md
# 手算样例 1（参数列表 → 参考结果）  ["2+3*4"] → ["+","2","*",null,null,"3","4"]
# 自测  用只有右孩子的树试推。缺失的左孩子和已经读完输入是两种不同情况。
# 05_二叉树与多叉树 / 04_构造序列化与重建 · 全局 #1958
# https://leetcode.cn/problems/build-binary-expression-tree-from-infix-expression/
# 运算符优先级与双栈
# https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/build-binary-expression-tree-from-infix-expression.cpp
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

# 解法 1 · 运算符优先级与双栈
# 数字压入操作数栈。同级的左结合运算先归约，右括号使归约持续到左括号；每次弹出右子树后再弹左子树。
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/build-binary-expression-tree-from-infix-expression.cpp
# Time:  O(n)
# Space: O(n)

# Definition for a binary tree node.
class NodeV1(object):
    def __init__(self, val=" ", left=None, right=None):
        self.val = val
        self.left = left
        self.right = right


class SolutionV1(object):
    def expTree(self, s):
        """
        :type s: str
        :rtype: NodeV1
        """
        def compute(operands, operators):
            right, left = operands.pop(), operands.pop()
            operands.append(NodeV1(val=operators.pop(), left=left, right=right))

        precedence = {'+':0, '-':0, '*':1, '/':1}
        operands, operators, operand = [], [], 0
        for i in range(len(s)):
            if s[i].isdigit():
                operand = operand*10 + int(s[i])
                if i == len(s)-1 or not s[i+1].isdigit():
                    # 样例 1 中的一步  operands=[] → operands=[节点("2")]。
                    operands.append(NodeV1(val=str(operand)))
                    operand = 0
            elif s[i] == '(':
                operators.append(s[i])
            elif s[i] == ')':
                while operators[-1] != '(':
                    compute(operands, operators)
                operators.pop()
            elif s[i] in precedence:
                while operators and operators[-1] in precedence and \
                      precedence[operators[-1]] >= precedence[s[i]]:
                    compute(operands, operators)
                operators.append(s[i])
        while operators:
            compute(operands, operators)
        return operands[-1]

Solution = SolutionV1

# LeetCode 1628 · 设计带解析函数的表达式树 / Design an Expression Tree With Evaluate Function · Medium
# 配套笔记  ../LT_1628_数据结构设计_设计带解析函数的表达式树.md
# 手算样例 1（参数列表 → 参考结果）  [["3","4","+","2","*","7","/"]] → 2
# 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
# 14_数据结构设计 / 02_容器与交互设计 · 全局 #1549
# https://leetcode.cn/problems/design-an-expression-tree-with-evaluate-function/
# 题解实现
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1628.Design%20an%20Expression%20Tree%20With%20Evaluate%20Function/README.md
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

# 解法 1 · 按后缀表达式构造语法树
# 输入是后缀表达式，运算符总在两个操作数之后出现，适合用栈还原二叉树。 扫描记号：数字直接入栈；遇到运算符则弹出右、左孩子挂到新结点再入栈。栈底即整棵树的根。 求值时叶子返回整数值，内部结点对左右子树结果做对应四则运算（除法整除）。
# t 个逆波兰记号，建树 O(t) 时间、O(t) 存储。每次 evaluate 访问每个节点 O(t)，递归栈 O(树高)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1600-1699/1628.Design%20an%20Expression%20Tree%20With%20Evaluate%20Function/README.md
import abc
from abc import ABC, abstractmethod

"""
This is the interface for the expression tree NodeV1.
You should not remove it, and you can define some classes to implement it.
"""


class NodeV1(ABC):
    @abstractmethod
    # define your fields here
    def evaluate(self) -> int:
        pass


class MyNodeV1(NodeV1):
    def __init__(self, val):
        # 样例 1 中的一步  val="3" → self.val="3"。
        self.val = val
        self.left = None
        self.right = None

    def evaluate(self) -> int:
        x = self.val
        if x.isdigit():
            return int(x)

        left, right = self.left.evaluate(), self.right.evaluate()
        if x == '+':
            return left + right
        if x == '-':
            return left - right
        if x == '*':
            return left * right
        if x == '/':
            return left // right


"""
This is the TreeBuilderV1 class.
You can treat it as the driver code that takes the postinfix input
and returns the expression tree represnting it as a NodeV1.
"""


class TreeBuilderV1(object):
    def buildTree(self, postfix: list[str]) -> 'NodeV1':
        stk = []
        for s in postfix:
            node = MyNodeV1(s)
            if not s.isdigit():
                node.right = stk.pop()
                node.left = stk.pop()
            stk.append(node)
        return stk[-1]


"""
Your TreeBuilderV1 object will be instantiated and called as such:
obj = TreeBuilderV1();
expTree = obj.buildTree(postfix);
ans = expTree.evaluate();
"""

Solution = TreeBuilderV1

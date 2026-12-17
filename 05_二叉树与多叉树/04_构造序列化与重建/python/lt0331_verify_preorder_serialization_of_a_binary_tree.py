# LeetCode 331 · 验证二叉树的前序序列化 / Verify Preorder Serialization of a Binary Tree · Medium
# 配套笔记  ../LT_0331_二叉树与多叉树_验证二叉树的前序序列化.md
# 手算样例 1（参数列表 → 参考结果）  ["9,3,4,#,#,1,#,#,2,#,6,#,#"] → true
# 自测  用只有右孩子的树试推。缺失的左孩子和已经读完输入是两种不同情况。
# 05_二叉树与多叉树 / 04_构造序列化与重建 · 全局 #1641
# https://leetcode.cn/problems/verify-preorder-serialization-of-a-binary-tree/
# 栈、逐项迭代
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0331.Verify%20Preorder%20Serialization%20of%20a%20Binary%20Tree/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/331.%20Verify%20Preorder%20Serialization%20of%20a%20Binary%20Tree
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

# 解法 1 · 栈
# 判断逗号分隔的先序序列是否对应一棵二叉树。结点有两个孩子，空孩子为 `#`。计数槽位可做，也可用栈归约。 遇到 `值 # #` 说明一棵叶子子树已完成，将其收成一个 `#`。反复归约后若只剩一个 `#`，则整棵树合法。非空结点后必须能配上两棵子树，否则栈无法收干净。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串 preorder 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0331.Verify%20Preorder%20Serialization%20of%20a%20Binary%20Tree/README.md
class SolutionV1:
    def isValidSerialization(self, preorder: str) -> bool:
        stk = []
        for c in preorder.split(","):
            # 样例 1 中的一步  c="9", stk=[] → stk=["9"]。
            stk.append(c)
            while len(stk) > 2 and stk[-1] == stk[-2] == "#" and stk[-3] != "#":
                stk = stk[:-3]
                stk.append("#")
        return len(stk) == 1 and stk[0] == "#"

# 解法 2 · 逐项维护状态
# 时间 O(n)，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/331.%20Verify%20Preorder%20Serialization%20of%20a%20Binary%20Tree
class SolutionV2:
  def isValidSerialization(self, preorder: str) -> bool:
    degree = 1  # out-degree (children) - in-degree (parent)

    for node in preorder.split(','):
      degree -= 1
      # 边界自测  令 degree 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
      if degree < 0:
        return False
      if node != '#':
        degree += 2

    return degree == 0

Solution = SolutionV1



# 解法 3 · 递归调用实现
# 时间 O(n)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/verify-preorder-serialization-of-a-binary-tree.cpp
# Time:  O(n)
# Space: O(1)

class SolutionV3(object):
    def isValidSerialization(self, preorder):
        """
        :type preorder: str
        :rtype: bool
        """
        def split_iter(s, tok):
            start = 0
            for i in range(len(s)):
                if s[i] == tok:
                    yield s[start:i]
                    start = i + 1
            yield s[start:]

        if not preorder:
            return False

        depth, cnt = 0, preorder.count(',') + 1
        for tok in split_iter(preorder, ','):
            cnt -= 1
            if tok == "#":
                depth -= 1
                # 边界自测  令 depth 恰好等于 0，不会进入这一分支。若改变比较符号，最小反例是什么？
                if depth < 0:
                    break
            else:
                depth += 1
        return cnt == 0 and depth < 0


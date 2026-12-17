# LeetCode 301 · 删除无效的括号 / Remove Invalid Parentheses · Hard
# 配套笔记  ../LT_0301_回溯_删除无效的括号.md
# 要求最少删除且返回所有结果，需去重与剪枝。
# 手算样例 1（参数列表 → 参考结果）  ["()())()"] → ["(())()","()()()"]
# 自测  沿一个必然失败的分支走到返回处。下一个兄弟分支不应继承上一个分支的临时选择。
# 10_回溯 / 02_约束搜索与剪枝 · 全局 #368
# https://leetcode.cn/problems/remove-invalid-parentheses/
# DFS + 剪枝、BFS
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0301.Remove%20Invalid%20Parentheses/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/problems/301.md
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

# 解法 1 · DFS + 剪枝
# 以 dfs(i, l, r, lcnt, rcnt, t) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 合法串须删除最少括号且枚举全部最优结果。若对每个括号独立选择删或不删，长度为 $n$ 时分支过多，且多数路径删除次数并不最小。 先扫描得到必须删除的左、右括号下界 $l$、 $r$。搜索时维护剩余删除额度与当前左右括号计数：剩余字符不足以删完、或右括号已多于左括号，则剪枝。每个位置优先尝试删除（额度允许时），再选择保留，并用集合去重。因此只展开删除次数恰好为最小的路径。 我们首先处理得到字符串 $s$ 待删除的左、右括号的最小数量，分别记为 $l$ 和 $r$。 然后我们设计一个递归函数 `dfs(i, l, r, lcnt, rcnt, t)`，其中： - `i` 表示当前处理到字符串 $s$ 的第 $i$ 个字符； - `l` 和 `r` 分别表示剩余待删除的左、右括号的数量； - `t` 表示当前得到的字符串； - `lcnt` 和 `rcnt` 分别表示当前得到的字符串中左、右括号的数量。 递归函数的逻辑如下：
# 时间复杂度 O(n 2^n)，空间复杂度 O(n)。长度为 n 的字符串有 2^n 种可能的删除方式，每种删除方式需要 O(n) 的时间复制字符串。因此总时间复杂度为 O(n 2^n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0301.Remove%20Invalid%20Parentheses/README.md
class SolutionV1:
    def removeInvalidParentheses(self, s: str) -> list[str]:
        def dfs(i, l, r, lcnt, rcnt, t):
            if i == n:
                if l == 0 and r == 0:
                    ans.add(t)
                return
            if n - i < l + r or lcnt < rcnt:
                return
            if s[i] == '(' and l:
                dfs(i + 1, l - 1, r, lcnt, rcnt, t)
            elif s[i] == ')' and r:
                dfs(i + 1, l, r - 1, lcnt, rcnt, t)
            dfs(i + 1, l, r, lcnt + (s[i] == '('), rcnt + (s[i] == ')'), t + s[i])

        l = r = 0
        for c in s:
            if c == '(':
                # 样例 1 中的一步  l=0 → l=1。
                l += 1
            elif c == ')':
                if l:
                    l -= 1
                else:
                    r += 1
        ans = set()
        n = len(s)
        dfs(0, l, r, 0, 0, '')
        return list(ans)

# 解法 2 · BFS
# 对于字符串 $x$，设删除 $x$ 的一个括号后的字符串为 $y$，连一条从 $x$ 到 $y$ 的有向边，我们可以得到一张有向图。 问题等价于： - 在有向图中找到距离起点 $s$ 最近的所有有效括号字符串。 这可以用 BFS 解决。下面代码用双集合实现 BFS，原理请看【基础算法精讲 13】。 本题每走一步，字符串的长度就减少一（越来越短），所以有向图无环，无需 $vis$ 标记。
# 时间复杂度：O(nm2^m)，其中 n 是 s 的长度，m≤ 20 是 s 中的括号个数。最坏情况下，所有括号都要删除。BFS 过程会枚举 m 个括号的所有子集，这有 2^m 个，所以有向图有 O(2^m) 个节点。每个节点枚举了 O(m) 个括号，生成了 O(m) 个长为 O(n) 的新字符串，所以处理每个节点需要 O(nm) 的时间。所以总的时间复杂度为 O(nm2^m)。 空间复杂度：O(\dfrac{n2^m}{√ m})。当 BFS 执行到删除 m/2 个括号的那一层时，cur 的大小最大，需要 O(n\binom m {m/2}) = O(\dfrac{n2^m}{√ m}) 的空间。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/problems/301.md
class SolutionV2:
    def removeInvalidParentheses(self, s: str) -> list[str]:
        def is_valid(s: str) -> bool:
            left = 0  # 未配对的左括号的个数
            for ch in s:
                if ch == '(':
                    left += 1
                elif ch == ')':
                    if left == 0:  # 右括号太多了
                        return False
                    left -= 1  # 左右括号配对
            return left == 0  # 所有左括号都要有对应的右括号

        cur = {s}  # 起点
        while True:
            ans = [t for t in cur if is_valid(t)]
            if ans:  # cur 中存在有效括号字符串
                return ans

            nxt = set()
            for t in cur:
                # 枚举删除 t[i]
                for i, ch in enumerate(t):
                    if ch == '(' or ch == ')':
                        nxt.add(t[:i] + t[i + 1:])
            cur = nxt

Solution = SolutionV1



# 解法 3 · 深度优先搜索
# 以 dfs(s, 0, l, r) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 时间 O(2^n)，空间 O(n + ／ans／)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/301.%20Remove%20Invalid%20Parentheses
class SolutionV3:
  def removeInvalidParentheses(self, s: str) -> list[str]:
    # Similar to 921. Minimum Add to Make Parentheses Valid
    def getLeftAndRightCounts(s: str) -> tuple[int, int]:
      """Returns how many '(' and ')' need to be deleted."""
      l = 0
      r = 0

      for c in s:
        if c == '(':
          l += 1
        elif c == ')':
          if l == 0:
            r += 1
          else:
            l -= 1

      return l, r

    def isValid(s: str):
      opened = 0  # the number of '(' - # of ')'
      for c in s:
        if c == '(':
          opened += 1
        elif c == ')':
          opened -= 1
        if opened < 0:
          return False
      return True  # opened == 0

    ans = []

    def dfs(s: str, start: int, l: int, r: int) -> None:
      if l == 0 and r == 0 and isValid(s):
        ans.append(s)
        return

      for i in range(start, len(s)):
        if i > start and s[i] == s[i - 1]:
          continue
        if r > 0 and s[i] == ')':  # Delete s[i]
          dfs(s[:i] + s[i + 1:], i, l, r - 1)
        elif l > 0 and s[i] == '(':  # Delete s[i]
          dfs(s[:i] + s[i + 1:], i, l - 1, r)

    l, r = getLeftAndRightCounts(s)
    dfs(s, 0, l, r)
    return ans

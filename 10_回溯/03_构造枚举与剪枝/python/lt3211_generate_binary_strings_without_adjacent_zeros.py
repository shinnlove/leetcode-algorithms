# LeetCode 3211 · 生成不含相邻零的二进制字符串 / Generate Binary Strings Without Adjacent Zeros · Medium
# 配套笔记  ../LT_3211_回溯_生成不含相邻零的二进制字符串.md
# 手算样例 1（参数列表 → 参考结果）  [3] → ["010","011","101","110","111"]
# 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
# 10_回溯 / 03_构造枚举与剪枝 · 全局 #1421
# https://leetcode.cn/problems/generate-binary-strings-without-adjacent-zeros/
# DFS、位运算
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3211.Generate%20Binary%20Strings%20Without%20Adjacent%20Zeros/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/405/b/README.md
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

# 解法 1 · DFS
# 以 dfs(i + 1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# $n≤ 18$，长度为 $n$ 的二进制串共 $2^n$ 个，先生成再过滤相邻 $00$ 可以接受，但大量非法前缀不必展开。 按位 DFS：在位置 $i$ 尝试填 $0$ 或 $1$，仅当填 $0$ 时要求 $i=0$ 或前一位为 $1$。走到长度 $n$ 即收入答案。剪枝后搜索树恰好对应全体合法串。
# 时间复杂度 O(n 2^n)，空间复杂度 O(n)。其中 n 为字符串长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3200-3299/3211.Generate%20Binary%20Strings%20Without%20Adjacent%20Zeros/README.md
class SolutionV1:
    def validStrings(self, n: int) -> list[str]:
        def dfs(i: int):
            if i >= n:
                ans.append("".join(t))
                return
            for j in range(2):
                if (j == 0 and (i == 0 or t[i - 1] == "1")) or j == 1:
                    # 样例 1 中的一步  j=0, t=[] → t=["0"]。
                    t.append(str(j))
                    dfs(i + 1)
                    t.pop()

        ans = []
        t = []
        dfs(0)
        return ans

# 解法 2 · 位运算
# 时间复杂度：O(2^n)。由方法一可知，生成所有字符串的时间复杂度，比枚举 i 的时间复杂度更低。所以瓶颈在枚举上，时间复杂度为 O(2^n)， 空间复杂度：O(1)。返回值不计入。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/405/b/README.md
class SolutionV2:
    def validStrings(self, n: int) -> List[str]:
        mask = (1 << n) - 1
        return [f"{x ^ mask:0{n}b}" for x in range(1 << n) if (x >> 1) & x == 0]

Solution = SolutionV1



# 解法 3 · 回溯
# 时间 O(n * 2^n)，空间 O(n)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/generate-binary-strings-without-adjacent-zeros.cpp
# Time:  O(n * 2^n)
# Space: O(n)

# backtracking
class SolutionV3(object):
    def validStrings(self, n):
        """
        :type n: int
        :rtype: List[str]
        """
        def backtracking(i):
            if i == n:
                result.append("".join(curr))
                return
            if not curr or curr[-1] == '1':
                curr.append('0')
                backtracking(i+1)
                # 撤回刚才的选择，使兄弟分支从相同的前缀继续搜索。
                curr.pop()
            curr.append('1')
            backtracking(i+1)
            curr.pop()

        result, curr = [], []
        backtracking(0)
        return result



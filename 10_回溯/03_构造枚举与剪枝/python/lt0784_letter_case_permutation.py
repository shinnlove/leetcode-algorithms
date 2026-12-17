# LeetCode 784 · 字母大小写全排列 / Letter Case Permutation · Medium
# 配套笔记  ../LT_0784_回溯_字母大小写全排列.md
# 只对字母分出大小写分支。
# 手算样例 1（参数列表 → 参考结果）  ["a1b2"] → ["a1b2","a1B2","A1b2","A1B2"]
# 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
# 10_回溯 / 03_构造枚举与剪枝 · 全局 #488
# https://leetcode.cn/problems/letter-case-permutation/
# DFS、二进制枚举
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0784.Letter%20Case%20Permutation/README.md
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
# 每个字母可改大小写，数字不动，输出全部串。长度短，回溯即可。 走到字母时先保持原样继续，再异或 $32$ 翻转大小写走第二支；数字只有一支。到达末尾收集。 由于 $s$ 中的每个字母都可以转换为大写或小写，因此可以使用 DFS 深度优先搜索的方法，枚举所有可能的情况。 具体地，从左到右遍历字符串 $s$，对于遍历到的每个字母，可以选择将其转变为大写或小写，然后继续遍历后面的字母。当遍历到字符串的末尾时，得到一个转换方案，将该方案加入答案即可。 转变大小写的方法可以使用位运算实现。对于一个字母，小写形式与大写形式的 ASCII 码之差为 $32$，因此，我们可以通过将该字母的 ASCII 码与 $32$ 进行异或运算来实现大小写转换。 Java 空间补充：当前 Java 实现调用 toCharArray 会分配字符副本；峰值辅助空间还要计入同时存活的字符数组，不能只算哈希/计数容器。
# 时间复杂度 O(n 2^n)。其中 n 是字符串 s 的长度。对于每个字母，我们可以选择将其转换为大写或小写，因此一共有 2^n 种转换方案。对于每种转换方案，我们需要 O(n) 的时间生成一个新的字符串。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0784.Letter%20Case%20Permutation/README.md
class SolutionV1:
    def letterCasePermutation(self, s: str) -> list[str]:
        def dfs(i: int) -> None:
            if i >= len(t):
                ans.append("".join(t))
                return
            dfs(i + 1)
            if t[i].isalpha():
                t[i] = chr(ord(t[i]) ^ 32)
                dfs(i + 1)

        # 样例 1 中的一步  s="a1b2" → t=["a","1","b","2"]。
        t = list(s)
        ans = []
        dfs(0)
        return ans

# 解法 2 · 二进制枚举
# 回溯按位置展开。字母个数为 $n$ 时方案恰为 $2^n$，可用一个整数的比特表示第 $j$ 个字母用小写还是大写。 枚举 $0..2^n-1$，按位决定每个字母的大小写，数字原样抄写。 对于一个字母，我们可以将其转换为大写或小写，因此对于每个字母，我们可以使用一个二进制位表示其转换的方案，其中 $1$ 表示小写，而 $0$ 表示大写。 我们先统计字符串 $s$ 中字母的个数，记为 $n$，那么一共有 $2^n$ 种转换方案，我们可以使用二进制数的每一位表示每个字母的转换方案，从 $0$ 到 $2^n-1$ 进行枚举。 具体地，我们可以使用一个变量 $i$ 表示当前枚举到的二进制数，其中 $i$ 的第 $j$ 位表示第 $j$ 个字母的转换方案。即 $i$ 的第 $j$ 位为 $1$ 表示第 $j$ 个字母转换为小写，而 $i$ 的第 $j$ 位为 $0$ 表示第 $j$ 个字母转换为大写。
# 时间复杂度 O(n 2^n)。其中 n 是字符串 s 的长度。对于每个字母，我们可以选择将其转换为大写或小写，因此一共有 2^n 种转换方案。对于每种转换方案，我们需要 O(n) 的时间生成一个新的字符串。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0700-0799/0784.Letter%20Case%20Permutation/README.md
class SolutionV2:
    def letterCasePermutation(self, s: str) -> list[str]:
        ans = []
        n = sum(c.isalpha() for c in s)
        for i in range(1 << n):
            j, t = 0, []
            for c in s:
                if c.isalpha():
                    c = c.lower() if (i >> j) & 1 else c.upper()
                    j += 1
                t.append(c)
            ans.append(''.join(t))
        return ans

Solution = SolutionV1



# 解法 3 · 逐项维护状态
# 时间 O(n * 2^n)，空间 O(1)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/letter-case-permutation.cpp
# Time:  O(n * 2^n)
# Space: O(n * 2^n)

class SolutionV3(object):
    def letterCasePermutation(self, S):
        """
        :type S: str
        :rtype: List[str]
        """
        result = [[]]
        for c in S:
            if c.isalpha():
                for i in range(len(result)):
                    result.append(result[i][:])
                    result[i].append(c.lower())
                    result[-1].append(c.upper())
            else:
                for s in result:
                    s.append(c)
        return map("".join, result)


# LeetCode 1415 · 长度为 n 的开心字符串中字典序第 k 小的字符串 / The k-th Lexicographical String of All Happy Strings of Length n · Medium
# 配套笔记  ../LT_1415_回溯_长度为_n_的开心字符串中字典序第_k_小的字符串.md
# 手算样例 1（参数列表 → 参考结果）  [1,3] → "c"
# 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
# 10_回溯 / 03_构造枚举与剪枝 · 全局 #731
# https://leetcode.cn/problems/the-k-th-lexicographical-string-of-all-happy-strings-of-length-n/
# DFS、数学、BFS
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1415.The%20k-th%20Lexicographical%20String%20of%20All%20Happy%20Strings%20of%20Length%20n/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1415.%20The%20k-th%20Lexicographical%20String%20of%20All%20Happy%20Strings%20of%20Length%20n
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
# $n≤ 10$，每位至多 $2$ 种合法后继（首位 $3$ 种），开心串总数不超过 $3· 2^{9}=1536$，按字典序 DFS 生成后取第 $k$ 个即可。 当前串长为 $n$ 时收入答案；已凑满 $k$ 个则剪枝。相邻字符必须不同，字符集仅为 $a,b,c$。 我们用一个字符串 $s$ 来记录当前的字符串，初始时为空字符串。然后，我们设计一个函数 $dfs$，用来生成所有长度为 $n$ 的开心字符串。 函数 $dfs$ 的具体实现如下： 1. 如果当前字符串的长度等于 $n$，则将当前字符串加入答案数组 $ans$ 中，然后返回； 2. 如果答案数组的长度大于等于 $k$，则直接返回； 3. 否则，我们遍历字符集 $\{a, b, c\}$，对于每个字符 $c$，如果当前字符串为空，或者当前字符串的最后一个字符不等于 $c$，则将字符 $c$ 加入当前字符串，然后递归调用 $dfs$，递归结束后，将当前字符串的最后一个字符删除。
# 时间复杂度 O(n 2^n)，空间复杂度 O(n)。其中 n 为字符串长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1415.The%20k-th%20Lexicographical%20String%20of%20All%20Happy%20Strings%20of%20Length%20n/README.md
class SolutionV1:
    def getHappyString(self, n: int, k: int) -> str:
        def dfs():
            if len(s) == n:
                ans.append("".join(s))
                return
            if len(ans) >= k:
                return
            for c in "abc":
                if not s or s[-1] != c:
                    # 样例 1 中的一步  c="a", s=[] → s=["a"]。
                    s.append(c)
                    dfs()
                    s.pop()

        ans = []
        s = []
        dfs()
        return "" if len(ans) < k else ans[k - 1]

# 解法 2 · 数学
# 方法一生成了至多全部开心串。固定前缀后，剩余 $n-i-1$ 位各有 $2$ 种选择，分支大小为 $2^{n-i-1}$，可直接按 $k$ 跳过整段，不必枚举。 先判断 $k$ 是否超过总数 $3· 2^{n-1}$。随后从左到右枚举与上一位不同的字母，用剩余计数决定写入还是把 $k$ 减去该分支。 我们可以直接计算出第 $k$ 个开心字符串是什么，而不需要生成所有的开心字符串。 从长度为 $n$ 的开心字符串的第一个字符串开始，我们可以计算出每个字符的位置应该是什么。 对于长度为 $n$ 的开心字符串，第一个字符有 $3$ 种选择，第二个字符有 $2$ 种选择（不能和第一个字符相同），第三个字符也有 $2$ 种选择（不能和第二个字符相同），以此类推，直到第 $n$ 个字符也有 $2$ 种选择（不能和第 $n-1$ 个字符相同）。因此，长度为 $n$ 的开心字符串的总数为 $3 × 2^{n-1}$。
# 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为字符串长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1400-1499/1415.The%20k-th%20Lexicographical%20String%20of%20All%20Happy%20Strings%20of%20Length%20n/README.md
class SolutionV2:
    def getHappyString(self, n: int, k: int) -> str:
        if k > 3 * (1 << (n - 1)):
            return ""
        cs = "abc"
        ans = []
        for i in range(n):
            remain = 1 << (n - i - 1)
            for c in cs:
                if ans and ans[-1] == c:
                    continue
                # 边界自测  令 k 恰好等于 remain，仍会进入这一分支。若改变比较符号，最小反例是什么？
                if k <= remain:
                    ans.append(c)
                    break
                k -= remain
        return "".join(ans)

# 解法 3 · BFS
# 时间 O(3^n)，空间 O(3^n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1415.%20The%20k-th%20Lexicographical%20String%20of%20All%20Happy%20Strings%20of%20Length%20n
class SolutionV3:
  def getHappyString(self, n: int, k: int) -> str:
    nextLetters = {'a': 'bc', 'b': 'ac', 'c': 'ab'}
    q = collections.deque(['a', 'b', 'c'])

    while len(q[0]) != n:
      u = q.popleft()
      for nextLetter in nextLetters[u[-1]]:
        q.append(u + nextLetter)

    return '' if len(q) < k else q[k - 1]

Solution = SolutionV1

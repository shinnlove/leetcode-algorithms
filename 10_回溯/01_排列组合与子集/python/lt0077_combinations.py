# LeetCode 77 · 组合 / Combinations · Medium
# 配套笔记  ../LT_0077_回溯_组合.md
# 组合只向更大的下标递归。
# 手算样例 1（参数列表 → 参考结果）  [4,2] → [[1,2],[1,3],[1,4],[2,3],[2,4],[3,4]]
# 自测  区分按下标选择与按值去重。画出前两层，确认同一路径是否允许再次选择当前元素。
# 10_回溯 / 01_排列组合与子集 · 全局 #164
# https://leetcode.cn/problems/combinations/
# 回溯（两种方式）、题解实现、Iteration
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0077.Combinations/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/combinations.md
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

# 解法 1 · 回溯（两种方式）
# 若先枚举 $\{1,\ldots,n\}$ 的全部 $2^n$ 个子集，再留下长度为 $k$ 的，则大量长度不符的子集被白白生成。 $n ≤ 20$，时间上可以接受，但搜索可以更早剪枝。 组合与顺序无关，每个数字只决定选或不选，路径长度达到 $k$ 即可停止。因此设计 $dfs(i)$ 处理数字 $i$：先将其放入路径再递归 $i+1$，回溯后走「不选」分支。另一种写法是在剩余数字中枚举下一个 $j$，两种搜索树形状不同，答案相同；下面代码采用前一种。 我们设计一个函数 $dfs(i)$，表示从数字 $i$ 开始搜索，当前搜索路径为 $t$，答案为 $ans$。 函数 $dfs(i)$ 的执行逻辑如下： - 如果当前搜索路径 $t$ 的长度等于 $k$，则将当前搜索路径加入答案，然后返回。 - 如果 $i \gt n$，则说明搜索已经结束，返回。
# 时间复杂度 O(k × C_n^k)，空间复杂度 O(k)。其中 C_n^k 表示组合数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0077.Combinations/README.md
class SolutionV1:
    def combine(self, n: int, k: int) -> list[list[int]]:
        def dfs(i: int):
            if len(t) == k:
                # 1. 保存当前路径的快照。若只把共享对象放入结果，后面撤销选择会连已保存的答案也改掉。
                ans.append(t[:])
                return
            if i > n:
                return
            # 2. 样例 1 中的一步  i=1, t=[] → t=[1]。
            t.append(i)
            dfs(i + 1)
            # 3. 撤回刚才的选择，使兄弟分支从相同的前缀继续搜索。
            t.pop()
            dfs(i + 1)

        ans = []
        t = []
        dfs(1)
        return ans

# 解法 2 · DFS
# 以 dfs(j + 1) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 方法一按「选或不选」走到深度 $n$，不选的那一支仍会把后面的数字走完。 方法二改为枚举下一个被选中的 $j \in [i, n]$，递归深度等于已经选出的个数，搜索树更贴近长度为 $k$ 的组合。答案不变，只是把剩余候选用循环展开。
# 含输出的时间上界 O(2ⁿ + k·C(n,k))，递归栈和路径 O(n)，结果 O(k·C(n,k))。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0077.Combinations/README.md
class SolutionV2:
    def combine(self, n: int, k: int) -> list[list[int]]:
        def dfs(i: int):
            if len(t) == k:
                # 保存当前路径的快照。若只把共享对象放入结果，后面撤销选择会连已保存的答案也改掉。
                ans.append(t[:])
                return
            if i > n:
                return
            for j in range(i, n + 1):
                t.append(j)
                dfs(j + 1)
                t.pop()

        ans = []
        t = []
        dfs(1)
        return ans

# 解法 3 · 逐项维护状态
# We can simulate backtracking iteratively using an array of size `k` to track our current combination. An index pointer moves forward when we find valid numbers and backward when we need to backtrack. This eliminates recursion overhead.
# 时间: O(k * \frac {n!}{(n - k)! * k!}) 空间: O(k * \frac {n!}{(n - k)! * k!}) for the output array.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/combinations.md
class SolutionV3:
    def combine(self, n: int, k: int) -> List[List[int]]:
        res = []
        i = 0
        comb = [0] * k

        # 边界自测  令 i 恰好等于 0，仍会进入循环体。若改变比较符号，最小反例是什么？
        while i >= 0:
            comb[i] += 1
            if comb[i] > n:
                i -= 1
                continue

            if i == k - 1:
                res.append(comb.copy())
            else:
                i += 1
                comb[i] = comb[i - 1]

        return res

Solution = SolutionV1

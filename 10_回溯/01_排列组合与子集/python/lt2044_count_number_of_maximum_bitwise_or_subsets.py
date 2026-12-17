# LeetCode 2044 · 统计按位或能得到最大值的子集数目 / Count Number of Maximum Bitwise-OR Subsets · Medium
# 配套笔记  ../LT_2044_回溯_统计按位或能得到最大值的子集数目.md
# 手算样例 1（参数列表 → 参考结果）  [[3,1]] → 2
# 自测  区分按下标选择与按值去重。画出前两层，确认同一路径是否允许再次选择当前元素。
# 10_回溯 / 01_排列组合与子集 · 全局 #1526
# https://leetcode.cn/problems/count-number-of-maximum-bitwise-or-subsets/
# DFS、二进制枚举
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2044.Count%20Number%20of%20Maximum%20Bitwise-OR%20Subsets/README.md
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
# 以 dfs(i, t) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# $n ≤ 16$，子集至多 $2^{16}$。全体或即为最大或值 $mx$，只需统计或等于 $mx$ 的非空子集（空集或为 $0$，一般不是最大）。 DFS 对每个下标选或不选，到达末尾时比较当前或值。递归深度 $n$，无需额外存储全部掩码。
# 时间复杂度 O(2^n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2044.Count%20Number%20of%20Maximum%20Bitwise-OR%20Subsets/README.md
class SolutionV1:
    def countMaxOrSubsets(self, nums: list[int]) -> int:
        def dfs(i, t):
            nonlocal ans, mx
            if i == len(nums):
                if t == mx:
                    # 样例 1 中的一步  ans=0 → ans=1。
                    ans += 1
                return
            dfs(i + 1, t)
            dfs(i + 1, t | nums[i])

        ans = 0
        mx = reduce(lambda x, y: x | y, nums)
        dfs(0, 0)
        return ans

# 解法 2 · 二进制枚举
# 方法一依赖递归。二进制枚举每个掩码，按位累或，同时维护当前最大与计数，可在一层循环内完成，且不必预先知道 $mx$。 代价是多一个 $n$ 的内层扫描，空间降为常数。
# 时间复杂度 O(2^n n)，空间复杂度 O(1)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2044.Count%20Number%20of%20Maximum%20Bitwise-OR%20Subsets/README.md
class SolutionV2:
    def countMaxOrSubsets(self, nums: list[int]) -> int:
        n = len(nums)
        ans = 0
        mx = 0
        for mask in range(1 << n):
            t = 0
            for i, v in enumerate(nums):
                if (mask >> i) & 1:
                    t |= v
            # 边界自测  令 mx 恰好等于 t，不会进入这一分支。若改变比较符号，最小反例是什么？
            if mx < t:
                mx = t
                ans = 1
            elif mx == t:
                ans += 1
        return ans

Solution = SolutionV1



# 解法 3 · 优化前
# 以 dfs(i + 1, subset_or) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 递归到 $nums[i]$ 时，如果发现 $subsetOr$ 已经等于 $totalOr$，那么 $subsetOr$ 不可能再变大。所以下标在 $[i,n-1]$ 中的每个数无论是选还是不选，对应的子集 OR 值都等于 $totalOr$。这一共有 $2^{n-i}$ 种方案，直接加入答案，不继续递归。
# 时间复杂度：O(2^n)，其中 n 是 nums 的长度。搜索树是一棵高为 O(n) 的满二叉树，有 O(2^n) 个节点，遍历这棵搜索树需要 O(2^n) 的时间。 空间复杂度：O(n)。递归需要 O(n) 的栈空间。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/263/c/2044.md
class SolutionV3:
    def countMaxOrSubsets(self, nums: List[int]) -> int:
        total_or = functools.reduce(or_, nums)
        n = len(nums)
        ans = 0

        def dfs(i: int, subset_or: int) -> None:
            if subset_or == total_or:
                nonlocal ans
                ans += 1 << (n - i)
                return
            if i == n:
                return
            dfs(i + 1, subset_or) # 不选 nums[i]
            dfs(i + 1, subset_or | nums[i])  # 选 nums[i]

        dfs(0, 0)
        return ans

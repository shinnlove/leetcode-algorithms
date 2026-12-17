# LeetCode 1569 · 将子数组重新排列得到同一个二叉搜索树的方案数 / Number of Ways to Reorder Array to Get Same BST · Hard
# 配套笔记  ../LT_1569_二叉树与多叉树_将子数组重新排列得到同一个二叉搜索树的方案数.md
# 手算样例 1（参数列表 → 参考结果）  [[2,1,3]] → 1
# 自测  仅比较父子值可能漏掉祖先的限制。检查左、右子树中更深的节点是否也满足对应的范围。
# 05_二叉树与多叉树 / 05_二叉搜索树 · 全局 #1983
# https://leetcode.cn/problems/number-of-ways-to-reorder-array-to-get-same-bst/
# 组合计数 + 递归、状态遍历
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1569.Number%20of%20Ways%20to%20Reorder%20Array%20to%20Get%20Same%20BST/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/204/d/1569.md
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

# 解法 1 · 组合计数 + 递归
# 以 dfs(nums) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 统计能建出与 $nums$ 相同 BST 的重排个数（不含原序列本身）。 $n≤ 1000$，枚举排列不可行。BST 的根必须是序列首位，左右子树元素集合由大小关系唯一确定，内部次序可递归计数。 左右子树的相对顺序可任意交错，方案数为 $C_{m+n}^{m}$ 乘上两侧各自的方案数。预处理组合数后递归求解，最后减一去掉原序列。
# 时间复杂度 O(n^2)，空间复杂度 O(n^2)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1500-1599/1569.Number%20of%20Ways%20to%20Reorder%20Array%20to%20Get%20Same%20BST/README.md
class SolutionV1:
    def numOfWays(self, nums: list[int]) -> int:
        def dfs(nums):
            if len(nums) < 2:
                return 1
            left = [x for x in nums if x < nums[0]]
            right = [x for x in nums if x > nums[0]]
            m, n = len(left), len(right)
            a, b = dfs(left), dfs(right)
            return (((c[m + n][m] * a) % mod) * b) % mod

        n = len(nums)
        mod = 10**9 + 7
        # 样例 1 中的一步  n=3 → c=[[0,0,0],[0,0,0],[0,0,0]]。
        c = [[0] * n for _ in range(n)]
        c[0][0] = 1
        for i in range(1, n):
            c[i][0] = 1
            for j in range(1, i + 1):
                c[i][j] = (c[i - 1][j] + c[i - 1][j - 1]) % mod
        return (dfs(nums) - 1 + mod) % mod

# 解法 2 · 状态递推
# 前置题目：1916. 统计为蚁群构筑房间的不同顺序，我的题解。 本题要计算 $nums$ 的合法排列个数。根据 1916 题的结论，求出每棵子树的大小 $size[i]$，那么答案为 $$ \dfrac{n!}{\prod\limits_{i=0}^{n-1} size[i]} - 1 $$ 减一是因为本题必须重排 $nums$，不能不变。 如何求出每棵子树的大小？ 为方便描述，下文用节点值作为节点的编号。设节点 $x$ 的左儿子是节点 $\ell$。考察满足 $\ell<v<x$ 的节点 $v$： - 由于 $v<x$，所以 $v$ 在 $x$ 的左子树中。 - 由于 $v>\ell$，所以 $v$ 在 $\ell$ 的右子树中。 因此，$\ell$ 的右子树恰好包含了 $(\ell,x)$ 中的每个整数（注意本题 $nums$ 是排列）。 $nums$ 是插入节点的顺序，父节点一定出现在子节点的前面。
# 时间复杂度：O(n+log M)，其中 n 是 nums 的长度，M=10^9+7。 空间复杂度：O(n)。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/204/d/1569.md
class SolutionV2:
    def numOfWays(self, nums: list[int]) -> int:
        MOD = 1_000_000_007
        n = len(nums)

        # 0 和 n+1 作为哨兵节点
        prev = list(range(-1, n + 1))  # 双向链表的前驱 prev[i] = i - 1
        next = list(range(1, n + 3))   # 双向链表的后继 next[i] = i + 1
        size = [0] * (n + 2)  # 子树大小（节点个数）
        prod = 1  # 分母

        # 自底向上，计算每棵子树的大小
        for x in reversed(nums):
            size[x] = 1

            # x 左右两侧最近的未被删除节点，即为 x 的左右儿子
            left = prev[x]
            if size[left] > 0:
                # 加上左子树的大小
                size[x] += size[left]
                # 删除 left：在 left 的前一个节点与 x 之间建立双向链接
                pl = prev[left]
                prev[x] = pl
                next[pl] = x

            right = next[x]
            if size[right] > 0:
                # 加上右子树的大小
                size[x] += size[right]
                # 删除 right：在 right 的下一个节点与 x 之间建立双向链接
                nr = next[right]
                prev[nr] = x
                next[x] = nr

            prod = prod * size[x] % MOD

        # 计算分子 n!
        fac = 1
        for i in range(2, n + 1):
            fac = fac * i % MOD

        return (fac * pow(prod, -1, MOD) - 1) % MOD

Solution = SolutionV1



# 解法 3 · 动态规划、栈
# 时间 O(n^2)，空间 O(n^2)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/number-of-ways-to-reorder-array-to-get-same-bst.cpp
# Time:  O(n^2)
# Space: O(n^2)

MAX_NV3 = 1000
MODV3 = 10**9+7
dpV3 = [[0]*MAX_NV3 for _ in range(MAX_NV3)]
for i in range(len(dpV3)):
    dpV3[i][0] = 1
    for j in range(1, i+1):
        dpV3[i][j] = (dpV3[i-1][j-1] + dpV3[i-1][j])%MODV3


class SolutionV3(object):
    def numOfWays(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        def iter_dfs(nums):
            result = [0]
            stk = [[1, [nums, result]]]
            while stk:
                step, params = stk.pop()
                if step == 1:
                    nums, ret = params
                    if len(nums) <= 2:
                        ret[0] = 1
                        continue
                    left = [v for v in nums if v < nums[0]]
                    right = [v for v in nums if v > nums[0]]
                    ret[0] = dpV3[len(left)+len(right)][len(left)]
                    ret1, ret2 = [0], [0]
                    stk.append([2, [ret1, ret2, ret]])
                    stk.append([1, [right, ret2]])
                    stk.append([1, [left, ret1]])
                elif step == 2:
                    ret1, ret2, ret = params
                    ret[0] = ret[0]*ret1[0] % MODV3
                    ret[0] = ret[0]*ret2[0] % MODV3
            return result[0]

        return (iter_dfs(nums)-1)%MODV3



# LeetCode 90 · 子集 II / Subsets II · Medium
# 配套笔记  ../LT_0090_回溯_子集_II.md
# 子集含重复值，同层去重。
# 手算样例 1（参数列表 → 参考结果）  [[1,2,2]] → [[],[1],[1,2],[1,2,2],[2],[2,2]]
# 自测  区分按下标选择与按值去重。画出前两层，确认同一路径是否允许再次选择当前元素。
# 10_回溯 / 01_排列组合与子集 · 全局 #288
# https://leetcode.cn/problems/subsets-ii/
# 排序 + DFS、排序 + 二进制枚举、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0090.Subsets%20II/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/subsets-ii.md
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

# 解法 1 · 排序 + DFS
# 与「子集」一样做选或不选的 DFS，可以直接收集全部子集。存在重复元素时，同一多重集（例如 $[1, 2]$）会出现多次。 $n ≤ 10$，子集个数本身不多，却不满足「解集不能包含重复子集」。 相同值的不同下标被当成了不同选择。先排序使相同值相邻；在「不选」的那条分支上跳过后续相等元素，每种多重集便只生成一次。 排序后的 DFS 先选 $i$，回溯后再跳过所有等于 $nums[i]$ 的位置继续。选几个相同值由递归深度决定，不会并列出两份相同子集。 我们可以先对数组 $nums$ 进行排序，方便去重。 然后，我们设计一个函数 $dfs(i)$，表示当前从第 $i$ 个元素开始搜索子集。函数 $dfs(i)$ 的执行逻辑如下： 如果 $i ≥ n$，说明已经搜索完所有元素，将当前子集加入答案数组中，递归结束。 如果 $i < n$，将第 $i$ 个元素加入子集，执行 $dfs(i + 1)$，然后将第 $i$ 个元素从子集中移除。
# 时间复杂度 O(n 2^n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0090.Subsets%20II/README.md
class SolutionV1:
    def subsetsWithDup(self, nums: list[int]) -> list[list[int]]:
        def dfs(i: int):
            if i == len(nums):
                # 1. 保存当前路径的快照。若只把共享对象放入结果，后面撤销选择会连已保存的答案也改掉。
                ans.append(t[:])
                return
            # 2. 样例 1 中的一步  nums[0]=1, i=0, t=[] → t=[1]。
            t.append(nums[i])
            dfs(i + 1)
            x = t.pop()
            while i + 1 < len(nums) and nums[i + 1] == x:
                i += 1
            dfs(i + 1)

        # 3. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        nums.sort()
        ans = []
        t = []
        dfs(0)
        return ans

# 解法 2 · 排序 + 二进制枚举
# 方法一已经去重，但递归依赖调用栈，跳过相同值的逻辑也写在回溯里。 $n ≤ 10$，也可以直接枚举 $2^n$ 个掩码。 将「选或不选」改成二进制位： $mask$ 的第 $i$ 位表示是否选 $nums[i]$。若选了 $i$ 却没选 $i-1$、且两值相同，说明跳过了靠前的相同值，属于重复方案，应丢弃。时间同阶，写成一层循环即可。 与方法一类似，我们先对数组 $nums$ 进行排序，方便去重。 接下来，我们在 $[0, 2^n)$ 的范围内枚举一个二进制数 $mask$，其中 $mask$ 的二进制表示是一个 $n$ 位的位串，如果 $mask$ 的第 $i$ 位为 $1$，表示选择 $nums[i]$，为 $0$ 表示不选择 $nums[i]$。
# 时间复杂度 O(n 2^n)，空间复杂度 O(n)。其中 n 是数组 nums 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0090.Subsets%20II/README.md
class SolutionV2:
    def subsetsWithDup(self, nums: list[int]) -> list[list[int]]:
        # 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        nums.sort()
        n = len(nums)
        ans = []
        for mask in range(1 << n):
            ok = True
            t = []
            for i in range(n):
                if mask >> i & 1:
                    if i and (mask >> (i - 1) & 1) == 0 and nums[i] == nums[i - 1]:
                        ok = False
                        break
                    t.append(nums[i])
            if ok:
                ans.append(t)
        return ans

# 解法 3 · 枚举所有候选
# This brute-force method generates every possible subset by making a binary choice at each index: - Include the current number, or - Skip the current number. Since duplicates exist, many generated subsets may look identical. To avoid returning duplicates, we: 1. Sort the array first, so duplicates are next to each other. 2. Store each subset as a tuple inside a set, because: - Sets automatically remove duplicates. - Tuples a…
# 时间: O(n * 2 ^n) 空间: O(2 ^ n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/subsets-ii.md
class SolutionV3:
    def subsetsWithDup(self, nums: List[int]) -> List[List[int]]:
        res = set()

        def backtrack(i, subset):
            if i == len(nums):
                res.add(tuple(subset))
                return

            subset.append(nums[i])
            backtrack(i + 1, subset)
            subset.pop()
            backtrack(i + 1, subset)

        # 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        nums.sort()
        backtrack(0, [])
        return [list(s) for s in res]

Solution = SolutionV1

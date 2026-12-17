# LeetCode 40 · 组合总和 II / Combination Sum II · Medium
# 配套笔记  ../LT_0040_回溯_组合总和_II.md
# 每个位置只能用一次，且需要重复值去重。
# 手算样例 1（参数列表 → 参考结果）  [[10,1,2,7,6,1,5],8] → [[1,1,6],[1,2,5],[1,7],[2,6]]
# 自测  区分按下标选择与按值去重。画出前两层，确认同一路径是否允许再次选择当前元素。
# 10_回溯 / 01_排列组合与子集 · 全局 #264
# https://leetcode.cn/problems/combination-sum-ii/
# 排序 + 剪枝 + 回溯、排序 + 剪枝 + 回溯（写法二）、回溯 (哈希表)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0040.Combination%20Sum%20II/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/combination-target-sum-ii.md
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

# 解法 1 · 排序 + 剪枝 + 回溯
# 与上一题不同，每个数只能使用一次，且 $candidates$ 中含有重复值。若不处理重复，同一组数会按不同下标组合被搜索多次。 $n ≤ 100$、 $target ≤ 30$，更需要剪枝。 因此先排序，使相同数字相邻。同一层中若 $j \gt i$ 且值与前一个相同，说明该值已经作为本层选择搜索过，可以直接跳过。递归改为 $dfs(j+1, \ldots)$，表示该下标用过就不能再用；若剩余 $s$ 小于当前值，则整支停止。 我们可以先对数组进行排序，方便剪枝以及跳过重复的数字。 接下来，我们设计一个函数 $dfs(i, s)$，表示从下标 $i$ 开始搜索，且剩余目标值为 $s$，其中 $i$ 和 $s$ 都是非负整数，当前搜索路径为 $t$，答案为 $ans$。 在函数 $dfs(i, s)$ 中，我们先判断 $s$ 是否为 $0$，如果是，则将当前搜索路径 $t$ 加入答案 $ans$ 中，然后返回。
# 时间复杂度 O(2^n n)，空间复杂度 O(n)。其中 n 为数组 candidates 的长度。由于剪枝，实际的时间复杂度要远小于 O(2^n n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0040.Combination%20Sum%20II/README.md
class SolutionV1:
    def combinationSum2(self, candidates: list[int], target: int) -> list[list[int]]:
        def dfs(i: int, s: int):
            if s == 0:
                # 1. 保存当前路径的快照。若只把共享对象放入结果，后面撤销选择会连已保存的答案也改掉。
                ans.append(t[:])
                return
            if i >= len(candidates) or s < candidates[i]:
                return
            for j in range(i, len(candidates)):
                if j > i and candidates[j] == candidates[j - 1]:
                    continue
                # 2. 样例 1 中的一步  candidates[0]=1, j=0, t=[] → t=[1]。
                t.append(candidates[j])
                dfs(j + 1, s - candidates[j])
                # 3. 撤回刚才的选择，使兄弟分支从相同的前缀继续搜索。
                t.pop()

        # 4. 直接重排 candidates 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        candidates.sort()
        ans = []
        t = []
        dfs(0, target)
        return ans

# 解法 2 · 排序 + 剪枝 + 回溯（写法二）
# 方法一已经在循环中跳过同层重复值，去重与多叉枚举写在同一层。我们也可以改成选或不选：选当前 $x$ 则下标加一；不选则一次跳过整段等于 $x$ 的数，避免同一组合被不同下标复现。复杂度不变，只是把去重写到「不选」那一支。 我们也可以将函数 $dfs(i, s)$ 的实现逻辑改为另一种写法。如果我们选择当前数字，那么我们将当前数字加入搜索路径 $t$ 中，然后递归调用函数 $dfs(i + 1, s - candidates[i])$，然后将当前数字从搜索路径 $t$ 中移除。如果我们不选择当前数字，那么我们可以跳过与当前数字相同的所有数字，然后递归调用函数 $dfs(j, s)$，其中 $j$ 为第一个与当前数字不同的数字的下标。
# 时间复杂度 O(2^n n)，空间复杂度 O(n)。其中 n 为数组 candidates 的长度。由于剪枝，实际的时间复杂度要远小于 O(2^n n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0040.Combination%20Sum%20II/README.md
class SolutionV2:
    def combinationSum2(self, candidates: list[int], target: int) -> list[list[int]]:
        def dfs(i: int, s: int):
            if s == 0:
                # 1. 保存当前路径的快照。若只把共享对象放入结果，后面撤销选择会连已保存的答案也改掉。
                ans.append(t[:])
                return
            if i >= len(candidates) or s < candidates[i]:
                return
            x = candidates[i]
            t.append(x)
            dfs(i + 1, s - x)
            # 2. 撤回刚才的选择，使兄弟分支从相同的前缀继续搜索。
            t.pop()
            while i < len(candidates) and candidates[i] == x:
                i += 1
            dfs(i, s)

        # 3. 直接重排 candidates 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        candidates.sort()
        ans = []
        t = []
        dfs(0, target)
        return ans

# 解法 3 · 回溯 (哈希表)
# Instead of sorting and skipping duplicates, this method uses a frequency map that stores how many times each number appears. Example: If input is `[1,1,2,2,2,3]`, we convert it into: - Unique list: `[1, 2, 3]` - Count map: `{1: 2, 2: 3, 3: 1}` Now each number can be chosen up to its allowed count, and we explore combinations using backtracking. This avoids duplicates because we never pick the same number more times than it …
# 时间: O(n * 2 ^ n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/combination-target-sum-ii.md
class SolutionV3:
    def combinationSum2(self, nums, target):
        self.res = []
        self.count = defaultdict(int)
        cur = []
        A = []

        for num in nums:
            if self.count[num] == 0:
                A.append(num)
            self.count[num] += 1
        self.backtrack(A, target, cur, 0)
        return self.res

    def backtrack(self, nums, target, cur, i):
        if target == 0:
            # 1. 保存当前路径的快照。若只把共享对象放入结果，后面撤销选择会连已保存的答案也改掉。
            self.res.append(cur.copy())
            return
        if target < 0 or i >= len(nums):
            return

        if self.count[nums[i]] > 0:
            cur.append(nums[i])
            self.count[nums[i]] -= 1
            self.backtrack(nums, target - nums[i], cur, i)
            self.count[nums[i]] += 1
            # 2. 撤回刚才的选择，使兄弟分支从相同的前缀继续搜索。
            cur.pop()

        self.backtrack(nums, target, cur, i + 1)

Solution = SolutionV1

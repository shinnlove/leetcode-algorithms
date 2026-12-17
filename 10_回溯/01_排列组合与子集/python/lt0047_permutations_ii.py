# LeetCode 47 · 全排列 II / Permutations II · Medium
# 配套笔记  ../LT_0047_回溯_全排列_II.md
# 输入可重复，排序后跳过同层等值分支。
# 手算样例 1（参数列表 → 参考结果）  [[1,1,2]] → [[1,1,2],[1,2,1],[2,1,1]]
# 自测  区分按下标选择与按值去重。画出前两层，确认同一路径是否允许再次选择当前元素。
# 10_回溯 / 01_排列组合与子集 · 全局 #309
# https://leetcode.cn/problems/permutations-ii/
# 排序 + 回溯、回溯 (哈希集合)、Iteration
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0047.Permutations%20II/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/permutations-ii.md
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

# 解法 1 · 排序 + 回溯
# 若直接套上一题的回溯，再用集合去除重复结果，当 $n ≤ 8$ 且数组含相同数字时，搜索树会被复制多份，事后去重既慢又费空间。 两个相同的数在同一层交换顺序，得到的仍是同一个排列。因此相同值在同一层只应被选择一次。 为此先让相等的数相邻，并在同一层跳过「前一个相同值尚未使用」的情况。每个位置上每种值只展开一次，生成的都是不重复排列。 我们可以先对数组进行排序，这样就可以将重复的数字放在一起，方便我们进行去重。 然后，我们设计一个函数 $dfs(i)$，表示当前需要填写第 $i$ 个位置的数。函数的具体实现如下： - 如果 $i = n$，说明我们已经填写完毕，将当前排列加入答案数组中，然后返回。 - 否则，我们枚举第 $i$ 个位置的数 $nums[j]$，其中 $j$ 的范围是 $[0, n - 1]$。我们需要保证 $nums[j]$ 没有被使用过，并且与前面枚举的数不同，这样才能保证当前排列不重复。
# 时间复杂度 O(nn!)，空间复杂度 O(n)。其中 n 是数组的长度。需要进行 n! 次枚举，每次枚举需要 O(n) 的时间来判断是否重复。另外，我们需要一个标记数组来标记每个位置是否被使用过，因此空间复杂度为 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0047.Permutations%20II/README.md
class SolutionV1:
    def permuteUnique(self, nums: list[int]) -> list[list[int]]:
        def dfs(i: int):
            if i == n:
                # 1. 保存当前路径的快照。若只把共享对象放入结果，后面撤销选择会连已保存的答案也改掉。
                ans.append(t[:])
                return
            for j in range(n):
                if vis[j] or (j and nums[j] == nums[j - 1] and not vis[j - 1]):
                    continue
                t[i] = nums[j]
                # 2. 记录已访问的位置 j。若其他路径也能到达这里，需要判断标记的有效期。
                vis[j] = True
                dfs(i + 1)
                vis[j] = False

        n = len(nums)
        # 3. 直接重排 nums 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        nums.sort()
        ans = []
        t = [0] * n
        # 4. 样例 1 中的一步  n=3 → vis=[False,False,False]。
        vis = [False] * n
        dfs(0)
        return ans

# 解法 2 · 回溯 (哈希集合)
# Since the input array may contain duplicates, generating all permutations naively would produce duplicate results. One straightforward way to handle this is to generate all permutations using standard backtracking and store them in a hash set, which automatically filters out duplicates. We mark elements as "used" by temporarily replacing them with a sentinel value, ensuring each element is used exactly once per permutation.
# 时间: O(n! * n) 空间: O(n! * n) for the hash set.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/permutations-ii.md
class SolutionV2:
    def permuteUnique(self, nums: List[int]) -> List[List[int]]:
        res = set()

        def backtrack(perm):
            if len(perm) == len(nums):
                res.add(tuple(perm))
                return

            for i in range(len(nums)):
                if nums[i] != float("-inf"):
                    perm.append(nums[i])
                    nums[i] = float("-inf")
                    backtrack(perm)
                    nums[i] = perm[-1]
                    # 撤回刚才的选择，使兄弟分支从相同的前缀继续搜索。
                    perm.pop()

        backtrack([])
        return list(res)

# 解法 3 · 排序与双指针
# This approach uses the "next permutation" algorithm to iterate through all permutations in lexicographic order. Starting from the smallest permutation (sorted array), we repeatedly find the next lexicographically larger permutation until we cycle back to the beginning. Since we generate permutations in strict order, duplicates in the input naturally produce unique permutations without extra handling.
# 时间: O(n! * n) 空间: O(n! * n) for the output list.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/permutations-ii.md
class SolutionV3:
    def permuteUnique(self, nums: List[int]) -> List[List[int]]:
        n = len(nums)
        # 先把 nums 排好序。两端向内移动时，才能利用数值的单调性一次排除多个配对。
        nums.sort()
        res = [nums.copy()]

        while True:
            i = n - 2
            while i >= 0 and nums[i] >= nums[i + 1]:
                i -= 1

            if i < 0:
                break

            j = n - 1
            while nums[j] <= nums[i]:
                j -= 1
            nums[i], nums[j] = nums[j], nums[i]

            l, r = i + 1, n - 1
            while l < r:
                nums[l], nums[r] = nums[r], nums[l]
                l, r = l + 1, r - 1

            res.append(nums.copy())

        return res

Solution = SolutionV1

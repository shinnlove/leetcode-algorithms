# LeetCode 74 · 搜索二维矩阵 / Search a 2D Matrix · Medium
# 配套笔记  ../LT_0074_二分查找_搜索二维矩阵.md
# 全局行序保证可当作一维有序数组。
# 手算样例 1（参数列表 → 参考结果）  [[[1,3,5,7],[10,11,16,20],[23,30,34,60]],3] → true
# 自测  把区间缩到只剩一个位置，手算查找成功与失败时分别落在哪里。尤其注意相等时保留哪一侧。
# 04_二分查找 / 01_有序查找与边界 · 全局 #62
# https://leetcode.cn/problems/search-a-2d-matrix/
# 二分查找、从左下角或右上角搜索、二分查找 (单次扫描)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0074.Search%20a%202D%20Matrix/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/search-2d-matrix.md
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

# 解法 1 · 二分查找
# 逐格扫描需要 $O(mn)$ 时间。 $m, n ≤ 100$ 可以接受，但题目要求 $O(log(mn))$。 二维矩阵本身不便直接二分，但每一行递增，且上一行末尾小于下一行开头，因此按行拼接后是长度为 $mn$ 的有序序列。将逻辑下标 $mid$ 映射为 $matrix[⌊ mid/n⌋][mid \bmod n]$，即可在 $[0, mn-1]$ 上做一次二分，不必真正展开数组。 我们将二维矩阵逻辑展开，然后二分查找即可。
# 时间复杂度 O(log (mn))，空间复杂度 O(1)。其中 m 和 n 分别是矩阵的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0074.Search%20a%202D%20Matrix/README.md
class SolutionV1:
    def searchMatrix(self, matrix: list[list[int]], target: int) -> bool:
        m, n = len(matrix), len(matrix[0])
        left, right = 0, m * n - 1
        while left < right:
            # 1. 先判断中点能否成为答案，再决定更新边界时是否需要跨过它。
            mid = (left + right) >> 1
            x, y = divmod(mid, n)
            if matrix[x][y] >= target:
                # 2. 这一支仍保留中点，长度只剩 2 时要保证中点不会一直停在右端。
                right = mid
            else:
                # 3. 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                left = mid + 1
        return matrix[left // n][left % n] == target

# 解法 2 · 从左下角或右上角搜索
# 方法一已达到 $O(log(mn))$，但需要把一维下标还原成行列坐标，并依赖「上一行末尾小于下一行开头」。 若只利用行、列各自单调，从左下角出发，一次比较即可排除一整行或一整列，实现不必做下标映射。代价是时间退化为 $O(m+n)$。 这里我们以左下角作为起始搜索点，往右上方向开始搜索，比较当前元素 $matrix[i][j]$ 与 $target$ 的大小关系： - 若 $matrix[i][j] = target$，说明找到了目标值，直接返回 `true`。 - 若 $matrix[i][j] > target$，说明这一行从当前位置开始往右的所有元素均大于 target，应该让 i 指针往上移动，即 $i = i - 1$。 - 若 $matrix[i][j] < target$，说明这一列从当前位置开始往上的所有元素均小于 target，应该让 j 指针往右移动，即 $j = j + 1$。
# 时间复杂度 O(m + n)，空间复杂度 O(1)。其中 m 和 n 分别是矩阵的行数和列数。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0000-0099/0074.Search%20a%202D%20Matrix/README.md
class SolutionV2:
    def searchMatrix(self, matrix: list[list[int]], target: int) -> bool:
        m, n = len(matrix), len(matrix[0])
        i, j = m - 1, 0
        while i >= 0 and j < n:
            if matrix[i][j] == target:
                return True
            if matrix[i][j] > target:
                i -= 1
            else:
                j += 1
        return False

# 解法 3 · 二分查找 (单次扫描)
# Because the matrix is sorted row-wise and each row is sorted left-to-right, the entire matrix behaves like one big sorted array. If we imagine flattening the matrix into a single list, the order of elements doesn't change. This means we can run one binary search from index `0` to `ROWS * COLS - 1`. For any mid index `m`, we can map it back to the matrix using: - `row = m // COLS` - `col = m % COLS` This lets us access the c…
# 时间: O(log(m * n)) 空间: O(1)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/search-2d-matrix.md
class SolutionV3:
    def searchMatrix(self, matrix: List[List[int]], target: int) -> bool:
        ROWS, COLS = len(matrix), len(matrix[0])

        l, r = 0, ROWS * COLS - 1
        while l <= r:
            m = l + (r - l) // 2
            row, col = m // COLS, m % COLS
            if target > matrix[row][col]:
                # 舍弃中点及其左侧，下一轮最小候选变为中点后一位。
                l = m + 1
            elif target < matrix[row][col]:
                r = m - 1
            else:
                return True
        return False

Solution = SolutionV1

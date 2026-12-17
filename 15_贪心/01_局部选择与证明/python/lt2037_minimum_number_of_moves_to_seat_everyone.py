# LeetCode 2037 · 使每位学生都有座位的最少移动次数 / Minimum Number of Moves to Seat Everyone · Easy
# 配套笔记  ../LT_2037_贪心_使每位学生都有座位的最少移动次数.md
# 手算样例 1（参数列表 → 参考结果）  [[3,1,5],[2,7,4]] → 4
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #1305
# https://leetcode.cn/problems/minimum-number-of-moves-to-seat-everyone/
# 排序、计数 Sort、计数 Sort (优化)
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2037.Minimum%20Number%20of%20Moves%20to%20Seat%20Everyone/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-number-of-moves-to-seat-everyone.md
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

# 解法 1 · 排序
# 座位与学生一一匹配，总移动为对应位置差的绝对值和。交叉匹配不会更优：排序后第 $i$ 小座位配第 $i$ 小学生。 $n ≤ 100$，排序后对应相减求和即可。
# 时间复杂度 O(n log n)，空间复杂度 O(log n)。其中 n 为数组 seats 和 students 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2000-2099/2037.Minimum%20Number%20of%20Moves%20to%20Seat%20Everyone/README.md
class SolutionV1:
    def minMovesToSeat(self, seats: list[int], students: list[int]) -> int:
        # 直接重排 seats 会改变下标对应的元素。后面若需要原下标，必须另行保留。
        seats.sort()
        students.sort()
        return sum(abs(a - b) for a, b in zip(seats, students))

# 解法 2 · 计数 Sort
# When the range of positions is bounded, counting sort can be faster than comparison-based sorting. We create frequency arrays for both seats and students, then simulate the sorted pairing by walking through positions from smallest to largest. Two pointers traverse the count arrays, finding the next available seat and next waiting student. Each match contributes its distance to the `res`.
# 时间: O(n + m1 + m2) 空间: O(m1 + m2)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-number-of-moves-to-seat-everyone.md
class SolutionV2:
    def minMovesToSeat(self, seats: List[int], students: List[int]) -> int:
        max_index = max(max(seats), max(students)) + 1
        count_seats = [0] * max_index
        count_students = [0] * max_index

        for seat in seats:
            # 1. count_seats 以 seat 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            count_seats[seat] += 1
        for student in students:
            # 2. count_students 以 student 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            count_students[student] += 1

        i = j = res = 0
        remain = len(seats)
        while remain:
            if count_seats[i] == 0:
                i += 1
            if count_students[j] == 0:
                j += 1
            if count_seats[i] and count_students[j]:
                # 3. 本轮对 res 的贡献是 abs(i - j)。手推时保留累加前后的两个值，检查是否多算了一次。
                res += abs(i - j)
                count_seats[i] -= 1
                count_students[j] -= 1
                remain -= 1
        return res

# 解法 3 · 计数 Sort (优化)
# When multiple students are at the same position or multiple seats are at the same position, we can batch process them. Instead of matching one pair at a time, we match `min(count_seats[i], count_students[j])` pairs at once, multiplying the distance by the batch `size`. This optimization reduces iterations when there are many duplicates, though the asymptotic complexity remains the same.
# 时间: O(n + m1 + m2) 空间: O(m1 + m2)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/minimum-number-of-moves-to-seat-everyone.md
class SolutionV3:
    def minMovesToSeat(self, seats: List[int], students: List[int]) -> int:
        count_seats = [0] * (max(seats) + 1)
        count_students = [0] * (max(students) + 1)

        def count_sort(arr, count):
            for num in arr:
                # count 以 num 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                count[num] += 1

        count_sort(seats, count_seats)
        count_sort(students, count_students)

        remain = len(seats)
        i = j = res = 0
        while remain:
            if count_seats[i] == 0:
                i += 1
            if count_students[j] == 0:
                j += 1
            if count_seats[i] and count_students[j]:
                tmp = min(count_seats[i], count_students[j])
                res += abs(i - j) * tmp
                count_seats[i] -= tmp
                count_students[j] -= tmp
                remain -= tmp
        return res

Solution = SolutionV1

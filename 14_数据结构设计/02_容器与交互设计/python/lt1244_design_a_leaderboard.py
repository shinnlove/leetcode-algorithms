# LeetCode 1244 · 力扣排行榜 / Design A Leaderboard · Medium
# 配套笔记  ../LT_1244_数据结构设计_力扣排行榜.md
# 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
# 14_数据结构设计 / 02_容器与交互设计 · 全局 #1539
# https://leetcode.cn/problems/design-a-leaderboard/
# 哈希表 + 有序列表、堆 for top-K、Using a TreeMap / SortedMap
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1244.Design%20A%20Leaderboard/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/design-a-leaderboard.md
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
from sortedcontainers import SortedList, SortedDict, SortedSet

# 解法 1 · 哈希表 + 有序列表
# 需要按选手改分、重置，并求和最高的 $K$ 个分数。调用次数 $1000$，线性扫全部选手偏慢。哈希表按 $playerId$ 存当前分，有序表按分数维护多重集合。 加分时先删旧分再插入新分；重置对称删除； $top(K)$ 取有序表末尾 $K$ 项求和。哈希给出 $O(1)$ 定位，有序表给出对数更新与有序后缀。
# 当调用 addScore 函数时，我们先判断参赛者是否在哈希表 d 中，如果不在，我们将其分数加入有序列表 rank 中，否则我们先将其分数从有序列表 rank 中删除，再将其分数加入有序列表 rank 中，最后更新哈希表 d 中的分数。时间复杂度 O(log n)。 当调用 top 函数时，我们直接返回有序列表 rank 中前 K 个元素的和。时间复杂度 O(K log n)。 当调用 reset 函数时，我们先移除哈希表 d 中的参赛者，再将其分数从有序列表 rank 中移除。时间复杂度 O(log n)。 空间复杂度 O(n)。其中 n 为参赛者的数量。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1244.Design%20A%20Leaderboard/README.md
class LeaderboardV1:
    def __init__(self):
        self.d = defaultdict(int)
        self.rank = SortedList()

    def addScore(self, playerId: int, score: int) -> None:
        if playerId not in self.d:
            self.d[playerId] = score
            self.rank.add(score)
        else:
            self.rank.remove(self.d[playerId])
            self.d[playerId] += score
            self.rank.add(self.d[playerId])

    def top(self, K: int) -> int:
        return sum(self.rank[-K:])

    def reset(self, playerId: int) -> None:
        self.rank.remove(self.d.pop(playerId))


# Your LeaderboardV1 object will be instantiated and called as such:
# obj = LeaderboardV1()
# obj.addScore(playerId,score)
# param_2 = obj.top(K)
# obj.reset(playerId)

# 解法 2 · 堆 for top-K
# Instead of sorting all `N` scores, we can use a min-heap of size `K` to find the top `K` scores more efficiently. As we iterate through all scores, we maintain a heap containing the `K` largest scores seen so far. When the heap exceeds size `K`, we remove the smallest element. After processing all scores, the heap contains exactly the top `K` scores, and we sum them up.
# 时间: 空间: O(N + K)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/design-a-leaderboard.md
class LeaderboardV2:

    def __init__(self):
        self.scores = {}

    def addScore(self, playerId: int, score: int) -> None:
        if playerId not in self.scores:
            self.scores[playerId] = 0
        self.scores[playerId] += score

    def top(self, K: int) -> int:

        # This is a min-heap by default in Python.
        heap = []
        for x in self.scores.values():
            heapq.heappush(heap, x)
            if len(heap) > K:
                heapq.heappop(heap)
        res = 0
        while heap:
            res += heapq.heappop(heap)
        return res

    def reset(self, playerId: int) -> None:
        self.scores[playerId] = 0

# 解法 3 · Using a TreeMap / SortedMap
# A `TreeMap` (or sorted dictionary) keeps scores in sorted order, allowing us to iterate from highest to lowest efficiently. The key insight is to track how many players share each score rather than storing individual player entries. When a score changes, we decrement the count for the old score and increment for the new one. For `top(K)`, we iterate through scores in descending order, accumulating until we reach `K` players.
# 时间: 空间: O(N) used by the `scores` dictionary. Also, if you obtain all the key-value pairs in a new list in the `top` function, then an additional O(N) would be used.
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/design-a-leaderboard.md
from sortedcontainers import SortedDict

class LeaderboardV3:

    def __init__(self):
        self.scores = {}
        self.sortedScores = SortedDict()

    def addScore(self, playerId: int, score: int) -> None:

        # The scores dictionary simply contains the mapping from the
        # playerId to their score. The sortedScores contain a BST with
        # key as the score and value as the number of players that have
        # that score.
        if playerId not in self.scores:
            self.scores[playerId] = score
            self.sortedScores[-score] = self.sortedScores.get(-score, 0) + 1
        else:
            preScore = self.scores[playerId]
            val = self.sortedScores.get(-preScore)
            if val == 1:
                del self.sortedScores[-preScore]
            else:
                self.sortedScores[-preScore] = val - 1

            newScore = preScore + score
            self.scores[playerId] = newScore
            self.sortedScores[-newScore] = self.sortedScores.get(-newScore, 0) + 1

    def top(self, K: int) -> int:
        count, total = 0, 0

        for key, value in self.sortedScores.items():
            times = self.sortedScores.get(key)
            for _ in range(times):
                total += -key
                count += 1

                # Found top-K scores, break.
                if count == K:
                    break

            # Found top-K scores, break.
            if count == K:
                break

        return total

    def reset(self, playerId: int) -> None:
        preScore = self.scores[playerId]
        if self.sortedScores[-preScore] == 1:
            del self.sortedScores[-preScore]
        else:
            self.sortedScores[-preScore] -= 1
        del self.scores[playerId]

Leaderboard = LeaderboardV1

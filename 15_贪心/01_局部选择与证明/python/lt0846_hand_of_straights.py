# LeetCode 846 · 一手顺子 / Hand of Straights · Medium
# 配套笔记  ../LT_0846_贪心_一手顺子.md
# 手算样例 1（参数列表 → 参考结果）  [[1,2,3,6,2,3,4,7,8],3] → true
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #520
# https://leetcode.cn/problems/hand-of-straights/
# 哈希表 + 排序、有序集合、堆
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0846.Hand%20of%20Straights/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/hand-of-straights.md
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

# 解法 1 · 哈希表 + 排序
# 把手牌分成若干长度为 $groupSize$ 的连续组。张数不能整除则失败。 $n≤ 10^4$，应从最小牌开始贪心取组。 计数后按牌面排序，每张仍剩余的牌作为一组起点，连续 $groupSize$ 张各减一，缺牌则失败。 我们首先判断数组 $hand$ 的长度是否能被 $groupSize$ 整除，如果不能整除，说明无法将数组划分成若干个长度为 $groupSize$ 的子数组，直接返回 $false$。 接下来，我们用一个哈希表 $cnt$ 统计数组 $hand$ 中每个数字出现的次数，然后对数组 $hand$ 进行排序。 然后，我们遍历排序后的数组 $hand$，对于每个数字 $x$，如果 $cnt[x]$ 不为 $0$，我们枚举 $x$ 到 $x+groupSize-1$ 的每个数字 $y$，如果 $cnt[y]$ 为 $0$，说明无法将数组划分成若干个长度为 $groupSize$ 的子数组，直接返回 $false$。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 hand 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0846.Hand%20of%20Straights/README.md
class SolutionV1:
    def isNStraightHand(self, hand: list[int], groupSize: int) -> bool:
        if len(hand) % groupSize:
            return False
        # 1. 样例 1 中的一步  hand=[1,2,3,6,2,3,4,7,8] → cnt={1:1,2:2,3:2,6:1,4:1,7:1,8:1}。
        cnt = Counter(hand)
        for x in sorted(hand):
            if cnt[x]:
                for y in range(x, x + groupSize):
                    if cnt[y] == 0:
                        return False
                    # 2. cnt 以 y 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                    cnt[y] -= 1
        return True

# 解法 2 · 有序集合
# 排序整副手牌会扫到计数已为 $0$ 的牌。用有序映射直接取当前最小键作为下一组起点，缺键或减完后删除即可。 逻辑与方法一相同，只是用有序集合保证每次取出的都是剩余牌中的最小值。 与方法一类似，我们首先判断数组 $hand$ 的长度是否能被 $groupSize$ 整除，如果不能整除，说明无法将数组划分成若干个长度为 $groupSize$ 的子数组，直接返回 $false$。 接下来，我们用一个有序集合 $sd$ 统计数组 $hand$ 中每个数字出现的次数。 然后，我们循环取出有序集合中的最小值 $x$，然后枚举 $x$ 到 $x+groupSize-1$ 的每个数字 $y$，如果这些数字在有序集合中出现的次数都不为 $0$，则我们将这些数字的出现次数减 $1$，如果出现次数减 $1$ 后为 $0$，则将该数字从有序集合中删除，否则说明无法将数组划分成若干个长度为 $groupSize$ 的子数组，返回 $false$。
# 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 是数组 hand 的长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0846.Hand%20of%20Straights/README.md
class SolutionV2:
    def isNStraightHand(self, hand: list[int], groupSize: int) -> bool:
        if len(hand) % groupSize:
            return False
        cnt = Counter(hand)
        sd = SortedDict(cnt)
        while sd:
            x = next(iter(sd))
            for y in range(x, x + groupSize):
                if y not in sd:
                    return False
                if sd[y] == 1:
                    del sd[y]
                else:
                    # sd 以 y 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                    sd[y] -= 1
        return True

# 解法 3 · 堆
# We need to split the cards into groups of size `groupSize`, where each group is made of consecutive numbers, and every card is used exactly once. A good strategy is to always start building a group from the smallest card value that is still available. If we can always extend that smallest value into a full consecutive group, then the hand is valid. To do this efficiently: - we store frequencies of each card in a map `count`…
# 时间: O(n log n) 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/hand-of-straights.md
class SolutionV3:
    def isNStraightHand(self, hand: List[int], groupSize: int) -> bool:
        if len(hand) % groupSize:
            return False

        count = {}
        for n in hand:
            count[n] = 1 + count.get(n, 0)

        minH = list(count.keys())
        heapq.heapify(minH)
        while minH:
            first = minH[0]
            for i in range(first, first + groupSize):
                if i not in count:
                    return False
                # count 以 i 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
                count[i] -= 1
                if count[i] == 0:
                    if i != minH[0]:
                        return False
                    heapq.heappop(minH)
        return True

Solution = SolutionV1

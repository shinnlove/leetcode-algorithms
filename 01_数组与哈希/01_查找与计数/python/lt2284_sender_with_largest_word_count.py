# LeetCode 2284 · 最多单词数的发件人 / Sender With Largest Word Count · Medium
# 配套笔记  ../LT_2284_数组与哈希_最多单词数的发件人.md
# 手算样例 2（参数列表 → 参考结果）  [["How is leetcode for everyone","Leetcode is useful for practice"],["Bob","Charlie"]] → "Charlie"
# 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
# 01_数组与哈希 / 01_查找与计数 · 全局 #1925
# https://leetcode.cn/problems/sender-with-largest-word-count/
# 哈希表 + 枚举
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2284.Sender%20With%20Largest%20Word%20Count/README.md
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

# 解法 1 · 哈希表 + 枚举
# 统计每人发出的单词总数，取最大者；并列时取字典序更大的名字。消息数 $10^4$，按空格切分即可，不必建复杂结构。 单词数等于空格数加一。哈希表累加后遍历，同时用当前最优名字做并列比较。
# 时间复杂度 O(n + L)，空间复杂度 O(n)。其中 n 是消息的数量，而 L 是所有消息的总长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2200-2299/2284.Sender%20With%20Largest%20Word%20Count/README.md
class SolutionV1:
    def largestWordCount(self, messages: list[str], senders: list[str]) -> str:
        cnt = Counter()
        for message, sender in zip(messages, senders):
            cnt[sender] += message.count(" ") + 1
        # 样例 1 中的一步  senders[0]="Alice" → ans="Alice"。
        ans = senders[0]
        for k, v in cnt.items():
            if cnt[ans] < v or (cnt[ans] == v and ans < k):
                ans = k
        return ans

Solution = SolutionV1

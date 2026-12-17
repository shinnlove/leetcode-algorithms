# LeetCode 895 · 最大频率栈 / Maximum Frequency Stack · Hard
# 配套笔记  ../LT_0895_数据结构设计_最大频率栈.md
# 自测  不要只单独测试一次调用。连续执行两次改变状态的操作，再检查下一次读取能看到什么。
# 14_数据结构设计 / 02_容器与交互设计 · 全局 #750
# https://leetcode.cn/problems/maximum-frequency-stack/
# 哈希表 + 优先队列（大根堆）、双哈希表、枚举所有候选
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0895.Maximum%20Frequency%20Stack/README.md
# https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-frequency-stack.md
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

# 解法 1 · 哈希表 + 优先队列（大根堆）
# 弹出当前频率最高且最近压入的值。操作达 $2· 10^4$，每次扫描栈不可行。需要同时知道频率与时间戳。 哈希表记频率，优先队列按频率、时间从高到低取值，Python 小顶堆对两个键取负。弹出堆顶后把该值频率减一；上一个频率的记录会重新代表这个值。例如两次压入 5 后可以连续弹出两次 5。 根据题目描述，我们需要设计一个支持弹出“出现频率最高”的元素的数据结构。如果存在多个元素出现频率相同，那么弹出最接近栈顶的元素。 我们可以使用哈希表 $cnt$ 记录每个元素出现的频率，用一个优先队列（大根堆） $q$ 维护元素频率以及对应的压栈时间戳。
# 执行压栈操作时，我们先将当前时间戳加一，即 ts ← ts + 1；然后将元素 val 的频率加一，即 cnt[val] ← cnt[val] + 1，最后将三元组 (cnt[val], ts, val) 加入优先队列 q 中。压栈操作的时间复杂度为 O(log n)。 执行弹栈操作时，我们直接从优先队列 q 中弹出一个元素即可。由于优先队列 q 中的元素按照频率降序排序，因此弹出的元素一定是出现频率最高的元素。如果存在多个元素出现频率相同，那么弹出最接近栈顶的元素，即弹出时间戳最大的元素。弹出后，我们将弹出元素的频率减一，即 cnt[val] ← cnt[val] - 1。弹栈操作的时间复杂度为 O(log n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0895.Maximum%20Frequency%20Stack/README.md
class FreqStackV1:
    def __init__(self):
        self.cnt = defaultdict(int)
        self.q = []
        self.ts = 0

    def push(self, val: int) -> None:
        self.ts += 1
        self.cnt[val] += 1
        heappush(self.q, (-self.cnt[val], -self.ts, val))

    def pop(self) -> int:
        val = heappop(self.q)[2]
        self.cnt[val] -= 1
        return val


# Your FreqStackV1 object will be instantiated and called as such:
# obj = FreqStackV1()
# obj.push(val)
# param_2 = obj.pop()

# 解法 2 · 双哈希表
# 堆里会留下过期的频率记录。若按频率分桶，第 $f$ 层是一个栈，专放当前频率恰为 $f$ 的值。 压入时把值推进 $f+1$ 层并更新最大频率；弹出只取最高层栈顶，该层空了再降低最大频率。每次操作均摊 $O(1)$。 实际上，我们可以用一个变量 $mx$ 记录当前出现频率的最大值，用一个哈希表 $d$ 记录每个出现频率对应的元素列表，与方法一相同，用一个哈希表 $cnt$ 记录每个元素出现的频率。
# 在方法一中，为了能弹出符合要求的元素，我们维护了一个优先队列，每次都需要对优先队列进行操作，时间复杂度为 O(log n)。如果我们能够在 O(1) 的时间内找到符合要求的元素，那么整个数据结构每次操作的时间复杂度就可以降低到 O(1)。 执行压栈操作时，我们将元素的频率加一，即 cnt[val] ← cnt[val] + 1，然后将元素 val 加入哈希表 d 中对应的频率列表中，即 d[cnt[val]].push(val)。如果当前元素的频率大于 mx，则更新 mx，即 mx ← cnt[val]。压栈操作的时间复杂度为 O(1)。 执行弹栈操作时，我们从哈希表 d 中取出频率为 mx 的元素列表，弹出列表中的最后一个元素 val，然后将 val 从哈希表 d 中移除，即 d[mx].pop()。最后将 val 的频率减一，即 cnt[val] ← cnt[val] - 1。如果 d[mx] 列表为空，说明当前出现频率最大的元素已经全部弹出，我们需要将 mx 减一…
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0800-0899/0895.Maximum%20Frequency%20Stack/README.md
class FreqStackV2:
    def __init__(self):
        self.cnt = defaultdict(int)
        self.d = defaultdict(list)
        self.mx = 0

    def push(self, val: int) -> None:
        self.cnt[val] += 1
        self.d[self.cnt[val]].append(val)
        self.mx = max(self.mx, self.cnt[val])

    def pop(self) -> int:
        val = self.d[self.mx].pop()
        self.cnt[val] -= 1
        if not self.d[self.mx]:
            self.mx -= 1
        return val


# Your FreqStackV2 object will be instantiated and called as such:
# obj = FreqStackV2()
# obj.push(val)
# param_2 = obj.pop()

# 解法 3 · 枚举所有候选
# The most straightforward approach is to maintain a regular stack along with a frequency count for each element. When we need to pop, we find the maximum frequency among all elements, then scan backwards through the stack to find the most recent element with that frequency. While simple to understand, this requires scanning the entire stack on every pop operation.
# 时间: 空间: O(n)
# 参考 https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/maximum-frequency-stack.md
class FreqStackV3:

    def __init__(self):
        self.cnt = defaultdict(int)
        self.stack = []

    def push(self, val: int) -> None:
        self.stack.append(val)
        self.cnt[val] += 1

    def pop(self) -> int:
        maxCnt = max(self.cnt.values())
        i = len(self.stack) - 1
        while self.cnt[self.stack[i]] != maxCnt:
            i -= 1
        self.cnt[self.stack[i]] -= 1
        return self.stack.pop(i)

FreqStack = FreqStackV1

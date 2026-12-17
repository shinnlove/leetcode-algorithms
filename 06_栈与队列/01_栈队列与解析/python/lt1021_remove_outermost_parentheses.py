# LeetCode 1021 · 删除最外层的括号 / Remove Outermost Parentheses · Easy
# 配套笔记  ../LT_1021_栈与队列_删除最外层的括号.md
# 按深度删除每个原语最外层。
# 手算样例 1（参数列表 → 参考结果）  ["(()())(())"] → "()()()"
# 自测  用只剩一个待处理元素的状态推演最后一次取出。检查取出前的空容器判定以及结束时的剩余元素。
# 06_栈与队列 / 01_栈队列与解析 · 全局 #389
# https://leetcode.cn/problems/remove-outermost-parentheses/
# 计数、题解实现
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1021.Remove%20Outermost%20Parentheses/README.md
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

# 解法 1 · 计数
# 先按原语拆分再去掉每段最外层括号可以得到答案， $n$ 通常为 $10^5$ 量级时多次切分没有必要。原语的最外层左右括号恰好出现在深度从 $0$ 进入 $1$、以及从 $1$ 回到 $0$ 之时。 因此用一个深度计数器扫描：遇到左括号先加一，仅当深度大于 $1$ 时保留；遇到右括号先减一，仅当减完后仍为正时保留。 一次遍历即可拼出结果，额外空间除答案外为常数。 遍历字符串，遇到左括号 `'('` 计数器加一，此时计数器不为 $1$ 时，说明当前括号不是最外层括号，将其加入结果字符串。遇到右括号 `')'` 计数器减一，此时计数器不为 $0$ 时，说明当前括号不是最外层括号，将其加入结果字符串。
# 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 为字符串长度。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1021.Remove%20Outermost%20Parentheses/README.md
class SolutionV1:
    def removeOuterParentheses(self, s: str) -> str:
        ans = []
        cnt = 0
        for c in s:
            if c == '(':
                cnt += 1
                # 1. 边界自测  令 cnt 恰好等于 1，不会进入这一分支。若改变比较符号，最小反例是什么？
                if cnt > 1:
                    ans.append(c)
            else:
                # 2. 样例 1 中的一步  cnt=1 → cnt=0。
                cnt -= 1
                if cnt > 0:
                    ans.append(c)
        return ''.join(ans)

# 解法 2 · 逐项维护状态
# 方法一按括号种类分别判断是否写入，实现上要写两处对称条件。深度大于 $1$ 时当前字符一定属于某段内部，无论它是左还是右。 统一成「先按左括号更新深度，深度大于 $1$ 则写入，再按右括号回退」，与方法一同一计数，只是把写入收成一处。
# 时间 O(n)，深度计数 O(1)，输出字符占 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1021.Remove%20Outermost%20Parentheses/README.md
class SolutionV2:
    def removeOuterParentheses(self, s: str) -> str:
        ans = []
        cnt = 0
        for c in s:
            if c == '(':
                cnt += 1
            # 边界自测  令 cnt 恰好等于 1，不会进入这一分支。若改变比较符号，最小反例是什么？
            if cnt > 1:
                ans.append(c)
            if c == ')':
                cnt -= 1
        return ''.join(ans)

Solution = SolutionV1

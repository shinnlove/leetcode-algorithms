# LeetCode 421 · 数组中两个数的最大异或值 / Maximum XOR of Two Numbers in an Array · Medium
# 配套笔记  ../LT_0421_Trie与字典检索_数组中两个数的最大异或值.md
# 二进制 Trie 每位优先走相反位以增大异或值。
# 手算样例 1（参数列表 → 参考结果）  [[3,10,5,25,2,8]] → 28
# 自测  一个词可能是另一个词的前缀。能够到达某个节点，和已经读到了完整的词是两件事。
# 18_Trie与字典检索 / 01_前缀与字典检索 · 全局 #489
# https://leetcode.cn/problems/maximum-xor-of-two-numbers-in-an-array/
# 前缀树、Bit 字典树
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0421.Maximum%20XOR%20of%20Two%20Numbers%20in%20an%20Array/README.md
# https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/421.%20Maximum%20XOR%20of%20Two%20Numbers%20in%20an%20Array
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

# 解法 1 · 前缀树
# 两两求异或最大值是 $O(n^2)$， $n$ 可达 $2× 10^5$。异或希望从高位起尽量取相反位。 把每个数按二进制从高到低插入前缀树，查询 $x$ 时优先走向相反位，才能在该位得到 $1$。 $31$ 位足够覆盖题目范围。 先插入再建查询，或边插边查均可；对每个 $x$ 在树中走一遍，相当于在已插入的数里找最大异或对象。 题目是求两个元素的异或最大值，可以从最高位开始考虑。 我们把数组中的每个元素 $x$ 看作一个 $32$ 位的 $01$ 串，按二进制从高位到低位的顺序，插入前缀树（最低位为叶子节点）。 搜索 $x$ 时，尽量走相反的 $01$ 字符指针的策略，因为异或运算的法则是相同得 $0$，不同得 $1$，所以我们尽可能往与 $x$ 当前位相反的字符方向走，才能得到能和 $x$ 产生最大异或值的结果。
# 时间复杂度 O(n log M)，空间复杂度 O(n log M)。其中 n 是数组 nums 的长度，而 M 是数组中元素的最大值。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0421.Maximum%20XOR%20of%20Two%20Numbers%20in%20an%20Array/README.md
class TrieV1:
    __slots__ = ("children",)

    def __init__(self):
        self.children: list[TrieV1 | None] = [None, None]

    def insert(self, x: int):
        node = self
        for i in range(30, -1, -1):
            v = x >> i & 1
            if node.children[v] is None:
                node.children[v] = TrieV1()
            node = node.children[v]

    def search(self, x: int) -> int:
        node = self
        ans = 0
        for i in range(30, -1, -1):
            v = x >> i & 1
            if node.children[v ^ 1]:
                ans |= 1 << i
                node = node.children[v ^ 1]
            else:
                node = node.children[v]
        return ans


class SolutionV1:
    def findMaximumXOR(self, nums: list[int]) -> int:
        trie = TrieV1()
        for x in nums:
            trie.insert(x)
        return max(trie.search(x) for x in nums)

# 解法 2 · Bit 字典树
# 时间 O(nlog_2(max(nums)))，空间 O(n)
# 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/421.%20Maximum%20XOR%20of%20Two%20Numbers%20in%20an%20Array
class SolutionV2:
  def findMaximumXOR(self, nums: list[int]) -> int:
    maxNum = max(nums)
    if maxNum == 0:
      return 0
    maxBit = int(math.log2(maxNum))
    ans = 0
    prefixMask = 0  # `prefixMask` grows like: 10000 -> 11000 -> ... -> 11111.

    # If ans is 11100 when i = 2, it means that before we reach the last two
    # bits, 11100 is the maximum XOR we have, and we're going to explore if we
    # can get another two 1s and put them into `ans`.
    for i in range(maxBit, -1, -1):
      prefixMask |= 1 << i
      # We only care about the left parts,
      # If i = 2, nums = [1110, 1011, 0111]
      #    -> prefixes = [1100, 1000, 0100]
      prefixes = set([num & prefixMask for num in nums])
      # If i = 1 and before this iteration, the ans is 10100, it means that we
      # want to grow the ans to 10100 | 1 << 1 = 10110 and we're looking for
      # XOR of two prefixes = candidate.
      candidate = ans | 1 << i
      for prefix in prefixes:
        if prefix ^ candidate in prefixes:
          ans = candidate
          break

    return ans

Solution = SolutionV1



# 解法 3 · 字典树、位运算
# 时间 O(nlogr), r = max(nums)，空间 O(t)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-xor-of-two-numbers-in-an-array.cpp
# Time:  O(nlogr), r = max(nums)
# Space: O(t)

class SolutionV3(object):
    def findMaximumXOR(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        class Trie(object):
            def __init__(self, bit_length):
                self.__nodes = []
                self.__new_node()
                self.__bit_length = bit_length
            
            def __new_node(self):
                self.__nodes.append([-1]*2)
                return len(self.__nodes)-1

            def insert(self, num):
                curr = 0
                for i in reversed(range(self.__bit_length)):
                    x = num>>i
                    if self.__nodes[curr][x&1] == -1:
                        self.__nodes[curr][x&1] = self.__new_node()
                    curr = self.__nodes[curr][x&1]
                        
            def query(self, num):
                result = curr = 0
                for i in reversed(range(self.__bit_length)):
                    result <<= 1
                    x = num>>i
                    if self.__nodes[curr][1^(x&1)] != -1:
                        curr = self.__nodes[curr][1^(x&1)]
                        result |= 1
                    else:
                        curr = self.__nodes[curr][x&1]
                return result

        trie = Trie(max(nums).bit_length())
        result = 0
        for num in nums:
            trie.insert(num)
            # result 是滚动维护的历史最大值。新候选 trie.query(num) 不能改进时保留原值。
            result = max(result, trie.query(num))
        return result



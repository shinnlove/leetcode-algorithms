# LeetCode 3720 · 大于目标字符串的最小字典序排列 / Lexicographically Smallest Permutation Greater Than Target · Medium
# 配套笔记  ../LT_3720_贪心_大于目标字符串的最小字典序排列.md
# 手算样例 1（参数列表 → 参考结果）  ["abc","bba"] → "bca"
# 自测  考虑把最优方案的第一步换成当前的局部选择。换完是否仍可行？后续代价是否更差？
# 15_贪心 / 01_局部选择与证明 · 全局 #1020
# https://leetcode.cn/problems/lexicographically-smallest-permutation-greater-than-target/
# 匹配前缀后选择最小较大字符、优化前
# https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/lexicographically-smallest-permutation-greater-than-target.cpp
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/472/c/README.md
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

# 解法 1 · 匹配前缀后选择最小较大字符
# 严格大于 $target$ 的排列形如「公共前缀 + 更大字母 + 剩余升序」，公共前缀越长字典序越小。先尽量匹配 $target$ 得到最长前缀，再从该处回退，在分歧位换上仍有剩余的最小更大字母。 答案要严格大于 $target$，那么它一定形如：与 $target$ 的某个前缀完全相同，在紧接着的位置放一个比 $target$ 对应字符更大的字符，剩下的字符按升序排列。并且公共前缀越长，得到的排列越小，因此我们希望公共前缀尽可能长。 我们先用 $cnt$ 统计字符串 $s$ 中每个字符的出现次数，然后从左到右尽可能多地匹配 $target$：只要当前字符还有剩余就取出来接到答案后面，直到某个字符不够用为止，这样得到的就是最长的公共前缀。
# 时间 O(26 * n)，空间 O(26)
# 参考 https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/lexicographically-smallest-permutation-greater-than-target.cpp
# Time:  O(26 * n)
# Space: O(26)

# freq table, greedy
class SolutionV1(object):
    def lexGreaterPermutation(self, s, target):
        """
        :type s: str
        :type target: str
        :rtype: str
        """
        def nxt(cnt, x):
            for i in range(ord(x)-ord('a')+1, len(cnt)):
                if not cnt[i]:
                    continue
                return chr(ord('a')+i)
            return ' '

        cnt = [0]*26
        for x in s:
            # 1. cnt 以 ord(x)-ord('a') 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
            cnt[ord(x)-ord('a')] += 1
        tmp = cnt[:]
        j = -1
        for i, x in enumerate(target):
            y = nxt(tmp, x)
            if y != ' ':
                j = i
            if not tmp[ord(x)-ord('a')]:
                break
            # 2. tmp 以 ord(x)-ord('a') 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
            tmp[ord(x)-ord('a')] -= 1
        if j == -1:
            return ""
        result = []
        for i in range(j):
            result.append(target[i])
            # 3. cnt 以 ord(target[i])-ord('a') 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
            cnt[ord(target[i])-ord('a')] -= 1
        y = nxt(cnt, target[j])
        # 4. 样例 1 中的一步  y="c", result=["b"] → result=["b","c"]。
        result.append(y)
        cnt[ord(y)-ord('a')] -= 1
        for i in range(len(cnt)):
            for _ in range(cnt[i]):
                result.append(chr(ord('a')+i))
                cnt[i] -= 1
        return "".join(result)

# 解法 2 · 优化前
# 由于字典序要严格大于 $target$，且字典序越小越好，那么变大更靠右的字母是更优的。 倒着枚举变大的位置 $i$，看看能否把 $target[i]$ 变大。这要求： - $s$ 排列后，前缀 $[0,i-1]$ 和 $target$ 的 $[0,i-1]$ 相等，也就是要有足够的字母。把这部分字母从 $s$ 中消耗掉。 - 消耗之后，在 $[target[i]+1,z]$ 中，必须存在剩余可以用的字母。 - 如果存在，那么可以把 $target[i]$ 变大。 - 剩余字母按照从小到大的顺序排在 $target[i]$ 右边。
# 时间复杂度：O(n／\Sigma／)，其中 n 是 s 的长度，／\Sigma／=26 是字符集合的大小。 空间复杂度：O(／\Sigma／)。返回值不计入。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/472/c/README.md
class SolutionV2:
    def lexGreaterPermutation(self, s: str, target: str) -> str:
        left = Counter(s)
        for c in target:
            left[c] -= 1  # 消耗 s 中的一个字母 c

        # 从右往左尝试
        for i in range(len(s) - 1, -1, -1):
            c = target[i]
            left[c] += 1  # 撤销消耗
            if any(cnt < 0 for cnt in left.values()):
                continue  # [0,i-1] 无法做到全部一样

            # 把 target[i] 增大到 j
            for j in range(ord(c) - ord('a') + 1, 26):
                ch = ascii_lowercase[j]
                if left[ch] == 0:
                    continue

                # 找到答案（下面的循环在整个算法中只会跑一次）
                left[ch] -= 1
                ans = list(target[:i + 1])
                ans[i] = ch

                # 中间可以随便填
                for ch in ascii_lowercase:
                    ans.extend(ch * left[ch])
                return ''.join(ans)
            # 增大失败，继续枚举

        return ""

Solution = SolutionV1



# 解法 3 · 贪心 + 回退
# 严格大于 $target$ 的排列形如「公共前缀 + 更大字母 + 剩余升序」，公共前缀越长字典序越小。先尽量匹配 $target$ 得到最长前缀，再从该处回退，在分歧位换上仍有剩余的最小更大字母。
# 时间复杂度 O(n／\Sigma／)，空间复杂度 O(n + ／\Sigma／)。其中 n 是字符串 s 的长度，而 ／\Sigma／ = 26 是字符集大小。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3700-3799/3720.Lexicographically%20Smallest%20Permutation%20Greater%20Than%20Target/README.md
class SolutionV3:
    def lexGreaterPermutation(self, s: str, target: str) -> str:
        cnt = Counter(s)
        n = len(target)
        ans = []
        for c in target:
            if cnt[c] == 0:
                break
            # 1. cnt 以 c 作索引，对应项在原值上减一。重复命中同一项时需要累计作用。
            cnt[c] -= 1
            ans.append(c)
        for i in range(len(ans), -1, -1):
            if i < n:
                for c in ascii_lowercase:
                    if c > target[i] and cnt[c] > 0:
                        cnt[c] -= 1
                        rest = ''.join(x * cnt[x] for x in ascii_lowercase)
                        return ''.join(ans[:i]) + c + rest
            if i > 0:
                # 2. cnt 以 ans[i - 1] 作索引，对应项在原值上加一。重复命中同一项时需要累计作用。
                cnt[ans[i - 1]] += 1
        return ''

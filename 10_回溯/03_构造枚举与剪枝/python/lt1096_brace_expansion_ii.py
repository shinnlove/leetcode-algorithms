# LeetCode 1096 · 花括号展开 II / Brace Expansion II · Hard
# 配套笔记  ../LT_1096_回溯_花括号展开_II.md
# 手算样例 1（参数列表 → 参考结果）  ["{a,b}{c,{d,e}}"] → ["ac","ad","ae","bc","bd","be"]
# 自测  检查最早可以排除哪一段搜索空间。若一个前缀还可以通过后续选择补救，就不应剪去它。
# 10_回溯 / 03_构造枚举与剪枝 · 全局 #1132
# https://leetcode.cn/problems/brace-expansion-ii/
# 递归、语法分析、写法二：用栈模拟递归
# https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1096.Brace%20Expansion%20II/README.md
# https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/142/d/1096.md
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

# 解法 1 · 递归
# 以 dfs(exp) 为例，写下进入下一层时传入的状态，再找出停止递归的条件。
# 表达式含并、连接与多层花括号，求展开后的去重有序集合。表达式长 $≤ 60$，可递归把最内层花括号展开后拼回再处理。 找到第一个 `}` 及其匹配的 `{`，前缀 $a$、选项 $b_i$、后缀 $c$ 拼成 $a+b_i+c$ 继续递归；不再含括号则加入集合。 集合去重后排序输出。
# 时间复杂度 O(3^{n/6})，空间复杂度 O(n 3^{n/7})。其中 n 为表达式 expression 的长度。最坏时间出现在 \{\ldots\{a,b,c\},a,b\} 这种逐层套上三路并集的表达式上：每增加 6 个字符，递归树就大约变成原来的 3 倍，各层字符串长度之和为 \Theta(3^{n/6})。连续拼接的 \{a,b,c\} 会生成 \Theta(3^{n/7}) 个长度为 O(n) 的字符串，去重后的结果集占 O(n 3^{n/7}) 空间，排序它们的开销是 O(n^2 3^{n/7})，仍低于上面的时间上界。递归栈深度为 O(n)，栈上字符串共 O(n^2)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1096.Brace%20Expansion%20II/README.md
class SolutionV1:
    def braceExpansionII(self, expression: str) -> list[str]:
        def dfs(exp):
            j = exp.find('}')
            if j == -1:
                # 样例 1 中的一步  exp="bd", s={"ad","bc","ac","ae"} → s={"ad","ae","ac","bd","bc"}。
                s.add(exp)
                return
            i = exp.rfind('{', 0, j)
            a, c = exp[:i], exp[j + 1 :]
            for b in exp[i + 1 : j].split(','):
                dfs(a + b + c)

        s = set()
        dfs(expression)
        return sorted(s)

# 解法 2 · 语法分析
# 方法一每选中一个选项，就把还没展开的后缀再复制一份递归处理。像 $\{\ldots\{a,b,c\},a,b\}$ 这样层层嵌套时，同一段后缀被重复扫描，时间达到 $O(3^{n/6})$，不同单词却可能只有常数个。 逗号只出现在花括号里，表示并；括号外相邻的因子表示连接。按这个文法从左到右解析，每个子表达式只求一次集合。 因子是一段连续小写字母，或一对花括号中的表达式。连接把当前集合与因子集合做笛卡尔积，逗号把若干连接结果取并。哈希集合负责去重，全部解析完再按字典序排序。
# 时间复杂度 O(n^2 3^{n/7})，空间复杂度 O(n 3^{n/7})。其中 n 为表达式长度。最坏情况是连续拼接的 `{a,b,c}`，需要生成 \Theta(3^{n/7}) 个长度为 O(n) 的字符串；构造这些字符串是 O(n 3^{n/7})，排序是 O(n^2 3^{n/7})。嵌套的三路并集在本方法里每层集合大小为 O(1)，时间只需 O(n)。
# 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1000-1099/1096.Brace%20Expansion%20II/README.md
class SolutionV2:
    def braceExpansionII(self, expression: str) -> list[str]:
        def expr(i: int):
            res, i = term(i)
            while i < len(expression) and expression[i] == ',':
                other, i = term(i + 1)
                res |= other
            return res, i

        def term(i: int):
            res = {''}
            while i < len(expression) and expression[i] not in ',}':
                if expression[i] == '{':
                    cur, i = expr(i + 1)
                    i += 1
                else:
                    j = i + 1
                    while j < len(expression) and expression[j].islower():
                        j += 1
                    cur = {expression[i:j]}
                    i = j
                res = {a + b for a in res for b in cur}
            return res, i

        ans, _ = expr(0)
        return sorted(ans)

# 解法 3 · 写法二：用栈模拟递归
# 把递归改写成非递归写法。 简单来说，在往下「递」的时候，计算机会把当前函数中的局部变量保存到一个栈中（这个栈由计算机管理）；下层递归函数「归」之后，再从栈中把保存的变量取出。我们可以手动模拟这个过程，具体实现如下。
# 时间复杂度：O(n^2 3^{n/7})，其中 n 是 expression 的长度。瓶颈在排序上，需要 O(3^{n/7}log (3^{n/7})) = O(n 3^{n/7}) 次比较，每次比两个长为 O(n) 的字符串需要 O(n) 的时间，所以排序的时间复杂度为 O(n^2 3^{n/7})。 空间复杂度：O(3^{n/7})。
# 参考 https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/142/d/1096.md
class SolutionV3:
    def braceExpansionII(self, expression: str) -> list[str]:
        stack = []  # 用于模拟计算机的递归
        res = set()
        cur = {""}  # 加个空串，简化后续判断逻辑

        for ch in expression:
            if ch.isalpha():  # 字母
                cur = {s + ch for s in cur}  # 把 ch 添加到 cur 每个字符串的末尾
            elif ch == ',':  # 取并集
                res |= cur  # 把 cur 中的字符串都添加到 res 中
                cur = {""}
            elif ch == '{':  # 递
                # 模拟递归
                stack.append((res, cur))  # 递归前，把局部变量 res 和 cur 保存到栈中
                res = set()  # 递归，初始化 res 和 cur
                cur = {""}
            else:  # 归
                sub_res = res | cur  # 递归结束，返回值为 sub_res
                res, cur = stack.pop()  # 从栈中恢复递归之前保存的局部变量
                cur = {s + t for s in cur for t in sub_res}  # 计算 cur 和 sub_res 的笛卡尔积

        return sorted(res | cur)

Solution = SolutionV1

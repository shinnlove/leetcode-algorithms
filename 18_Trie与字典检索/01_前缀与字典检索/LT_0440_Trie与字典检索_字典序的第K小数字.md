# LT_0440_Trie与字典检索_字典序的第K小数字

[Java（2 解）](<LT0440KThSmallestInLexicographicalOrder.java>) · [Python（3 解）](<lt0440_k_th_smallest_in_lexicographical_order.py>) · [C++（3 解）](<LT0440KThSmallestInLexicographicalOrder.cpp>)

全局 **#1103 / 2000** · **28.31 分** · 困难 · 18_Trie与字典检索 / 01_前缀与字典检索

中国站 440 · 美国站 440 · K-th Smallest in Lexicographical Order · 字典树

## 题意与边界

给定整数 n 和 k ，返回 [1, n] 中字典序第 k 小的数字。

1 <= k <= n <= 10^(9)

输入 `[13,2]` → `10`

输入 `[1,1]` → `1`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 字典树计数 + 贪心构造 | 时间复杂度 O(log^2 n)，空间复杂度 O(1)。 |
| Java 2 · Python 2 · C++ 2 | 枚举所有候选 | 时间: O(n log n) 空间: O(n) |
| Python 3 · C++ 3 | 前缀和 | 时间 O(logn * logn)，空间 O(logn) |

### 字典树计数 + 贪心构造

$n$ 可达 $10^9$，不能列出再排序。字典序对应一棵十叉子树：结点 $x$ 的孩子是 $10x,\ldots,10x+9$（不超过 $n$）。 在当前前缀 $curr$ 上统计子树大小：把 $[curr,curr+1)$ 逐层乘 $10$ 并与 $n$ 取交。若子树大小 $≤ k$，则整棵跳过并 $curr{+}1$；否则进入孩子 $curr× 10$ 且 $k$ 减一（消耗前缀本身）。 先把 $k$ 减一表示从 $1$ 出发已选中当前前缀。按层计数避免枚举子树中的每个整数。

```python
class Solution:
    def findKthNumber(self, n: int, k: int) -> int:
        def count(curr):
            next, cnt = curr + 1, 0
            while curr <= n:
                cnt += min(n - curr + 1, next - curr)
                next, curr = next * 10, curr * 10
            return cnt

        curr = 1
        k -= 1
        while k:
            cnt = count(curr)
            if k >= cnt:
                k -= cnt
                curr += 1
            else:
                k -= 1
                curr *= 10
        return curr
```

### 枚举所有候选

The simplest approach converts all numbers from `1` to `n` into strings and sorts them lexicographically. In lexicographical order, "10" comes before "2" because '1' < '2'. After sorting, we simply return the `k`-th element. This is straightforward but inefficient for large `n`.

### 前缀和

完整实现位于本题的 Python 文件。返回处 `return findKthNumberHelper(n, k, 0, 0)[0]` 给出了这一版最终取值的位置。

## 三语源码与本地验证

Java 类 `LT0440KThSmallestInLexicographicalOrder`，包名 `com.shinnlove.springall.algorithm.leetcode.trie_18.dictionary`。题目入口 `findKthNumber`。每种语言的编号与上表一致。

`python3 run.py --id 440 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [208 实现 Trie (前缀树)](<LT_0208_Trie与字典检索_实现_Trie_(前缀树).md>) | 同一专题。比较「实现 Trie (前缀树)」的按字符建 Trie 节点与本题的字典树计数 + 贪心构造各自维护什么状态。 |
| [212 单词搜索 II](<LT_0212_Trie与字典检索_单词搜索_II.md>) | 同一专题。比较「单词搜索 II」的前缀树 + DFS与本题的字典树计数 + 贪心构造各自维护什么状态。 |
| [211 添加与搜索单词 - 数据结构设计](<LT_0211_Trie与字典检索_添加与搜索单词_-_数据结构设计.md>) | 同一专题。比较「添加与搜索单词 - 数据结构设计」的题解实现与本题的字典树计数 + 贪心构造各自维护什么状态。 |
| [1268 搜索推荐系统](<LT_1268_Trie与字典检索_搜索推荐系统.md>) | 同一专题。比较「搜索推荐系统」的排序 + 前缀树与本题的字典树计数 + 贪心构造各自维护什么状态。 |
| [421 数组中两个数的最大异或值](<LT_0421_Trie与字典检索_数组中两个数的最大异或值.md>) | 同一专题。比较「数组中两个数的最大异或值」的前缀树与本题的字典树计数 + 贪心构造各自维护什么状态。 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/k-th-smallest-in-lexicographical-order/) · [美国站](https://leetcode.com/problems/k-th-smallest-in-lexicographical-order/) · [中文官方正文](https://leetcode.cn/problems/k-th-smallest-in-lexicographical-order/solutions/zi-dian-xu-de-di-kxiao-shu-zi-by-leetcod-bfy0/)

官方正文列出 方法一：字典树思想。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0440.K-th%20Smallest%20in%20Lexicographical%20Order/README.md) · [C++2 / Java2 / Python2](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/k-th-smallest-in-lexicographical-order.md) · [C++3 / Python3](https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/k-th-smallest-in-lexicographical-order.cpp)

公司样本命中 Google、Amazon、TikTok。F 频率 11.16，B 覆盖 9.15，C 官方清单 0，T 迁移 6，E 学习成本 2。

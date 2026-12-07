# LT_2977_Trie与字典检索_转换字符串的最小成本_II

[Java（3 解）](<LT2977MinimumCostToConvertStringIi.java>) · [Python（3 解）](<lt2977_minimum_cost_to_convert_string_ii.py>) · [C++（3 解）](<LT2977MinimumCostToConvertStringIi.cpp>)

全局 **#1832 / 2000** · **19.81 分** · 困难 · 18_Trie与字典检索 / 01_前缀与字典检索

中国站 2977 · 美国站 2977 · Minimum Cost to Convert String II · 图、字典树、数组、字符串、动态规划、最短路

## 题意与边界

给你两个下标从 0 开始的字符串 source 和 target ，它们的长度均为 n 并且由 小写 英文字母组成。 

 另给你两个下标从 0 开始的字符串数组 original 和 changed ，以及一个整数数组 cost ，其中 cost[i] 代表将字符串 original[i] 更改为字符串 changed[i] 的成本。 

 你从字符串 source 开始。在一次操作中， 如果 存在 任意 下标 j 满足 cost[j] == z 、 original[j] == x 以及 changed[j] == y ，你就可以选择字符串中的 子串 x 并以 z 的成本将其更改为 y 。 你可以执行 任意数量 的操作，但是任两次操作必须满足 以下两个 条件 之一 ： 

 
 在两次操作中选择的子串分别是 source[a..b] 和 source[c..d] ，满足 b < c 或 d < a 。换句话说，两次操作中选择的下标 不相交 。 
 在两次操作中选择的子串分别是 source[a..b] 和 source[c..d] ，满足 a == c 且 b == d 。换句话说，两次操作中选择的下标 相同 。 
 

 返回将字符串 source 转换为字符串 target 所需的 最小 成本。如果不可能完成转换，则返回 -1 。 

 注意 ，可能存在下标 i 、 j 使得 original[j] == original[i] 且 changed[j] == changed[i] 。

1 <= source.length == target.length <= 1000 
 source 、 target 均由小写英文字母组成 
 1 <= cost.length == original.length == changed.length <= 100 
 1 <= original[i].length == changed[i].length <= source.length 
 original[i] 、 changed[i] 均由小写英文字母组成 
 original[i] != changed[i] 
 1 <= cost[i] <= 10^(6)

输入 `["abcd","acbe",["a","b","c","c","e","d"],["b","c","b","e","b","e"],[2,5,5,1,2,20]]` → `28`

输入 `["abcdefgh","acdeeghh",["bcd","fgh","thh"],["cde","thh","ghh"],[1,3,5]]` → `9`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 字典树 + Floyd 算法 + 记忆化搜索 | 时间复杂度 O(m^3 + n^2 + mn)，空间复杂度 O(m^2 + mn + n)。其中 m 和 n 分别是数组 original 和 source 的长度。 |
| Java 2 · Python 2 · C++ 2 | 字典树 + Floyd 算法 + 动态规划 | 时间复杂度 O(m^3 + n^2 + mn)，空间复杂度 O(m^2 + mn + n)。其中 m 和 n 分别是数组 original 和 source 的长度。 |
| Java 3 · Python 3 · C++ 3 | 动态规划、哈希集合 | 时间 O(／original／^3 + ／source／／original／)，空间 O(／original／^2 + ／source／) |

### 字典树 + Floyd 算法 + 记忆化搜索

改写对象变成整段子串，且 $source$、 $target$ 须同步替换。候选串不超过 $100$，先用字典树编号，再在编号点上 Floyd 得到任意替换代价。剩余问题是按位置切分：能匹配一对原串/目标串则付 $g[p][q]$，或单字符相等则免费前进。 $dfs(i)$ 记忆化从 $i$ 切到末尾的最小代价，两指针同步走字典树。串长 $1000$，状态线性，转移与匹配长度同阶。

```python
class NodeV1:
    __slots__ = ["children", "v"]

    def __init__(self):
        self.children: list[NodeV1 | None] = [None] * 26
        self.v = -1


class Solution:
    def minimumCost(
        self,
        source: str,
        target: str,
        original: list[str],
        changed: list[str],
        cost: list[int],
    ) -> int:
        m = len(cost)
        g = [[inf] * (m << 1) for _ in range(m << 1)]
        for i in range(m << 1):
            g[i][i] = 0
        root = NodeV1()
        idx = 0

        def insert(w: str) -> int:
            node = root
            for c in w:
                i = ord(c) - ord("a")
                if node.children[i] is None:
                    node.children[i] = NodeV1()
                node = node.children[i]
            if node.v < 0:
                nonlocal idx
                node.v = idx
                idx += 1
            return node.v

        # 参数相同的子问题复用结果，缓存键必须覆盖所有会影响后续选择的状态。
        @cache
        def dfs(i: int) -> int:
            if i >= len(source):
                return 0
            res = dfs(i + 1) if source[i] == target[i] else inf
            p = q = root
            for j in range(i, len(source)):
                p = p.children[ord(source[j]) - ord("a")]
                q = q.children[ord(target[j]) - ord("a")]
                if p is None or q is None:
                    break
                if p.v < 0 or q.v < 0:
                    continue
                res = min(res, dfs(j + 1) + g[p.v][q.v])
            return res

        for x, y, z in zip(original, changed, cost):
            x = insert(x)
            y = insert(y)
            g[x][y] = min(g[x][y], z)
        for k in range(idx):
            for i in range(idx):
                if g[i][k] >= inf:
                    continue
                for j in range(idx):
                    # g[i][j] = min(g[i][j], g[i][k] + g[k][j])
                    if g[i][k] + g[k][j] < g[i][j]:
                        g[i][j] = g[i][k] + g[k][j]

        ans = dfs(0)
        return -1 if ans >= inf else ans
```

### 字典树 + Floyd 算法 + 动态规划

把 $source$ 整段换成 $target$ 的每一种切法是指数级的。串长可以到 $1000$，而当前字符相等时第一次递归总是落到下一位置，调用深度就是 $n$。从下标 $i$ 起的最小代价只依赖更靠后的后缀。候选串不超过 $100$，先用字典树编号，Floyd 得到任意一对的替换代价。令 $f[n]=0$，按 $i$ 从 $n-1$ 降到 $0$：字符相等则可以免费用 $f[i+1]$，同时沿字典树同步走，每对已经编号的子串再用 $f[j+1]+g[x][y]$ 更新。 $f[0]$ 仍不小于哨兵时返回 $-1$。

### 动态规划、哈希集合

表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。

## 三语源码与本地验证

Java 类 `LT2977MinimumCostToConvertStringIi`，包名 `com.shinnlove.springall.algorithm.leetcode.trie_18.dictionary`。题目入口 `minimumCost`。每种语言的编号与上表一致。

`python3 run.py --id 2977 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [472 连接词](<LT_0472_Trie与字典检索_连接词.md>) | 同一专题。比较「连接词」的前缀树 + DFS与本题的字典树 + Floyd 算法 + 记忆化搜索各自维护什么状态。 |
| [212 单词搜索 II](<LT_0212_Trie与字典检索_单词搜索_II.md>) | 同一专题。比较「单词搜索 II」的前缀树 + DFS与本题的字典树 + Floyd 算法 + 记忆化搜索各自维护什么状态。 |
| [1268 搜索推荐系统](<LT_1268_Trie与字典检索_搜索推荐系统.md>) | 同一专题。比较「搜索推荐系统」的排序 + 前缀树与本题的字典树 + Floyd 算法 + 记忆化搜索各自维护什么状态。 |
| [616 给字符串添加加粗标签](<LT_0616_Trie与字典检索_给字符串添加加粗标签.md>) | 同一专题。比较「给字符串添加加粗标签」的前缀树 + 区间合并与本题的字典树 + Floyd 算法 + 记忆化搜索各自维护什么状态。 |
| [648 单词替换](<LT_0648_Trie与字典检索_单词替换.md>) | 同一专题。比较「单词替换」的前缀树与本题的字典树 + Floyd 算法 + 记忆化搜索各自维护什么状态。 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/minimum-cost-to-convert-string-ii/) · [美国站](https://leetcode.com/problems/minimum-cost-to-convert-string-ii/) · [中文官方正文](https://leetcode.cn/problems/minimum-cost-to-convert-string-ii/solutions/zhuan-huan-zi-fu-chuan-de-zui-xiao-cheng-fdp8/)

官方正文列出 方法一：字典树 + Floyd 算法 + 动态规划。

[C++1 / C++2 / Java1 / Java2 / Python1 / Python2](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2977.Minimum%20Cost%20to%20Convert%20String%20II/README.md) · [C++3 / Java3 / Python3](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2977.%20Minimum%20Cost%20to%20Convert%20String%20II)

公司样本命中 Google、Amazon。F 频率 2.21，B 覆盖 6.60，C 官方清单 0，T 迁移 9，E 学习成本 2。

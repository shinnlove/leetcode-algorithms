# LT_3093_Trie与字典检索_最长公共后缀查询

[Java（2 解）](<java/LT3093LongestCommonSuffixQueries.java>) · [Python（2 解）](<python/lt3093_longest_common_suffix_queries.py>) · [C++（2 解）](<cpp/LT3093LongestCommonSuffixQueries.cpp>)

全局 **#1604 / 2000** · **21.57 分** · 困难 · 18_Trie与字典检索 / 01_前缀与字典检索

中国站 3093 · 美国站 3093 · Longest Common Suffix Queries · 字典树、数组、字符串

[中国站](https://leetcode.cn/problems/longest-common-suffix-queries/) · [美国站](https://leetcode.com/problems/longest-common-suffix-queries/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给你两个字符串数组 wordsContainer 和 wordsQuery 。

对于每个 wordsQuery[i] ，你需要从 wordsContainer 中找到一个与 wordsQuery[i] 有 最长公共后缀 的字符串。如果 wordsContainer 中有两个或者更多字符串有最长公共后缀，那么答案为长度 最短 的。如果有超过两个字符串有 相同 最短长度，那么答案为它们在 wordsContainer 中出现 更早 的一个。

请你返回一个整数数组 ans ，其中 ans[i] 是 wordsContainer 中与 wordsQuery[i] 有 最长公共后缀 字符串的下标。

1 <= wordsContainer.length, wordsQuery.length <= 10^(4)
1 <= wordsContainer[i].length <= 5 * 10^(3)
1 <= wordsQuery[i].length <= 5 * 10^(3)
wordsContainer[i] 只包含小写英文字母。
wordsQuery[i] 只包含小写英文字母。
wordsContainer[i].length 的和至多为 5 * 10^(5) 。
wordsQuery[i].length 的和至多为 5 * 10^(5) 。

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `wordsContainer = ["abcd","bcd","xbcd"], wordsQuery = ["cd","bcd","xyz"]` | `[1,1,1]` |
| 2 | `wordsContainer = ["abcdefgh","poiuygh","ghghgh"], wordsQuery = ["gh","acbfgh","acbfegh"]` | `[2,0,2]` |

公共后缀是反转后的公共前缀，适合字典树。

## 03 · 先想一个直接做法

对每个询问串，在容器中找最长公共后缀，并列时取更短串，再并列取更小下标。

## 04 · 找到瓶颈

总长约 $10^4 × 5 × 10^3$，两两比较后缀不可行。

## 05 · 推导算法

<details>
<summary>查看推导 · 字典树</summary>

对每个询问串，在容器中找最长公共后缀，并列时取更短串，再并列取更小下标。总长约 $10^4 × 5 × 10^3$，两两比较后缀不可行。 公共后缀是反转后的公共前缀，适合字典树。每个结点维护该后缀下最优的（最短长度、最小下标）。 倒序插入容器串并沿途更新最优，询问时倒序尽量走深，无法再走则返回当前结点的下标。

**对照 Java 的关键语句**

1. 给 length 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。
2. 样例 1 中，观察本行执行后 idx 的变化（节选）  3 → 2 → 1 → 0。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `wordsContainer = ["abcd","bcd","xbcd"], wordsQuery = ["cd","bcd","xyz"]`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| 判断 `node.length > len(w)` | `w="abcd", i=0` | `True` |
| 判断 `node.children[idx] is None` | `idx=3, w="abcd", i=0` | `True` |
| `idx = ord(c) - ord('a')` | `c="d"` | `idx=3` |
| 判断 `node.length > len(w)` | `w="xbcd", i=2` | `False` |
| 判断 `node.length > len(w)` | `w="xbcd", i=2` | `True` |
| `query` 返回 | `w="cd"` | `1` |
| 判断 `node.children[idx] is None` | `idx=25, w="xyz"` | `True` |
| 返回 `[trie.query(w) for w in wordsQuery]` | `wordsContainer=["abcd","bcd","xbcd"], w="xbcd"` | `[1,1,1]` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

每个结点维护该后缀下最优的（最短长度、最小下标）。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **字典树**。

给 length 设置极值作为初始哨兵。若始终没有合法候选，检查返回时怎样处理这个值。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. node、w 如何比较？注意等号归哪一侧
2. node、idx 满足什么条件才执行下面的操作？
3. 用 node、idx 选取正确的下标并计算本轮的值
4. node、idx 满足什么条件后可提前终止？

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Trie {
    private final int inf = 1 << 30;
    private Trie[] children = new Trie[26];
    private int length = inf;
    private int idx = inf;

    public void insert(String w, int i) {
        Trie node = this;
        if (/* TODO 1 · node、w 如何比较？注意等号归哪一侧 */) {
            node.length = w.length();
            node.idx = i;
        }
        for (int k = w.length() - 1; k >= 0; --k) {
            int idx = w.charAt(k) - 'a';
            if (/* TODO 2 · node、idx 满足什么条件才执行下面的操作？ */) {
                node.children[idx] = new Trie();
            }
            node = /* TODO 3 · 用 node、idx 选取正确的下标并计算本轮的值 */;
            if (node.length > w.length()) {
                node.length = w.length();
                node.idx = i;
            }
        }
    }

    public int query(String w) {
        Trie node = this;
        for (int k = w.length() - 1; k >= 0; --k) {
            int idx = w.charAt(k) - 'a';
            if (/* TODO 4 · node、idx 满足什么条件后可提前终止？ */) {
                break;
            }
            node = node.children[idx];
        }
        return /* TODO 5 · 推导 query 的返回值，考虑 node */;
    }
}

class Solution {
    public int[] stringIndices(String[] wordsContainer, String[] wordsQuery) {
        Trie trie = new Trie();
        for (int i = 0; i < wordsContainer.length; ++i) {
            /* TODO 6 · 向 trie 写入本轮所需的元素，考虑 wordsContainer、i */;
        }
        int n = wordsQuery.length;
        int[] ans = new int[n];
        for (int i = 0; i < n; ++i) {
            ans[i] = /* TODO 7 · 用 trie、wordsQuery、i 选取正确的下标并计算本轮的值 */;
        }
        return ans;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 字典树</summary>

```java
class Trie {
    private final int inf = 1 << 30;
    private Trie[] children = new Trie[26];
    private int length = inf;
    private int idx = inf;

    public void insert(String w, int i) {
        Trie node = this;
        if (node.length > w.length()) {
            node.length = w.length();
            node.idx = i;
        }
        for (int k = w.length() - 1; k >= 0; --k) {
            int idx = w.charAt(k) - 'a';
            if (node.children[idx] == null) {
                node.children[idx] = new Trie();
            }
            node = node.children[idx];
            if (node.length > w.length()) {
                node.length = w.length();
                node.idx = i;
            }
        }
    }

    public int query(String w) {
        Trie node = this;
        for (int k = w.length() - 1; k >= 0; --k) {
            int idx = w.charAt(k) - 'a';
            if (node.children[idx] == null) {
                break;
            }
            node = node.children[idx];
        }
        return node.idx;
    }
}

class Solution {
    public int[] stringIndices(String[] wordsContainer, String[] wordsQuery) {
        Trie trie = new Trie();
        for (int i = 0; i < wordsContainer.length; ++i) {
            trie.insert(wordsContainer[i], i);
        }
        int n = wordsQuery.length;
        int[] ans = new int[n];
        for (int i = 0; i < n; ++i) {
            ans[i] = trie.query(wordsQuery[i]);
        }
        return ans;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT3093LongestCommonSuffixQueries`，包名 `com.shinnlove.springall.algorithm.leetcode.trie_18.dictionary`。题目入口 `stringIndices`。各语言的实现编号见第 11 节。

`python3 run.py --id 3093 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 3093 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

**Java 边界**　对照 `node.length > w.length()`，选一组让条件成立的输入和一组不成立的输入，检查返回值或状态更新。

**专题自测**　只插入 apple 后，app 对应的路径已经存在，但还没有一个以此结束的单词。完整匹配需要检查终止标记。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 字典树 | 时间复杂度 O(L_1／\Sigma／ + L_2)，空间复杂度 O(L_1／\Sigma／)。其中 L_1 和 L_2 分别是 wordsContainer 和 wordsQuery 的字符串长度之和；而 \Sigma 是字符集大小，本题中 \Sigma = 26。 |
| Java 2 · Python 2 · C++ 2 | 逐项维护状态 | 时间复杂度：O(L_1／\Sigma／ + L_2)，其中 L_1 是 wordsContainer 中的所有字符串的长度之和，L_2 是 wordsQuery 中的所有字符串的长度之和，／\Sigma／=26 是字符集合的大小。 空间复杂度：O(L_1／\Sigma／)。返回值不计入。 |

## 12 · 解法与取舍

先对照 **字典树** 与 **逐项维护状态**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>字典树 · 补充实现</summary>

```python
class TrieV1:
    __slots__ = ("children", "length", "idx")

    def __init__(self):
        self.children = [None] * 26
        self.length = inf
        self.idx = inf

    def insert(self, w: str, i: int):
        node = self
        if node.length > len(w):
            node.length = len(w)
            node.idx = i
        for c in w[::-1]:
            idx = ord(c) - ord("a")
            if node.children[idx] is None:
                node.children[idx] = TrieV1()
            node = node.children[idx]
            if node.length > len(w):
                node.length = len(w)
                node.idx = i

    def query(self, w: str) -> int:
        node = self
        for c in w[::-1]:
            idx = ord(c) - ord("a")
            if node.children[idx] is None:
                break
            node = node.children[idx]
        return node.idx

class Solution:
    def stringIndices(
        self, wordsContainer: list[str], wordsQuery: list[str]
    ) -> list[int]:
        trie = TrieV1()
        for i, w in enumerate(wordsContainer):
            trie.insert(w, i)
        return [trie.query(w) for w in wordsQuery]
```

</details>

<details>
<summary>逐项维护状态</summary>

前置题目：208. 实现 Trie (前缀树)，我的题解。

把每个字符串都反转（或者从右到左遍历），本题就变成前缀问题了：

- 在 $wordsContainer$ 中，找到与 $q = wordsQuery[i]$ 有最长公共前缀的所有字符串。在这些字符串中，找到长度最短的。长度相同时，下标小的更优。

最长公共前缀用字典树解决。此外，有着相同前缀的字符串，都在同一棵子树中。为了 $O(1)$ 找到子树中的最短字符串，我们可以在子树的根节点处，保存子树中的最短字符串长度 $minLen$ 及其下标。在插入字符串 $s$ 的过程中，用 $s$ 的长度，更新路径上每个节点的 $minLen$ 的最小值。

</details>

## 13 · 面试追问

**把条件换成「14 最长公共前缀」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

题面列出的相似题。对照「最长公共前缀」的字符比较，观察输入条件与返回值的变化。

</details>

## 14 · 英文回答

> I’ll walk through one step of `stringIndices` using the Python version. With `w="abcd", i=0`, the condition `node.length > len(w)` evaluates to `True`.

> I share common prefixes in a trie and distinguish reaching a node from reaching the end of a stored key.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [14 最长公共前缀](<../../17_字符串专项/03_解析与编码/LT_0014_字符串专项_最长公共前缀.md>) | 题面列出的相似题。对照「最长公共前缀」的字符比较，观察输入条件与返回值的变化。 |
| [3043 最长公共前缀的长度](<../../01_数组与哈希/01_查找与计数/LT_3043_数组与哈希_最长公共前缀的长度.md>) | 题面列出的相似题。对照「最长公共前缀的长度」的哈希表，观察输入条件与返回值的变化。 |
| [212 单词搜索 II](<LT_0212_Trie与字典检索_单词搜索_II.md>) | 同一专题。比较「单词搜索 II」的前缀树 + DFS与本题的字典树各自维护什么状态。 |
| [1268 搜索推荐系统](<LT_1268_Trie与字典检索_搜索推荐系统.md>) | 同一专题。比较「搜索推荐系统」的排序 + 前缀树与本题的字典树各自维护什么状态。 |
| [616 给字符串添加加粗标签](<LT_0616_Trie与字典检索_给字符串添加加粗标签.md>) | 同一专题。比较「给字符串添加加粗标签」的前缀树 + 区间合并与本题的字典树各自维护什么状态。 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/longest-common-suffix-queries/) · [美国站](https://leetcode.com/problems/longest-common-suffix-queries/) · [中文官方正文](https://leetcode.cn/problems/longest-common-suffix-queries/solutions/zui-chang-gong-gong-hou-zhui-cha-xun-by-vdo0f/)

官方正文列出 方法一：字典树。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3000-3099/3093.Longest%20Common%20Suffix%20Queries/README.md) · [C++2 / Java2 / Python2](https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/390/d/README.md)

公司样本命中 Google、Amazon。F 频率 6.97，B 覆盖 6.60，C 官方清单 0，T 迁移 6，E 学习成本 2。

</details>

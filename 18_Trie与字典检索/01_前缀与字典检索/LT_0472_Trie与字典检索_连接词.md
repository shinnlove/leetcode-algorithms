# LT_0472_Trie与字典检索_连接词

[Java（3 解）](<java/LT0472ConcatenatedWords.java>) · [Python（3 解）](<python/lt0472_concatenated_words.py>) · [C++（3 解）](<cpp/LT0472ConcatenatedWords.cpp>)

全局 **#1470 / 2000** · **22.66 分** · 困难 · 18_Trie与字典检索 / 01_前缀与字典检索

中国站 472 · 美国站 472 · Concatenated Words · 深度优先搜索、字典树、数组、字符串、动态规划、排序

[中国站](https://leetcode.cn/problems/concatenated-words/) · [美国站](https://leetcode.com/problems/concatenated-words/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给你一个 不含重复 单词的字符串数组 words ，请你找出并返回 words 中的所有 连接词 。

连接词 定义为：一个完全由给定数组中的至少两个较短单词（不一定是不同的两个单词）组成的字符串。

1 <= words.length <= 10^(4)
1 <= words[i].length <= 30
words[i] 仅由小写英文字母组成。
words 中的所有字符串都是 唯一 的。
1 <= sum(words[i].length) <= 10^(5)

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `words = ["cat","cats","catsdogcats","dog","dogcatsdog","hippopotamuses","rat","ratcatdogcat"]` | `["catsdogcats","dogcatsdog","ratcatdogcat"]` |
| 2 | `words = ["cat","dog","catdog"]` | `["catdog"]` |

按长度排序后，短词先入前缀树。

## 03 · 先想一个直接做法

连接词由至少两个更短的词典单词拼成。

## 04 · 找到瓶颈

对每个词枚举分割点并查集合， $n$ 与长度都会偏大。

## 05 · 推导算法

<details>
<summary>查看推导 · 前缀树 + DFS</summary>

连接词由至少两个更短的词典单词拼成。对每个词枚举分割点并查集合， $n$ 与长度都会偏大。 按长度排序后，短词先入前缀树。当前词在树上 DFS：走到单词结尾就对后缀递归；整词能切完则是连接词，否则把自己插入树中。 连接词不再插入，因为更长的词总可以拆到更短的原子词。空串是递归成功的出口。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `words = ["cat","cats","catsdogcats","dog","dogcatsdog","hippopotamuses","rat","ratcatdogcat"]`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `self.children = [None] * 26` | — | `self.children=[None,None,None,None,None,None,None,None,…]` |
| `words.sort(key=lambda x: len(x))` | `words=["cat","cats","catsdogcats","dog",…]` | `words=["cat","dog","rat","cats","dogcatsdog",…]` |
| 判断 `node.children[idx] is None` | `idx=2, w="cats"` | `False` |
| `ans.append(w)` | `w="dogcatsdog", ans=[]` | `ans=["dogcatsdog"]` |
| 判断 `node.is_end and dfs(w[i + 1:])` | `node.is_end=True, w="cats", i=3` | `True` |
| 判断 `not w` | `w=""` | `True` |
| 计算 `[None] * 26` | — | `[None,None,None,None,None,None,None,None,None,…]` |
| 返回 `ans` | `words=["cat","dog","rat","cats","dogcatsdog",…]` | `["dogcatsdog","catsdogcats","ratcatdogcat"]` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

当前词在树上 DFS：走到单词结尾就对后缀递归；整词能切完则是连接词，否则把自己插入树中。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **前缀树 + DFS**。

空串是递归成功的出口。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. node、c 满足什么条件才执行下面的操作？
2. 用 node、c 选取正确的下标并计算本轮的值
3. 为 words 选择排序键和方向，考虑相等情况
4. w 何时可以把当前候选收入答案？

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Trie {
    Trie[] children = new Trie[26];
    boolean isEnd;

    void insert(String w) {
        Trie node = this;
        for (char c : w.toCharArray()) {
            c -= 'a';
            if (/* TODO 1 · node、c 满足什么条件才执行下面的操作？ */) {
                node.children[c] = new Trie();
            }
            node = /* TODO 2 · 用 node、c 选取正确的下标并计算本轮的值 */;
        }
        node.isEnd = true;
    }
}

class Solution {
    private Trie trie = new Trie();

    public List<String> findAllConcatenatedWordsInADict(String[] words) {
        /* TODO 3 · 为 words 选择排序键和方向，考虑相等情况 */;
        List<String> ans = new ArrayList<>();
        for (String w : words) {
            if (/* TODO 4 · w 何时可以把当前候选收入答案？ */) {
                /* TODO 5 · 把符合条件的值放入 ans，考虑 w */;
            } else {
                trie.insert(w);
            }
        }
        return ans;
    }

    private boolean dfs(String w) {
        if ("".equals(w)) {
            return true;
        }
        Trie node = trie;
        for (int i = 0; i < w.length(); ++i) {
            int idx = w.charAt(i) - 'a';
            if (/* TODO 6 · node、idx 何时已能断定条件不成立？ */) {
                return false;
            }
            node = node.children[idx];
            if (node.isEnd && dfs(w.substring(i + 1))) {
                return true;
            }
        }
        return false;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 前缀树 + DFS</summary>

```java
class Trie {
    Trie[] children = new Trie[26];
    boolean isEnd;

    void insert(String w) {
        Trie node = this;
        for (char c : w.toCharArray()) {
            c -= 'a';
            if (node.children[c] == null) {
                node.children[c] = new Trie();
            }
            node = node.children[c];
        }
        node.isEnd = true;
    }
}

class Solution {
    private Trie trie = new Trie();

    public List<String> findAllConcatenatedWordsInADict(String[] words) {
        Arrays.sort(words, (a, b) -> a.length() - b.length());
        List<String> ans = new ArrayList<>();
        for (String w : words) {
            if (dfs(w)) {
                ans.add(w);
            } else {
                trie.insert(w);
            }
        }
        return ans;
    }

    private boolean dfs(String w) {
        if ("".equals(w)) {
            return true;
        }
        Trie node = trie;
        for (int i = 0; i < w.length(); ++i) {
            int idx = w.charAt(i) - 'a';
            if (node.children[idx] == null) {
                return false;
            }
            node = node.children[idx];
            if (node.isEnd && dfs(w.substring(i + 1))) {
                return true;
            }
        }
        return false;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0472ConcatenatedWords`，包名 `com.shinnlove.springall.algorithm.leetcode.trie_18.dictionary`。题目入口 `findAllConcatenatedWordsInADict`。各语言的实现编号见第 11 节。

`python3 run.py --id 472 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 472 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

**改错一处会怎样？** 在 Python 解法 1 中，把 `i + 1` 改为 `i`，下标偏移了一位。本地样例 2 的参数为 `[["cat","dog","catdog"]]`，修改后得到 `[]`，参考结果为 `["catdog"]`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 前缀树 + DFS | N 个词总长 L，最长 W。Trie+记忆化对每词最多 O(W²) 次字符转移，合计 O(LW)；若未缓存分割位置，最坏需枚举 O(2^W) 种切分。Trie O(L)，递归/缓存 O(W)。 |
| Java 2 · Python 2 · C++ 2 | 递归 | 时间: O(n * m ^ 4) 空间: O(n * m) |
| Java 3 · Python 3 · C++ 3 | 动态规划 (自顶向下) | 时间: O(n * m ^ 3) 空间: O(n * m) |

## 12 · 解法与取舍

先对照 **前缀树 + DFS** 与 **递归**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>前缀树 + DFS · 补充实现</summary>

```python
class TrieV1:
    def __init__(self):
        self.children = [None] * 26
        self.is_end = False

    def insert(self, w):
        node = self
        for c in w:
            idx = ord(c) - ord('a')
            if node.children[idx] is None:
                node.children[idx] = TrieV1()
            node = node.children[idx]
        node.is_end = True

class Solution:
    def findAllConcatenatedWordsInADict(self, words: list[str]) -> list[str]:
        def dfs(w):
            if not w:
                return True
            node = trie
            for i, c in enumerate(w):
                idx = ord(c) - ord('a')
                if node.children[idx] is None:
                    return False
                node = node.children[idx]
                if node.is_end and dfs(w[i + 1 :]):
                    return True
            return False

        trie = TrieV1()
        ans = []
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        words.sort(key=lambda x: len(x))
        for w in words:
            if dfs(w):
                ans.append(w)
            else:
                trie.insert(w)
        return ans
```

</details>

<details>
<summary>递归</summary>

For each word, we check if it can be split into parts where each part exists in the word set. We try every possible prefix; if a prefix is in the set, we recursively check if the remaining suffix can also be decomposed (or is itself in the set).

</details>

<details>
<summary>动态规划 (自顶向下)</summary>

The recursive approach has overlapping subproblems since the same suffix may be checked multiple times. By memoizing results for each suffix, we avoid recomputing whether a substring can be decomposed.

</details>

## 13 · 面试追问

**把条件换成「140 单词拆分 II」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

题面列出的相似题。对照「单词拆分 II」的回溯，观察输入条件与返回值的变化。

</details>

## 14 · 英文回答

> I’ll walk through one step of `findAllConcatenatedWordsInADict` using the Python version. With `idx=2, w="cats"`, the condition `node.children[idx] is None` evaluates to `False`.

> I state what one recursive call must accomplish and test the base case first. I also account for the maximum depth of the call stack.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [140 单词拆分 II](<../../11_动态规划/03_子序列与字符串/LT_0140_动态规划_单词拆分_II.md>) | 题面列出的相似题。对照「单词拆分 II」的回溯，观察输入条件与返回值的变化。 |
| [1948 删除系统中的重复文件夹](<LT_1948_Trie与字典检索_删除系统中的重复文件夹.md>) | 同一专题。比较「删除系统中的重复文件夹」的字典树 + DFS与本题的前缀树 + DFS各自维护什么状态。 |
| [1268 搜索推荐系统](<LT_1268_Trie与字典检索_搜索推荐系统.md>) | 同一专题。比较「搜索推荐系统」的排序 + 前缀树与本题的前缀树 + DFS各自维护什么状态。 |
| [527 单词缩写](<LT_0527_Trie与字典检索_单词缩写.md>) | 同一专题。比较「单词缩写」的分组字典树与本题的前缀树 + DFS各自维护什么状态。 |
| [2977 转换字符串的最小成本 II](<LT_2977_Trie与字典检索_转换字符串的最小成本_II.md>) | 同一专题。比较「转换字符串的最小成本 II」的字典树 + Floyd 算法 + 记忆化搜索与本题的前缀树 + DFS各自维护什么状态。 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/concatenated-words/) · [美国站](https://leetcode.com/problems/concatenated-words/) · [中文官方正文](https://leetcode.cn/problems/concatenated-words/solutions/lian-jie-ci-by-leetcode-solution-mj4d/)

官方正文列出 方法一：字典树 + 记忆化搜索。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0472.Concatenated%20Words/README.md) · [C++2 / C++3 / Java2 / Java3 / Python2 / Python3](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/concatenated-words.md)

公司样本命中 Amazon。F 频率 8.36，B 覆盖 3.30，C 官方清单 0，T 迁移 9，E 学习成本 2。

</details>

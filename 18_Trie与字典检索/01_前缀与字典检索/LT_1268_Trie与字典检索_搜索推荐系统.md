# LT_1268_Trie与字典检索_搜索推荐系统

[Java（3 解）](<LT1268SearchSuggestionsSystem.java>) · [Python（3 解）](<lt1268_search_suggestions_system.py>) · [C++（3 解）](<LT1268SearchSuggestionsSystem.cpp>)

全局 **#0176 / 2000** · **61.25 分** · 中等 · 18_Trie与字典检索 / 01_前缀与字典检索

中国站 1268 · 美国站 1268 · Search Suggestions System · 字典树、数组、字符串、二分查找、排序、堆（优先队列）

## 题意与边界

给你一个产品数组 products 和一个字符串 searchWord ， products 数组中每个产品都是一个字符串。 

 请你设计一个推荐系统，在依次输入单词 searchWord 的每一个字母后，推荐 products 数组中前缀与 searchWord 相同的最多三个产品。如果前缀相同的可推荐产品超过三个，请按字典序返回最小的三个。 

 请你以二维列表的形式，返回在输入 searchWord 每个字母后相应的推荐产品的列表。

1 <= products.length <= 1000 
 1 <= Σ products[i].length <= 2 * 10^4 
 products[i] 中所有的字符都是小写英文字母。 
 1 <= searchWord.length <= 1000 
 searchWord 中所有字符都是小写英文字母。

输入 `[["mobile","mouse","moneypot","monitor","mousepad"],"mouse"]` → `[["mobile","moneypot","monitor"],["mobile","moneypot","monitor"],["mouse","mousepad"],["mouse","mousepad"],["mouse","mousepad"]]`

输入 `[["havana"],"havana"]` → `[["havana"],["havana"],["havana"],["havana"],["havana"],["havana"]]`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 排序 + 前缀树 | 时间复杂度 O(L log n + m)，空间复杂度 O(L)。其中 L 是 products 数组所有字符串的长度之和，而 n 和 m 分别是 products 数组的长度和 searchWord 的长度。 |
| Java 2 · Python 2 · C++ 2 | 排序 + 二分查找 | 时间: O(n log n + m * w * log N) 空间: |
| Java 3 · Python 3 · C++ 3 | 排序 + 二分查找 (Built-In Function) | 时间: O(n log n + m * w * log N) 空间: |

### 排序 + 前缀树

每多输入一个字母，要给出当前前缀下字典序最小的三个商品。商品数 $1000$，可先排序再插入前缀树，使每个节点按插入顺序最多留下三个下标，它们即该前缀的前三名。
沿 $searchWord$ 走树，把途经节点上的下标表映射回商品名。排序保证插入顺序即字典序，前缀树保证按前缀定位。

题目要求在输入 $searchWord$ 的每一个字母后，推荐 `products` 数组中前缀与 $searchWord$ 相同的最多三个产品。如果前缀相同的可推荐产品超过三个，按字典序返回最小的三个。

找前缀相同的产品，可以使用前缀树；而要返回字典序最小的三个产品，我们可以先对 `products` 数组进行排序，然后将排序后的数组下标存入前缀树中。

前缀树的每个节点维护以下信息：

- `children`：这是一个长度为 $26$ 的数组，用于存储当前节点的子节点，`children[i]` 表示当前节点的子节点中字符为 `i + 'a'` 的节点。
- `v`：这是一个数组，用于存储当前节点的子节点中的字符在 `products` 数组中的下标，最多存储三个下标。

搜索时，我们从前缀树的根节点开始，找到每一个前缀对应的下标数组，将其存入结果数组中。最后只需要将每个下标数组中的下标对应到 `products` 数组中即可。

```python
class TrieV1:
    def __init__(self):
        self.children: list[Union[TrieV1, None]] = [None] * 26
        self.v: list[int] = []

    def insert(self, w, i):
        node = self
        for c in w:
            idx = ord(c) - ord('a')
            if node.children[idx] is None:
                node.children[idx] = TrieV1()
            node = node.children[idx]
            if len(node.v) < 3:
                node.v.append(i)

    def search(self, w):
        node = self
        ans = [[] for _ in range(len(w))]
        for i, c in enumerate(w):
            idx = ord(c) - ord('a')
            if node.children[idx] is None:
                break
            node = node.children[idx]
            ans[i] = node.v
        return ans


class Solution:
    def suggestedProducts(
        self, products: list[str], searchWord: str
    ) -> list[list[str]]:
        # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
        products.sort()
        trie = TrieV1()
        for i, w in enumerate(products):
            trie.insert(w, i)
        return [[products[i] for i in v] for v in trie.search(searchWord)]
```

### 排序 + 二分查找

Once products are sorted, all products sharing a prefix form a contiguous block. Instead of scanning all products for each prefix, we use binary search to find where this block starts. Since the prefix grows character by character, the start position can only move forward, so we keep track of it across iterations.

### 排序 + 二分查找 (Built-In Function)

This approach is identical to the previous one, but uses built-in binary search functions provided by the language. Functions like `bisect_left` in Python or `lower_bound` in C++ handle the binary search logic, making the code cleaner and less error-prone.

## 手写时容易漏掉

- 每个前缀输出字典序最小三个候选。
- 确认排序对象是否直接引用输入；若已克隆，则不会改变调用方的原数组。

## 三语源码与本地验证

Java 类 `LT1268SearchSuggestionsSystem`，包名 `com.shinnlove.springall.algorithm.leetcode.trie_18.dictionary`。题目入口 `suggestedProducts`。每种语言的编号与上表一致。

`python3 run.py --id 1268 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [212 单词搜索 II](<LT_0212_Trie与字典检索_单词搜索_II.md>) | 网格路径与 Trie 节点同步推进 |
| [421 数组中两个数的最大异或值](<LT_0421_Trie与字典检索_数组中两个数的最大异或值.md>) | 二进制 Trie 每位优先走相反位以增大异或值 |
| [211 添加与搜索单词 - 数据结构设计](<LT_0211_Trie与字典检索_添加与搜索单词_-_数据结构设计.md>) | 点可以匹配任意字母，需要分支 DFS |
| [386 字典序排数](<LT_0386_Trie与字典检索_字典序排数.md>) | 迭代：输出 [1,n] 的字典序。排序全部数字为 O(n \log n \log n)。十叉树上前序遍历即字典序。   从 1 出发：能乘 10 则深入下一层；否则若个位为 9 或 v+1n 则回退，再加一到兄弟。迭代 n 次恰好枚举每个数一次 |
| [208 实现 Trie (前缀树)](<LT_0208_Trie与字典检索_实现_Trie_(前缀树).md>) | 插入查找前缀，终止标记区分完整词与前缀 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/search-suggestions-system/) · [美国站](https://leetcode.com/problems/search-suggestions-system/) · [中文官方正文](https://leetcode.cn/problems/search-suggestions-system/solutions/suo-tui-jian-xi-tong-by-leetcode-solution/)

官方正文列出 方法一：字典树、方法二：二分查找。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1268.Search%20Suggestions%20System/README.md) · [C++2 / C++3 / Java2 / Java3 / Python2 / Python3](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/search-suggestions-system.md)

公司样本命中 Google、Amazon、Meta、TikTok。F 频率 18.80，B 覆盖 12.45，C 官方清单 14.0，T 迁移 12.0，E 学习成本 4.0。

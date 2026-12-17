# LT_1268_Trie与字典检索_搜索推荐系统

[Java（3 解）](<java/LT1268SearchSuggestionsSystem.java>) · [Python（3 解）](<python/lt1268_search_suggestions_system.py>) · [C++（3 解）](<cpp/LT1268SearchSuggestionsSystem.cpp>)

全局 **#0176 / 2000** · **61.25 分** · 中等 · 18_Trie与字典检索 / 01_前缀与字典检索

中国站 1268 · 美国站 1268 · Search Suggestions System · 字典树、数组、字符串、二分查找、排序、堆（优先队列）

[中国站](https://leetcode.cn/problems/search-suggestions-system/) · [美国站](https://leetcode.com/problems/search-suggestions-system/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给你一个产品数组 products 和一个字符串 searchWord ， products 数组中每个产品都是一个字符串。

请你设计一个推荐系统，在依次输入单词 searchWord 的每一个字母后，推荐 products 数组中前缀与 searchWord 相同的最多三个产品。如果前缀相同的可推荐产品超过三个，请按字典序返回最小的三个。

请你以二维列表的形式，返回在输入 searchWord 每个字母后相应的推荐产品的列表。

1 <= products.length <= 1000
1 <= Σ products[i].length <= 2 * 10^4
products[i] 中所有的字符都是小写英文字母。
1 <= searchWord.length <= 1000
searchWord 中所有字符都是小写英文字母。

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `products = ["mobile","mouse","moneypot","monitor","mousepad"], searchWord = "mouse"` | `[["mobile","moneypot","monitor"],["mobile","moneypot","monitor"],["mouse","mousepad"],["mouse","mousepad"],["mouse","mousepad"]]` |
| 2 | `products = ["havana"], searchWord = "havana"` | `[["havana"],["havana"],["havana"],["havana"],["havana"],["havana"]]` |

输入 m 和 mo 时五件商品都匹配，字典序前三件是 mobile、moneypot 和 monitor。输入 mou 后只剩 mouse 和 mousepad，后续两步也一样。

## 03 · 先想一个直接做法

逐个生成搜索词前缀，每次遍历商品表，收集所有匹配项再排序截取前三件。

## 04 · 找到瓶颈

相邻两次查询重复匹配同一段前缀，也重复给候选排序。

## 05 · 推导算法

<details>
<summary>查看推导 · 排序 + 前缀树</summary>

每多输入一个字母，要给出当前前缀下字典序最小的三个商品。商品数 $1000$，可先排序再插入前缀树，使每个节点按插入顺序最多留下三个下标，它们即该前缀的前三名。
沿 $searchWord$ 走树，把途经节点上的下标表映射回商品名。排序保证插入顺序即字典序，前缀树保证按前缀定位。

题目要求在输入 $searchWord$ 的每一个字母后，推荐 `products` 数组中前缀与 $searchWord$ 相同的最多三个产品。如果前缀相同的可推荐产品超过三个，按字典序返回最小的三个。

找前缀相同的产品，可以使用前缀树；而要返回字典序最小的三个产品，我们可以先对 `products` 数组进行排序，然后将排序后的数组下标存入前缀树中。

前缀树的每个节点维护以下信息：

- `children`：这是一个长度为 $26$ 的数组，用于存储当前节点的子节点，`children[i]` 表示当前节点的子节点中字符为 `i + 'a'` 的节点。
- `v`：这是一个数组，用于存储当前节点的子节点中的字符在 `products` 数组中的下标，最多存储三个下标。

搜索时，我们从前缀树的根节点开始，找到每一个前缀对应的下标数组，将其存入结果数组中。最后只需要将每个下标数组中的下标对应到 `products` 数组中即可。

**对照 Java 的关键语句**

1. 每多输入一个字母，要给出当前前缀下字典序最小的三个商品。商品数 1000，可先排序再插入前缀树，使每个节点按插入顺序最多留下三个下标，它们即该前缀的前三名。 沿 searchWord 走树，把途经节点上的下标表映射回商品名。排序保证插入顺序即字典序，前缀树保证按前缀定位。
2. 样例 1 中，观察本行执行后 idx 的变化（节选）  12 → 14 → 1 → 8。
3. 直接重排 products 会改变下标对应的元素。后面若需要原下标，必须另行保留。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `products = ["mobile","mouse","moneypot","monitor","mousepad"], searchWord = "mouse"`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `products.sort()` | `products=["mobile","mouse","moneypot","monitor",…]` | `products=["mobile","moneypot","monitor","mouse",…]` |
| 计算 `ord(c)` | `c="m", w="mobile", i=0` | `109` |
| `node.v.append(i)` | `i=1, node.v=[0]` | `node.v=[0,1]` |
| 判断 `len(node.v) < 3` | `node.v=[], w="mouse", i=3` | `True` |
| `ans = [[] for _ in range(len(w))]` | `w="mouse"` | `ans=[[],[],[],[],[]]` |
| `ans[i] = node.v` | `i=0, node.v=[0,1,2]` | `ans[0]=[0,1,2]` |
| `ans[i] = node.v` | `i=4, node.v=[3,4]` | `ans[4]=[3,4]` |
| 返回 `[[products[i] for i in v] for v in trie.search(searchWord)]` | `searchWord="mouse", products[4]="mousepad", i=4` | `[["mobile","moneypot",…],["mobile","moneypot",…],…]` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

先把商品按字典序排好，再逐个插入前缀树。每个节点看到的前三个商品下标，是否恰好就是它要推荐的结果？

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **排序 + 前缀树**。

每多输入一个字母，要给出当前前缀下字典序最小的三个商品。商品数 1000，可先排序再插入前缀树，使每个节点按插入顺序最多留下三个下标，它们即该前缀的前三名。 沿 searchWord 走树，把途经节点上的下标表映射回商品名。排序保证插入顺序即字典序，前缀树保证按前缀定位。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. node、idx 满足什么条件才执行下面的操作？
2. 用 node、idx 选取正确的下标并计算本轮的值
3. 向 node.v 写入本轮所需的元素，考虑 node、i
4. node、idx 满足什么条件后可提前终止？

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Trie {
    Trie[] children = new Trie[26];
    List<Integer> v = new ArrayList<>();

    public void insert(String w, int i) {
        Trie node = this;
        for (int j = 0; j < w.length(); ++j) {
            int idx = w.charAt(j) - 'a';
            if (/* TODO 1 · node、idx 满足什么条件才执行下面的操作？ */) {
                node.children[idx] = new Trie();
            }
            node = /* TODO 2 · 用 node、idx 选取正确的下标并计算本轮的值 */;
            if (node.v.size() < 3) {
                /* TODO 3 · 向 node.v 写入本轮所需的元素，考虑 node、i */;
            }
        }
    }

    public List<Integer>[] search(String w) {
        Trie node = this;
        int n = w.length();
        List<Integer>[] ans = new List[n];
        Arrays.setAll(ans, k -> new ArrayList<>());
        for (int i = 0; i < n; ++i) {
            int idx = w.charAt(i) - 'a';
            if (/* TODO 4 · node、idx 满足什么条件后可提前终止？ */) {
                break;
            }
            node = node.children[idx];
            ans[i] = /* TODO 5 · 用 node 推导 ans[i] 的取值 */;
        }
        return ans;
    }
}

class Solution {
    public List<List<String>> suggestedProducts(String[] products, String searchWord) {
        /* TODO 6 · 将 products 排成后续扫描需要的顺序 */;
        Trie trie = new Trie();
        for (int i = 0; i < products.length; ++i) {
            trie.insert(products[i], i);
        }
        List<List<String>> ans = new ArrayList<>();
        for (List<Integer> v : trie.search(searchWord)) {
            List<String> t = new ArrayList<>();
            for (int i : v) {
                /* TODO 7 · 向 t 写入本轮所需的元素，考虑 products、i */;
            }
            /* TODO 8 · 把符合条件的值放入 ans，考虑 t */;
        }
        return ans;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 排序 + 前缀树</summary>

```java
class Trie {
    Trie[] children = new Trie[26];
    List<Integer> v = new ArrayList<>();

    public void insert(String w, int i) {
        Trie node = this;
        for (int j = 0; j < w.length(); ++j) {
            int idx = w.charAt(j) - 'a';
            if (node.children[idx] == null) {
                node.children[idx] = new Trie();
            }
            node = node.children[idx];
            if (node.v.size() < 3) {
                node.v.add(i);
            }
        }
    }

    public List<Integer>[] search(String w) {
        Trie node = this;
        int n = w.length();
        List<Integer>[] ans = new List[n];
        Arrays.setAll(ans, k -> new ArrayList<>());
        for (int i = 0; i < n; ++i) {
            int idx = w.charAt(i) - 'a';
            if (node.children[idx] == null) {
                break;
            }
            node = node.children[idx];
            ans[i] = node.v;
        }
        return ans;
    }
}

class Solution {
    public List<List<String>> suggestedProducts(String[] products, String searchWord) {
        Arrays.sort(products);
        Trie trie = new Trie();
        for (int i = 0; i < products.length; ++i) {
            trie.insert(products[i], i);
        }
        List<List<String>> ans = new ArrayList<>();
        for (List<Integer> v : trie.search(searchWord)) {
            List<String> t = new ArrayList<>();
            for (int i : v) {
                t.add(products[i]);
            }
            ans.add(t);
        }
        return ans;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT1268SearchSuggestionsSystem`，包名 `com.shinnlove.springall.algorithm.leetcode.trie_18.dictionary`。题目入口 `suggestedProducts`。各语言的实现编号见第 11 节。

`python3 run.py --id 1268 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 1268 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 每个前缀输出字典序最小三个候选。
- 确认排序对象是否直接引用输入；若已克隆，则不会改变调用方的原数组。

先把商品按字典序排好，再逐个插入前缀树。每个节点看到的前三个商品下标，是否恰好就是它要推荐的结果？

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 排序 + 前缀树 | 时间复杂度 O(L log n + m)，空间复杂度 O(L)。其中 L 是 products 数组所有字符串的长度之和，而 n 和 m 分别是 products 数组的长度和 searchWord 的长度。 |
| Java 2 · Python 2 · C++ 2 | 排序 + 二分查找 | 时间: O(n log n + m * w * log N) 空间: |
| Java 3 · Python 3 · C++ 3 | 排序 + 二分查找 (Built-In Function) | 时间: O(n log n + m * w * log N) 空间: |

## 12 · 解法与取舍

先对照 **排序 + 前缀树** 与 **排序 + 二分查找**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>排序 + 前缀树 · 补充实现</summary>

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

</details>

<details>
<summary>排序 + 二分查找</summary>

Once products are sorted, all products sharing a prefix form a contiguous block. Instead of scanning all products for each prefix, we use binary search to find where this block starts. Since the prefix grows character by character, the start position can only move forward, so we keep track of it across iterations.

</details>

<details>
<summary>排序 + 二分查找 (Built-In Function)</summary>

This approach is identical to the previous one, but uses built-in binary search functions provided by the language. Functions like `bisect_left` in Python or `lower_bound` in C++ handle the binary search logic, making the code cleaner and less error-prone.

</details>

## 13 · 面试追问

**输入某个字符后找不到子节点，后面的前缀还能重新命中吗？**

<details>
<summary>展开参考思路</summary>

不能。更长前缀必然包含已经失败的部分。可以停止向下查找，但要为剩余每个字符保留一份空结果。

</details>

## 14 · 英文回答

> I insert the sorted products into a trie and cache the first three indices at each node. Each keystroke then advances one edge.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [212 单词搜索 II](<LT_0212_Trie与字典检索_单词搜索_II.md>) | 网格路径与 Trie 节点同步推进 |
| [421 数组中两个数的最大异或值](<LT_0421_Trie与字典检索_数组中两个数的最大异或值.md>) | 二进制 Trie 每位优先走相反位以增大异或值 |
| [211 添加与搜索单词 - 数据结构设计](<LT_0211_Trie与字典检索_添加与搜索单词_-_数据结构设计.md>) | 点可以匹配任意字母，需要分支 DFS |
| [386 字典序排数](<LT_0386_Trie与字典检索_字典序排数.md>) | 迭代：输出 [1,n] 的字典序。排序全部数字为 O(n \log n \log n)。十叉树上前序遍历即字典序。   从 1 出发：能乘 10 则深入下一层；否则若个位为 9 或 v+1n 则回退，再加一到兄弟。迭代 n 次恰好枚举每个数一次 |
| [208 实现 Trie (前缀树)](<LT_0208_Trie与字典检索_实现_Trie_(前缀树).md>) | 插入查找前缀，终止标记区分完整词与前缀 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/search-suggestions-system/) · [美国站](https://leetcode.com/problems/search-suggestions-system/) · [中文官方正文](https://leetcode.cn/problems/search-suggestions-system/solutions/suo-tui-jian-xi-tong-by-leetcode-solution/)

官方正文列出 方法一：字典树、方法二：二分查找。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1200-1299/1268.Search%20Suggestions%20System/README.md) · [C++2 / C++3 / Java2 / Java3 / Python2 / Python3](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/search-suggestions-system.md)

公司样本命中 Google、Amazon、Meta、TikTok。F 频率 18.80，B 覆盖 12.45，C 官方清单 14.0，T 迁移 12.0，E 学习成本 4.0。

</details>

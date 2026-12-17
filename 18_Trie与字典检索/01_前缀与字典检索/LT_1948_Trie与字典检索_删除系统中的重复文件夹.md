# LT_1948_Trie与字典检索_删除系统中的重复文件夹

[Java（2 解）](<java/LT1948DeleteDuplicateFoldersInSystem.java>) · [Python（3 解）](<python/lt1948_delete_duplicate_folders_in_system.py>) · [C++（3 解）](<cpp/LT1948DeleteDuplicateFoldersInSystem.cpp>)

全局 **#1752 / 2000** · **20.51 分** · 困难 · 18_Trie与字典检索 / 01_前缀与字典检索

中国站 1948 · 美国站 1948 · Delete Duplicate Folders in System · 深度优先搜索、字典树、数组、哈希表、字符串、排序、哈希函数

[中国站](https://leetcode.cn/problems/delete-duplicate-folders-in-system/) · [美国站](https://leetcode.com/problems/delete-duplicate-folders-in-system/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

由于一个漏洞，文件系统中存在许多重复文件夹。给你一个二维数组 paths ，其中 paths[i] 是一个表示文件系统中第 i 个文件夹的绝对路径的数组。

例如， ["one", "two", "three"] 表示路径 "/one/two/three" 。

如果两个文件夹（不需要在同一层级）包含 非空且 相同的 子文件夹 集合 并具有相同的子文件夹结构，则认为这两个文件夹是相同文件夹。相同文件夹的根层级 不 需要相同。如果存在两个（或两个以上） 相同 文件夹，则需要将这些文件夹和所有它们的子文件夹 标记 为待删除。

例如，下面文件结构中的文件夹 "/a" 和 "/b" 相同。它们（以及它们的子文件夹）应该被 全部 标记为待删除：

/a
/a/x
/a/x/y
/a/z
/b
/b/x
/b/x/y
/b/z

然而，如果文件结构中还包含路径 "/b/w" ，那么文件夹 "/a" 和 "/b" 就不相同。注意，即便添加了新的文件夹 "/b/w" ，仍然认为 "/a/x" 和 "/b/x" 相同。

一旦所有的相同文件夹和它们的子文件夹都被标记为待删除，文件系统将会 删除 所有上述文件夹。文件系统只会执行一次删除操作。执行完这一次删除操作后，不会删除新出现的相同文件夹。

返回二维数组 ans ，该数组包含删除所有标记文件夹之后剩余文件夹的路径。路径可以按 任意顺序 返回。

1 <= paths.length <= 2 * 10^(4)
1 <= paths[i].length <= 500
1 <= paths[i][j].length <= 10
1 <= sum(paths[i][j].length) <= 2 * 10^(5)
path[i][j] 由小写英文字母组成
不会存在两个路径都指向同一个文件夹的情况
对于不在根层级的任意文件夹，其父文件夹也会包含在输入中

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `paths = [["a"],["c"],["d"],["a","b"],["c","b"],["d","a"]]` | `[["d"],["d","a"]]` |
| 2 | `paths = [["a"],["c"],["a","b"],["c","b"],["a","b","x"],["a","b","x","y"],["w"],["w","y"]]` | `[["c"],["c","b"],["a"],["a","b"]]` |

先把路径插入字典树，再 DFS 把每个结点的子树编码为排序后的字符串。

## 03 · 先想一个直接做法

两棵子树结构（含子文件夹名）相同则整棵删除。

## 04 · 找到瓶颈

路径条数与深度较大，不能两两序列化比较所有子树对。

## 05 · 推导算法

<details>
<summary>查看推导 · 字典树 + DFS</summary>

两棵子树结构（含子文件夹名）相同则整棵删除。路径条数与深度较大，不能两两序列化比较所有子树对。 先把路径插入字典树，再 DFS 把每个结点的子树编码为排序后的字符串。相同编码的结点互相标记删除。 第二次 DFS 跳过已删结点，收集仍存在的根到叶路径。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `paths = [["a"],["c"],["d"],["a","b"],["c","b"],["d","a"]]`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `self.deleted: bool = False` | — | `self.deleted=False` |
| 取一项 | `path=["a"]` | `name="a"` |
| 判断 `not node.children` | `node.children={}` | `True` |
| `node.deleted = g[s].deleted = True` | — | `node.deleted=True, g["b()"].deleted=True` |
| `path.append(name)` | `name="a", path=[]` | `path=["a"]` |
| `ans.append(path[:])` | `path=["d"], ans=[]` | `ans=[["d"]]` |
| `ans.append(path[:])` | `path=["d","a"], ans=[["d"]]` | `ans=[["d"],["d","a"]]` |
| 返回 `ans` | `paths=[["a"],["c"],["d"],["a","b"],["c","b"],…]` | `[["d"],["d","a"]]` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

两个文件夹自己名字不同，里面都只有一个叫 x 的子目录。还要比较 x 里的哪些信息，才能确认重复？

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **字典树 + DFS**。

第二次 DFS 跳过已删结点，收集仍存在的根到叶路径。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. cur、name 对应的键或元素是否应已存在？
2. 更新 cur.children 的键值映射，考虑 cur、name
3. 用 cur、name 推导 cur 的取值
4. node 满足什么条件可立即得出结果？

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Trie {
    Map<String, Trie> children;
    boolean deleted;

    public Trie() {
        children = new HashMap<>();
        deleted = false;
    }
}

class Solution {
    public List<List<String>> deleteDuplicateFolder(List<List<String>> paths) {
        Trie root = new Trie();
        for (List<String> path : paths) {
            Trie cur = root;
            for (String name : path) {
                if (/* TODO 1 · cur、name 对应的键或元素是否应已存在？ */) {
                    /* TODO 2 · 更新 cur.children 的键值映射，考虑 cur、name */;
                }
                cur = /* TODO 3 · 用 cur、name 推导 cur 的取值 */;
            }
        }

        Map<String, Trie> g = new HashMap<>();
        var dfs = new Function<Trie, String>() {
            @Override
            public String apply(Trie node) {
                if (/* TODO 4 · node 满足什么条件可立即得出结果？ */) {
                    return "";
                }
                List<String> subs = new ArrayList<>();
                for (var entry : node.children.entrySet()) {
                    /* TODO 5 · 向 subs 写入本轮所需的元素，考虑 entry */;
                }

                Collections.sort(subs);
                String s = String.join("", subs);
                if (g.containsKey(s)) {
                    node.deleted = true;
                    g.get(s).deleted = true;
                } else {
                    /* TODO 6 · 更新 g 的键值映射，考虑 s、node */;
                }
                return s;
            }
        };

        dfs.apply(root);

        List<List<String>> ans = new ArrayList<>();
        List<String> path = new ArrayList<>();
        var dfs2 = new Function<Trie, Void>() {
            @Override
            public Void apply(Trie node) {
                if (node.deleted) {
                    return null;
                }
                if (!path.isEmpty()) {
                    /* TODO 7 · 把符合条件的值放入 ans，考虑 path */;
                }
                for (Map.Entry<String, Trie> entry : node.children.entrySet()) {
                    /* TODO 8 · 向 path 写入本轮所需的元素，考虑 entry */;
                    apply(entry.getValue());
                    path.remove(path.size() - 1);
                }
                return null;
            }
        };

        dfs2.apply(root);
        return ans;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 字典树 + DFS</summary>

```java
class Trie {
    Map<String, Trie> children;
    boolean deleted;

    public Trie() {
        children = new HashMap<>();
        deleted = false;
    }
}

class Solution {
    public List<List<String>> deleteDuplicateFolder(List<List<String>> paths) {
        Trie root = new Trie();
        for (List<String> path : paths) {
            Trie cur = root;
            for (String name : path) {
                if (!cur.children.containsKey(name)) {
                    cur.children.put(name, new Trie());
                }
                cur = cur.children.get(name);
            }
        }

        Map<String, Trie> g = new HashMap<>();
        var dfs = new Function<Trie, String>() {
            @Override
            public String apply(Trie node) {
                if (node.children.isEmpty()) {
                    return "";
                }
                List<String> subs = new ArrayList<>();
                for (var entry : node.children.entrySet()) {
                    subs.add(entry.getKey() + "(" + apply(entry.getValue()) + ")");
                }

                Collections.sort(subs);
                String s = String.join("", subs);
                if (g.containsKey(s)) {
                    node.deleted = true;
                    g.get(s).deleted = true;
                } else {
                    g.put(s, node);
                }
                return s;
            }
        };

        dfs.apply(root);

        List<List<String>> ans = new ArrayList<>();
        List<String> path = new ArrayList<>();
        var dfs2 = new Function<Trie, Void>() {
            @Override
            public Void apply(Trie node) {
                if (node.deleted) {
                    return null;
                }
                if (!path.isEmpty()) {
                    ans.add(new ArrayList<>(path));
                }
                for (Map.Entry<String, Trie> entry : node.children.entrySet()) {
                    path.add(entry.getKey());
                    apply(entry.getValue());
                    path.remove(path.size() - 1);
                }
                return null;
            }
        };

        dfs2.apply(root);
        return ans;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT1948DeleteDuplicateFoldersInSystem`，包名 `com.shinnlove.springall.algorithm.leetcode.trie_18.dictionary`。题目入口 `deleteDuplicateFolder`。各语言的实现编号见第 11 节。

`python3 run.py --id 1948 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 5 组本地用例。

```sh
python3 run.py --id 1948 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

**Java 边界**　对照 `!cur.children.containsKey(name)`，选一组让条件成立的输入和一组不成立的输入，检查返回值或状态更新。

**专题自测**　只插入 apple 后，app 对应的路径已经存在，但还没有一个以此结束的单词。完整匹配需要检查终止标记。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 字典树 + DFS | 目录节点 n，签名字符串总长 S。后序编码并哈希子树，字节点排序累计至多 O(n log n) 次键比较，时间 O(S+n log n)，存储 O(S+n)，深链可使 S 达 O(n²)。 |
| Java 2 · Python 2 · C++ 2 | 排序、哈希计数 | 时间 O(n * m * l + l * tlogt + l * t^2), m is the max number of folders in a path,，空间 O(l * t^2)；时间 O(10 · \Sigma ／paths[i][j]／)，空间 O(10 · \Sigma ／paths[i][j]／) |
| Python 3 | 字典树、深度优先搜索、排序 | 时间复杂度：O(\ell· mlog m)，其中 m 是字符串的总个数，\ell≤ 10 是单个字符串的长度，题目保证 \ell· m≤ 2· 10^5。瓶颈在排序上。字符串拼接的复杂度是 O(\ell· m)。 排序：最坏情况下一个节点有 O(m) 个儿子，我们会对 O(m) 个字符串排序。会发生 O(mlog m) 次字符串比较，每次 O(\ell) 时间，所以排序的时间复杂度为 O(\ell· mlog m)。 字符串拼接：可能读者会认为当树退化成链时，代码会跑到 O((\ell· m)^2) 时间，但这是不可能的。注意题目的这句话：「对于不在根层级的任意文件夹，其父文件夹也会包含在输入中。」这意味着如果一棵树的高度是 d，那么至少要 1+2+3+…+d = O(d^2) 个字符串才能生成这棵树（可以参考示例 2），所以树的高度只有 O(√ m)。相应地，代码中的 `node.name + subTreeExpr` 会对长为 O(\ell√ m) 的字符串复制拼接 O(√ m) 次，所以时间复杂度为 O(\ell(√ m)^2) = O(\ell· m)。 空间复杂度：O(\ell· m)。 |
| C++ 3 | 字典树、排序、哈希计数 | 时间 O(10 · \Sigma ／paths[i][j]／)，空间 O(10 · \Sigma ／paths[i][j]／) |

## 12 · 解法与取舍

先对照 **字典树 + DFS** 与 **排序、哈希计数**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>字典树 + DFS · 补充实现</summary>

```python
class TrieV1:
    def __init__(self):
        self.children: Dict[str, "TrieV1"] = defaultdict(TrieV1)
        self.deleted: bool = False

class Solution:
    def deleteDuplicateFolder(self, paths: list[list[str]]) -> list[list[str]]:
        root = TrieV1()
        for path in paths:
            cur = root
            for name in path:
                if cur.children[name] is None:
                    cur.children[name] = TrieV1()
                cur = cur.children[name]

        g: Dict[str, TrieV1] = {}

        def dfs(node: TrieV1) -> str:
            if not node.children:
                return ""
            subs: list[str] = []
            for name, child in node.children.items():
                subs.append(f"{name}({dfs(child)})")
            # 按本行指定的比较顺序整理输入，后续判断依赖这个顺序。
            s = "".join(sorted(subs))
            if s in g:
                node.deleted = g[s].deleted = True
            else:
                g[s] = node
            return s

        def dfs2(node: TrieV1) -> None:
            if node.deleted:
                return
            if path:
                ans.append(path[:])
            for name, child in node.children.items():
                path.append(name)
                dfs2(child)
                path.pop()

        dfs(root)
        ans: list[list[str]] = []
        path: list[str] = []
        dfs2(root)
        return ans
```

</details>

<details>
<summary>排序、哈希计数</summary>

先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。

</details>

<details>
<summary>字典树、深度优先搜索、排序</summary>

核心思路：把相同的子树映射为相同的字符串，就能用哈希表去重了。

如何把子树转化成字符串？为了准确判断两棵子树的结构是否相同，需要做到两点：

1. 字符串需要包含子树所有节点的文件夹名。
2. 字符串要能够表达节点的父子关系。

考察树的递归过程，把向下「递」的动作用一个非字母字符表示，向上「归」的动作用另一个非字母字符表示，就可以描述一棵树的形状了（用非字母字符是为了与文件夹名区分开）。比如说，用左括号表示递，用右括号表示归。从节点 $x$ 向下递到节点 $y$，再归回 $x$，就可以表示为 $x(y)$。如果 $x$ 有两个儿子 $y$ 和 $z$（并且这两个儿子都是叶子），那么子树 $x$ 就可以表示为 $x(y)(z)$。

一般地，定义如下括号表达式：

- 对于叶子节点，设其文件夹名为 $S$，则其括号表达式就是 $S$。
- 对于任意子树 $x$，设 $x$ 的儿子为 $y_1,y_2,\ldots,y_k$，则子树 $x$ 的括号表达式为
 $$
 x\ 的文件夹名 + (子树\ y_1\ 的表达式) + (子树\ y_2\ 的表达式) + … + (子树\ y_k\ 的表达式)
 $$

</details>

<details>
<summary>字典树、排序、哈希计数</summary>

代码使用递归调用。与首解相比，省去字符排序键。 沿字符前缀进入子节点，终止标记决定当前位置是否构成完整匹配。先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。

</details>

## 13 · 面试追问

**把条件换成「609 在系统中查找重复文件」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

题面列出的相似题。对照「在系统中查找重复文件」的哈希表，观察输入条件与返回值的变化。

</details>

## 14 · 英文回答

> I’ll walk through one step of `deleteDuplicateFolder` using the Python version. With `node.children={}`, the condition `not node.children` evaluates to `True`.

> I state what one recursive call must accomplish and test the base case first. I also account for the maximum depth of the call stack.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [609 在系统中查找重复文件](<../../01_数组与哈希/01_查找与计数/LT_0609_数组与哈希_在系统中查找重复文件.md>) | 题面列出的相似题。对照「在系统中查找重复文件」的哈希表，观察输入条件与返回值的变化。 |
| [652 寻找重复的子树](<../../05_二叉树与多叉树/01_遍历与结构/LT_0652_二叉树与多叉树_寻找重复的子树.md>) | 题面列出的相似题。对照「寻找重复的子树」的后序遍历，观察输入条件与返回值的变化。 |
| [472 连接词](<LT_0472_Trie与字典检索_连接词.md>) | 同一专题。比较「连接词」的前缀树 + DFS与本题的字典树 + DFS各自维护什么状态。 |
| [1268 搜索推荐系统](<LT_1268_Trie与字典检索_搜索推荐系统.md>) | 同一专题。比较「搜索推荐系统」的排序 + 前缀树与本题的字典树 + DFS各自维护什么状态。 |
| [616 给字符串添加加粗标签](<LT_0616_Trie与字典检索_给字符串添加加粗标签.md>) | 同一专题。比较「给字符串添加加粗标签」的前缀树 + 区间合并与本题的字典树 + DFS各自维护什么状态。 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/delete-duplicate-folders-in-system/) · [美国站](https://leetcode.com/problems/delete-duplicate-folders-in-system/) · [中文官方正文](https://leetcode.cn/problems/delete-duplicate-folders-in-system/solutions/shan-chu-xi-tong-zhong-de-zhong-fu-wen-j-ic32/)

官方正文列出 方法一：子树的序列化表示、哈希表记录每一种序列化表示的出现次数、防止顺序的问题，需要进行排序、计入哈希表、如果序列化表示在哈希表中出现了超过 1 次，就需要删除。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1900-1999/1948.Delete%20Duplicate%20Folders%20in%20System/README.md) · [C++3 / Java2](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/1948.%20Delete%20Duplicate%20Folders%20in%20System) · [C++2 / Python2](https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/delete-duplicate-folders-in-system.cpp) · [Python3](https://github.com/EndlessCheng/codeforces-go/blob/ff26624540d786c5efd7aa3fbccc36e1aa1040fa/leetcode/weekly/251/d/1948.md)

公司样本命中 Google、Amazon。F 频率 2.91，B 覆盖 6.60，C 官方清单 0，T 迁移 9，E 学习成本 2。

</details>

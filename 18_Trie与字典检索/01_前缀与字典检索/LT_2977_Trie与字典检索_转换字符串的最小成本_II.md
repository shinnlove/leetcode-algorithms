# LT_2977_Trie与字典检索_转换字符串的最小成本_II

[Java（3 解）](<java/LT2977MinimumCostToConvertStringIi.java>) · [Python（3 解）](<python/lt2977_minimum_cost_to_convert_string_ii.py>) · [C++（3 解）](<cpp/LT2977MinimumCostToConvertStringIi.cpp>)

全局 **#1832 / 2000** · **19.81 分** · 困难 · 18_Trie与字典检索 / 01_前缀与字典检索

中国站 2977 · 美国站 2977 · Minimum Cost to Convert String II · 图、字典树、数组、字符串、动态规划、最短路

[中国站](https://leetcode.cn/problems/minimum-cost-to-convert-string-ii/) · [美国站](https://leetcode.com/problems/minimum-cost-to-convert-string-ii/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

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

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `source = "abcd", target = "acbe", original = ["a","b","c","c","e","d"], changed = ["b","c","b","e","b","e"], cost = [2,5,5,1,2,20]` | `28` |
| 2 | `source = "abcdefgh", target = "acdeeghh", original = ["bcd","fgh","thh"], changed = ["cde","thh","ghh"], cost = [1,3,5]` | `9` |

剩余问题是按位置切分：能匹配一对原串/目标串则付 $g[p][q]$，或单字符相等则免费前进。

## 03 · 先想一个直接做法

改写对象变成整段子串，且 $source$、 $target$ 须同步替换。

## 04 · 找到瓶颈

候选串不超过 $100$，先用字典树编号，再在编号点上 Floyd 得到任意替换代价。

## 05 · 推导算法

<details>
<summary>查看推导 · 字典树 + Floyd 算法 + 记忆化搜索</summary>

改写对象变成整段子串，且 $source$、 $target$ 须同步替换。候选串不超过 $100$，先用字典树编号，再在编号点上 Floyd 得到任意替换代价。剩余问题是按位置切分：能匹配一对原串/目标串则付 $g[p][q]$，或单字符相等则免费前进。 $dfs(i)$ 记忆化从 $i$ 切到末尾的最小代价，两指针同步走字典树。串长 $1000$，状态线性，转移与匹配长度同阶。

**对照 Java 的关键语句**

1. res 是滚动维护的历史最小值。新候选 t + dfs(j + 1) 不能改进时保留原值。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `source = "abcd", target = "acbe", original = ["a","b","c","c","e","d"], changed = ["b","c","b","e","b","e"], cost = [2,5,5,1,2,20]`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `g = [[inf] * (m << 1) for _ in range(m << 1)]` | `m=6` | `g=[[inf,inf,inf,inf,inf,…],…]` |
| `g[i][i] = 0` | `i=1` | `g[1][1]=0` |
| `g[x][y] = min(g[x][y], z)` | `y=1, g[0][1]=inf, x=0` | `g[0][1]=2` |
| `g[i][j] = g[i][k] + g[k][j]` | `j=2, g[0][1]=2, i=0` | `g[0][2]=7` |
| `res = dfs(i + 1) if source[i] == target[i] else inf` | `source[1]="b", i=1, target[1]="c"` | `res=inf` |
| `res = min(res, dfs(j + 1) + g[p.v][q.v])` | `res=inf, j=3` | `res=20` |
| `ans = dfs(0)` | — | `ans=28` |
| 返回 `-1 if ans >= inf else ans` | `source="abcd", target="acbe", cost=[2,5,5,1,2,20]` | `28` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

$dfs(i)$ 记忆化从 $i$ 切到末尾的最小代价，两指针同步走字典树。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **字典树 + Floyd 算法 + 记忆化搜索**。

res 是滚动维护的历史最小值。新候选 t + dfs(j + 1) 不能改进时保留原值。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 从 g、x、y、cost 构造候选并选取所需极值
2. g、i、k 在什么情况下应跳过本轮？
3. 从 g、i、j、k 构造候选并选取所需极值
4. 区分两种返回情况，检查 ans、inf

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Node {
    Node[] children = new Node[26];
    int v = -1;
}

class Solution {
    private final long inf = 1L << 60;
    private Node root = new Node();
    private int idx;

    private long[][] g;
    private char[] s;
    private char[] t;
    private Long[] f;

    public long minimumCost(
        String source, String target, String[] original, String[] changed, int[] cost) {
        int m = cost.length;
        g = new long[m << 1][m << 1];
        s = source.toCharArray();
        t = target.toCharArray();
        for (int i = 0; i < g.length; ++i) {
            Arrays.fill(g[i], inf);
            g[i][i] = 0;
        }
        for (int i = 0; i < m; ++i) {
            int x = insert(original[i]);
            int y = insert(changed[i]);
            g[x][y] = /* TODO 1 · 从 g、x、y、cost 构造候选并选取所需极值 */;
        }
        for (int k = 0; k < idx; ++k) {
            for (int i = 0; i < idx; ++i) {
                if (/* TODO 2 · g、i、k 在什么情况下应跳过本轮？ */) {
                    continue;
                }
                for (int j = 0; j < idx; ++j) {
                    g[i][j] = /* TODO 3 · 从 g、i、j、k 构造候选并选取所需极值 */;
                }
            }
        }
        f = new Long[s.length];
        long ans = dfs(0);
        return /* TODO 4 · 区分两种返回情况，检查 ans、inf */;
    }

    private int insert(String w) {
        Node node = root;
        for (char c : w.toCharArray()) {
            int i = c - 'a';
            if (/* TODO 5 · node、i 满足什么条件才执行下面的操作？ */) {
                node.children[i] = new Node();
            }
            node = node.children[i];
        }
        if (node.v < 0) {
            node.v = idx++;
        }
        return node.v;
    }

    private long dfs(int i) {
        if (i >= s.length) {
            return 0;
        }
        if (f[i] != null) {
            return f[i];
        }
        long res = s[i] == t[i] ? dfs(i + 1) : inf;
        Node p = root, q = root;
        for (int j = i; j < s.length; ++j) {
            p = p.children[s[j] - 'a'];
            q = q.children[t[j] - 'a'];
            if (/* TODO 6 · p、q 满足什么条件后可提前终止？ */) {
                break;
            }
            if (p.v < 0 || q.v < 0) {
                continue;
            }
            long t = g[p.v][q.v];
            if (t < inf) {
                res = /* TODO 7 · 从 res、t、j 构造候选并选取所需极值 */;
            }
        }
        return /* TODO 8 · 推导 dfs 的返回值，考虑 f、i、res */;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 字典树 + Floyd 算法 + 记忆化搜索</summary>

```java
class Node {
    Node[] children = new Node[26];
    int v = -1;
}

class Solution {
    private final long inf = 1L << 60;
    private Node root = new Node();
    private int idx;

    private long[][] g;
    private char[] s;
    private char[] t;
    private Long[] f;

    public long minimumCost(
        String source, String target, String[] original, String[] changed, int[] cost) {
        int m = cost.length;
        g = new long[m << 1][m << 1];
        s = source.toCharArray();
        t = target.toCharArray();
        for (int i = 0; i < g.length; ++i) {
            Arrays.fill(g[i], inf);
            g[i][i] = 0;
        }
        for (int i = 0; i < m; ++i) {
            int x = insert(original[i]);
            int y = insert(changed[i]);
            g[x][y] = Math.min(g[x][y], cost[i]);
        }
        for (int k = 0; k < idx; ++k) {
            for (int i = 0; i < idx; ++i) {
                if (g[i][k] >= inf) {
                    continue;
                }
                for (int j = 0; j < idx; ++j) {
                    g[i][j] = Math.min(g[i][j], g[i][k] + g[k][j]);
                }
            }
        }
        f = new Long[s.length];
        long ans = dfs(0);
        return ans >= inf ? -1 : ans;
    }

    private int insert(String w) {
        Node node = root;
        for (char c : w.toCharArray()) {
            int i = c - 'a';
            if (node.children[i] == null) {
                node.children[i] = new Node();
            }
            node = node.children[i];
        }
        if (node.v < 0) {
            node.v = idx++;
        }
        return node.v;
    }

    private long dfs(int i) {
        if (i >= s.length) {
            return 0;
        }
        if (f[i] != null) {
            return f[i];
        }
        long res = s[i] == t[i] ? dfs(i + 1) : inf;
        Node p = root, q = root;
        for (int j = i; j < s.length; ++j) {
            p = p.children[s[j] - 'a'];
            q = q.children[t[j] - 'a'];
            if (p == null || q == null) {
                break;
            }
            if (p.v < 0 || q.v < 0) {
                continue;
            }
            long t = g[p.v][q.v];
            if (t < inf) {
                res = Math.min(res, t + dfs(j + 1));
            }
        }
        return f[i] = res;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT2977MinimumCostToConvertStringIi`，包名 `com.shinnlove.springall.algorithm.leetcode.trie_18.dictionary`。题目入口 `minimumCost`。各语言的实现编号见第 11 节。

`python3 run.py --id 2977 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

```sh
python3 run.py --id 2977 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

**改错一处会怎样？** 在 Python 解法 1 中，把 `p.v < 0` 改为 `p.v <= 0`，两边相等时这个条件会从假变真。本地样例 2 的参数为 `["abcdefgh","acdeeghh",["bcd","fgh","thh"],["cde","thh","ghh"],[1,3,5]]`，修改后得到 `-1`，参考结果为 `9`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 字典树 + Floyd 算法 + 记忆化搜索 | 时间复杂度 O(m^3 + n^2 + mn)，空间复杂度 O(m^2 + mn + n)。其中 m 和 n 分别是数组 original 和 source 的长度。 |
| Java 2 · Python 2 · C++ 2 | 字典树 + Floyd 算法 + 动态规划 | 时间复杂度 O(m^3 + n^2 + mn)，空间复杂度 O(m^2 + mn + n)。其中 m 和 n 分别是数组 original 和 source 的长度。 |
| Java 3 · Python 3 · C++ 3 | 动态规划、哈希集合 | 时间 O(／original／^3 + ／source／／original／)，空间 O(／original／^2 + ／source／) |

## 12 · 解法与取舍

先对照 **字典树 + Floyd 算法 + 记忆化搜索** 与 **字典树 + Floyd 算法 + 动态规划**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>字典树 + Floyd 算法 + 记忆化搜索 · 补充实现</summary>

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

</details>

<details>
<summary>字典树 + Floyd 算法 + 动态规划</summary>

把 $source$ 整段换成 $target$ 的每一种切法是指数级的。串长可以到 $1000$，而当前字符相等时第一次递归总是落到下一位置，调用深度就是 $n$。从下标 $i$ 起的最小代价只依赖更靠后的后缀。候选串不超过 $100$，先用字典树编号，Floyd 得到任意一对的替换代价。令 $f[n]=0$，按 $i$ 从 $n-1$ 降到 $0$：字符相等则可以免费用 $f[i+1]$，同时沿字典树同步走，每对已经编号的子串再用 $f[j+1]+g[x][y]$ 更新。 $f[0]$ 仍不小于哨兵时返回 $-1$。

</details>

<details>
<summary>动态规划、哈希集合</summary>

表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。

</details>

## 13 · 面试追问

**若匹配规则允许一个字符通配，查询代价仍然只取决于词长吗？**

<details>
<summary>展开参考思路</summary>

通配位置可能需要尝试多个子节点。多个通配符会放大搜索分支，实际成本还取决于词典中存在的路径数。

</details>

## 14 · 英文回答

> I’ll walk through one step of `minimumCost` using the Python version. With `source="abcd", target="acbe", cost=[2,5,5,1,2,20]`, the expression `-1 if ans >= inf else ans` returns `28`.

> I cache each subproblem by the state that determines its answer. I count the number of distinct states separately from the work per state.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [472 连接词](<LT_0472_Trie与字典检索_连接词.md>) | 同一专题。比较「连接词」的前缀树 + DFS与本题的字典树 + Floyd 算法 + 记忆化搜索各自维护什么状态。 |
| [212 单词搜索 II](<LT_0212_Trie与字典检索_单词搜索_II.md>) | 同一专题。比较「单词搜索 II」的前缀树 + DFS与本题的字典树 + Floyd 算法 + 记忆化搜索各自维护什么状态。 |
| [1268 搜索推荐系统](<LT_1268_Trie与字典检索_搜索推荐系统.md>) | 同一专题。比较「搜索推荐系统」的排序 + 前缀树与本题的字典树 + Floyd 算法 + 记忆化搜索各自维护什么状态。 |
| [616 给字符串添加加粗标签](<LT_0616_Trie与字典检索_给字符串添加加粗标签.md>) | 同一专题。比较「给字符串添加加粗标签」的前缀树 + 区间合并与本题的字典树 + Floyd 算法 + 记忆化搜索各自维护什么状态。 |
| [648 单词替换](<LT_0648_Trie与字典检索_单词替换.md>) | 同一专题。比较「单词替换」的前缀树与本题的字典树 + Floyd 算法 + 记忆化搜索各自维护什么状态。 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/minimum-cost-to-convert-string-ii/) · [美国站](https://leetcode.com/problems/minimum-cost-to-convert-string-ii/) · [中文官方正文](https://leetcode.cn/problems/minimum-cost-to-convert-string-ii/solutions/zhuan-huan-zi-fu-chuan-de-zui-xiao-cheng-fdp8/)

官方正文列出 方法一：字典树 + Floyd 算法 + 动态规划。

[C++1 / C++2 / Java1 / Java2 / Python1 / Python2](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/2900-2999/2977.Minimum%20Cost%20to%20Convert%20String%20II/README.md) · [C++3 / Java3 / Python3](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/2977.%20Minimum%20Cost%20to%20Convert%20String%20II)

公司样本命中 Google、Amazon。F 频率 2.21，B 覆盖 6.60，C 官方清单 0，T 迁移 9，E 学习成本 2。

</details>

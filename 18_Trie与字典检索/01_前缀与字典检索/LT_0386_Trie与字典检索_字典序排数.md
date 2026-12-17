# LT_0386_Trie与字典检索_字典序排数

[Java（2 解）](<java/LT0386LexicographicalNumbers.java>) · [Python（1 解）](<python/lt0386_lexicographical_numbers.py>) · [C++（1 解）](<cpp/LT0386LexicographicalNumbers.cpp>)

全局 **#0740 / 2000** · **34.91 分** · 中等 · 18_Trie与字典检索 / 01_前缀与字典检索

中国站 386 · 美国站 386 · Lexicographical Numbers · 深度优先搜索、字典树

[中国站](https://leetcode.cn/problems/lexicographical-numbers/) · [美国站](https://leetcode.com/problems/lexicographical-numbers/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给你一个整数 n ，按字典序返回范围 [1, n] 内所有整数。

你必须设计一个时间复杂度为 O(n) 且使用 O(1) 额外空间的算法。

1 <= n <= 5 * 10^(4)

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `n = 13` | `[1,10,11,12,13,2,3,4,5,6,7,8,9]` |
| 2 | `n = 2` | `[1,2]` |

十叉树上前序遍历即字典序。

## 03 · 先想一个直接做法

输出 $[1,n]$ 的字典序。

## 04 · 找到瓶颈

排序全部数字为 $O(n log n log n)$。十叉树上前序遍历即字典序。

## 05 · 推导算法

<details>
<summary>查看推导 · 迭代</summary>

输出 $[1,n]$ 的字典序。排序全部数字为 $O(n log n log n)$。十叉树上前序遍历即字典序。
从 $1$ 出发：能乘 $10$ 则深入下一层；否则若个位为 $9$ 或 $v+1>n$ 则回退，再加一到兄弟。迭代 $n$ 次恰好枚举每个数一次。

我们首先定义一个变量 $v$，初始时 $v = 1$。然后我们从 $1$ 开始迭代，每次迭代都将 $v$ 添加到答案数组中。然后，如果 $v × 10 ≤ n$，我们将 $v$ 更新为 $v × 10$；否则，如果 $v \bmod 10 = 9$ 或者 $v + 1 > n$，我们就循环将 $v$ 除以 $10$。循环结束后，我们将 $v$ 加一。继续迭代，直到我们添加了 $n$ 个数到答案数组中。

**对照 Java 的关键语句**

1. 输出 [1,n] 的字典序。排序全部数字为 O(n \log n \log n)。十叉树上前序遍历即字典序。 从 1 出发：能乘 10 则深入下一层；否则若个位为 9 或 v+1>n 则回退，再加一到兄弟。迭代 n 次恰好枚举每个数一次。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `n = 13`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `ans = []` | — | `ans=[]` |
| `ans.append(v)` | `v=1, ans=[]` | `ans=[1]` |
| `ans.append(v)` | `v=10, ans=[1]` | `ans=[1,10]` |
| `v //= 10` | `v=13` | `v=1` |
| `ans.append(v)` | `v=4, ans=[1,10,11,12,13,2,3]` | `ans=[1,10,11,12,13,2,3,4]` |
| `v += 1` | `v=6` | `v=7` |
| `v += 1` | `v=8` | `v=9` |
| 返回 `ans` | `n=13, ans=[1,10,11,12,13,2,3,4,5,…]` | `[1,10,11,12,13,2,3,4,5,…]` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

按字典顺序，1 的后面可能是 10，而 19 后面可能是 2。何时能在末尾追加一位，何时要退回上一位？

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **迭代**。

输出 [1,n] 的字典序。排序全部数字为 O(n \log n \log n)。十叉树上前序遍历即字典序。 从 1 出发：能乘 10 则深入下一层；否则若个位为 9 或 v+1>n 则回退，再加一到兄弟。迭代 n 次恰好枚举每个数一次。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 把符合条件的值放入 ans，考虑 v
2. v、n 如何比较？注意等号归哪一侧
3. v、n 满足什么边界关系才继续循环？

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public List<Integer> lexicalOrder(int n) {
        List<Integer> ans = new ArrayList<>(n);
        int v = 1;
        for (int i = 0; i < n; ++i) {
            /* TODO 1 · 把符合条件的值放入 ans，考虑 v */;
            if (/* TODO 2 · v、n 如何比较？注意等号归哪一侧 */) {
                v *= 10;
            } else {
                while (/* TODO 3 · v、n 满足什么边界关系才继续循环？ */) {
                    v /= 10;
                }
                ++v;
            }
        }
        return ans;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 迭代</summary>

```java
class Solution {
    public List<Integer> lexicalOrder(int n) {
        List<Integer> ans = new ArrayList<>(n);
        int v = 1;
        for (int i = 0; i < n; ++i) {
            ans.add(v);
            if (v * 10 <= n) {
                v *= 10;
            } else {
                while (v % 10 == 9 || v + 1 > n) {
                    v /= 10;
                }
                ++v;
            }
        }
        return ans;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0386LexicographicalNumbers`，包名 `com.shinnlove.springall.algorithm.leetcode.trie_18.dictionary`。题目入口 `lexicalOrder`。各语言的实现编号见第 11 节。

`python3 run.py --id 386 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 386 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 迭代：输出 [1,n] 的字典序。排序全部数字为 O(n \log n \log n)。十叉树上前序遍历即字典序。   从 1 出发：能乘 10 则深入下一层；否则若个位为 9 或 v+1n 则回退，再加一到兄弟。迭代 n 次恰好枚举每个数一次。

**改错一处会怎样？** 在 Python 解法 1 中，把 `range(n)` 改为 `range(n - 1)`，循环非空时就会少处理最后一项。本地样例 2 的参数为 `[2]`，修改后得到 `[1]`，参考结果为 `[1,2]`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 迭代 | 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是给定的整数 n。 |
| Java 2 | 递归 | 按状态计：若实际展开 S 个调用、所有调用合计枚举 E 个转移，则时间 O(S+E+C)，C 为容器操作、复制及字符串处理的总成本；调用深度 D，活跃表项及缓冲 M，辅助 O(D+M)。该补充实现未单独核实仅用输入长度表示的紧界。 |

## 12 · 解法与取舍

先对照 **迭代** 与 **递归**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>迭代 · 补充实现</summary>

```python
class Solution:
    def lexicalOrder(self, n: int) -> list[int]:
        ans = []
        v = 1
        for _ in range(n):
            ans.append(v)
            if v * 10 <= n:
                v *= 10
            else:
                while v % 10 == 9 or v + 1 > n:
                    v //= 10
                v += 1
        return ans
```

</details>

<details>
<summary>递归</summary>

递归参数保存本次分支的状态，返回值或回溯负责把该分支贡献带回上一层。

</details>

## 13 · 面试追问

**把条件换成「211 添加与搜索单词 - 数据结构设计」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

点可以匹配任意字母，需要分支 DFS

</details>

## 14 · 英文回答

> I’ll walk through one step of `lexicalOrder` using the Python version. Starting from `v=13`, the update `v //= 10` gives `v=1`.

> I share common prefixes in a trie and distinguish reaching a node from reaching the end of a stored key.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [211 添加与搜索单词 - 数据结构设计](<LT_0211_Trie与字典检索_添加与搜索单词_-_数据结构设计.md>) | 点可以匹配任意字母，需要分支 DFS |
| [616 给字符串添加加粗标签](<LT_0616_Trie与字典检索_给字符串添加加粗标签.md>) | 前缀树 + 区间合并：从字符串每个起点沿Trie匹配，收集所有命中区间。起点扫描使区间天然按左端点排序；重叠或首尾相邻都必须合并，再统一插入加粗标签 |
| [421 数组中两个数的最大异或值](<LT_0421_Trie与字典检索_数组中两个数的最大异或值.md>) | 二进制 Trie 每位优先走相反位以增大异或值 |
| [208 实现 Trie (前缀树)](<LT_0208_Trie与字典检索_实现_Trie_(前缀树).md>) | 同属「Trie与字典检索_前缀与字典检索比较」，对照题的主解为按字符建 Trie 节点。 |
| [212 单词搜索 II](<LT_0212_Trie与字典检索_单词搜索_II.md>) | 同属「Trie与字典检索_前缀与字典检索比较」，对照题的主解为前缀树 + DFS。 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/lexicographical-numbers/) · [美国站](https://leetcode.com/problems/lexicographical-numbers/) · [中文官方正文](https://leetcode.cn/problems/lexicographical-numbers/solutions/zi-dian-xu-pai-shu-by-leetcode-solution-98mz/)

官方正文列出 方法一：深度优先搜索。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0300-0399/0386.Lexicographical%20Numbers/README.md) · [Java2](https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0301_0400/s0386_lexicographical_numbers/Solution.java)

公司样本命中 Google、Amazon、Meta。F 频率 15.01，B 覆盖 9.90，C 官方清单 0.0，T 迁移 6.0，E 学习成本 4.0。

</details>

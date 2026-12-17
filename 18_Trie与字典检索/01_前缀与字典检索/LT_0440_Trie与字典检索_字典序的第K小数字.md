# LT_0440_Trie与字典检索_字典序的第K小数字

[Java（2 解）](<java/LT0440KThSmallestInLexicographicalOrder.java>) · [Python（3 解）](<python/lt0440_k_th_smallest_in_lexicographical_order.py>) · [C++（3 解）](<cpp/LT0440KThSmallestInLexicographicalOrder.cpp>)

全局 **#1103 / 2000** · **28.31 分** · 困难 · 18_Trie与字典检索 / 01_前缀与字典检索

中国站 440 · 美国站 440 · K-th Smallest in Lexicographical Order · 字典树

[中国站](https://leetcode.cn/problems/k-th-smallest-in-lexicographical-order/) · [美国站](https://leetcode.com/problems/k-th-smallest-in-lexicographical-order/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给定整数 n 和 k ，返回 [1, n] 中字典序第 k 小的数字。

1 <= k <= n <= 10^(9)

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `n = 13, k = 2` | `10` |
| 2 | `n = 1, k = 1` | `1` |

在当前前缀 $curr$ 上统计子树大小：把 $[curr,curr+1)$ 逐层乘 $10$ 并与 $n$ 取交。

## 03 · 先想一个直接做法

$n$ 可达 $10^9$，不能列出再排序。

## 04 · 找到瓶颈

字典序对应一棵十叉子树：结点 $x$ 的孩子是 $10x,\ldots,10x+9$（不超过 $n$）。

## 05 · 推导算法

<details>
<summary>查看推导 · 字典树计数 + 贪心构造</summary>

$n$ 可达 $10^9$，不能列出再排序。字典序对应一棵十叉子树：结点 $x$ 的孩子是 $10x,\ldots,10x+9$（不超过 $n$）。 在当前前缀 $curr$ 上统计子树大小：把 $[curr,curr+1)$ 逐层乘 $10$ 并与 $n$ 取交。若子树大小 $≤ k$，则整棵跳过并 $curr{+}1$；否则进入孩子 $curr× 10$ 且 $k$ 减一（消耗前缀本身）。 先把 $k$ 减一表示从 $1$ 出发已选中当前前缀。按层计数避免枚举子树中的每个整数。

**对照 Java 的关键语句**

1. 边界自测  令 k 恰好等于 0，不会进入循环体。若改变比较符号，最小反例是什么？
2. 样例 1 中，观察本行执行后 cnt 的变化（节选）  1 → 5。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `n = 13, k = 2`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `curr = 1` | — | `curr=1` |
| `k -= 1` | `k=2` | `k=1` |
| `cnt += min(n - curr + 1, next - curr)` | `cnt=0, n=13, curr=1` | `cnt=1` |
| `next, curr = (next * 10, curr * 10)` | `next=2, curr=1` | `next=20, curr=10` |
| `count` 返回 | `curr=100, cnt=5` | `5` |
| `cnt = count(curr)` | `curr=1` | `cnt=5` |
| `curr *= 10` | `curr=1` | `curr=10` |
| 返回 `curr` | `n=13, k=0, curr=10` | `10` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

若子树大小 $≤ k$，则整棵跳过并 $curr{+}1$；否则进入孩子 $curr× 10$ 且 $k$ 减一（消耗前缀本身）。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **字典树计数 + 贪心构造**。

边界自测  令 k 恰好等于 0，不会进入循环体。若改变比较符号，最小反例是什么？

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. k 满足什么边界关系才继续循环？
2. k、cnt 如何比较？注意等号归哪一侧
3. 用 curr 计算本题要求的返回值
4. 从 n、curr、next 构造候选并选取所需极值

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    private int n;

    public int findKthNumber(int n, int k) {
        this.n = n;
        long curr = 1;
        --k;
        while (/* TODO 1 · k 满足什么边界关系才继续循环？ */) {
            int cnt = count(curr);
            if (/* TODO 2 · k、cnt 如何比较？注意等号归哪一侧 */) {
                k -= cnt;
                ++curr;
            } else {
                --k;
                curr *= 10;
            }
        }
        return /* TODO 3 · 用 curr 计算本题要求的返回值 */;
    }

    public int count(long curr) {
        long next = curr + 1;
        long cnt = 0;
        while (curr <= n) {
            cnt += /* TODO 4 · 从 n、curr、next 构造候选并选取所需极值 */;
            next *= 10;
            curr *= 10;
        }
        return /* TODO 5 · 推导 count 的返回值，考虑 cnt */;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 字典树计数 + 贪心构造</summary>

```java
class Solution {
    private int n;

    public int findKthNumber(int n, int k) {
        this.n = n;
        long curr = 1;
        --k;
        while (k > 0) {
            int cnt = count(curr);
            if (k >= cnt) {
                k -= cnt;
                ++curr;
            } else {
                --k;
                curr *= 10;
            }
        }
        return (int) curr;
    }

    public int count(long curr) {
        long next = curr + 1;
        long cnt = 0;
        while (curr <= n) {
            cnt += Math.min(n - curr + 1, next - curr);
            next *= 10;
            curr *= 10;
        }
        return (int) cnt;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0440KThSmallestInLexicographicalOrder`，包名 `com.shinnlove.springall.algorithm.leetcode.trie_18.dictionary`。题目入口 `findKthNumber`。各语言的实现编号见第 11 节。

`python3 run.py --id 440 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 440 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

**改错一处会怎样？** 在 Python 解法 1 中，把 `curr = 1` 改为 `curr = 0`，这一个初值或标记值会影响后续处理。本地样例 2 的参数为 `[1,1]`，修改后得到 `0`，参考结果为 `1`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 字典树计数 + 贪心构造 | 时间复杂度 O(log^2 n)，空间复杂度 O(1)。 |
| Java 2 · Python 2 · C++ 2 | 枚举所有候选 | 时间: O(n log n) 空间: O(n) |
| Python 3 · C++ 3 | 前缀和 | 时间 O(logn * logn)，空间 O(logn) |

## 12 · 解法与取舍

先对照 **字典树计数 + 贪心构造** 与 **枚举所有候选**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>字典树计数 + 贪心构造 · 补充实现</summary>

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

</details>

<details>
<summary>枚举所有候选</summary>

The simplest approach converts all numbers from `1` to `n` into strings and sorts them lexicographically. In lexicographical order, "10" comes before "2" because '1' < '2'. After sorting, we simply return the `k`-th element. This is straightforward but inefficient for large `n`.

</details>

<details>
<summary>前缀和</summary>

完整实现位于本题的 Python 文件。返回处 `return findKthNumberHelper(n, k, 0, 0)[0]` 给出了这一版最终取值的位置。

</details>

## 13 · 面试追问

**若匹配规则允许一个字符通配，查询代价仍然只取决于词长吗？**

<details>
<summary>展开参考思路</summary>

通配位置可能需要尝试多个子节点。多个通配符会放大搜索分支，实际成本还取决于词典中存在的路径数。

</details>

## 14 · 英文回答

> I’ll walk through one step of `findKthNumber` using the Python version. With `n=13, k=0, curr=10`, the expression `curr` returns `10`.

> I identify what each counter or key represents. I use a small case to check exactly when a new occurrence changes the result.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [208 实现 Trie (前缀树)](<LT_0208_Trie与字典检索_实现_Trie_(前缀树).md>) | 同一专题。比较「实现 Trie (前缀树)」的按字符建 Trie 节点与本题的字典树计数 + 贪心构造各自维护什么状态。 |
| [212 单词搜索 II](<LT_0212_Trie与字典检索_单词搜索_II.md>) | 同一专题。比较「单词搜索 II」的前缀树 + DFS与本题的字典树计数 + 贪心构造各自维护什么状态。 |
| [211 添加与搜索单词 - 数据结构设计](<LT_0211_Trie与字典检索_添加与搜索单词_-_数据结构设计.md>) | 同一专题。比较「添加与搜索单词 - 数据结构设计」的题解实现与本题的字典树计数 + 贪心构造各自维护什么状态。 |
| [1268 搜索推荐系统](<LT_1268_Trie与字典检索_搜索推荐系统.md>) | 同一专题。比较「搜索推荐系统」的排序 + 前缀树与本题的字典树计数 + 贪心构造各自维护什么状态。 |
| [421 数组中两个数的最大异或值](<LT_0421_Trie与字典检索_数组中两个数的最大异或值.md>) | 同一专题。比较「数组中两个数的最大异或值」的前缀树与本题的字典树计数 + 贪心构造各自维护什么状态。 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/k-th-smallest-in-lexicographical-order/) · [美国站](https://leetcode.com/problems/k-th-smallest-in-lexicographical-order/) · [中文官方正文](https://leetcode.cn/problems/k-th-smallest-in-lexicographical-order/solutions/zi-dian-xu-de-di-kxiao-shu-zi-by-leetcod-bfy0/)

官方正文列出 方法一：字典树思想。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0440.K-th%20Smallest%20in%20Lexicographical%20Order/README.md) · [C++2 / Java2 / Python2](https://github.com/neetcode-gh/leetcode/blob/e3ba7727bd2bfefa0f3ba7970c9663f95c884cf4/articles/k-th-smallest-in-lexicographical-order.md) · [C++3 / Python3](https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/k-th-smallest-in-lexicographical-order.cpp)

公司样本命中 Google、Amazon、TikTok。F 频率 11.16，B 覆盖 9.15，C 官方清单 0，T 迁移 6，E 学习成本 2。

</details>

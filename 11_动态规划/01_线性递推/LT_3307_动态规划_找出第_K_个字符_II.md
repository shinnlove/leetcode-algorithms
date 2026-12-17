# LT_3307_动态规划_找出第_K_个字符_II

[Java（2 解）](<java/LT3307FindTheKThCharacterInStringGameIi.java>) · [Python（2 解）](<python/lt3307_find_the_k_th_character_in_string_game_ii.py>) · [C++（2 解）](<cpp/LT3307FindTheKThCharacterInStringGameIi.cpp>)

全局 **#1944 / 2000** · **18.76 分** · 困难 · 11_动态规划 / 01_线性递推

中国站 3307 · 美国站 3307 · Find the K-th Character in String Game II · 位运算、递归、数学

[中国站](https://leetcode.cn/problems/find-the-k-th-character-in-string-game-ii/) · [美国站](https://leetcode.com/problems/find-the-k-th-character-in-string-game-ii/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

Alice 和 Bob 正在玩一个游戏。最初，Alice 有一个字符串 word = "a" 。

给定一个 正整数 k 和一个整数数组 operations ，其中 operations[i] 表示第 i 次操作的 类型 。

现在 Bob 将要求 Alice 按顺序执行 所有 操作：

如果 operations[i] == 0 ，将 word 的一份 副本追加 到它自身。
如果 operations[i] == 1 ，将 word 中的每个字符 更改 为英文字母表中的 下一个 字符来生成一个新字符串，并将其 追加 到原始的 word 。例如，对 "c" 进行操作生成 "cd" ，对 "zb" 进行操作生成 "zbac" 。

在执行所有操作后，返回 word 中第 k 个字符的值。

注意 ，在第二种类型的操作中，字符 'z' 可以变成 'a' 。

1 <= k <= 10^(14)
1 <= operations.length <= 100
operations[i] 可以是 0 或 1。
输入保证在执行所有操作后， word 至少有 k 个字符。

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `k = 5, operations = [0,0,0]` | `"a"` |
| 2 | `k = 10, operations = [0,1,0,1]` | `"b"` |

留意样例 1。第 10 节会用同一组输入，验证一处容易写错的细节。

## 03 · 先想一个直接做法

$k ≤ 10^{14}$，不能再像 I 那样构造字符串。每次操作使长度翻倍，第 $k$ 个字符由若干次「是否后移一位」决定。

## 04 · 找到瓶颈

先找到刚超过 $k$ 的长度 $n=2^i$，再沿操作逆序回溯：若 $k$ 落在后半段，则它来自前半对应位置，并按 $operations[i-1]$ 决定是否累加 $1$，同时把 $k$ 映射回前半。

## 05 · 推导算法

<details>
<summary>查看推导 · 递推</summary>

$k ≤ 10^{14}$，不能再像 I 那样构造字符串。每次操作使长度翻倍，第 $k$ 个字符由若干次「是否后移一位」决定。 先找到刚超过 $k$ 的长度 $n=2^i$，再沿操作逆序回溯：若 $k$ 落在后半段，则它来自前半对应位置，并按 $operations[i-1]$ 决定是否累加 $1$，同时把 $k$ 映射回前半。 直到长度为 $1$，累加量对 $26$ 取模即得字母。回溯次数为 $O(log k)$。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `k = 5, operations = [0,0,0]`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `n *= 2` | `n=1` | `n=2` |
| `i += 1` | `i=0` | `i=1` |
| `i += 1` | `i=2` | `i=3` |
| 判断 `k > n // 2` | `k=5, n=8, operations=[0,0,0]` | `True` |
| `k -= n // 2` | `k=5, n=8` | `k=1` |
| `i -= 1` | `i=3` | `i=2` |
| `i -= 1` | `i=2` | `i=1` |
| 返回 `chr(d % 26 + ord('a'))` | `k=1, operations=[0,0,0], d=0` | `"a"` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

每次操作都让长度翻倍。若第 k 个字符在新增的后半段，它对应上一轮的哪个位置？字母变过吗？

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **递推**。

直到长度为 $1$，累加量对 $26$ 取模即得字母。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. n、k 满足什么边界关系才继续循环？
2. k、n 如何比较？注意等号归哪一侧
3. 用 n 计算这一轮的贡献
4. 用 d 计算本题要求的返回值

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public char kthCharacter(long k, int[] operations) {
        long n = 1;
        int i = 0;
        while (/* TODO 1 · n、k 满足什么边界关系才继续循环？ */) {
            n *= 2;
            ++i;
        }
        int d = 0;
        while (n > 1) {
            if (/* TODO 2 · k、n 如何比较？注意等号归哪一侧 */) {
                k -= /* TODO 3 · 用 n 计算这一轮的贡献 */;
                d += operations[i - 1];
            }
            n /= 2;
            --i;
        }
        return /* TODO 4 · 用 d 计算本题要求的返回值 */;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 递推</summary>

```java
class Solution {
    public char kthCharacter(long k, int[] operations) {
        long n = 1;
        int i = 0;
        while (n < k) {
            n *= 2;
            ++i;
        }
        int d = 0;
        while (n > 1) {
            if (k > n / 2) {
                k -= n / 2;
                d += operations[i - 1];
            }
            n /= 2;
            --i;
        }
        return (char) ('a' + (d % 26));
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT3307FindTheKThCharacterInStringGameIi`，包名 `com.shinnlove.springall.algorithm.leetcode.dp_11.linear`。题目入口 `kthCharacter`。各语言的实现编号见第 11 节。

`python3 run.py --id 3307 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 3307 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

**改错一处会怎样？** 在 Python 解法 1 中，把 `d = 0` 改为 `d = 1`，这一个初值或标记值会影响后续处理。本地样例 1 的参数为 `[5,[0,0,0]]`，修改后得到 `"b"`，参考结果为 `"a"`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 递推 | 时间复杂度 O(log k)，空间复杂度 O(1)。 |
| Java 2 · C++ 2 | 位集合实现 | 时间 O(log k)，空间 O(1) |
| Python 2 | 状态压缩 | 时间 O(logr) = O(1)，空间 O(1) |

## 12 · 解法与取舍

先对照 **递推** 与 **位集合实现**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>递推 · 补充实现</summary>

```python
class Solution:
    def kthCharacter(self, k: int, operations: list[int]) -> str:
        n, i = 1, 0
        while n < k:
            n *= 2
            i += 1
        d = 0
        while n > 1:
            if k > n // 2:
                k -= n // 2
                d += operations[i - 1]
            n //= 2
            i -= 1
        return chr(d % 26 + ord("a"))
```

</details>

<details>
<summary>位集合实现</summary>

代码使用位集合。 完整实现位于本题的 Java 文件。返回处 `return (char) ('a' + increases % 26)` 给出了这一版最终取值的位置。

</details>

<details>
<summary>状态压缩</summary>

完整实现位于本题的 Python 文件。返回处 `return chr(ord('a')+result)` 给出了这一版最终取值的位置。

</details>

## 13 · 面试追问

**什么时候可以只保留两个历史值？**

<details>
<summary>展开参考思路</summary>

先看转移依赖。如果每一步只依赖前两项，且无需回溯完整路径，就可用滚动变量保留这两项。

</details>

## 14 · 英文回答

> I’ll walk through one step of `kthCharacter` using the Python version. With `k=5, n=8, operations=[0,0,0]`, the condition `k > n // 2` evaluates to `True`.

> I define a state for each smaller problem and start with the base cases. I choose the evaluation order so every dependency is ready before I use it.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [509 斐波那契数](<LT_0509_动态规划_斐波那契数.md>) | 同一专题。比较「斐波那契数」的递推与本题的递推各自维护什么状态。 |
| [70 爬楼梯](<LT_0070_动态规划_爬楼梯.md>) | 同一专题。比较「爬楼梯」的递推与本题的递推各自维护什么状态。 |
| [338 比特位计数](<LT_0338_动态规划_比特位计数.md>) | 同一专题。比较「比特位计数」的位运算与本题的递推各自维护什么状态。 |
| [1137 第 N 个泰波那契数](<LT_1137_动态规划_第_N_个泰波那契数.md>) | 同一专题。比较「第 N 个泰波那契数」的动态规划与本题的递推各自维护什么状态。 |
| [396 旋转函数](<LT_0396_动态规划_旋转函数.md>) | 同一专题。比较「旋转函数」的题解实现与本题的递推各自维护什么状态。 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/find-the-k-th-character-in-string-game-ii/) · [美国站](https://leetcode.com/problems/find-the-k-th-character-in-string-game-ii/) · [中文官方正文](https://leetcode.cn/problems/find-the-k-th-character-in-string-game-ii/solutions/zhao-chu-di-k-ge-zi-fu-ii-by-leetcode-so-kx1d/)

官方正文列出 方法一：迭代、方法二：数学。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3300-3399/3307.Find%20the%20K-th%20Character%20in%20String%20Game%20II/README.md) · [C++2 / Java2](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/3307.%20Find%20the%20K-th%20Character%20in%20String%20Game%20II) · [Python2](https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-the-k-th-character-in-string-game-ii.cpp)

公司样本命中 Google、Amazon。F 频率 4.16，B 覆盖 6.60，C 官方清单 0，T 迁移 6，E 学习成本 2。

</details>

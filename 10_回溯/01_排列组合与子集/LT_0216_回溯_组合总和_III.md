# LT_0216_回溯_组合总和_III

[Java（3 解）](<java/LT0216CombinationSumIII.java>) · [Python（3 解）](<python/lt0216_combination_sum_iii.py>) · [C++（3 解）](<cpp/LT0216CombinationSumIII.cpp>)

全局 **#0362 / 2000** · **47.78 分** · 中等 · 10_回溯 / 01_排列组合与子集

中国站 216 · 美国站 216 · Combination Sum III · 数组、回溯

[中国站](https://leetcode.cn/problems/combination-sum-iii/) · [美国站](https://leetcode.com/problems/combination-sum-iii/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

找出所有相加之和为 n 的 k 个数的组合，且满足下列条件：

只使用数字1到9
每个数字 最多使用一次

返回 所有可能的有效组合的列表 。该列表不能包含相同的组合两次，组合可以以任何顺序返回。

2 <= k <= 9
1 <= n <= 60

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `k = 3, n = 7` | `[[1,2,4]]` |
| 2 | `k = 3, n = 9` | `[[1,2,6],[1,3,5],[2,3,4]]` |

函数 $dfs(i,s)$ 表示当前考虑到 $i$、剩余和为 $s$，选 $i$ 则递归 $dfs(i+1,s-i)$，否则 $dfs(i+1,s)$。

## 03 · 先想一个直接做法

从 $1$ 到 $9$ 中选 $k$ 个数使其和为 $n$，全集很小，可以全部枚举。

## 04 · 找到瓶颈

按数字递增决策“选或不选”，并在剩余和、已选个数或数字越界时剪枝。

## 05 · 推导算法

<details>
<summary>查看推导 · 剪枝 + 回溯（两种方式）</summary>

从 $1$ 到 $9$ 中选 $k$ 个数使其和为 $n$，全集很小，可以全部枚举。按数字递增决策“选或不选”，并在剩余和、已选个数或数字越界时剪枝。
函数 $dfs(i,s)$ 表示当前考虑到 $i$、剩余和为 $s$，选 $i$ 则递归 $dfs(i+1,s-i)$，否则 $dfs(i+1,s)$。

我们设计一个函数 $dfs(i, s)$，表示当前枚举到数字 $i$，还剩下和为 $s$ 的数字需要枚举，当前搜索路径为 $t$，答案为 $ans$。

函数 $dfs(i, s)$ 的执行逻辑如下：

方式一：

- 如果 $s = 0$，且当前搜索路径 $t$ 的长度为 $k$，说明找到了一组答案，将 $t$ 加入 $ans$ 中，然后返回。
- 如果 $i \gt 9$ 或者 $i \gt s$ 或者当前搜索路径 $t$ 的长度大于 $k$，说明当前搜索路径不可能是答案，直接返回。
- 否则，我们可以选择将数字 $i$ 加入搜索路径 $t$ 中，然后继续搜索，即执行 $dfs(i + 1, s - i)$，搜索完成后，将 $i$ 从搜索路径 $t$ 中移除；我们也可以选择不将数字 $i$ 加入搜索路径 $t$ 中，直接执行 $dfs(i + 1, s)$。

**对照 Java 的关键语句**

1. 从 1 到 9 中选 k 个数使其和为 n，全集很小，可以全部枚举。按数字递增决策“选或不选”，并在剩余和、已选个数或数字越界时剪枝。 函数 dfs(i,s) 表示当前考虑到 i、剩余和为 s，选 i 则递归 dfs(i+1,s-i)，否则 dfs(i+1,s)。
2. 保存当前路径的快照。若只把共享对象放入结果，后面撤销选择会连已保存的答案也改掉。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `k = 3, n = 7`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `ans = []` | — | `ans=[]` |
| `t.append(i)` | `i=1, t=[]` | `t=[1]` |
| `ans.append(t[:])` | `t=[1,2,4], ans=[]` | `ans=[[1,2,4]]` |
| 判断 `s == 0` | `s=0, i=7` | `True` |
| `t.pop()` | `t=[2]` | `t=[]` |
| 判断 `i > 9 or i > s or len(t) >= k` | `i=5, s=3, t=[4]` | `True` |
| 判断 `i > 9 or i > s or len(t) >= k` | `i=8, s=7, t=[]` | `True` |
| 返回 `ans` | `k=3, n=7, ans=[[1,2,4]]` | `[[1,2,4]]` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

限定 1..9 且恰好 K 个数。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **剪枝 + 回溯（两种方式）**。

从 1 到 9 中选 k 个数使其和为 n，全集很小，可以全部枚举。按数字递增决策“选或不选”，并在剩余和、已选个数或数字越界时剪枝。 函数 dfs(i,s) 表示当前考虑到 i、剩余和为 s，选 i 则递归 dfs(i+1,s-i)，否则 dfs(i+1,s)。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 根据本轮选择，构造 dfs 的下一层参数
2. t、k 何时可以把当前候选收入答案？
3. 将当前选择收入 ans，思考是否需要复制

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    private List<List<Integer>> ans = new ArrayList<>();
    private List<Integer> t = new ArrayList<>();
    private int k;

    public List<List<Integer>> combinationSum3(int k, int n) {
        this.k = k;
        /* TODO 1 · 根据本轮选择，构造 dfs 的下一层参数 */;
        return ans;
    }

    private void dfs(int i, int s) {
        if (s == 0) {
            if (/* TODO 2 · t、k 何时可以把当前候选收入答案？ */) {
                /* TODO 3 · 将当前选择收入 ans，思考是否需要复制 */;
            }
            return;
        }
        if (i > 9 || i > s || t.size() >= k) {
            return;
        }
        t.add(i);
        dfs(i + 1, s - i);
        t.remove(t.size() - 1);
        dfs(i + 1, s);
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 剪枝 + 回溯（两种方式）</summary>

```java
class Solution {
    private List<List<Integer>> ans = new ArrayList<>();
    private List<Integer> t = new ArrayList<>();
    private int k;

    public List<List<Integer>> combinationSum3(int k, int n) {
        this.k = k;
        dfs(1, n);
        return ans;
    }

    private void dfs(int i, int s) {
        if (s == 0) {
            if (t.size() == k) {
                ans.add(new ArrayList<>(t));
            }
            return;
        }
        if (i > 9 || i > s || t.size() >= k) {
            return;
        }
        t.add(i);
        dfs(i + 1, s - i);
        t.remove(t.size() - 1);
        dfs(i + 1, s);
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0216CombinationSumIII`，包名 `com.shinnlove.springall.algorithm.leetcode.backtracking_10.combinations`。题目入口 `combinationSum3`。各语言的实现编号见第 11 节。

`python3 run.py --id 216 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

```sh
python3 run.py --id 216 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 限定 1..9 且恰好 K 个数。
- 辅助空间包含递归栈；链状树或深搜索的高度可达到输入规模，不能一律写成 O(log n)。

**改错一处会怎样？** 在 Python 解法 1 中，把 `i > s` 改为 `i >= s`，两边相等时这个条件会从假变真。本地样例 1 的参数为 `[3,7]`，修改后得到 `[]`，参考结果为 `[[1,2,4]]`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 剪枝 + 回溯（两种方式） | Java 时间复杂度 O(2^9 · 9)，空间复杂度 O(k)。 ／ Python 时间复杂度 O(k × C_9^k)，空间复杂度 O(k)。 ／ C++ 时间复杂度 O(2^9 · 9)，空间复杂度 O(k)。 |
| Java 2 · Python 2 · C++ 2 | 二进制枚举 | 时间复杂度 O(2^9 · 9)，空间复杂度 O(k)。 |
| Java 3 | 位运算 | 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。 |
| Python 3 · C++ 3 | 逐项维护状态 | 时间 O(k * C(n, k))，空间 O(k) |

## 12 · 解法与取舍

先对照 **剪枝 + 回溯（两种方式）** 与 **二进制枚举**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>剪枝 + 回溯（两种方式） · 补充实现</summary>

```python
class Solution:
    def combinationSum3(self, k: int, n: int) -> list[list[int]]:
        def dfs(i: int, s: int):
            if s == 0:
                if len(t) == k:
                    ans.append(t[:])
                return
            if i > 9 or i > s or len(t) >= k:
                return
            t.append(i)
            dfs(i + 1, s - i)
            t.pop()
            dfs(i + 1, s)

        ans = []
        t = []
        dfs(1, n)
        return ans
```

</details>

<details>
<summary>二进制枚举</summary>

回溯依赖递归栈。 $1$ 到 $9$ 只有 $2^9$ 个子集，可用长度为 $9$ 的二进制掩码枚举。
若掩码中 $1$ 的个数为 $k$ 且对应数字之和为 $n$，则收集该子集。

我们可以用一个长度为 $9$ 的二进制整数表示数字 $1$ 到 $9$ 的选取情况，其中二进制整数的第 $i$ 位表示数字 $i + 1$ 是否被选取，如果第 $i$ 位为 $1$，则表示数字 $i + 1$ 被选取，否则表示数字 $i + 1$ 没有被选取。

我们在 $0, 2^9)$ 范围内枚举二进制整数，对于当前枚举到的二进制整数 $mask$，如果 $mask$ 的二进制表示中 $1$ 的个数为 $k$，且 $mask$ 的二进制表示中 $1$ 所对应的数字之和为 $n$，则说明 $mask$ 对应的数字选取方案是一组答案。我们将 $mask$ 对应的数字选取方案加入答案即可。

相似题目：

- [39. 组合总和
- 40. 组合总和 II
- 77. 组合

</details>

<details>
<summary>位运算</summary>

完整实现位于本题的 Java 文件。返回处 `return` 给出了这一版最终取值的位置。

</details>

<details>
<summary>逐项维护状态</summary>

完整实现位于本题的 Python 文件。返回处 `return` 给出了这一版最终取值的位置。

</details>

## 13 · 面试追问

**把条件换成「40 组合总和 II」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

每个位置只能用一次，且需要重复值去重

</details>

## 14 · 英文回答

> I’ll walk through one step of `combinationSum3` using the Python version. With `s=0, i=7`, the condition `s == 0` evaluates to `True`.

> I build the result one choice at a time and stop as soon as a partial choice cannot work. I keep sibling branches independent.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [40 组合总和 II](<LT_0040_回溯_组合总和_II.md>) | 每个位置只能用一次，且需要重复值去重 |
| [17 电话号码的字母组合](<LT_0017_回溯_电话号码的字母组合.md>) | 每位选择对应字母，按位置递归 |
| [47 全排列 II](<LT_0047_回溯_全排列_II.md>) | 输入可重复，排序后跳过同层等值分支 |
| [39 组合总和](<LT_0039_回溯_组合总和.md>) | 候选可重复使用，递归继续从当前下标 |
| [784 字母大小写全排列](<../03_构造枚举与剪枝/LT_0784_回溯_字母大小写全排列.md>) | 只对字母分出大小写分支 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/combination-sum-iii/) · [美国站](https://leetcode.com/problems/combination-sum-iii/) · [中文官方正文](https://leetcode.cn/problems/combination-sum-iii/solutions/zu-he-zong-he-iii-by-leetcode-solution/)

官方正文列出 方法一：二进制（子集）枚举、方法二：组合枚举。

[C++1 / C++2 / Java1 / Java2 / Python1 / Python2](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0200-0299/0216.Combination%20Sum%20III/README.md) · [Java3](https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g0201_0300/s0216_combination_sum_iii/Solution.java) · [C++3 / Python3](https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/combination-sum-iii.cpp)

公司样本命中 Google、Amazon。F 频率 11.18，B 覆盖 6.60，C 官方清单 14.0，T 迁移 12.0，E 学习成本 4.0。

</details>

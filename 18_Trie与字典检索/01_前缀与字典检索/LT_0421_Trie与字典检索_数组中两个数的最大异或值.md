# LT_0421_Trie与字典检索_数组中两个数的最大异或值

[Java（3 解）](<java/LT0421MaximumXorOfTwoNumbersInAnArray.java>) · [Python（3 解）](<python/lt0421_maximum_xor_of_two_numbers_in_an_array.py>) · [C++（3 解）](<cpp/LT0421MaximumXorOfTwoNumbersInAnArray.cpp>)

全局 **#0489 / 2000** · **41.72 分** · 中等 · 18_Trie与字典检索 / 01_前缀与字典检索

中国站 421 · 美国站 421 · Maximum XOR of Two Numbers in an Array · 位运算、字典树、数组、哈希表

[中国站](https://leetcode.cn/problems/maximum-xor-of-two-numbers-in-an-array/) · [美国站](https://leetcode.com/problems/maximum-xor-of-two-numbers-in-an-array/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给你一个整数数组 nums ，返回 nums[i] XOR nums[j] 的最大运算结果，其中 0 ≤ i ≤ j < n 。

1 <= nums.length <= 2 * 10^(5)
0 <= nums[i] <= 2^(31) - 1

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `nums = [3,10,5,25,2,8]` | `28` |
| 2 | `nums = [14,70,53,83,49,91,36,80,92,51,66,70]` | `127` |

异或希望从高位起尽量取相反位。

## 03 · 先想一个直接做法

两两求异或最大值是 $O(n^2)$， $n$ 可达 $2× 10^5$。

## 04 · 找到瓶颈

$31$ 位足够覆盖题目范围。

## 05 · 推导算法

<details>
<summary>查看推导 · 前缀树</summary>

两两求异或最大值是 $O(n^2)$， $n$ 可达 $2× 10^5$。异或希望从高位起尽量取相反位。
把每个数按二进制从高到低插入前缀树，查询 $x$ 时优先走向相反位，才能在该位得到 $1$。 $31$ 位足够覆盖题目范围。
先插入再建查询，或边插边查均可；对每个 $x$ 在树中走一遍，相当于在已插入的数里找最大异或对象。

题目是求两个元素的异或最大值，可以从最高位开始考虑。

我们把数组中的每个元素 $x$ 看作一个 $32$ 位的 $01$ 串，按二进制从高位到低位的顺序，插入前缀树（最低位为叶子节点）。

搜索 $x$ 时，尽量走相反的 $01$ 字符指针的策略，因为异或运算的法则是相同得 $0$，不同得 $1$，所以我们尽可能往与 $x$ 当前位相反的字符方向走，才能得到能和 $x$ 产生最大异或值的结果。

**对照 Java 的关键语句**

1. 样例 1 中，观察本行执行后 ans 的变化（节选）  8 → 9 → 8 → 12。
2. ans 是滚动维护的历史最大值。新候选 trie.search(x) 不能改进时保留原值。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `nums = [3,10,5,25,2,8]`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| 计算 `x >> i` | `x=3, i=30` | `0` |
| 判断 `node.children[v] is None` | `v=0, x=3` | `True` |
| `v = x >> i & 1` | `x=3, i=1` | `v=1` |
| 判断 `node.children[v] is None` | `v=1, x=10` | `True` |
| `ans \|= 1 << i` | `ans=0, i=4` | `ans=16` |
| `search` 返回 | `x=3, ans=26` | `26` |
| `ans \|= 1 << i` | `ans=0, i=4` | `ans=16` |
| 返回 `max((trie.search(x) for x in nums))` | `nums=[3,10,5,25,2,8], x=8` | `28` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

二进制 Trie 每位优先走相反位以增大异或值。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **前缀树**。

样例 1 中，观察本行执行后 ans 的变化（节选）  8 → 9 → 8 → 12。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. node、v 满足什么条件才执行下面的操作？
2. 用 i 构造位运算表达式
3. 用 node、v 构造位运算表达式
4. 用 node、v 选取正确的下标并计算本轮的值

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Trie {
    private Trie[] children = new Trie[2];

    public Trie() {
    }

    public void insert(int x) {
        Trie node = this;
        for (int i = 30; i >= 0; --i) {
            int v = x >> i & 1;
            if (/* TODO 1 · node、v 满足什么条件才执行下面的操作？ */) {
                node.children[v] = new Trie();
            }
            node = node.children[v];
        }
    }

    public int search(int x) {
        Trie node = this;
        int ans = 0;
        for (int i = 30; i >= 0; --i) {
            int v = x >> i & 1;
            if (node.children[v ^ 1] != null) {
                ans |= /* TODO 2 · 用 i 构造位运算表达式 */;
                node = /* TODO 3 · 用 node、v 构造位运算表达式 */;
            } else {
                node = /* TODO 4 · 用 node、v 选取正确的下标并计算本轮的值 */;
            }
        }
        return ans;
    }
}

class Solution {
    public int findMaximumXOR(int[] nums) {
        Trie trie = new Trie();
        int ans = 0;
        for (int x : nums) {
            /* TODO 5 · 向 trie 写入本轮所需的元素，考虑 x */;
            ans = /* TODO 6 · 从 ans、trie、x 构造候选并选取所需极值 */;
        }
        return ans;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 前缀树</summary>

```java
class Trie {
    private Trie[] children = new Trie[2];

    public Trie() {
    }

    public void insert(int x) {
        Trie node = this;
        for (int i = 30; i >= 0; --i) {
            int v = x >> i & 1;
            if (node.children[v] == null) {
                node.children[v] = new Trie();
            }
            node = node.children[v];
        }
    }

    public int search(int x) {
        Trie node = this;
        int ans = 0;
        for (int i = 30; i >= 0; --i) {
            int v = x >> i & 1;
            if (node.children[v ^ 1] != null) {
                ans |= 1 << i;
                node = node.children[v ^ 1];
            } else {
                node = node.children[v];
            }
        }
        return ans;
    }
}

class Solution {
    public int findMaximumXOR(int[] nums) {
        Trie trie = new Trie();
        int ans = 0;
        for (int x : nums) {
            trie.insert(x);
            ans = Math.max(ans, trie.search(x));
        }
        return ans;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0421MaximumXorOfTwoNumbersInAnArray`，包名 `com.shinnlove.springall.algorithm.leetcode.trie_18.dictionary`。题目入口 `findMaximumXOR`。各语言的实现编号见第 11 节。

`python3 run.py --id 421 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 421 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 二进制 Trie 每位优先走相反位以增大异或值。

**改错一处会怎样？** 在 Python 解法 1 中，把 `max((trie.search(x) for x in nums))` 改为 `min((trie.search(x) for x in nums))`，这里需要保留较大的候选值。本地样例 1 的参数为 `[[3,10,5,25,2,8]]`，修改后得到 `17`，参考结果为 `28`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 前缀树 | 时间复杂度 O(n log M)，空间复杂度 O(n log M)。其中 n 是数组 nums 的长度，而 M 是数组中元素的最大值。 |
| Java 2 · Python 2 · C++ 2 | Bit 字典树 | 时间 O(nlog_2(max(nums)))，空间 O(n) |
| Java 3 | 字典树、位掩码、哈希表 | 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。 |
| Python 3 | 字典树、位运算 | 时间 O(nlogr), r = max(nums)，空间 O(t) |
| C++ 3 | 哈希集合、位运算 | 时间 O(nlogr), r = max(nums)，空间 O(n) |

## 12 · 解法与取舍

先对照 **前缀树** 与 **Bit 字典树**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>前缀树 · 补充实现</summary>

```python
class TrieV1:
    __slots__ = ("children",)

    def __init__(self):
        self.children: list[TrieV1 | None] = [None, None]

    def insert(self, x: int):
        node = self
        for i in range(30, -1, -1):
            v = x >> i & 1
            if node.children[v] is None:
                node.children[v] = TrieV1()
            node = node.children[v]

    def search(self, x: int) -> int:
        node = self
        ans = 0
        for i in range(30, -1, -1):
            v = x >> i & 1
            if node.children[v ^ 1]:
                ans |= 1 << i
                node = node.children[v ^ 1]
            else:
                node = node.children[v]
        return ans

class Solution:
    def findMaximumXOR(self, nums: list[int]) -> int:
        trie = TrieV1()
        for x in nums:
            trie.insert(x)
        return max(trie.search(x) for x in nums)
```

</details>

<details>
<summary>Bit 字典树</summary>

表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。

</details>

<details>
<summary>字典树、位掩码、哈希表</summary>

沿字符前缀进入子节点，终止标记决定当前位置是否构成完整匹配。表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。

</details>

<details>
<summary>字典树、位运算</summary>

沿字符前缀进入子节点，终止标记决定当前位置是否构成完整匹配。

</details>

<details>
<summary>哈希集合、位运算</summary>

代码使用前缀或后缀表、哈希集合。与首解相比，省去位集合。 表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。

</details>

## 13 · 面试追问

**把条件换成「1268 搜索推荐系统」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

每个前缀输出字典序最小三个候选

</details>

## 14 · 英文回答

> I’ll walk through one step of `findMaximumXOR` using the Python version. With `v=0, x=3`, the condition `node.children[v] is None` evaluates to `True`.

> I follow the characters from the root. Reaching a prefix and reaching a complete word may require different checks.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [1268 搜索推荐系统](<LT_1268_Trie与字典检索_搜索推荐系统.md>) | 每个前缀输出字典序最小三个候选 |
| [386 字典序排数](<LT_0386_Trie与字典检索_字典序排数.md>) | 迭代：输出 [1,n] 的字典序。排序全部数字为 O(n \log n \log n)。十叉树上前序遍历即字典序。   从 1 出发：能乘 10 则深入下一层；否则若个位为 9 或 v+1n 则回退，再加一到兄弟。迭代 n 次恰好枚举每个数一次 |
| [212 单词搜索 II](<LT_0212_Trie与字典检索_单词搜索_II.md>) | 网格路径与 Trie 节点同步推进 |
| [211 添加与搜索单词 - 数据结构设计](<LT_0211_Trie与字典检索_添加与搜索单词_-_数据结构设计.md>) | 点可以匹配任意字母，需要分支 DFS |
| [616 给字符串添加加粗标签](<LT_0616_Trie与字典检索_给字符串添加加粗标签.md>) | 前缀树 + 区间合并：从字符串每个起点沿Trie匹配，收集所有命中区间。起点扫描使区间天然按左端点排序；重叠或首尾相邻都必须合并，再统一插入加粗标签 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/maximum-xor-of-two-numbers-in-an-array/) · [美国站](https://leetcode.com/problems/maximum-xor-of-two-numbers-in-an-array/) · [中文官方正文](https://leetcode.cn/problems/maximum-xor-of-two-numbers-in-an-array/solutions/shu-zu-zhong-liang-ge-shu-de-zui-da-yi-h-n9m9/)

官方正文列出 方法一：哈希表、将所有的 pre^k(a_j) 放入哈希表中、方法二：字典树。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0421.Maximum%20XOR%20of%20Two%20Numbers%20in%20an%20Array/README.md) · [C++2 / Java2 / Python2](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/421.%20Maximum%20XOR%20of%20Two%20Numbers%20in%20an%20Array) · [Java3](https://github.com/liweiwei1419/LeetCode-Solutions-in-Good-Style/blob/acc8661338cc7c1ae067915fb16079a9e3e66847/23-trie/0421-maximum-xor-of-two-numbers-in-an-array/src/Solution.java) · [C++3 / Python3](https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/maximum-xor-of-two-numbers-in-an-array.cpp)

公司样本命中 Google、Amazon、Meta。F 频率 15.82，B 覆盖 9.90，C 官方清单 0.0，T 迁移 12.0，E 学习成本 4.0。

</details>

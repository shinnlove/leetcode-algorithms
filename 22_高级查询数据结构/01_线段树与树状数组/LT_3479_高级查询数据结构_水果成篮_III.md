# LT_3479_高级查询数据结构_水果成篮_III

[Java（2 解）](<java/LT3479FruitsIntoBasketsIii.java>) · [Python（2 解）](<python/lt3479_fruits_into_baskets_iii.py>) · [C++（2 解）](<cpp/LT3479FruitsIntoBasketsIii.cpp>)

全局 **#1402 / 2000** · **23.57 分** · 中等 · 22_高级查询数据结构 / 01_线段树与树状数组

中国站 3479 · 美国站 3479 · Fruits Into Baskets III · 线段树、数组、二分查找、有序集合

[中国站](https://leetcode.cn/problems/fruits-into-baskets-iii/) · [美国站](https://leetcode.com/problems/fruits-into-baskets-iii/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给你两个长度为 n 的整数数组， fruits 和 baskets ，其中 fruits[i] 表示第 i 种水果的 数量 ， baskets[j] 表示第 j 个篮子的 容量 。

你需要对 fruits 数组从左到右按照以下规则放置水果：

每种水果必须放入第一个 容量大于等于 该水果数量的 最左侧可用篮子 中。
每个篮子只能装 一种 水果。
如果一种水果 无法放入 任何篮子，它将保持 未放置 。

返回所有可能分配完成后，剩余未放置的水果种类的数量。

给你两个长度为 n 的整数数组， fruits 和 baskets ，其中 fruits[i] 表示第 i 种水果的 数量 ， baskets[j] 表示第 j 个篮子的 容量 。

你需要对 fruits 数组从左到右按照以下规则放置水果：

每种水果必须放入第一个 容量大于等于 该水果数量的 最左侧可用篮子 中。
每个篮子只能装 一种 水果。
如果一种水果 无法放入 任何篮子，它将保持 未放置 。

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `fruits = [4,2,5], baskets = [3,5,4]` | `1` |
| 2 | `fruits = [3,6,1], baskets = [6,4,7]` | `0` |

留意样例 1。第 10 节会用同一组输入，验证一处容易写错的细节。

## 03 · 先想一个直接做法

规则与 II 相同，但 $n$ 更大，双重循环不再可行。每次仍要「最左的容量 $≥ x$ 的篮子」。

## 04 · 找到瓶颈

线段树维护区间最大容量，便可在树上向左优先下降，一次查出最左合法下标。

## 05 · 推导算法

<details>
<summary>查看推导 · 线段树二分</summary>

规则与 II 相同，但 $n$ 更大，双重循环不再可行。每次仍要「最左的容量 $≥ x$ 的篮子」。 线段树维护区间最大容量，便可在树上向左优先下降，一次查出最左合法下标。 找到后把该叶改成 $0$ 表示占用；整棵树最大值仍小于 $x$ 则该水果无法放置。

**对照 Java 的关键语句**

1. 样例 1 中，观察本行执行后 mid 的变化（节选）  2 → 1。
2. 边界自测  令 i 恰好等于 mid，仍会进入这一分支。若改变比较符号，最小反例是什么？

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `fruits = [4,2,5], baskets = [3,5,4]`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `mid = l + r >> 1` | `l=1, r=3` | `mid=2` |
| 判断 `l == r` | `l=1, r=1, u=4` | `True` |
| 判断 `l == r` | `l=2, r=2, u=5` | `True` |
| 判断 `l == r` | `l=2, r=2, u=5` | `True` |
| 判断 `self.tr[u << 1] >= v` | `u=1, v=2, l=1` | `True` |
| 判断 `i <= mid` | `i=1, mid=2, u=1` | `True` |
| `ans += 1` | `ans=0` | `ans=1` |
| 返回 `ans` | `fruits=[4,2,5], baskets=[3,5,4], ans=1` | `1` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

找到后把该叶改成 $0$ 表示占用；整棵树最大值仍小于 $x$ 则该水果无法放置。

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **线段树二分**。

样例 1 中，观察本行执行后 mid 的变化（节选）  2 → 1。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 用 nums、l 选取正确的下标并计算本轮的值
2. 确定进入 build 的下一组参数，留意 u、l、mid
3. 确定进入 modify 的下一组参数，留意 u、l、mid
4. 确定进入 modify 的下一组参数，留意 u、mid、r

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class SegmentTree {
    int[] nums;
    int[] tr;

    public SegmentTree(int[] nums) {
        this.nums = nums;
        int n = nums.length;
        this.tr = new int[n << 2];
        build(1, 1, n);
    }

    public void build(int u, int l, int r) {
        if (l == r) {
            tr[u] = /* TODO 1 · 用 nums、l 选取正确的下标并计算本轮的值 */;
            return;
        }
        int mid = (l + r) >> 1;
        /* TODO 2 · 确定进入 build 的下一组参数，留意 u、l、mid */;
        build(u << 1 | 1, mid + 1, r);
        pushup(u);
    }

    public void modify(int u, int l, int r, int i, int v) {
        if (l == r) {
            tr[u] = v;
            return;
        }
        int mid = (l + r) >> 1;
        if (i <= mid) {
            /* TODO 3 · 确定进入 modify 的下一组参数，留意 u、l、mid */;
        } else {
            /* TODO 4 · 确定进入 modify 的下一组参数，留意 u、mid、r */;
        }
        pushup(u);
    }

    public int query(int u, int l, int r, int v) {
        if (tr[u] < v) {
            return -1;
        }
        if (l == r) {
            return l;
        }
        int mid = (l + r) >> 1;
        if (tr[u << 1] >= v) {
            return /* TODO 5 · 补全递归参数和返回值，考虑 u、l、mid、v */;
        }
        return query(u << 1 | 1, mid + 1, r, v);
    }

    public void pushup(int u) {
        tr[u] = /* TODO 6 · 从 tr、u 构造候选并选取所需极值 */;
    }
}

class Solution {
    public int numOfUnplacedFruits(int[] fruits, int[] baskets) {
        SegmentTree tree = new SegmentTree(baskets);
        int n = baskets.length;
        int ans = 0;
        for (int x : fruits) {
            int i = tree.query(1, 1, n, x);
            if (/* TODO 7 · i 如何比较？注意等号归哪一侧 */) {
                ans++;
            } else {
                /* TODO 8 · 补全 modify 调用，确定 n、i 的传参方式 */;
            }
        }
        return ans;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 线段树二分</summary>

```java
class SegmentTree {
    int[] nums;
    int[] tr;

    public SegmentTree(int[] nums) {
        this.nums = nums;
        int n = nums.length;
        this.tr = new int[n << 2];
        build(1, 1, n);
    }

    public void build(int u, int l, int r) {
        if (l == r) {
            tr[u] = nums[l - 1];
            return;
        }
        int mid = (l + r) >> 1;
        build(u << 1, l, mid);
        build(u << 1 | 1, mid + 1, r);
        pushup(u);
    }

    public void modify(int u, int l, int r, int i, int v) {
        if (l == r) {
            tr[u] = v;
            return;
        }
        int mid = (l + r) >> 1;
        if (i <= mid) {
            modify(u << 1, l, mid, i, v);
        } else {
            modify(u << 1 | 1, mid + 1, r, i, v);
        }
        pushup(u);
    }

    public int query(int u, int l, int r, int v) {
        if (tr[u] < v) {
            return -1;
        }
        if (l == r) {
            return l;
        }
        int mid = (l + r) >> 1;
        if (tr[u << 1] >= v) {
            return query(u << 1, l, mid, v);
        }
        return query(u << 1 | 1, mid + 1, r, v);
    }

    public void pushup(int u) {
        tr[u] = Math.max(tr[u << 1], tr[u << 1 | 1]);
    }
}

class Solution {
    public int numOfUnplacedFruits(int[] fruits, int[] baskets) {
        SegmentTree tree = new SegmentTree(baskets);
        int n = baskets.length;
        int ans = 0;
        for (int x : fruits) {
            int i = tree.query(1, 1, n, x);
            if (i < 0) {
                ans++;
            } else {
                tree.modify(1, 1, n, i, 0);
            }
        }
        return ans;
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT3479FruitsIntoBasketsIii`，包名 `com.shinnlove.springall.algorithm.leetcode.advanced_22.segment`。题目入口 `numOfUnplacedFruits`。各语言的实现编号见第 11 节。

`python3 run.py --id 3479 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

```sh
python3 run.py --id 3479 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

**改错一处会怎样？** 在 Python 解法 1 中，把 `ans = 0` 改为 `ans = 1`，这一个初值或标记值会影响后续处理。本地样例 1 的参数为 `[[4,2,5],[3,5,4]]`，修改后得到 `2`，参考结果为 `1`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 线段树二分 | 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为 baskets 的长度。 |
| Java 2 | 省去二分定位、线段树的实现 | 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。 |
| Python 2 · C++ 2 | 线段树, 二分查找 | 时间 O(nlogn)，空间 O(n) |

## 12 · 解法与取舍

先对照 **线段树二分** 与 **省去二分定位、线段树的实现**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>线段树二分 · 补充实现</summary>

```python
class SegmentTreeV1:
    __slots__ = ["nums", "tr"]

    def __init__(self, nums):
        self.nums = nums
        n = len(nums)
        self.tr = [0] * (n << 2)
        self.build(1, 1, n)

    def build(self, u, l, r):
        if l == r:
            self.tr[u] = self.nums[l - 1]
            return
        mid = (l + r) >> 1
        self.build(u << 1, l, mid)
        self.build(u << 1 | 1, mid + 1, r)
        self.pushup(u)

    def modify(self, u, l, r, i, v):
        if l == r:
            self.tr[u] = v
            return
        mid = (l + r) >> 1
        if i <= mid:
            self.modify(u << 1, l, mid, i, v)
        else:
            self.modify(u << 1 | 1, mid + 1, r, i, v)
        self.pushup(u)

    def query(self, u, l, r, v):
        if self.tr[u] < v:
            return -1
        if l == r:
            return l
        mid = (l + r) >> 1
        if self.tr[u << 1] >= v:
            return self.query(u << 1, l, mid, v)
        return self.query(u << 1 | 1, mid + 1, r, v)

    def pushup(self, u):
        self.tr[u] = max(self.tr[u << 1], self.tr[u << 1 | 1])

class Solution:
    def numOfUnplacedFruits(self, fruits: list[int], baskets: list[int]) -> int:
        tree = SegmentTreeV1(baskets)
        n = len(baskets)
        ans = 0
        for x in fruits:
            i = tree.query(1, 1, n, x)
            if i < 0:
                ans += 1
            else:
                tree.modify(1, 1, n, i, 0)
        return ans
```

</details>

<details>
<summary>省去二分定位、线段树的实现</summary>

与首解相比，省去二分定位、线段树。 完整实现位于本题的 Java 文件。返回处 `return ans` 给出了这一版最终取值的位置。

</details>

<details>
<summary>线段树, 二分查找</summary>

完整实现位于本题的 Python 文件。返回处 `return result` 给出了这一版最终取值的位置。

</details>

## 13 · 面试追问

**把条件换成「3161 物块放置查询」，原来的状态和更新顺序还能沿用吗？**

<details>
<summary>展开参考思路</summary>

题面列出的相似题。对照「物块放置查询」的树状数组 + 有序集合，观察输入条件与返回值的变化。

</details>

## 14 · 英文回答

> I’ll walk through one step of `numOfUnplacedFruits` using the Python version. With `l=1, r=1, u=4`, the condition `l == r` evaluates to `True`.

> I keep track of which candidates are still possible. Each comparison must narrow the search even when only two candidates remain.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [3161 物块放置查询](<LT_3161_高级查询数据结构_物块放置查询.md>) | 题面列出的相似题。对照「物块放置查询」的树状数组 + 有序集合，观察输入条件与返回值的变化。 |
| [2426 满足不等式的数对数目](<LT_2426_高级查询数据结构_满足不等式的数对数目.md>) | 同一专题。比较「满足不等式的数对数目」的树状数组与本题的线段树二分各自维护什么状态。 |
| [2031 1 比 0 多的子数组个数](<LT_2031_高级查询数据结构_1_比_0_多的子数组个数.md>) | 同一专题。比较「1 比 0 多的子数组个数」的前缀和 + 树状数组与本题的线段树二分各自维护什么状态。 |
| [218 天际线问题](<LT_0218_高级查询数据结构_天际线问题.md>) | 同一专题。比较「天际线问题」的Merge 排序与本题的线段树二分各自维护什么状态。 |
| [2940 找到 Alice 和 Bob 可以相遇的建筑](<LT_2940_高级查询数据结构_找到_Alice_和_Bob_可以相遇的建筑.md>) | 同一专题。比较「找到 Alice 和 Bob 可以相遇的建筑」的树状数组与本题的线段树二分各自维护什么状态。 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/fruits-into-baskets-iii/) · [美国站](https://leetcode.com/problems/fruits-into-baskets-iii/) · [中文官方正文](https://leetcode.cn/problems/fruits-into-baskets-iii/solutions/shui-guo-cheng-lan-iii-by-leetcode-solut-zlvd/)

官方正文列出 方法一：分块、方法二：线段树 + 二分。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3479.Fruits%20Into%20Baskets%20III/README.md) · [Java2](https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3401_3500/s3479_fruits_into_baskets_iii/Solution.java) · [C++2 / Python2](https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/fruits-into-baskets-iii.cpp)

公司样本命中 Google、Amazon。F 频率 6.97，B 覆盖 6.60，C 官方清单 0，T 迁移 6，E 学习成本 4。

</details>

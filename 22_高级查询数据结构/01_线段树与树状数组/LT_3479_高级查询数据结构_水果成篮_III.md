# LT_3479_高级查询数据结构_水果成篮_III

[Java（2 解）](<LT3479FruitsIntoBasketsIii.java>) · [Python（2 解）](<lt3479_fruits_into_baskets_iii.py>) · [C++（2 解）](<LT3479FruitsIntoBasketsIii.cpp>)

全局 **#1402 / 2000** · **23.57 分** · 中等 · 22_高级查询数据结构 / 01_线段树与树状数组

中国站 3479 · 美国站 3479 · Fruits Into Baskets III · 线段树、数组、二分查找、有序集合

## 题意与边界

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

输入 `[[4,2,5],[3,5,4]]` → `1`

输入 `[[3,6,1],[6,4,7]]` → `0`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 线段树二分 | 时间复杂度 O(n log n)，空间复杂度 O(n)。其中 n 为 baskets 的长度。 |
| Java 2 | 省去二分定位、线段树的实现 | 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。 |
| Python 2 · C++ 2 | 线段树, 二分查找 | 时间 O(nlogn)，空间 O(n) |

### 线段树二分

规则与 II 相同，但 $n$ 更大，双重循环不再可行。每次仍要「最左的容量 $≥ x$ 的篮子」。 线段树维护区间最大容量，便可在树上向左优先下降，一次查出最左合法下标。 找到后把该叶改成 $0$ 表示占用；整棵树最大值仍小于 $x$ 则该水果无法放置。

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

### 省去二分定位、线段树的实现

与首解相比，省去二分定位、线段树。 完整实现位于本题的 Java 文件。返回处 `return ans` 给出了这一版最终取值的位置。

### 线段树, 二分查找

完整实现位于本题的 Python 文件。返回处 `return result` 给出了这一版最终取值的位置。

## 三语源码与本地验证

Java 类 `LT3479FruitsIntoBasketsIii`，包名 `com.shinnlove.springall.algorithm.leetcode.advanced_22.segment`。题目入口 `numOfUnplacedFruits`。每种语言的编号与上表一致。

`python3 run.py --id 3479 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 2 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [3161 物块放置查询](<LT_3161_高级查询数据结构_物块放置查询.md>) | 题面列出的相似题。对照「物块放置查询」的树状数组 + 有序集合，观察输入条件与返回值的变化。 |
| [2426 满足不等式的数对数目](<LT_2426_高级查询数据结构_满足不等式的数对数目.md>) | 同一专题。比较「满足不等式的数对数目」的树状数组与本题的线段树二分各自维护什么状态。 |
| [2031 1 比 0 多的子数组个数](<LT_2031_高级查询数据结构_1_比_0_多的子数组个数.md>) | 同一专题。比较「1 比 0 多的子数组个数」的前缀和 + 树状数组与本题的线段树二分各自维护什么状态。 |
| [218 天际线问题](<LT_0218_高级查询数据结构_天际线问题.md>) | 同一专题。比较「天际线问题」的Merge 排序与本题的线段树二分各自维护什么状态。 |
| [2940 找到 Alice 和 Bob 可以相遇的建筑](<LT_2940_高级查询数据结构_找到_Alice_和_Bob_可以相遇的建筑.md>) | 同一专题。比较「找到 Alice 和 Bob 可以相遇的建筑」的树状数组与本题的线段树二分各自维护什么状态。 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/fruits-into-baskets-iii/) · [美国站](https://leetcode.com/problems/fruits-into-baskets-iii/) · [中文官方正文](https://leetcode.cn/problems/fruits-into-baskets-iii/solutions/shui-guo-cheng-lan-iii-by-leetcode-solut-zlvd/)

官方正文列出 方法一：分块、方法二：线段树 + 二分。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/3400-3499/3479.Fruits%20Into%20Baskets%20III/README.md) · [Java2](https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g3401_3500/s3479_fruits_into_baskets_iii/Solution.java) · [C++2 / Python2](https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/fruits-into-baskets-iii.cpp)

公司样本命中 Google、Amazon。F 频率 6.97，B 覆盖 6.60，C 官方清单 0，T 迁移 6，E 学习成本 4。

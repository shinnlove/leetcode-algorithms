# LT_0532_二分查找_数组中的_k-diff_数对

[Java（2 解）](<java/LT0532KDiffPairsInAnArray.java>) · [Python（3 解）](<python/lt0532_k_diff_pairs_in_an_array.py>) · [C++（3 解）](<cpp/LT0532KDiffPairsInAnArray.cpp>)

全局 **#1044 / 2000** · **29.62 分** · 中等 · 04_二分查找 / 01_有序查找与边界

中国站 532 · 美国站 532 · K-diff Pairs in an Array · 数组、哈希表、双指针、二分查找、排序

[中国站](https://leetcode.cn/problems/k-diff-pairs-in-an-array/) · [美国站](https://leetcode.com/problems/k-diff-pairs-in-an-array/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给你一个整数数组 nums 和一个整数 k ，请你在数组中找出 不同的 k-diff 数对，并返回不同的 k-diff 数对 的数目。

k-diff 数对定义为一个整数对 (nums[i], nums[j]) ，并满足下述全部条件：

0 <= i, j < nums.length
i != j
|nums[i] - nums[j]| == k

注意 ， |val| 表示 val 的绝对值。

1 <= nums.length <= 10^(4)
-10^(7) <= nums[i] <= 10^(7)
0 <= k <= 10^(7)

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `nums = [3,1,4,1,5], k = 2` | `2` |
| 2 | `nums = [1,2,3,4,5], k = 1` | `4` |

$k$ 固定，查找是期望常数。

## 03 · 先想一个直接做法

统计满足 $|a-b|=k$ 的不同数对（值不同，与下标无关）。枚举所有下标对是 $O(n^2)$。

## 04 · 找到瓶颈

一边遍历一边把已见过的值放入集合：若 $x-k$ 或 $x+k$ 已出现，则把较小元加入答案集合，避免同一数对重复计数。

## 05 · 推导算法

<details>
<summary>查看推导 · 哈希表</summary>

统计满足 $|a-b|=k$ 的不同数对（值不同，与下标无关）。枚举所有下标对是 $O(n^2)$。
一边遍历一边把已见过的值放入集合：若 $x-k$ 或 $x+k$ 已出现，则把较小元加入答案集合，避免同一数对重复计数。 $k$ 固定，查找是期望常数。

由于 $k$ 是一个定值，我们可以用一个哈希表 $ans$ 记录数对的较小值，就能够确定较大的值。最后返回 $ans$ 的大小作为答案。

遍历数组 $nums$，当前遍历到的数 $x$，我们用哈希表 $vis$ 记录此前遍历到的所有数字。若 $x-k$ 在 $vis$ 中，则将 $x-k$ 添加至 $ans$；若 $x+k$ 在 $vis$ 中，则将 $x$ 添加至 $ans$。然后我们将 $x$ 添加至 $vis$。继续遍历数组 $nums$ 直至遍历结束。

最后返回 $ans$ 的大小作为答案。

**对照 Java 的关键语句**

1. 统计满足 |a-b|=k 的不同数对（值不同，与下标无关）。枚举所有下标对是 O(n^2)。 一边遍历一边把已见过的值放入集合：若 x-k 或 x+k 已出现，则把较小元加入答案集合，避免同一数对重复计数。 k 固定，查找是期望常数。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `nums = [3,1,4,1,5], k = 2`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `ans = set()` | — | `ans=set()` |
| `vis.add(x)` | `x=3, vis=set()` | `vis={3}` |
| `ans.add(x)` | `x=1, ans=set()` | `ans={1}` |
| `vis.add(x)` | `x=4, vis={1,3}` | `vis={1,3,4}` |
| 判断 `x + k in vis` | `x=1, k=2, vis={1,3,4}` | `True` |
| 判断 `x - k in vis` | `x=5, k=2, vis={1,3,4}` | `True` |
| `ans.add(x - k)` | `x=5, k=2, ans={1}` | `ans={1,3}` |
| 返回 `len(ans)` | `nums=[3,1,4,1,5], k=2, ans={1,3}` | `2` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

[1,1,3,3] 里有几种不同的差为 2 的数值对？若 k 变为 0，判断两个值存在还够吗？

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **哈希表**。

统计满足 |a-b|=k 的不同数对（值不同，与下标无关）。枚举所有下标对是 O(n^2)。 一边遍历一边把已见过的值放入集合：若 x-k 或 x+k 已出现，则把较小元加入答案集合，避免同一数对重复计数。 k 固定，查找是期望常数。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 把符合条件的值放入 ans，考虑 x、k
2. 把符合条件的值放入 ans，考虑 x
3. 由 ans 中保留的元素数推导结果

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public int findPairs(int[] nums, int k) {
        Set<Integer> ans = new HashSet<>();
        Set<Integer> vis = new HashSet<>();
        for (int x : nums) {
            if (vis.contains(x - k)) {
                /* TODO 1 · 把符合条件的值放入 ans，考虑 x、k */;
            }
            if (vis.contains(x + k)) {
                /* TODO 2 · 把符合条件的值放入 ans，考虑 x */;
            }
            vis.add(x);
        }
        return /* TODO 3 · 由 ans 中保留的元素数推导结果 */;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 哈希表</summary>

```java
class Solution {
    public int findPairs(int[] nums, int k) {
        Set<Integer> ans = new HashSet<>();
        Set<Integer> vis = new HashSet<>();
        for (int x : nums) {
            if (vis.contains(x - k)) {
                ans.add(x - k);
            }
            if (vis.contains(x + k)) {
                ans.add(x);
            }
            vis.add(x);
        }
        return ans.size();
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0532KDiffPairsInAnArray`，包名 `com.shinnlove.springall.algorithm.leetcode.binarysearch_04.boundary`。题目入口 `findPairs`。各语言的实现编号见第 11 节。

`python3 run.py --id 532 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 3 组本地用例。

```sh
python3 run.py --id 532 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

- 哈希表：统计满足 ／a-b／=k 的不同数对（值不同，与下标无关）。枚举所有下标对是 O(n^2)。   一边遍历一边把已见过的值放入集合：若 x-k 或 x+k 已出现，则把较小元加入答案集合，避免同一数对重复计数。 k 固定，查找是期望常数。

**改错一处会怎样？** 在 Python 解法 1 中，把 `x - k in vis` 改为 `x + k in vis`，计算时用反了加减号。本地样例 2 的参数为 `[[1,2,3,4,5],1]`，修改后得到 `0`，参考结果为 `4`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 哈希表 | 时间复杂度 O(n)，空间复杂度 O(n)。其中 n 为数组 nums 的长度。 |
| Java 2 · Python 2 · C++ 2 | 哈希计数 | 时间 O(n)，空间 O(n) |
| Python 3 | 字典 | 按操作计，时间 O(L+K)。L 计其余扫描、键比较、复制与元素移动，K 为散列操作数，按期望常数和定长键计。辅助空间取同时存活的表项、缓冲和调用栈的峰值。 |
| C++ 3 | 排序 | 按操作计，时间 O(L+Σ sⱼ log(sⱼ+1))。L 计其余扫描、键比较、复制与元素移动，sⱼ 为第 j 次排序的元素数（按常数时间比较键）。辅助空间取同时存活的表项、缓冲和调用栈的峰值。 |

## 12 · 解法与取舍

先对照 **哈希表** 与 **哈希计数**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>哈希表 · 补充实现</summary>

```python
class Solution:
    def findPairs(self, nums: list[int], k: int) -> int:
        ans = set()
        vis = set()
        for x in nums:
            if x - k in vis:
                ans.add(x - k)
            if x + k in vis:
                ans.add(x)
            vis.add(x)
        return len(ans)
```

</details>

<details>
<summary>哈希计数</summary>

完整实现位于本题的 Python 文件。返回处 `return ans` 给出了这一版最终取值的位置。

</details>

<details>
<summary>字典</summary>

遇到数组中某数的和或者差在不在数组中都是用``字典``去算啊！这个题使用字典和set就能求出有多少个差为k的了，set能保证不重复计算相同的元素。

</details>

<details>
<summary>排序</summary>

先按代码中的比较键建立顺序，再在排序后的数据上选择或聚合。

</details>

## 13 · 面试追问

**用左闭右开区间找第一个大于等于目标的位置，结果为 n 表示什么？**

<details>
<summary>展开参考思路</summary>

所有元素都小于目标，插入点位于末尾。先检查下标小于 n，再读取数组。

</details>

## 14 · 英文回答

> I’ll walk through one step of `findPairs` using the Python version. With `x=1, k=2, vis={1,3,4}`, the condition `x + k in vis` evaluates to `True`.

> I identify what each counter or key represents. I use a small case to check exactly when a new occurrence changes the result.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [2817 限制条件下元素之间的最小绝对差](<LT_2817_二分查找_限制条件下元素之间的最小绝对差.md>) | 有序集合：要求下标距离至少为 x 的两数之差的最小绝对值。若对每个 i 在 [0,i-x] 中线性扫描，复杂度偏高。有序集合保存已经落后至少 x 的元素，对 nums[i] 查询前驱与后继，即可在对数时间内得到最近点 |
| [2364 统计坏数对的数目](<../../01_数组与哈希/01_查找与计数/LT_2364_数组与哈希_统计坏数对的数目.md>) | 式子转换 + 哈希表：坏数对满足 j-i \ne nums[j]-nums[i]，即 i-nums[i] \ne j-nums[j]。 n \le 10^5，应统计互补的好对。   从左到右扫描，当前下标 i 与此前同余 i-nums[i] 的个数之差即新增坏对，再把该键加一 |
| [530 二叉搜索树的最小绝对差](<../../05_二叉树与多叉树/05_二叉搜索树/LT_0530_二叉树与多叉树_二叉搜索树的最小绝对差.md>) | 最小差只需比较中序相邻值 |
| [1498 满足条件的子序列数目](<../../02_双指针/01_相向与同向指针/LT_1498_双指针_满足条件的子序列数目.md>) | 排序后固定最小值，右边可选元素数形成二的幂 |
| [2563 统计公平数对的数目](<../../02_双指针/01_相向与同向指针/LT_2563_双指针_统计公平数对的数目.md>) | 排序 + 二分查找：统计满足 lower\le nums[i]+nums[j]\le upper 的无序对。双重循环在 n\le 10^5 时不可行。   和只与取值有关，排序不改变答案 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/k-diff-pairs-in-an-array/) · [美国站](https://leetcode.com/problems/k-diff-pairs-in-an-array/) · [中文官方正文](https://leetcode.cn/problems/k-diff-pairs-in-an-array/solutions/shu-zu-zhong-de-k-diff-shu-dui-by-leetco-ane6/)

官方正文列出 方法一：哈希表、方法二：排序 + 双指针。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0500-0599/0532.K-diff%20Pairs%20in%20an%20Array/README.md) · [C++2 / Java2 / Python2](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/532.%20K-diff%20Pairs%20in%20an%20Array) · [Python3](https://github.com/fuxuemingzhu/Leetcode-Solution-All/blob/075470321987a7ed2f3bbd167e70d0b2fe888f6d/500-599/532.%20K-diff%20Pairs%20in%20an%20Array%20%E6%95%B0%E7%BB%84%E4%B8%AD%E7%9A%84%20k-diff%20%E6%95%B0%E5%AF%B9.md) · [C++3](https://github.com/ShusenTang/LeetCode/blob/17fdd4c39a37f2466eac3e1059f6485e0397371e/solutions/532.%20K-diff%20Pairs%20in%20an%20Array.md)

公司样本命中 Google、Amazon。F 频率 10.02，B 覆盖 6.60，C 官方清单 0.0，T 迁移 9.0，E 学习成本 4.0。

</details>

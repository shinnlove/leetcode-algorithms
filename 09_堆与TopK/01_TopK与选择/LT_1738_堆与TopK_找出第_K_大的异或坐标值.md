# LT_1738_堆与TopK_找出第_K_大的异或坐标值

[Java（2 解）](<java/LT1738FindKthLargestXorCoordinateValue.java>) · [Python（2 解）](<python/lt1738_find_kth_largest_xor_coordinate_value.py>) · [C++（2 解）](<cpp/LT1738FindKthLargestXorCoordinateValue.cpp>)

全局 **#1739 / 2000** · **20.57 分** · 中等 · 09_堆与TopK / 01_TopK与选择

中国站 1738 · 美国站 1738 · Find Kth Largest XOR Coordinate Value · 位运算、数组、分治、矩阵、前缀和、快速选择、排序、堆（优先队列）

[中国站](https://leetcode.cn/problems/find-kth-largest-xor-coordinate-value/) · [美国站](https://leetcode.com/problems/find-kth-largest-xor-coordinate-value/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

给你一个二维矩阵 matrix 和一个整数 k ，矩阵大小为 m x n 由非负整数组成。

矩阵中坐标 (a, b) 的 目标值 可以通过对所有元素 matrix[i][j] 执行异或运算得到，其中 i 和 j 满足 0 <= i <= a < m 且 0 <= j <= b < n （ 下标从 0 开始计数 ）。

请你找出 matrix 的所有坐标中第 k 大的目标值（ k 的值从 1 开始计数 ）。

m == matrix.length
n == matrix[i].length
1 <= m, n <= 1000
0 <= matrix[i][j] <= 10^(6)
1 <= k <= m * n

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `matrix = [[5,2],[1,6]], k = 1` | `7` |
| 2 | `matrix = [[5,2],[1,6]], k = 2` | `5` |

二维前缀异或满足 $s[i][j]=s[i-1][j]\oplus s[i][j-1]\oplus s[i-1][j-1]\oplus matrix[i-1][j-1]$，可 $O(mn)$ 列出全部值。

## 03 · 先想一个直接做法

坐标 $(i,j)$ 的值是左上矩形的异或。

## 04 · 找到瓶颈

直接对每个矩形重算是 $O(m^2n^2)$， $m,n≤ 1000$ 不可行。

## 05 · 推导算法

<details>
<summary>查看推导 · 二维前缀异或 + 排序或快速选择</summary>

坐标 $(i,j)$ 的值是左上矩形的异或。直接对每个矩形重算是 $O(m^2n^2)$， $m,n≤ 1000$ 不可行。 二维前缀异或满足 $s[i][j]=s[i-1][j]\oplus s[i][j-1]\oplus s[i-1][j-1]\oplus matrix[i-1][j-1]$，可 $O(mn)$ 列出全部值。 在列表上取第 $k$ 大（排序或堆选择）即可。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。下表节选实际执行步骤，先遮住最后一列，试着算出每次变化。

样例数据为 `matrix = [[5,2],[1,6]], k = 1`。

| 操作 | 相关变量 | 这一步的结果 |
|---|---|---|
| `m, n = (len(matrix), len(matrix[0]))` | `matrix=[[5,2],[1,6]], matrix[0]=[5,2]` | `m=2, n=2` |
| `s = [[0] * (n + 1) for _ in range(m + 1)]` | `n=2, m=2` | `s=[[0,0,0],[0,0,0],[0,0,0]]` |
| `s[i + 1][j + 1] = s[i + 1][j] ^ s[i][j + 1] ^ s[i][j] ^ matrix[i][j]` | `j=0, s[1][0]=0, i=0` | `s[1][1]=5` |
| `ans.append(s[i + 1][j + 1])` | `s[1][1]=5, i=0, j=0` | `ans=[5]` |
| `ans.append(s[i + 1][j + 1])` | `s[1][2]=7, i=0, j=1` | `ans=[5,7]` |
| `ans.append(s[i + 1][j + 1])` | `s[2][1]=4, i=1, j=0` | `ans=[5,7,4]` |
| `ans.append(s[i + 1][j + 1])` | `s[2][2]=0, i=1, j=1` | `ans=[5,7,4,0]` |
| 返回 `nlargest(k, ans)[-1]` | `matrix=[[5,2],[1,6]], k=1, ans=[5,7,4,0]` | `7` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

要算左上角到某格的异或值，合并上方和左方两个矩形时，重叠区域被算了几次？异或后还剩吗？

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **二维前缀异或 + 排序或快速选择**。

在列表上取第 $k$ 大（排序或堆选择）即可。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. 用 s、i、j、matrix 构造位运算表达式
2. 把符合条件的值放入 ans，考虑 s、i、j
3. 由 ans、k 中保留的元素数推导结果

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Solution {
    public int kthLargestValue(int[][] matrix, int k) {
        int m = matrix.length, n = matrix[0].length;
        int[][] s = new int[m + 1][n + 1];
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                s[i + 1][j + 1] = /* TODO 1 · 用 s、i、j、matrix 构造位运算表达式 */;
                /* TODO 2 · 把符合条件的值放入 ans，考虑 s、i、j */;
            }
        }

        Collections.sort(ans);
        return /* TODO 3 · 由 ans、k 中保留的元素数推导结果 */;
    }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 二维前缀异或 + 排序或快速选择</summary>

```java
class Solution {
    public int kthLargestValue(int[][] matrix, int k) {
        int m = matrix.length, n = matrix[0].length;
        int[][] s = new int[m + 1][n + 1];
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                s[i + 1][j + 1] = s[i + 1][j] ^ s[i][j + 1] ^ s[i][j] ^ matrix[i][j];
                ans.add(s[i + 1][j + 1]);
            }
        }

        Collections.sort(ans);
        return ans.get(ans.size() - k);
    }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT1738FindKthLargestXorCoordinateValue`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.topk`。题目入口 `kthLargestValue`。各语言的实现编号见第 11 节。

`python3 run.py --id 1738 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 4 组本地用例。

```sh
python3 run.py --id 1738 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

**改错一处会怎样？** 在 Python 解法 1 中，把 `s[i][j + 1]` 改为 `s[i][j]`，下标偏移了一位。本地样例 2 的参数为 `[[[5,2],[1,6]],2]`，修改后得到 `7`，参考结果为 `5`。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 二维前缀异或 + 排序或快速选择 | 时间复杂度 O(mn log (mn)) 或 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵的行数和列数。 |
| Java 2 | 位异或、分治、前后缀 | 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。 |
| Python 2 | 选择算法、递归调用实现 | 时间 O(m * n) on average，空间 O(m * n) |
| C++ 2 | 位运算 | 时间 O(m * n) on average，空间 O(m * n) |

## 12 · 解法与取舍

先对照 **二维前缀异或 + 排序或快速选择** 与 **位异或、分治、前后缀**。第 11 节列出各语言在文件中的实际编号。

<details>
<summary>二维前缀异或 + 排序或快速选择 · 补充实现</summary>

```python
class Solution:
    def kthLargestValue(self, matrix: list[list[int]], k: int) -> int:
        m, n = len(matrix), len(matrix[0])
        s = [[0] * (n + 1) for _ in range(m + 1)]
        ans = []
        for i in range(m):
            for j in range(n):
                s[i + 1][j + 1] = s[i + 1][j] ^ s[i][j + 1] ^ s[i][j] ^ matrix[i][j]
                ans.append(s[i + 1][j + 1])
        return nlargest(k, ans)[-1]
```

</details>

<details>
<summary>位异或、分治、前后缀</summary>

完整实现位于本题的 Java 文件。返回处 `return quickSelect(array, j + 1, right, target)` 给出了这一版最终取值的位置。

</details>

<details>
<summary>选择算法、递归调用实现</summary>

代码使用选择算法、递归调用。与首解相比，省去二维状态表、优先队列、数位或集合异或。 完整实现位于本题的 Python 文件。返回处 `return vals[k-1]` 给出了这一版最终取值的位置。

</details>

<details>
<summary>位运算</summary>

完整实现位于本题的 C++ 文件。返回处 `return vals[k - 1]` 给出了这一版最终取值的位置。

</details>

## 13 · 面试追问

**直接遍历优先队列能得到完整排名吗？**

<details>
<summary>展开参考思路</summary>

优先队列保证堆顶优先。要得到有序结果，可反复取出堆顶。若取出的是淘汰顺序，最后再将结果反转。

</details>

## 14 · 英文回答

> I’ll walk through one step of `kthLargestValue` using the Python version. With `matrix=[[5,2],[1,6]], k=1, ans=[5,7,4,0]`, the expression `nlargest(k, ans)[-1]` returns `7`.

> I choose a sort key that puts related elements together. I check the tie rule and whether the original positions matter.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [215 数组中的第K个最大元素](<LT_0215_堆与TopK_数组中的第K个最大元素.md>) | 同一专题。比较「数组中的第K个最大元素」的快速选择与本题的二维前缀异或 + 排序或快速选择各自维护什么状态。 |
| [347 前 K 个高频元素](<LT_0347_堆与TopK_前_K_个高频元素.md>) | 同一专题。比较「前 K 个高频元素」的哈希表 + 优先队列（小根堆）与本题的二维前缀异或 + 排序或快速选择各自维护什么状态。 |
| [973 最接近原点的 K 个点](<LT_0973_堆与TopK_最接近原点的_K_个点.md>) | 同一专题。比较「最接近原点的 K 个点」的自定义排序与本题的二维前缀异或 + 排序或快速选择各自维护什么状态。 |
| [1337 矩阵中战斗力最弱的 K 行](<LT_1337_堆与TopK_矩阵中战斗力最弱的_K_行.md>) | 同一专题。比较「矩阵中战斗力最弱的 K 行」的题解实现与本题的二维前缀异或 + 排序或快速选择各自维护什么状态。 |
| [3462 提取至多 K 个元素的最大总和](<LT_3462_堆与TopK_提取至多_K_个元素的最大总和.md>) | 同一专题。比较「提取至多 K 个元素的最大总和」的贪心 + 优先队列（小根堆）与本题的二维前缀异或 + 排序或快速选择各自维护什么状态。 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/find-kth-largest-xor-coordinate-value/) · [美国站](https://leetcode.com/problems/find-kth-largest-xor-coordinate-value/) · [中文官方正文](https://leetcode.cn/problems/find-kth-largest-xor-coordinate-value/solutions/zhao-chu-di-k-da-de-yi-huo-zuo-biao-zhi-mgick/)

官方正文列出 方法一：二维前缀和 + 排序、方法二：二维前缀和 + 快速选择算法。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1738.Find%20Kth%20Largest%20XOR%20Coordinate%20Value/README.md) · [Java2](https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1701_1800/s1738_find_kth_largest_xor_coordinate_value/Solution.java) · [C++2 / Python2](https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-kth-largest-xor-coordinate-value.cpp)

公司样本命中 Google。F 频率 4.27，B 覆盖 3.30，C 官方清单 0，T 迁移 9，E 学习成本 4。

</details>

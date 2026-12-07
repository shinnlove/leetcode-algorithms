# LT_1738_堆与TopK_找出第_K_大的异或坐标值

[Java（2 解）](<LT1738FindKthLargestXorCoordinateValue.java>) · [Python（2 解）](<lt1738_find_kth_largest_xor_coordinate_value.py>) · [C++（2 解）](<LT1738FindKthLargestXorCoordinateValue.cpp>)

全局 **#1739 / 2000** · **20.57 分** · 中等 · 09_堆与TopK / 01_TopK与选择

中国站 1738 · 美国站 1738 · Find Kth Largest XOR Coordinate Value · 位运算、数组、分治、矩阵、前缀和、快速选择、排序、堆（优先队列）

## 题意与边界

给你一个二维矩阵 matrix 和一个整数 k ，矩阵大小为 m x n 由非负整数组成。 

 矩阵中坐标 (a, b) 的 目标值 可以通过对所有元素 matrix[i][j] 执行异或运算得到，其中 i 和 j 满足 0 <= i <= a < m 且 0 <= j <= b < n （ 下标从 0 开始计数 ）。 

 请你找出 matrix 的所有坐标中第 k 大的目标值（ k 的值从 1 开始计数 ）。

m == matrix.length 
 n == matrix[i].length 
 1 <= m, n <= 1000 
 0 <= matrix[i][j] <= 10^(6) 
 1 <= k <= m * n

输入 `[[[5,2],[1,6]],1]` → `7`

输入 `[[[5,2],[1,6]],2]` → `5`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 二维前缀异或 + 排序或快速选择 | 时间复杂度 O(mn log (mn)) 或 O(mn)，空间复杂度 O(mn)。其中 m 和 n 分别是矩阵的行数和列数。 |
| Java 2 | 位异或、分治、前后缀 | 按操作计：设 L 为实际扫描的元素总数（重复扫描分别计），C 为复制、移动、字符串及索引操作的累计成本，则时间 O(L+C+1)；同时存活的临时元素与调用栈共 M 项时，辅助 O(M+1)。该补充实现未单独核实输入规模的紧界。 |
| Python 2 | 选择算法、递归调用实现 | 时间 O(m * n) on average，空间 O(m * n) |
| C++ 2 | 位运算 | 时间 O(m * n) on average，空间 O(m * n) |

### 二维前缀异或 + 排序或快速选择

坐标 $(i,j)$ 的值是左上矩形的异或。直接对每个矩形重算是 $O(m^2n^2)$， $m,n≤ 1000$ 不可行。 二维前缀异或满足 $s[i][j]=s[i-1][j]\oplus s[i][j-1]\oplus s[i-1][j-1]\oplus matrix[i-1][j-1]$，可 $O(mn)$ 列出全部值。 在列表上取第 $k$ 大（排序或堆选择）即可。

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

### 位异或、分治、前后缀

完整实现位于本题的 Java 文件。返回处 `return quickSelect(array, j + 1, right, target)` 给出了这一版最终取值的位置。

### 选择算法、递归调用实现

代码使用选择算法、递归调用。与首解相比，省去二维状态表、优先队列、数位或集合异或。 完整实现位于本题的 Python 文件。返回处 `return vals[k-1]` 给出了这一版最终取值的位置。

### 位运算

完整实现位于本题的 C++ 文件。返回处 `return vals[k - 1]` 给出了这一版最终取值的位置。

## 三语源码与本地验证

Java 类 `LT1738FindKthLargestXorCoordinateValue`，包名 `com.shinnlove.springall.algorithm.leetcode.heap_09.topk`。题目入口 `kthLargestValue`。每种语言的编号与上表一致。

`python3 run.py --id 1738 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 4 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [215 数组中的第K个最大元素](<LT_0215_堆与TopK_数组中的第K个最大元素.md>) | 同一专题。比较「数组中的第K个最大元素」的快速选择与本题的二维前缀异或 + 排序或快速选择各自维护什么状态。 |
| [347 前 K 个高频元素](<LT_0347_堆与TopK_前_K_个高频元素.md>) | 同一专题。比较「前 K 个高频元素」的哈希表 + 优先队列（小根堆）与本题的二维前缀异或 + 排序或快速选择各自维护什么状态。 |
| [973 最接近原点的 K 个点](<LT_0973_堆与TopK_最接近原点的_K_个点.md>) | 同一专题。比较「最接近原点的 K 个点」的自定义排序与本题的二维前缀异或 + 排序或快速选择各自维护什么状态。 |
| [1337 矩阵中战斗力最弱的 K 行](<LT_1337_堆与TopK_矩阵中战斗力最弱的_K_行.md>) | 同一专题。比较「矩阵中战斗力最弱的 K 行」的题解实现与本题的二维前缀异或 + 排序或快速选择各自维护什么状态。 |
| [3462 提取至多 K 个元素的最大总和](<LT_3462_堆与TopK_提取至多_K_个元素的最大总和.md>) | 同一专题。比较「提取至多 K 个元素的最大总和」的贪心 + 优先队列（小根堆）与本题的二维前缀异或 + 排序或快速选择各自维护什么状态。 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/find-kth-largest-xor-coordinate-value/) · [美国站](https://leetcode.com/problems/find-kth-largest-xor-coordinate-value/) · [中文官方正文](https://leetcode.cn/problems/find-kth-largest-xor-coordinate-value/solutions/zhao-chu-di-k-da-de-yi-huo-zuo-biao-zhi-mgick/)

官方正文列出 方法一：二维前缀和 + 排序、方法二：二维前缀和 + 快速选择算法。

[C++1 / Java1 / Python1](https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/1700-1799/1738.Find%20Kth%20Largest%20XOR%20Coordinate%20Value/README.md) · [Java2](https://github.com/LeetCode-in-Java/LeetCode-in-Java/blob/a4cc9d55cab05d3c982b1dbef70cacfd4cde85da/src/main/java/g1701_1800/s1738_find_kth_largest_xor_coordinate_value/Solution.java) · [C++2 / Python2](https://github.com/kamyu104/LeetCode-Solutions/blob/59c79316b78700350de3f2099f42057a47fe653f/C%2B%2B/find-kth-largest-xor-coordinate-value.cpp)

公司样本命中 Google。F 频率 4.27，B 覆盖 3.30，C 官方清单 0，T 迁移 9，E 学习成本 4。

# LT_0631_数据结构设计_设计_Excel_求和公式

[Java（1 解）](<LT0631DesignExcelSumFormula.java>) · [Python（1 解）](<lt0631_design_excel_sum_formula.py>) · [C++（1 解）](<LT0631DesignExcelSumFormula.cpp>)

全局 **#1431 / 2000** · **23.12 分** · 困难 · 14_数据结构设计 / 02_容器与交互设计

中国站 631 · 美国站 631 · Design Excel Sum Formula · 图、设计、拓扑排序、数组、哈希表、字符串、矩阵

## 题意与边界

请你设计 Excel 中的基本功能，并实现求和公式。 

 实现 Excel 类： 

 
 Excel(int height, char width) ：用高度 height 和宽度 width 初始化对象。该表格是一个大小为 height x width 的整数矩阵 mat ，其中行下标范围是 [1, height] ，列下标范围是 ['A', width] 。初始情况下，所有的值都应该为 零 。 
 void set(int row, char column, int val) ：将 mat[row][column] 的值更改为 val 。 
 int get(int row, char column) ：返回 mat[row][column] 的值。 
 int sum(int row, char column, List<String> numbers) ：将 mat[row][column] 的值设为由 numbers 表示的单元格的和，并返回 mat[row][column] 的值。此求和公式应该 长期作用于 该单元格，直到该单元格被另一个值或另一个求和公式覆盖。其中， numbers[i] 的格式可以为：
 
 "ColRow" ：表示某个单元格。
 
 例如， "F7" 表示单元格 mat[7]['F'] 。 
 
 
 "ColRow1:ColRow2" ：表示一组单元格。该范围将始终为一个矩形，其中 "ColRow1" 表示左上角单元格的位置， "ColRow2" 表示右下角单元格的位置。
 
 例如， "B3:F7" 表示 3 <= i <= 7 和 'B' <= j <= 'F' 的单元格 mat[i][j] 。 
 
 
 
 
 

 注意： 可以假设不会出现循环求和引用。 

 
 例如， mat[1]['A'] == sum(1, "B") ，且 mat[1]['B'] == sum(1, "A") 。

1 <= height <= 26 
 'A' <= width <= 'Z' 
 1 <= row <= height 
 'A' <= column <= width 
 -100 <= val <= 100 
 1 <= numbers.length <= 5 
 numbers[i] 的格式为 "ColRow" 或 "ColRow1:ColRow2" 。 
 最多会对 set 、 get 和 sum 进行 100 次调用。

输入 `[["Excel","set","sum","set","get"],[[3,"C"],[1,"A",2],[3,"C",["A1","A1:B2"]],[2,"B",2],[3,"C"]]]` → `[null,null,4,null,6]`

## 解法与取舍

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 哈希集合 | 时间 Constructor: O(height · width) set(row: int, column: chr, val: int) get(row: int, column: chr): O(1) sum(row: int, column: chr, numbers: list[str]): O(／numbers／)，空间 O(height · width) |

### 哈希集合

表内的键代表已经处理的值或状态，查询时注意该键保存的是出现次数、位置还是可达性。

```python
from dataclasses import dataclass


@dataclass
class CellV1:
  val: int = 0
  posCount: dict[tuple[int, int], int] | None = None


class ExcelV1:
  def __init__(self, height: int, width: str):
    self.width = ord(width) - ord('A') + 1
    self.sheet = [[CellV1() for _ in range(self.width)] for _ in range(height)]

  def set(self, row: int, column: str, val: int) -> None:
    self._getCell(row, column).val = val
    self._getCell(row, column).posCount = {}

  def get(self, row: int, column: str) -> int:
    cell = self._getCell(row, column)
    if not cell.posCount:
      return cell.val
    val = 0
    for pos, count in cell.posCount.items():
      val += self.get(pos // self.width + 1, chr(pos %
                      self.width + ord('A'))) * count
    return val

  def sum(self, row: int, column: str, numbers: list[str]) -> int:
    self._getCell(row, column).posCount = self._parse(numbers)
    return self.get(row, column)

  def _getCell(self, row: int, column: str) -> CellV1:
    return self.sheet[row - 1][ord(column) - ord('A')]

  def _parse(self, numbers: list[str]) -> dict[int, int]:
    count: dict[int, int] = {}
    for s in numbers:
      startRow, startCol, endRow, endCol = self._parseRange(s)
      for i in range(startRow - 1, endRow):
        for j in range(ord(startCol) - ord('A'), ord(endCol) - ord('A') + 1):
          pos = i * self.width + j
          count[pos] = count.get(pos, 0) + 1
    return count

  def _parseRange(self, s: str) -> tuple[int, str, int, str]:
    if ':' not in s:
      return int(s[1:]), s[0], int(s[1:]), s[0]
    l, r = s.split(':')
    return int(l[1:]), l[0], int(r[1:]), r[0]
```

## 三语源码与本地验证

Java 类 `LT0631DesignExcelSumFormula`，包名 `com.shinnlove.springall.algorithm.leetcode.design_14.containers`。题目入口 `Excel`。每种语言的编号与上表一致。

`python3 run.py --id 631 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 1 组本地用例。

## 关联题与条件变化

| 对照题 | 复习时对照什么 |
|---|---|
| [3484 设计电子表格](<LT_3484_数据结构设计_设计电子表格.md>) | 同一专题。比较「设计电子表格」的哈希表与本题的哈希集合各自维护什么状态。 |
| [348 设计井字棋](<LT_0348_数据结构设计_设计井字棋.md>) | 同一专题。比较「设计井字棋」的计数与本题的哈希集合各自维护什么状态。 |
| [2353 设计食物评分系统](<LT_2353_数据结构设计_设计食物评分系统.md>) | 同一专题。比较「设计食物评分系统」的哈希表 + 有序集合与本题的哈希集合各自维护什么状态。 |
| [745 前缀和后缀搜索](<LT_0745_数据结构设计_前缀和后缀搜索.md>) | 同一专题。比较「前缀和后缀搜索」的暴力哈希与本题的哈希集合各自维护什么状态。 |
| [380 O(1) 时间插入、删除和获取随机元素](<LT_0380_数据结构设计_O(1)_时间插入、删除和获取随机元素.md>) | 同一专题。比较「O(1) 时间插入、删除和获取随机元素」的稠密数组与位置哈希，交换末项删除与本题的哈希集合各自维护什么状态。 |

## 题解与数据来源

[中国站](https://leetcode.cn/problems/design-excel-sum-formula/) · [美国站](https://leetcode.com/problems/design-excel-sum-formula/) · [官方正文未核实](https://leetcode.com/problems/design-excel-sum-formula/editorial/)

[C++1 / Java1 / Python1](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/631.%20Design%20Excel%20Sum%20Formula)

公司样本命中 Google、Amazon。F 频率 5.52，B 覆盖 6.60，C 官方清单 0，T 迁移 9，E 学习成本 2。

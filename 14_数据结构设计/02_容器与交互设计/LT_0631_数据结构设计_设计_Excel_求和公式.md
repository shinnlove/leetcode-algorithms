# LT_0631_数据结构设计_设计_Excel_求和公式

[Java（1 解）](<java/LT0631DesignExcelSumFormula.java>) · [Python（1 解）](<python/lt0631_design_excel_sum_formula.py>) · [C++（1 解）](<cpp/LT0631DesignExcelSumFormula.cpp>)

全局 **#1431 / 2000** · **23.12 分** · 困难 · 14_数据结构设计 / 02_容器与交互设计

中国站 631 · 美国站 631 · Design Excel Sum Formula · 图、设计、拓扑排序、数组、哈希表、字符串、矩阵

[中国站](https://leetcode.cn/problems/design-excel-sum-formula/) · [美国站](https://leetcode.com/problems/design-excel-sum-formula/)

先读题、手算样例。想自己推导时，可以直接跳到第 07 节逐层展开提示。

## 01 · 读懂题目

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

## 02 · 样例拆解

| 样例 | 输入 | 参考结果 |
|---|---|---|
| 1 | `调用 ["Excel","set","sum","set","get"]，参数 [[3,"C"],[1,"A",2],[3,"C",["A1","A1:B2"]],[2,"B",2],[3,"C"]]` | `[null,null,4,null,6]` |

按调用顺序核对状态。第一个操作建立对象，后续操作共享同一个对象的内部数据。

## 03 · 先想一个直接做法

count 用 i * width + j 作键，初次记录为 1，重复出现时累加，不能直接覆盖。

## 04 · 找到瓶颈

时间 Constructor: O(height · width) set(row: int, column: chr, val: int) get(row: int, column: chr): O(1) sum(row: int, column: chr, numbers: list[str]): O(／numbers／)，空间 O(height · width) 用样例检查 Excel 的主要开销发生在哪一步。

## 05 · 推导算法

<details>
<summary>查看推导 · 哈希集合</summary>

**哈希集合**

1. count 用 i * width + j 作键，初次记录为 1，重复出现时累加，不能直接覆盖。

</details>

## 06 · 手动推演

<details>
<summary>逐步核对样例和关键变量</summary>

**本地样例 1 · Python 解法 1**。按调用顺序观察对象状态和返回值，只列出部分操作与字段。

| 调用 | 调用后状态 | 返回值 |
|---|---|---|
| 初始化 `(3, "C")` | `width=3, sheet=[[节点(0),节点(0),节点(0)],…]` | — |
| `set(1, "A", 2)` | `width=3, sheet=[[节点(2),节点(0),节点(0)],…]` | — |
| `sum(3, "C", ["A1","A1:B2"])` | `width=3, sheet=[[节点(2),节点(0),节点(0)],…]` | `4` |
| `set(2, "B", 2)` | `width=3, sheet=[[节点(2),节点(0),节点(0)],…]` | — |
| `get(3, "C")` | `width=3, sheet=[[节点(2),节点(0),节点(0)],…]` | `6` |

</details>

## 07 · 分级提示

<details>
<summary>提示一 · 先想清楚一个条件</summary>

若公式同时引用 A1 和 A1 到 A3 这段范围，改动 A1 一次，依赖它的总和应该变化几份？

</details>

<details>
<summary>提示二 · 选择数据结构或算法</summary>

Java 第 1 解采用 **哈希集合**。

count 用 i * width + j 作键，初次记录为 1，重复出现时累加，不能直接覆盖。

</details>

<details>
<summary>提示三 · 下笔前列出关键步骤</summary>

1. cell 在哪些空值或边界情况下可以直接返回？
2. 推导 get 的返回值，考虑 cell
3. 补全递归参数和返回值，考虑 pos、width、count
4. 用 numbers 推导 sheet[row - 1][column - 'A'].posCount 的取值

</details>

## 08 · Java 练习骨架

<details>
<summary>展开 TODO，先补全再核对</summary>

将每个 TODO 注释替换为 Java 表达式或语句。按力扣环境省略通用导入和平台提供的类型。

```java
class Cell {
  public int val = 0;
  public Map<Integer, Integer> posCount = new HashMap<>();
  public Cell(int val, Map<Integer, Integer> posCount) {
    this.val = val;
    this.posCount = posCount;
  }
}

class Excel {
  public Excel(int height, char width) {
    this.width = width;
    this.sheet = new Cell[height][width];
    for (int i = 0; i < height; ++i)
      for (int j = 0; j < width; ++j)
        sheet[i][j] = new Cell(0, null);
  }

  public void set(int row, char column, int val) {
    sheet[row - 1][column - 'A'] = new Cell(val, null);
  }

  public int get(int row, char column) {
    Cell cell = sheet[row - 1][column - 'A'];
    if (/* TODO 1 · cell 在哪些空值或边界情况下可以直接返回？ */)
      return /* TODO 2 · 推导 get 的返回值，考虑 cell */;
    int val = 0;
    for (Map.Entry<Integer, Integer> entry : cell.posCount.entrySet()) {
      final int pos = entry.getKey();
      final int count = entry.getValue();
      val += /* TODO 3 · 补全递归参数和返回值，考虑 pos、width、count */;
    }
    return val;
  }

  public int sum(int row, char column, String[] numbers) {
    sheet[row - 1][column - 'A'].posCount = /* TODO 4 · 用 numbers 推导 sheet[row - 1][column - 'A'].posCount 的取值 */;
    return /* TODO 5 · 推导 sum 的返回值，考虑 row、column */;
  }

  private int width;
  private Cell[][] sheet;

  private Map<Integer, Integer> parse(String[] numbers) {
    Map<Integer, Integer> count = new HashMap<>();
    for (final String s : numbers) {
      Pair<String, String> tokens = parse(s);
      final int startRow = Integer.parseInt(tokens.getKey().substring(1));
      final char startCol = tokens.getKey().charAt(0);
      final int endRow = Integer.parseInt(tokens.getValue().substring(1));
      final char endCol = tokens.getValue().charAt(0);
      for (int i = startRow - 1; i < endRow; ++i)
        for (int j = startCol - 'A'; j < endCol - 'A' + 1; ++j)
          count.merge(i * width + j, 1, Integer::sum);
    }
    return count;
  }

  private Pair<String, String> parse(final String s) {
    if (/* TODO 6 · s 满足什么条件可立即得出结果？ */)
      return /* TODO 7 · 按方法返回类型构造结果，考虑 s */;

    String[] tokens = s.split(":");
    return /* TODO 8 · 按方法返回类型构造结果，考虑 tokens */;
  }
}
```

</details>

## 09 · 完整实现

<details>
<summary>查看 Java 第 1 解 · 哈希集合</summary>

```java
class Cell {
  public int val = 0;
  public Map<Integer, Integer> posCount = new HashMap<>();
  public Cell(int val, Map<Integer, Integer> posCount) {
    this.val = val;
    this.posCount = posCount;
  }
}

class Excel {
  public Excel(int height, char width) {
    this.width = width;
    this.sheet = new Cell[height][width];
    for (int i = 0; i < height; ++i)
      for (int j = 0; j < width; ++j)
        sheet[i][j] = new Cell(0, null);
  }

  public void set(int row, char column, int val) {
    sheet[row - 1][column - 'A'] = new Cell(val, null);
  }

  public int get(int row, char column) {
    Cell cell = sheet[row - 1][column - 'A'];
    if (cell.posCount == null)
      return cell.val;
    int val = 0;
    for (Map.Entry<Integer, Integer> entry : cell.posCount.entrySet()) {
      final int pos = entry.getKey();
      final int count = entry.getValue();
      val += get(pos / width + 1, (char) ((pos % width) + 'A')) * count;
    }
    return val;
  }

  public int sum(int row, char column, String[] numbers) {
    sheet[row - 1][column - 'A'].posCount = parse(numbers);
    return get(row, column);
  }

  private int width;
  private Cell[][] sheet;

  private Map<Integer, Integer> parse(String[] numbers) {
    Map<Integer, Integer> count = new HashMap<>();
    for (final String s : numbers) {
      Pair<String, String> tokens = parse(s);
      final int startRow = Integer.parseInt(tokens.getKey().substring(1));
      final char startCol = tokens.getKey().charAt(0);
      final int endRow = Integer.parseInt(tokens.getValue().substring(1));
      final char endCol = tokens.getValue().charAt(0);
      for (int i = startRow - 1; i < endRow; ++i)
        for (int j = startCol - 'A'; j < endCol - 'A' + 1; ++j)
          count.merge(i * width + j, 1, Integer::sum);
    }
    return count;
  }

  private Pair<String, String> parse(final String s) {
    if (!s.contains(":"))
      return new Pair<>(s, s);

    String[] tokens = s.split(":");
    return new Pair<>(tokens[0], tokens[1]);
  }
}
```

</details>

<details>
<summary>三语运行与单解导出</summary>

Java 类 `LT0631DesignExcelSumFormula`，包名 `com.shinnlove.springall.algorithm.leetcode.design_14.containers`。题目入口 `Excel`。各语言的实现编号见第 11 节。

`python3 run.py --id 631 --lang java`。将最后一项改为 `python` 或 `cpp` 可运行另外两份代码。每个保留实现已通过本题 1 组本地用例。

```sh
python3 run.py --id 631 --lang java --method 1 --export
```

</details>

## 10 · 易错点与反例

**Java 边界**　对照 `cell.posCount == null`，选一组让条件成立的输入和一组不成立的输入，检查返回值或状态更新。

**专题自测**　数组删除中间元素后，后面的下标会改变。若用末尾元素补位，记得同步更新被移动元素的位置记录。

## 11 · 复杂度分析

| 实现位置 | 方法 | 时间与辅助空间 |
|---|---|---|
| Java 1 · Python 1 · C++ 1 | 哈希集合 | 时间 Constructor: O(height · width) set(row: int, column: chr, val: int) get(row: int, column: chr): O(1) sum(row: int, column: chr, numbers: list[str]): O(／numbers／)，空间 O(height · width) |

## 12 · 解法与取舍

本题只有一组方法说明。可以将它与第 03 节的直接思路对照，再用同一组输入检查三种语言的状态表示。

<details>
<summary>哈希集合 · 补充实现</summary>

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

</details>

## 13 · 面试追问

**为什么要测试一连串操作，不能只把每个接口单测一次？**

<details>
<summary>展开参考思路</summary>

一次删除可能留下过期索引，直到下次读取或重新插入同一个键才会暴露。可用慢速列表作为对照逐步检查。

</details>

## 14 · 英文回答

> I would trace `set`, then `sum`, then `get` on one instance of `Excel`. Which fields have to survive the call? The next operation must see the updated state.

> I identify what each counter or key represents. I use a small case to check exactly when a new occurrence changes the result.

## 15 · 关联练习

| 对照题 | 复习时对照什么 |
|---|---|
| [3484 设计电子表格](<LT_3484_数据结构设计_设计电子表格.md>) | 同一专题。比较「设计电子表格」的哈希表与本题的哈希集合各自维护什么状态。 |
| [348 设计井字棋](<LT_0348_数据结构设计_设计井字棋.md>) | 同一专题。比较「设计井字棋」的计数与本题的哈希集合各自维护什么状态。 |
| [2353 设计食物评分系统](<LT_2353_数据结构设计_设计食物评分系统.md>) | 同一专题。比较「设计食物评分系统」的哈希表 + 有序集合与本题的哈希集合各自维护什么状态。 |
| [745 前缀和后缀搜索](<LT_0745_数据结构设计_前缀和后缀搜索.md>) | 同一专题。比较「前缀和后缀搜索」的暴力哈希与本题的哈希集合各自维护什么状态。 |
| [380 O(1) 时间插入、删除和获取随机元素](<LT_0380_数据结构设计_O(1)_时间插入、删除和获取随机元素.md>) | 同一专题。比较「O(1) 时间插入、删除和获取随机元素」的稠密数组与位置哈希，交换末项删除与本题的哈希集合各自维护什么状态。 |

<details>
<summary>题解、数据来源与选题依据</summary>

[中国站](https://leetcode.cn/problems/design-excel-sum-formula/) · [美国站](https://leetcode.com/problems/design-excel-sum-formula/) · [官方正文未核实](https://leetcode.com/problems/design-excel-sum-formula/editorial/)

[C++1 / Java1 / Python1](https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/631.%20Design%20Excel%20Sum%20Formula)

公司样本命中 Google、Amazon。F 频率 5.52，B 覆盖 6.60，C 官方清单 0，T 迁移 9，E 学习成本 2。

</details>

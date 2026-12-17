// LeetCode 171 · Excel 表列序号 / Excel Sheet Column Number · Easy
// 17_字符串专项 / 03_解析与编码 · 全局 #665
// https://leetcode.cn/problems/excel-sheet-column-number/
// 进制转换
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0171.Excel%20Sheet%20Column%20Number/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 进制转换
// 列名转序号，是 $168$ 的逆过程：每位是 $1\ldots 26$ 的 $26$ 进制。从左到右累加 $ans=ans× 26 + (c-'A'+1)$，与把十进制字符串转整数同一套路。 Excel 表格中的列名称是一种 26 进制的表示方法。例如，"AB" 表示的列序号是 $1 × 26 + 2 = 28$。 因此，我们可以遍历字符串 `columnTitle`，将每个字符转换为对应的数值，然后计算结果即可。
// 时间复杂度 O(n)，空间复杂度 O(1)。其中 n 是字符串 columnTitle 的长度。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0171.Excel%20Sheet%20Column%20Number/README.md
namespace method1 {
class Solution {
public:
    int titleToNumber(string columnTitle) {
        int ans = 0;
        for (char& c : columnTitle) {
            ans = ans * 26 + (c - 'A' + 1);
        }
        return ans;
    }
};
}

// 解法 2 · 前缀和
// 完整实现位于本题的 C++ 文件。返回处 `[](int acc, char c) { return acc * 26 + (c - 'A' + 1); })` 给出了这一版最终取值的位置。
// 时间 O(n)，空间 O(1)
// 参考 https://github.com/walkccc/LeetCode/blob/9b85aa15e086d0b5dc1ead7184bca547942e6ff6/solutions/171.%20Excel%20Sheet%20Column%20Number
namespace method2 {
class Solution {
 public:
  int titleToNumber(string columnTitle) {
    return accumulate(columnTitle.begin(), columnTitle.end(), 0,
                      [](int acc, char c) { return acc * 26 + (c - 'A' + 1); });
  }
};
}

using Solution = method1::Solution;

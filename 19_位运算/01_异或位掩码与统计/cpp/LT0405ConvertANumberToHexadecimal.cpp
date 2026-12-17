// LeetCode 405 · 数字转换为十六进制数 / Convert a Number to Hexadecimal · Easy
// 配套笔记  ../LT_0405_位运算_数字转换为十六进制数.md
// 手算样例 1（参数列表 → 参考结果）  [26] → "1a"
// 自测  画出最低三位，用全零和仅一位置位的值自测，区分第几位和这一位对应的数值。
// 19_位运算 / 01_异或位掩码与统计 · 全局 #993
// https://leetcode.cn/problems/convert-a-number-to-hexadecimal/
// 题解实现
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0405.Convert%20a%20Number%20to%20Hexadecimal/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 依次提取十六进制数位
// 补码 $32$ 位整数转十六进制，负数亦按位解释。逐位模拟十进制转码需要处理符号，不如直接按 $4$ 位一组取出。 从高到低共 $8$ 组，每组与 `0xF` 得到 $0$– $15$，再映射到字符表。跳过尚未写出的前导零； $0$ 单独返回。 从高位开始扫描，才能在不反转缓冲区的前提下丢掉前导零。
// b 位机器整数每次取 4 位，时间 O(b)，输出 O(b)，除结果外辅助 O(1)。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0400-0499/0405.Convert%20a%20Number%20to%20Hexadecimal/README.md
namespace method1 {
class Solution {
public:
    string toHex(int num) {
        if (num == 0) return "0";
        string s = "";
        for (int i = 7; i >= 0; --i) {
            int x = (num >> (4 * i)) & 0xf;
            if (s.size() > 0 || x != 0) {
                char c = x < 10 ? (char) (x + '0') : (char) (x - 10 + 'a');
                // 本轮对 s 的贡献是 c。手推时保留累加前后的两个值，检查是否多算了一次。
                s += c;
            }
        }
        return s;
    }
};
}

using Solution = method1::Solution;

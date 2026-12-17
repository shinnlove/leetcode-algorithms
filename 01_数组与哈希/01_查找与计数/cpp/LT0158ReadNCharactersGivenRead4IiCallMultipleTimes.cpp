// LeetCode 158 · 用 Read4 读取 N 个字符 II - 多次调用 / Read N Characters Given read4 II - Call Multiple Times · Hard
// 配套笔记  ../LT_0158_数组与哈希_用_Read4_读取_N_个字符_II_-_多次调用.md
// 手算样例 1（参数列表 → 参考结果）  ["abc",[1,2,1]] → [1,2,0]
// 自测  若两个位置的值相等，交换这两个位置会改变答案吗？用重复值区分要保留的下标、次数或唯一值。
// 01_数组与哈希 / 01_查找与计数 · 全局 #1366
// https://leetcode.cn/problems/read-n-characters-given-read4-ii-call-multiple-times/
// 模拟
// https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0158.Read%20N%20Characters%20Given%20read4%20II%20-%20Call%20Multiple%20Times/README.md
#include <bits/stdc++.h>
using namespace std;

// 解法 1 · 模拟
// 与上一题不同， $read$ 会被多次调用，上次 $read4$ 多读的字符不能丢。把 $4$ 格缓冲以及已用下标、实际长度做成实例状态：缓冲耗尽再调用 $read4$，否则先消费残留。多次调用之间文件指针只前进一次。
// 读 n 个字符的调用耗时 O(n+1)，跨调用缓存最多 4 个字符，O(1) 辅助空间。
// 参考 https://github.com/doocs/leetcode/blob/77f55aea847125c31c708bc26bd8bfa66e800242/solution/0100-0199/0158.Read%20N%20Characters%20Given%20read4%20II%20-%20Call%20Multiple%20Times/README.md
namespace method1 {
/**
 * The read4 API is defined in the parent class Reader4.
 *     int read4(char *buf4);
 */

class Solution {
public:
    /**
     * @param buf Destination buffer
     * @param n   Number of characters to read
     * @return    The number of actual characters read
     */
    int read(char* buf, int n) {
        int j = 0;
        // 边界自测  令 j 恰好等于 n，不会进入循环体。若改变比较符号，最小反例是什么？
        while (j < n) {
            if (i == size) {
                size = read4(buf4);
                i = 0;
                if (size == 0) break;
            }
            while (j < n && i < size) buf[j++] = buf4[i++];
        }
        return j;
    }

private:
    char* buf4 = new char[4];
    int i = 0;
    int size = 0;
};
}

using Solution = method1::Solution;
